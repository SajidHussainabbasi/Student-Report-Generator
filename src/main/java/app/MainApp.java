package app;

import service.ReportService;

public class MainApp {
    public static void main(String[] args) {
        ReportService reportService = new ReportService();
        reportService.generateReport("report.csv");
    }
}
