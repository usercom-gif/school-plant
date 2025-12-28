package com.cg.config.exception.handler;

import com.cg.base.R;
import com.cg.base.ResultCodeEnum;
import com.cg.config.exception.annotation.GlobalException;
import com.cg.config.exception.exception.IGlobalException;

import com.fasterxml.jackson.databind.exc.MismatchedInputException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@GlobalException(throwable = MismatchedInputException.class)
public class MissingServletRequestParameterExceptionHandler implements IGlobalException<R, MismatchedInputException> {

    @Override
    public R exception(MismatchedInputException throwable, HttpServletRequest request, HttpServletResponse response) {
        return R.Failed(ResultCodeEnum.REQUEST_PARAM_ERROR.getCode(), "请求参数为空");
    }
}
