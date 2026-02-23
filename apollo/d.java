package com.xunmeng.pinduoduo.apollo;

import com.xunmeng.pinduoduo.arch.config.g;
import com.xunmeng.pinduoduo.arch.config.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements g {
    private static boolean j = com.xunmeng.e.a.a.a.a("open_report_mmkv_read_write_6910", false);
    private static boolean k = com.xunmeng.e.a.a.a.a("enable_record_mmkv_background_6910", false);

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public boolean h() {
        if (j && (com.xunmeng.pinduoduo.apollo.f.a.a().b() || k)) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String a(String str, String str2) {
        return m.j().t(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String b(String str, String str2) {
        return m.j().t(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String c() {
        return m.j().t("config.mmkv_error_report_frequency", "200");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String d() {
        return m.j().t("config.report_ab_frequency", "1");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String e() {
        return m.j().t("config.report_config_frequency", "1");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String f() {
        return m.j().t("config.report_exp_frequency", "1");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public String g() {
        return m.j().t("config.gray_report_local_file_empty", "0");
    }

    @Override // com.xunmeng.pinduoduo.arch.config.g
    public boolean i() {
        return true;
    }
}
