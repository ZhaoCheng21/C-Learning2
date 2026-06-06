package com.xiaoxin.day3;

import com.xiaoxin.day2.VisaApplication;

import java.util.List;

public class VisaService {
    public static long countStudentVisas(List<VisaApplication> list){
        if(list == null) return 0;

        return list.stream()
                .filter(v -> "STUDENT".equals(v.visaType()))
                .count();
    }
}
