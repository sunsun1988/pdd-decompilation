package com.xunmeng.pinduoduo.command_upgrade.command.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends a implements c {
    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String h() {
        return String.valueOf(this.f13368a.f13369a);
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    void i() {
        this.c.a("patch_version_base_command", new Gson().toJson(this.f13368a));
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736t", "0");
        d();
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.c
    public void k(e eVar) {
        if (eVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000736G", "0");
        } else if (this.f13368a != null && l.R(this.f13368a.e, eVar.e) && this.f13368a.b.compareTo(eVar.b) >= 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007375", "0");
        } else {
            if (eVar.c.contains(PatchType.TINKER.name)) {
                eVar.c = PatchType.TINKER.name;
            } else if (eVar.c.contains(PatchType.EFIX.name)) {
                eVar.c = PatchType.EFIX.name;
            }
            this.f13368a = eVar;
            i();
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(f fVar) {
        this.b = fVar;
        try {
            this.f13368a = (e) JSONFormatUtils.fromJson(this.c.b("patch_version_base_command", null), e.class);
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u000736s", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.command_upgrade.command.a.a
    String g() {
        return "patch_version_report_tag";
    }
}
