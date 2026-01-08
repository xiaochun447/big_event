package com.bdqn.exception;

import com.bdqn.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSourceResolvable;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class UserExceptionAdvice {
    //0.处理参数异常,普通参数
    @ExceptionHandler(HandlerMethodValidationException.class)
    public Result<String> handleParamValidation(HandlerMethodValidationException ex) {
        List<ParameterValidationResult> parameterValidationResults = ex.getParameterValidationResults();
        StringBuilder stringBuilder = new StringBuilder();
        for (ParameterValidationResult parameterValidationResult : parameterValidationResults) {
            List<MessageSourceResolvable> resolvableErrors = parameterValidationResult.getResolvableErrors();
            for (MessageSourceResolvable resolvableError : resolvableErrors) {
                String defaultMessage = resolvableError.getDefaultMessage();
                //System.out.println(defaultMessage);
                stringBuilder.append(defaultMessage+";");
            }

        }

        return Result.error(stringBuilder.toString());
    }

    //1.处理器参数 @requestBody
    @ExceptionHandler(MethodArgumentNotValidException.class) //参数校验
    public Result handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );
        return Result.error(errors.toString());
    }
    //2.处理异常
    @ExceptionHandler(value = Exception.class)
    public Result doException(Exception e){
        //1.记录日志
        e.printStackTrace();
        log.error("异常信息:{}",e.getMessage());
        //2.

     return Result.error(StringUtils.hasLength(e.getMessage())?e.getMessage():"操作失败！");

    }

}
