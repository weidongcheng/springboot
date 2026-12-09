package com.atguigu.daijia.rules.utils;

import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.KieModule;
import org.kie.api.builder.Results;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;

/**
 * @author wdc。
 * @date 2026/12/1 16:51。
 */
public class DroolsHelper {

    private static final String RULES_CUSTOMER_RULES_DRL = "rules/FeeRule.drl";

    public static KieSession loadForRule(String drlStr) {
        KieServices kieServices = KieServices.Factory.get();

        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();
        kieFileSystem.write(
                ResourceFactory.newClassPathResource(drlStr));

        KieBuilder kb = kieServices.newKieBuilder(kieFileSystem);
        kb.buildAll();

        KieModule kieModule = kb.getKieModule();
        KieContainer kieContainer = kieServices.newKieContainer(kieModule.getReleaseId());
        return kieContainer.newKieSession();
    }

    /**
     * 生成KieSession
     *
     * @param ruleName 规则名称
     * @param content  规则内容
     * @return
     */
    public static KieSession loadForRuleDb(String ruleName, String content) {
        KieServices kieServices = KieServices.Factory.get();
        KieFileSystem kieFileSystem = kieServices.newKieFileSystem();

        // 构造文件路径
        String resource = "src/main/resources/rules/";
        kieFileSystem.write(resource + ruleName + ".drl", content);

        KieBuilder kb = kieServices.newKieBuilder(kieFileSystem);
        kb.buildAll();

        //检查编译错误
        Results results = kb.getResults();
        if (results.hasMessages(org.kie.api.builder.Message.Level.ERROR)) {
            System.err.println("规则编译错误:");
            results.getMessages().forEach(msg -> System.err.println(msg.getText()));
            throw new IllegalStateException("规则编译失败，请检查数据库中的规则语法");
        }
        KieModule kieModule = kb.getKieModule();
        KieContainer kieContainer = kieServices.newKieContainer(kieModule.getReleaseId());
        return kieContainer.newKieSession();
    }
}
