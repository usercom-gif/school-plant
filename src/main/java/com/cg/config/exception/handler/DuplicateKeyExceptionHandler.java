package com.cg.config.exception.handler;

import com.cg.base.R;
import com.cg.base.ResultCodeEnum;
import com.cg.config.exception.annotation.GlobalException;
import com.cg.config.exception.exception.IGlobalException;

import lombok.extern.slf4j.Slf4j;
import org.yaml.snakeyaml.constructor.DuplicateKeyException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 重复异常
 * DuplicateKeyException：通常由MySQL设置的唯一约束引起的 DuplicateKeyException
 *
 * @author shineTan
 * @date 2022/12/23 16:59
 */
@Slf4j
@GlobalException(throwable = DuplicateKeyException.class)
public class DuplicateKeyExceptionHandler implements IGlobalException<R, DuplicateKeyException> {

    @Override
    public R exception(DuplicateKeyException throwable, HttpServletRequest request, HttpServletResponse response) {
        log.error(throwable.getMessage());
        return R.Failed(ResultCodeEnum.DUPLICATE_KEY_EXCEPTION.getCode(), "数据已存在，请勿重复操作");
    }
}
