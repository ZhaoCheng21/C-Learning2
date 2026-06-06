package com.xiaoxin.day7.controller;

import com.xiaoxin.day2.VisaApplication;
import com.xiaoxin.day4.service.VisaApprovalService;
import com.xiaoxin.day6.rule.RuleResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/visa")
public class VisaApprovalController {
    private final VisaApprovalService visaApprovalService;

    public VisaApprovalController(VisaApprovalService visaApprovalService) {
        this.visaApprovalService = visaApprovalService;
    }

    @PostMapping("/apply")
     public String applyVisa(@RequestBody VisaApplication app){
         RuleResult result = visaApprovalService.approve(app);
         if(result.passed()){
             return "{\"status\": \"SUCCESS\", \"message\": \"签证审批通过，已归档。\"}";
         }else {
             return "{\"status\": \"REJECTED\", \"message\": \"很遗憾，您的申请未通过业务规则校验。\" }" + result.reason();
         }
     }
}
