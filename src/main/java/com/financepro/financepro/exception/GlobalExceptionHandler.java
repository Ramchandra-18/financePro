package com.financepro.financepro.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(LoanNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleLoanNotFound(
            LoanNotFoundException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleCustomerNotFound(
            CustomerNotFoundException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleUserNotFound(
            UserNotFoundException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PaymentException.class)
    public ResponseEntity<ExceptionResponse> handlePaymentException(
            PaymentException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(EligibilityException.class)
    public ResponseEntity<ExceptionResponse> handleEligibilityException(
            EligibilityException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(KycException.class)
    public ResponseEntity<ExceptionResponse> handleKycException(
            KycException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ExceptionResponse> handleDuplicateResource(
            DuplicateResourceException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionResponse> handleRuntimeException(
            RuntimeException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(EmailException.class)
    public ResponseEntity<ExceptionResponse> handleEmailException(
            EmailException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
    @ExceptionHandler(InvalidRequestException.class)
    public ResponseEntity<ExceptionResponse> handleInvalidRequestException(
            InvalidRequestException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.BAD_REQUEST);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ExceptionResponse> handleResourceNotFoundException(
            ResourceNotFoundException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ExceptionResponse> handleForbiddenException(
            ForbiddenException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.FORBIDDEN);
    }
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ExceptionResponse> handleUnauthorizedException(
            UnauthorizedException ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        ex.getMessage(),
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleException(
            Exception ex) {

        ExceptionResponse response =
                new ExceptionResponse(
                        "Something went wrong.",
                        LocalDateTime.now());

        return new ResponseEntity<>(
                response,
                HttpStatus.INTERNAL_SERVER_ERROR);
    }
}