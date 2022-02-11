package com.demo.shardingsphere.common.config;

import com.demo.shardingsphere.common.Resp;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 请求方式不支持
     */
    @ExceptionHandler({HttpRequestMethodNotSupportedException.class})
    public Resp handleException(HttpRequestMethodNotSupportedException e) {
        log.error(e.getMessage(), e);
        return Resp.fail("不支持' " + e.getMethod() + "'请求");
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Resp notParam(HttpMessageNotReadableException e) {
        log.error("参数错误:", e);
        return Resp.fail("参数错误:参数不符");
    }

    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public Resp rtException(RuntimeException e) {
        log.error("运行时异常:", e);
        return Resp.fail("运行时异常:" + e.getMessage());
    }

    /**
     * 校验异常
     */
    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public Resp exceptionHandler(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        String errorMesssage = "";
        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            errorMesssage += fieldError.getDefaultMessage() + "!";
        }
        return Resp.fail(errorMesssage);
    }

    /**
     * 校验异常
     */
    @ExceptionHandler(value = BindException.class)
    public Resp validationExceptionHandler(BindException e) {
        BindingResult bindingResult = e.getBindingResult();
        String errorMesssage = "";
        for (FieldError fieldError : bindingResult.getFieldErrors()) {
            errorMesssage += fieldError.getDefaultMessage() + "!";
        }
        return Resp.fail(errorMesssage);
    }

    /**
     * 校验异常
     */
    //@ExceptionHandler(value = ConstraintViolationException.class)
    //public Resp ConstraintViolationExceptionHandler(ConstraintViolationException ex) {
    //    Set<ConstraintViolation<?>> constraintViolations = ex.getConstraintViolations();
    //    Iterator<ConstraintViolation<?>> iterator = constraintViolations.iterator();
    //    List<String> msgList = new ArrayList<>();
    //    while (iterator.hasNext()) {
    //        ConstraintViolation<?> cvl = iterator.next();
    //        msgList.add(cvl.getMessageTemplate());
    //    }
    //    return AjaxResult.error(String.join(",",msgList));
    //}


    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public Resp handleException(Exception e) {
        log.error(e.getMessage(), e);
        return Resp.fail("服务器错误，请联系管理员");
    }
}
