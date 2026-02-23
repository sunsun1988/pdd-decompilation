package com.xunmeng.pinduoduo.config;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class RegexConfig {
    private static RegexConfig sRegexConfig;
    String mobile_regex = "^(1[0-9]{10})$";
    String mobile_invalid_regex = "^(1[12][0-9]{9})$";

    public static RegexConfig getConfig() {
        if (sRegexConfig == null) {
            sRegexConfig = new RegexConfig();
        }
        return sRegexConfig;
    }

    public static void setRegexConfig(RegexConfig regexConfig) {
        sRegexConfig = regexConfig;
    }

    public String getMobile_invalid_regex() {
        return this.mobile_invalid_regex;
    }

    public String getMobile_regex() {
        return this.mobile_regex;
    }
}
