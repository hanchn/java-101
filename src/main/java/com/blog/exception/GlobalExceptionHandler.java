package com.blog.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理器
 * 
 * 使用@RestControllerAdvice注解，统一处理整个应用程序中抛出的异常。
 * 将异常转换为标准的HTTP响应格式，提供友好的错误信息给客户端。
 * 
 * 处理的异常类型：
 * 1. 数据验证异常（MethodArgumentNotValidException）
 * 2. 业务逻辑异常（RuntimeException）
 * 3. 系统通用异常（Exception）
 * 
 * 返回格式：统一使用Map<String, String>格式的JSON响应
 * 
 * @author 系统开发者
 * @version 1.0
 * @since 2024
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

  /**
   * 处理数据验证异常
   * 
   * 当使用@Valid注解验证请求参数失败时触发此方法。
   * 将所有验证错误信息收集并返回给客户端。
   * 
   * @param ex 方法参数验证异常，包含所有验证失败的字段信息
   * @return ResponseEntity包装的错误信息Map，key为字段名，value为错误消息
   *         HTTP状态码：400 Bad Request
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
    Map<String, String> errors = new HashMap<>();
    ex.getBindingResult().getAllErrors().forEach((error) -> {
      String fieldName = ((FieldError) error).getField();
      String errorMessage = error.getDefaultMessage();
      errors.put(fieldName, errorMessage);
    });
    return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
  }

  /**
   * 处理业务逻辑运行时异常
   * 
   * 处理业务层抛出的RuntimeException，通常是业务逻辑错误。
   * 例如：文章不存在、操作权限不足等业务异常。
   * 
   * @param ex 运行时异常，包含具体的错误信息
   * @return ResponseEntity包装的错误信息Map，包含error字段和错误消息
   *         HTTP状态码：400 Bad Request
   */
  @ExceptionHandler(RuntimeException.class)
  public ResponseEntity<Map<String, String>> handleRuntimeException(RuntimeException ex) {
    Map<String, String> error = new HashMap<>();
    error.put("error", ex.getMessage());
    return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
  }

  /**
   * 处理系统通用异常
   * 
   * 作为最后的异常捕获器，处理所有未被其他处理器捕获的异常。
   * 为了安全考虑，不向客户端暴露具体的系统错误信息。
   * 
   * @param ex 通用异常对象
   * @return ResponseEntity包装的通用错误信息Map
   *         HTTP状态码：500 Internal Server Error
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleGenericException(Exception ex) {
    Map<String, String> error = new HashMap<>();
    error.put("error", "服务器内部错误");
    return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
  }
}