package service;

import com.opencsv.CSVWriter;
import dao.StudentDAO;
import model.Student;

import java.io.FileWriter;
import java.io.IOException;
import java.util.*;

public class ReportService {
    private final StudentDAO studentDAO = new StudentDAO();

    public void generateReport(String filePath) {
        List<Student> students = studentDAO.getAllStudents();
        Map<String, List<Double>> studentGrades = new HashMap<>();

        // Group grades by student
        for (Student s : students) {
            studentGrades.computeIfAbsent(s.getName(), k -> new ArrayList<>())
                    .add(s.getGrade());
        }

        // Write CSV
        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            // Header
            writer.writeNext(new String[]{"ID", "Name", "Subject", "Grade"});

            // Student grades
            for (Student s : students) {
                writer.writeNext(new String[]{
                        String.valueOf(s.getId()),
                        s.getName(),
                        s.getSubject(),
                        String.format(Locale.US, "%.2f", s.getGrade())
                });
            }

            // Empty line
            writer.writeNext(new String[]{});

            // Average grades header
            writer.writeNext(new String[]{"Student", "Average Grade"});

            // Average grades per student
            for (var entry : studentGrades.entrySet()) {
                double avg = entry.getValue().stream()
                        .mapToDouble(Double::doubleValue)
                        .average().orElse(0.0);
                writer.writeNext(new String[]{
                        entry.getKey(),
                        String.format(Locale.US, "%.2f", avg)
                });
            }

            System.out.println("✅ Report generated successfully: " + filePath);

        } catch (IOException e) {
            e.printStackTrace();
        }

        // -------------------------
        // Display report in console
        // -------------------------
        System.out.println("\n=== Student Report ===");

        // Sort students by average descending
        List<Map.Entry<String, List<Double>>> sorted = new ArrayList<>(studentGrades.entrySet());
        sorted.sort((a, b) -> {
            double avgA = a.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            double avgB = b.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            return Double.compare(avgB, avgA);
        });

        System.out.printf("%-10s %-12s%n", "Student", "Average Grade");
        System.out.println("-----------------------");
        for (var entry : sorted) {
            double avg = entry.getValue().stream().mapToDouble(Double::doubleValue).average().orElse(0.0);
            System.out.printf("%-10s %-12.2f%n", entry.getKey(), avg);
        }
    }
}
