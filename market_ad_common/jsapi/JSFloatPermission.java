package com.xunmeng.pinduoduo.market_ad_common.jsapi;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.aimi.android.hybrid.f.c;
import com.android.efix.a;
import com.android.efix.d;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sa.aop.b;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSFloatPermission extends c {
    public static a efixTag;

    @JsInterface(threadMode = JsThreadMode.UI)
    public void checkFloatPermission(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        int i = 1;
        if (d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 9897).f1422a) {
            return;
        }
        Logger.logI("JSFloatPermission", "[cp] req " + bridgeRequest, "0");
        boolean hasPermission = com.xunmeng.pinduoduo.device_compat.a.b().hasPermission(NewBaseApplication.getContext(), "OVERLAY");
        JSONObject jSONObject = new JSONObject();
        if (!hasPermission) {
            i = 0;
        }
        try {
            jSONObject.put("has_permission", i);
        } catch (Exception e) {
            Logger.e("JSFloatPermission", e);
        }
        if (iCommonCallBack != null) {
            Logger.logI("JSFloatPermission", "[cp] resp " + jSONObject, "0");
            iCommonCallBack.invoke(0, jSONObject);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void goOpenFloatPermission(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) {
        Intent intent;
        if (d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 9898).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073WK", "0");
        if (AbTest.isTrue("ab_mrs_jsapi_xm_open_float_use_android_standard_intent_6990", false) && RomOsUtil.b()) {
            try {
                if (Build.VERSION.SDK_INT >= 23) {
                    intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                } else {
                    intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                }
                intent.setFlags(268435456);
                intent.setData(Uri.parse("package:" + NewBaseApplication.getContext().getPackageName()));
                b.a(NewBaseApplication.getContext(), intent, "com.xunmeng.pinduoduo.market_ad_common.jsapi.JSFloatPermission#goOpenFloatPermission");
            } catch (Throwable th) {
                Logger.e("JSFloatPermission", th);
            }
        } else {
            com.xunmeng.pinduoduo.float_window_base.d.a.c(NewBaseApplication.getContext());
        }
        if (iCommonCallBack != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073WX", "0");
            iCommonCallBack.invoke(0, null);
        }
    }
}
