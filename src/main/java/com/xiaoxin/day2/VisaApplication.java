package com.xiaoxin.day2;

import com.xiaoxin.day4.exception.VisaValidationException;

public record VisaApplication(String applicantName, String visaType, int validationMonths) {
    public VisaApplication{
        if (applicantName == null || applicantName.isBlank()) {
            throw new VisaValidationException("INVALID_APPLICANT_NAME", "申请人姓名不能为空");
        }
        if(!"STUDENT".equals(visaType) && !"WORK".equals(visaType)){
            throw new VisaValidationException("INVALID_VISA_TYPE", "签证类型不合法");
        }
        if(validationMonths<1 || validationMonths>48){
            throw new VisaValidationException("INVALID_VALIDATION_MONTHS","有效期月份不合法");
        }
    }
}