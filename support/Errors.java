package com.quicklink.support;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice
public class Errors {
  public record ApiError(String type, String message) {}

  public static class BadRequestException extends RuntimeException { public BadRequestException(String m){super(m);} }
  public static class NotFoundException  extends RuntimeException { public NotFoundException(String m){super(m);} }
  public static class ConflictException  extends RuntimeException { public ConflictException(String m){super(m);} }

  @ExceptionHandler(BadRequestException.class)
  ResponseEntity<ApiError> bad(BadRequestException ex){
    return ResponseEntity.badRequest().body(new ApiError("bad_request", ex.getMessage()));
  }
  @ExceptionHandler(NotFoundException.class)
  ResponseEntity<ApiError> nf(NotFoundException ex){
    return ResponseEntity.status(404).body(new ApiError("not_found", ex.getMessage()));
  }
  @ExceptionHandler(ConflictException.class)
  ResponseEntity<ApiError> cf(ConflictException ex){
    return ResponseEntity.status(409).body(new ApiError("conflict", ex.getMessage()));
  }
  @ExceptionHandler({MethodArgumentNotValidException.class, MethodArgumentTypeMismatchException.class, IllegalArgumentException.class})
  ResponseEntity<ApiError> val(Exception ex){
    return ResponseEntity.badRequest().body(new ApiError("bad_request", ex.getMessage()));
  }
}
