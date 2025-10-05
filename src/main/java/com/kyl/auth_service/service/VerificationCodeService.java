package com.kyl.auth_service.service;

import com.kyl.auth_service.common.constant.VerificationCodeType;
import com.kyl.auth_service.entity.VerificationCode;

public interface VerificationCodeService {
    String generateCode(VerificationCodeType type, long userId);

    VerificationCode verifyCode(String code, VerificationCodeType type);
}
