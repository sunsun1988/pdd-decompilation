package com.xunmeng.pinduoduo.command_upgrade.command.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends a implements c {
    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String h() {
        return String.valueOf(this.f13368a.f13369a);
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    void i() {
        this.c.a("hotfix_version_base_command", new Gson().toJson(this.f13368a));
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736D", "0");
        d();
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void k(e eVar) {
        if (eVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000736E", "0");
        } else if (this.f13368a != null && l.R(this.f13368a.e, eVar.e) && this.f13368a.b.compareTo(eVar.b) >= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000736F", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(f fVar) {
        this.b = fVar;
        try {
            this.f13368a = (e) JSONFormatUtils.fromJson(this.c.b("hotfix_version_base_command", null), e.class);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000736u", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String g() {
        return "patch_version_report_tag";
    }
}
