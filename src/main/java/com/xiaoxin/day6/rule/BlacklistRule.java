package com.xiaoxin.day6.rule;

import com.xiaoxin.day2.VisaApplication;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component; // 💡 引入它

@Component // 💡 告诉 Spring Boot：这也是你管辖的零件，请把它塞进 rules 列表里！
@Order(1)
public class BlacklistRule implements ApprovalRule {
    @Override
    public RuleResult check(VisaApplication app) {
        if ("xiao xin".equalsIgnoreCase(app.applicantName())) {
            System.out.println("[规则拦截] 黑名单人员试图潜逃！");
            return RuleResult.fail("此申请人员已经进入黑名单");
        }
        return RuleResult.ok();
    }
}