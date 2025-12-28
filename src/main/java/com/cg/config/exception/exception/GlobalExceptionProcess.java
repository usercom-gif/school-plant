package com.cg.config.exception.exception;


import com.cg.config.exception.annotation.GlobalException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @author shinetan
 * @since 0.1.0
 */
@GlobalException(priority = 0)
public class GlobalExceptionProcess implements IGlobalException<Object, Throwable> {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionProcess.class);

    @Override
    public Object exception(Throwable throwable, HttpServletRequest request, HttpServletResponse response) {
        log.error("UnKnown exception: url={}", request.getRequestURI(), throwable);
        return "{\"success\":false, \"code\":100500, \"msg\":\"系统异常\"}";
    }
}