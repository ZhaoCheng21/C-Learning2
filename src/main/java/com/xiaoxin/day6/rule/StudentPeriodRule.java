package com.xiaoxin.day6.rule;

import com.xiaoxin.day2.VisaApplication;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(2)
public class StudentPeriodRule implements ApprovalRule {
    @Override
    public RuleResult check(VisaApplication app) {
        // 如果是学生签证且小于 12 个月，拦截（返回 false）
        if ("STUDENT".equals(app.visaType()) && app.validationMonths() < 12) {
            System.out.println("[规则拦截] 留学签证时间过短。");
            return RuleResult.fail("申请留学签证时，时间过短");
        }
        return RuleResult.ok();
    }
}