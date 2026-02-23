package com.xunmeng.pinduoduo.app_badge.jsapi;

import android.util.Log;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_badge.a;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSBadge {
    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void get(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest != null && iCommonCallBack != null) {
            try {
                JSONObject data = bridgeRequest.getData();
                if (data == null) {
                    PLog.logE(a.d, "\u0005\u00071ZY", "0");
                    return;
                }
                a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g(data.optString("key"));
                if (g != null) {
                    int g2 = g.g();
                    new JSONObject().put("count", g2);
                    if (iCommonCallBack != null) {
                        iCommonCallBack.invoke(0, Integer.valueOf(g2));
                        return;
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                PLog.logE("PDD.JSBadge", Log.getStackTraceString(e), "0");
                return;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000720w", "0");
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void set(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest != null && iCommonCallBack != null) {
            JSONObject data = bridgeRequest.getData();
            if (data == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00071ZY", "0");
                return;
            }
            String optString = data.optString("key");
            int optInt = data.optInt("count");
            try {
                a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g(optString);
                if (g != null) {
                    g.c(optInt);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", true);
                if (iCommonCallBack != null) {
                    iCommonCallBack.invoke(0, jSONObject);
                    return;
                }
                return;
            } catch (Exception e) {
                PLog.logE("PDD.JSBadge", Log.getStackTraceString(e), "0");
                return;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00071ZX", "0");
    }

    @JsInterface(threadMode = JsThreadMode.DEFAULT)
    public void showDot(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (bridgeRequest != null && iCommonCallBack != null) {
            JSONObject data = bridgeRequest.getData();
            if (data == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00071ZY", "0");
                return;
            }
            String optString = data.optString("key");
            boolean optBoolean = data.optBoolean("show");
            try {
                a.C0390a g = com.xunmeng.pinduoduo.app_badge.a.g(optString);
                if (g != null) {
                    g.d(optBoolean);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("success", true);
                if (iCommonCallBack != null) {
                    iCommonCallBack.invoke(0, jSONObject);
                    return;
                }
                return;
            } catch (Exception e) {
                PLog.logE("PDD.JSBadge", Log.getStackTraceString(e), "0");
                return;
            }
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00071ZX", "0");
    }

    private void sendNotification(String str, JSONObject jSONObject) {
    }

    public JSBadge(Page page) {
    }
}
