package com.xunmeng.pinduoduo.base_pinbridge;

import android.content.Context;
import android.content.Intent;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDSystemSetting {
    public void launchAppDetailsSettings(Context context) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(r.a("package:" + l.F(context)));
        if (!isIntentAvailable(intent, context)) {
            return;
        }
        com.xunmeng.pinduoduo.sa.aop.b.a(context, intent.addFlags(268435456), "com.xunmeng.pinduoduo.base_pinbridge.PDDSystemSetting#launchAppDetailsSettings");
    }

    private boolean isIntentAvailable(Intent intent, Context context) {
        if (l.u(com.xunmeng.pinduoduo.sensitive_api.d.c(context.getPackageManager(), intent, 65536, "com.xunmeng.pinduoduo.base_pinbridge.PDDSystemSetting")) > 0) {
            return true;
        }
        return false;
    }

    @JsInterface
    public void openSystemSettingPage(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        launchAppDetailsSettings(bridgeRequest.getContext());
        iCommonCallBack.invoke(0, null);
    }
}
