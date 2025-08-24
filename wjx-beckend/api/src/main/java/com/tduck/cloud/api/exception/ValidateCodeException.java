package com.tduck.cloud.api.exception;

import com.tduck.cloud.common.exception.BaseException;

/**
 * @description : 验证码错误
 **/
public class ValidateCodeException extends BaseException {
    public ValidateCodeException(String msg) {
        super(msg);
    }
}
