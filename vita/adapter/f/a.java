package com.xunmeng.pinduoduo.vita.adapter.f;

import android.app.PddActivityThread;
import android.content.Intent;
import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.model.ScanCompInfo;
import com.xunmeng.pinduoduo.arch.vita.utils.o;
import com.xunmeng.pinduoduo.bridge.Constants;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.vita.a.b;
import com.xunmeng.pinduoduo.vita.a.c;
import com.xunmeng.pinduoduo.vita.a.f;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements b {
    @Override // com.xunmeng.pinduoduo.vita.a.b
    public void a(String str) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00075xH\u0005\u0007%s", "0", str);
        if (str.endsWith("scan_debugger.scan_qr_code_result")) {
            com.xunmeng.pinduoduo.vita.a.a.l();
        } else if (str.endsWith("scan_debugger.clear_resource_command")) {
            com.xunmeng.pinduoduo.vita.a.a.k(com.xunmeng.pinduoduo.bridge.a.w("scan_debugger.clear_resource_command"));
        } else if (str.endsWith("scan_debugger.request_data")) {
            com.xunmeng.pinduoduo.vita.a.a.j(com.xunmeng.pinduoduo.bridge.a.w("scan_debugger.request_data"));
        } else if (str.endsWith("scan_debugger.component_scan_debugger_switch")) {
            com.xunmeng.pinduoduo.vita.a.a.h("component", p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.component_scan_debugger_switch")));
        } else if (str.endsWith("scan_debugger.delete_one_component")) {
            String w = com.xunmeng.pinduoduo.bridge.a.w("scan_debugger.delete_one_component");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xL\u0005\u0007%s", "0", w);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075xM\u0005\u0007%b", "0", Boolean.valueOf(com.xunmeng.pinduoduo.arch.vita.b.a.m().A(w)));
        }
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public boolean b() {
        return p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.component_scan_debugger_switch"));
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public void c(long j, List<String> list, String str) {
        if (list != null && str != null) {
            Constants.VitaDebuggerData vitaDebuggerData = new Constants.VitaDebuggerData();
            vitaDebuggerData.lastUpdateTime = j;
            vitaDebuggerData.compIds = list;
            vitaDebuggerData.downloadingCompId = str;
            com.xunmeng.pinduoduo.bridge.a.i(com.xunmeng.pinduoduo.util.a.f().g(), "biz_vita_debugger", "vita_debugger_data", o.b(vitaDebuggerData));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ym\u0005\u0007%s", "0", o.b(vitaDebuggerData));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yl", "0");
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public c e(String str) {
        Constants.ScanDebuggerClearCommand scanDebuggerClearCommand = (Constants.ScanDebuggerClearCommand) o.d(str, Constants.ScanDebuggerClearCommand.class);
        c cVar = new c();
        cVar.b = scanDebuggerClearCommand.payload;
        cVar.f25227a = scanDebuggerClearCommand.proto;
        return cVar;
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public f f() {
        String w = com.xunmeng.pinduoduo.bridge.a.w("scan_debugger.scan_qr_code_result");
        if (w != null && w.startsWith("{")) {
            try {
                Constants.ScanResult scanResult = (Constants.ScanResult) o.d(w, Constants.ScanResult.class);
                if (scanResult != null && !TextUtils.isEmpty(scanResult.proto)) {
                    return new f(scanResult.url, scanResult.scanTime, scanResult.proto, scanResult.payload);
                }
                ToastUtil.showCustomToast(ImString.getStringForAop(PddActivityThread.getApplication(), R.string.please_update_htq));
                return null;
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075yv\u0005\u0007%s", "0", l.r(th));
                ToastUtil.showCustomToast(ImString.getStringForAop(PddActivityThread.getApplication(), R.string.please_update_htq));
                return null;
            }
        }
        ToastUtil.showCustomToast(ImString.getStringForAop(PddActivityThread.getApplication(), R.string.please_update_htq));
        return null;
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public void g(ScanCompInfo scanCompInfo) {
        if (scanCompInfo == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00075z8", "0");
            return;
        }
        Intent intent = new Intent("com.xunmeng.hutaojie.vita.meco");
        intent.putExtra("INTENT_KEY_DOWNLOAD_FINISH_EVENT", scanCompInfo.componentId);
        intent.setPackage("com.xunmeng.hutaojie");
        com.xunmeng.pinduoduo.sa.aop.a.a(PddActivityThread.currentApplication().getApplicationContext(), intent, "com.xunmeng.pinduoduo.vita.adapter.debugger.VitaTransProtoImpl#sendSelfDefBroadcast");
    }

    @Override // com.xunmeng.pinduoduo.vita.a.b
    public void d(List<LocalComponentInfo> list) {
        com.xunmeng.pinduoduo.bridge.a.i(com.xunmeng.pinduoduo.util.a.f().g(), "all_component_data", "component_data", o.b(list));
    }
}
