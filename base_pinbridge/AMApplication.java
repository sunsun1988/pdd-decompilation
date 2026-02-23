package com.xunmeng.pinduoduo.base_pinbridge;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMApplication {
    private boolean isValidManufactuer() {
        String str = Build.MANUFACTURER;
        if (!l.S("xiaomi", str) && !l.S("samsung", str) && !l.S("vivo", str) && !l.S("Realme", str) && !l.S("oppo", str) && !l.S("huawei", str) && !l.S("Redmi", str)) {
            return false;
        }
        return true;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void addShortcut(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String optString = bridgeRequest.optString("label", com.pushsdk.a.d);
        String optString2 = bridgeRequest.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d);
        String optString3 = bridgeRequest.optString("picUrl", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
            com.xunmeng.pinduoduo.device_compat.a.c().b(optString, optString2, optString3);
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JsInterface
    public void check(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        int i;
        PackageInfo appVersion;
        String optString = bridgeRequest.optString("app");
        Context context = NewBaseApplication.getContext();
        if (!TextUtils.isEmpty(optString) && context != null) {
            i = AppUtils.h(context, optString);
        } else {
            i = 0;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("has_installed", i);
        if (i == 1 && (appVersion = getAppVersion(bridgeRequest.getJsCore().getContext(), optString)) != null) {
            jSONObject.put("version_name", appVersion.versionName);
            jSONObject.put("version_code", appVersion.versionCode);
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getChannel(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel", com.xunmeng.pinduoduo.basekit.a.b.b().c());
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getManufactureName(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String str = Build.MANUFACTURER;
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        jSONObject.put("manufacture", str);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void goSetting(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        com.xunmeng.pinduoduo.device_compat.a.c().e(bridgeRequest.optBoolean("need_explain", false), bridgeRequest.optString("title", com.pushsdk.a.d));
        iCommonCallBack.invoke(0, null);
    }

    @JsInterface
    public void isShortcutExist(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072I5", "0");
        String optString = bridgeRequest.optString("label", com.pushsdk.a.d);
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(optString)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072I6", "0");
            jSONObject.put("code", "60000");
            iCommonCallBack.invoke(60000, jSONObject);
        } else if (!isValidManufactuer()) {
            jSONObject.put("code", "60304");
            iCommonCallBack.invoke(60000, jSONObject);
        } else if (com.xunmeng.pinduoduo.device_compat.a.c().c(optString)) {
            jSONObject.put("code", "60000");
            iCommonCallBack.invoke(60000, jSONObject);
        } else {
            jSONObject.put("code", "0");
            iCommonCallBack.invoke(0, jSONObject);
        }
    }

    private PackageInfo getAppVersion(Context context, String str) {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), str, 16384);
        } catch (Exception unused) {
            return null;
        }
    }

    @JsInterface
    public void getShortcutInstallPermission(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (com.xunmeng.pinduoduo.device_compat.a.c().d()) {
            iCommonCallBack.invoke(0, null);
        } else {
            iCommonCallBack.invoke(60000, null);
        }
    }
}
