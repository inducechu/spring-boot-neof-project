package com.alekseev_artemiy_java.calculator.controller;

import com.alekseev_artemiy_java.calculator.model.VacationRequest;
import com.alekseev_artemiy_java.calculator.model.VacationResponse;
import com.alekseev_artemiy_java.calculator.service.VacationCalculatorService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VacationCalculatorControllerTest {

    @Mock
    private VacationCalculatorService vacationCalculatorService;

    @InjectMocks
    private VacationCalculatorController controller;

    @Test
    void calculateVacationPay_GET_ShouldWorkCorrectly() {
        VacationResponse mockResponse = new VacationResponse(23890.78);
        when(vacationCalculatorService.calculateVacationPay(any(VacationRequest.class)))
                .thenReturn(mockResponse);

        ResponseEntity<VacationResponse> response = controller.calculateVacationPay(50000.0, 14, null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(23890.78, response.getBody().getVacationPay(), 0.01);
    }

    @Test
    void calculateVacationPay_GET_WithDate_ShouldWorkCorrectly() {
        LocalDate futureDate = LocalDate.now().plusMonths(1);
        VacationResponse mockResponse = new VacationResponse(17064.84, "Тестовое сообщение");
        when(vacationCalculatorService.calculateVacationPay(any(VacationRequest.class)))
                .thenReturn(mockResponse);

        ResponseEntity<VacationResponse> response = controller.calculateVacationPay(50000.0, 14, futureDate);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(17064.84, response.getBody().getVacationPay(), 0.01);
    }

    @Test
    void calculateVacationPay_POST_ShouldWorkCorrectly() {
        VacationRequest request = new VacationRequest(50000.0, 14);
        VacationResponse mockResponse = new VacationResponse(23890.78);
        when(vacationCalculatorService.calculateVacationPay(request))
                .thenReturn(mockResponse);

        ResponseEntity<VacationResponse> response = controller.calculateVacationPay(request);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(23890.78, response.getBody().getVacationPay(), 0.01);
    }

    @Test
    void handleIllegalArgumentException_ShouldReturnBadRequest() {
        IllegalArgumentException exception = new IllegalArgumentException("Test error");

        ResponseEntity<String> response = controller.handleIllegalArgumentException(exception);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertTrue(response.getBody().contains("Test error"));
    }

    @Test
    void handleGeneralException_ShouldReturnInternalServerError() {
        Exception exception = new RuntimeException("Internal error");

        ResponseEntity<String> response = controller.handleGeneralException(exception);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertTrue(response.getBody().contains("Internal error"));
    }
}