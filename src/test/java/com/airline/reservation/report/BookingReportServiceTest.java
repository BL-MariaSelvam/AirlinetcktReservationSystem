package com.airline.reservation.report;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BookingReportServiceTest {
    @Test
    void generateDailyReportReturnsExpectedMessage() {
        BookingReportService service = new BookingReportService();
        String message = service.generateDailyReport();

        assertTrue(message.contains("report"));
    }
}
