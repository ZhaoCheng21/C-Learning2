package com.xiaoxin.day4;

import com.xiaoxin.day2.VisaApplication;
import com.xiaoxin.day4.repository.InMemoryVisaRepository;
import com.xiaoxin.day4.repository.VisaRepository;
import com.xiaoxin.day4.service.VisaApprovalService;
import com.xiaoxin.day6.rule.ApprovalRule;
import com.xiaoxin.day6.rule.BlacklistRule;
import com.xiaoxin.day6.rule.StudentPeriodRule;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class VisaApprovalServiceTest {

    // 💡 1. 在全局初始化一次，所有测试用例共享这一套规则配置
    private final BlacklistRule blacklistRule = new BlacklistRule();
    private final StudentPeriodRule studentPeriodRule = new StudentPeriodRule();
    private final List<ApprovalRule> rules = List.of(blacklistRule, studentPeriodRule);

    @Test
    void shouldApproveWhenAllRulesPass() {
        VisaApplication app = new VisaApplication("Hepo", "STUDENT", 24);
        VisaRepository repo = new InMemoryVisaRepository();

        // 💡 2. 直接把全局的 rules 塞进去！看，代码瞬间少了好几行，结构极其清晰！
        VisaApprovalService service = new VisaApprovalService(repo, rules);

        assertTrue(service.approve(app));
    }

    @Test
    void shouldRejectWhenNameIsInBlacklist() {
        VisaApplication app = new VisaApplication("xiao xin", "STUDENT", 24);
        VisaRepository repo = new InMemoryVisaRepository();

        // 💡 3. 同样直接复用全局的 rules
        VisaApprovalService service = new VisaApprovalService(repo, rules);

        assertFalse(service.approve(app));
    }
}