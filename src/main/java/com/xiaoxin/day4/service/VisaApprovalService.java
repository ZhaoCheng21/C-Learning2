package com.xiaoxin.day4.service;

import com.xiaoxin.day2.VisaApplication;
import com.xiaoxin.day4.repository.VisaRepository;
import com.xiaoxin.day6.rule.ApprovalRule;
import com.xiaoxin.day6.rule.RuleResult;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VisaApprovalService {
    private final VisaRepository visaRepository;
    private final List<ApprovalRule> rules; // 💡 注入所有规则策略

    public VisaApprovalService(VisaRepository visaRepository, List<ApprovalRule> rules) {
        this.visaRepository = visaRepository;
        this.rules = rules;
    }

    public RuleResult approve(VisaApplication app) {
        if (app == null) return RuleResult.fail("申请人为NULL值");

        // 💡 优雅的工业级写法：利用 Stream 检查是否【所有规则都通过】
        return rules.stream()
                .map(rule -> rule.check(app))
                .filter(result -> !result.passed())
                .findFirst()
                .orElse(RuleResult.ok());
    }
}