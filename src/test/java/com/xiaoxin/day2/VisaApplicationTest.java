package com.xiaoxin.day2;

import com.xiaoxin.day4.exception.VisaValidationException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*; // 引入断言工具

public class VisaApplicationTest {

    @Test
    void shouldCreateVisaApplicationSuccessfully(){
        VisaApplication visa = new VisaApplication("xiao xin", "STUDENT", 24);
        assertNotNull(visa);
        assertEquals("STUDENT", visa.visaType());
    }

    @Test
    void shouldThrowExceptionWhenInvalidType(){
        VisaValidationException exception = assertThrows(VisaValidationException.class, () -> {
            new VisaApplication("xiao xin", "TOURIST", 12);
        });

        assertEquals("INVALID_VISA_TYPE", exception.getErrorCode());
    }

    @Test
    void shouldThrowExceptionWhenIlligalName(){
        com.xiaoxin.day4.exception.VisaValidationException exception = assertThrows(VisaValidationException.class, ()-> {
            new VisaApplication("", "WORK", 10);
        });

        assertEquals("INVALID_APPLICANT_NAME", exception.getErrorCode());
    }
}
