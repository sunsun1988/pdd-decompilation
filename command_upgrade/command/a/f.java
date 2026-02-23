package com.xunmeng.pinduoduo.command_upgrade.command.a;

import com.google.gson.Gson;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;
import com.xunmeng.pinduoduo.common_upgrade.report.PatchReportAction;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private static volatile f i;
    private final Map<String, com.xunmeng.pinduoduo.common_upgrade.g> h = new ConcurrentHashMap();
    private volatile boolean j = false;
    private final List<c> g = Arrays.asList(new g(this), new d(this), new b(this));

    public boolean c(BaseCommand baseCommand) {
        if (baseCommand == null) {
            return false;
        }
        Logger.logI("PatchCommand.PatchCoverageStat", "接收命令：" + baseCommand.toString(), "0");
        try {
            e eVar = (e) new Gson().fromJson(baseCommand.payload, (Class<Object>) e.class);
            if (eVar == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736H", "0");
                return false;
            } else if (!String.valueOf(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d()).equals(eVar.e)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736I", "0");
                return false;
            } else {
                eVar.f13369a = baseCommand.id;
                for (c cVar : this.g) {
                    if (cVar != null) {
                        Logger.logI("PatchCommand.PatchCoverageStat", "execute task-->" + cVar.getClass().getName(), "0");
                        cVar.k(k(eVar));
                    }
                }
                return true;
            }
        } catch (Exception unused) {
            Logger.logE("PatchCommand.PatchCoverageStat", "Json解析异常：baseCommand.payload：" + baseCommand.payload, "0");
            return false;
        }
    }

    public static f a() {
        if (i == null) {
            synchronized (f.class) {
                if (i == null) {
                    i = new f();
                }
            }
        }
        return i;
    }

    private e k(e eVar) {
        e eVar2 = new e();
        eVar2.f13369a = eVar.f13369a;
        eVar2.b = eVar.b;
        eVar2.c = eVar.c;
        eVar2.d = eVar.d;
        eVar2.e = eVar.e;
        eVar2.f = eVar.f;
        eVar2.k = eVar.k;
        return eVar2;
    }

    public void b() {
        if (this.j) {
            return;
        }
        this.j = true;
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736r", "0");
        com.xunmeng.pinduoduo.command_center.a.c().h("coverage_stat_patch_a", new com.xunmeng.pinduoduo.command_center.b() { // from class: com.xunmeng.pinduoduo.command_upgrade.command.a.f.1
            @Override // com.xunmeng.pinduoduo.command_center.b
            public boolean a(BaseCommand baseCommand) {
                return f.this.c(baseCommand);
            }
        });
    }

    public void d(PatchType patchType, com.xunmeng.pinduoduo.common_upgrade.g gVar) {
        if (gVar == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007374", "0");
        l.I(this.h, patchType.name, gVar);
        Iterator V = l.V(this.g);
        while (V.hasNext()) {
            c cVar = (c) V.next();
            if (cVar != null) {
                cVar.j();
            }
        }
    }

    public void e(PatchReportAction patchReportAction, PatchType patchType, long j) {
        Logger.logI("PatchCommand.PatchCoverageStat", "action name:" + patchReportAction.name() + "& patchType:" + patchType.name + "&patchVersion:" + j, "0");
        Iterator V = l.V(this.g);
        while (V.hasNext()) {
            c cVar = (c) V.next();
            if (cVar != null) {
                cVar.j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.xunmeng.pinduoduo.common_upgrade.b f(String str) {
        Logger.logI("PatchCommand.PatchCoverageStat", "getCurrentPatchStat " + str, "0");
        com.xunmeng.pinduoduo.common_upgrade.g gVar = (com.xunmeng.pinduoduo.common_upgrade.g) l.h(this.h, str);
        if (gVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000737i", "0");
            return null;
        }
        com.xunmeng.pinduoduo.common_upgrade.b a2 = gVar.a();
        if (a2 != null) {
            Logger.logI("PatchCommand.PatchCoverageStat", "获取PAT状态信息." + str + ":" + a2.toString() + "patchVersion:" + a2.a(), "0");
        } else {
            Logger.logI("PatchCommand.PatchCoverageStat", "获取PAT状态信息为空." + str, "0");
        }
        Logger.logI("PatchCommand.PatchCoverageStat", "getCurrentPatchStat " + str, "0");
        return a2;
    }

    private f() {
    }
}
