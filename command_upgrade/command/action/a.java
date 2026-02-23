package com.xunmeng.pinduoduo.command_upgrade.command.action;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.e;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import com.xunmeng.pinduoduo.command_upgrade.command.action.PatchActionCommand;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(final PatchType patchType, final b bVar) {
        if (bVar != null && patchType != null) {
            com.xunmeng.pinduoduo.command_center.a.c().h("patch_action", new com.xunmeng.pinduoduo.command_center.b() { // from class: com.xunmeng.pinduoduo.command_upgrade.command.action.a.1
                @Override // com.xunmeng.pinduoduo.command_center.b
                public boolean a(BaseCommand baseCommand) {
                    Logger.logI("PatchActionCommandManager", "onProcessCommand:" + baseCommand.toString(), "0");
                    return a.b(PatchType.this, baseCommand, bVar);
                }
            });
        }
    }

    public static boolean b(PatchType patchType, BaseCommand baseCommand, b bVar) {
        if (baseCommand != null && !TextUtils.isEmpty(baseCommand.payload)) {
            PatchActionCommand patchActionCommand = null;
            try {
                patchActionCommand = (PatchActionCommand) c.c().g().b().get().fromJson(baseCommand.payload, (Class<Object>) PatchActionCommand.class);
            } catch (Exception unused) {
                Logger.logI("PatchActionCommandManager", "PatchActionCommandManager Json解析异常: command.payload:" + baseCommand.payload, "0");
            }
            if (patchActionCommand == null) {
                return false;
            }
            if (!l.R(String.valueOf(c.c().e().d()), patchActionCommand.c())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736m", "0");
                return false;
            } else if (!e.c(patchType.name, patchActionCommand.b())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000736n", "0");
                return false;
            } else {
                long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(patchActionCommand.a());
                if (patchActionCommand.d() == PatchActionCommand.Action.CLEAN.code) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000736M", "0");
                    bVar.b(patchType.name, b, patchActionCommand.e());
                    return true;
                } else if (patchActionCommand.d() == PatchActionCommand.Action.GET_PATCH.code) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u000736N", "0");
                    bVar.c(b);
                    return true;
                }
            }
        }
        return false;
    }
}
