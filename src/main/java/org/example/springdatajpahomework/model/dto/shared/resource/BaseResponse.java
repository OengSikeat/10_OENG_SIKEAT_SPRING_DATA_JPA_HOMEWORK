package org.example.springdatajpahomework.model.dto.shared.resource;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.time.Instant;
import java.util.Map;

public abstract class BaseResponse {
    public <T> ResponseEntity<ApiResponse<T>> responseEntity(String message,
                                                             HttpStatus httpStatus, T payload) {

        ApiResponse<T> apiResponse = ApiResponse.<T>builder().message(message)
                .status(httpStatus).payload(payload).build();
        return new ResponseEntity<>(apiResponse, apiResponse.getStatus());
    }

    public ResponseEntity<ProblemDetail> problemDetailResponseEntityCustom(String error,
                                                                           HttpStatus status) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(status);
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setDetail(error);
        return new ResponseEntity<>(problemDetail, status);
    }
    public ResponseEntity<ProblemDetail> problemDetailResponseEntity(Map<?, ?> errors) {
        ProblemDetail problemDetail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);
        problemDetail.setTitle("Validation Failed");
        problemDetail.setProperty("timestamp", Instant.now());
        problemDetail.setProperty("error", errors);
        return new ResponseEntity<>(problemDetail, HttpStatus.BAD_REQUEST);
    }
}
