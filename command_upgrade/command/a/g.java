package com.xunmeng.pinduoduo.command_upgrade.command.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends a implements c {
    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    void i() {
        this.c.a("internal_no_base_command", new Gson().toJson(this.f13368a));
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736J", "0");
        d();
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void k(e eVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736K", "0");
        if (eVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007372", "0");
        } else if (this.f13368a != null && l.R(this.f13368a.e, eVar.e)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007373", "0");
        } else {
            this.f13368a = eVar;
            i();
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(f fVar) {
        this.b = fVar;
        try {
            this.f13368a = (e) JSONFormatUtils.fromJson(this.c.b("internal_no_base_command", null), e.class);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000736q", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String h() {
        return String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d());
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String g() {
        return "internal_no_report_tag";
    }
}
