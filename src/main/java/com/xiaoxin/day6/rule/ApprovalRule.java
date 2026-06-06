package com.xiaoxin.day6.rule;

import com.xiaoxin.day2.VisaApplication;

public interface ApprovalRule {
    /**
     * 执行规则校验
     * @return true 代表通过该条规则验证；false 代表被该规则拒绝
     */
    RuleResult check(VisaApplication app);
}