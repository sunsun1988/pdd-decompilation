package com.xunmeng.pinduoduo.mall;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSMall {
    private Page b;
    private Fragment c;

    private boolean a(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void enableMallTabScroll(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        com.xunmeng.pinduoduo.mall.a.r f;
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073Tu", "0");
        if (!a(this.c)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073ST", "0");
        } else if (bridgeRequest != null && iCommonCallBack != null) {
            boolean optBoolean = bridgeRequest.optBoolean("enable_scroll");
            Object J = this.b.J();
            if ((J instanceof com.xunmeng.pinduoduo.mall.entity.n) && (f = ((com.xunmeng.pinduoduo.mall.entity.n) J).f()) != null) {
                f.c(optBoolean);
                iCommonCallBack.invoke(0, null);
                return;
            }
            iCommonCallBack.invoke(60000, null);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073SU", "0");
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getMallCombinationData(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logD(com.pushsdk.a.d, "\u0005\u00073SS", "0");
        if (!a(this.c)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073ST", "0");
        } else if (bridgeRequest != null && iCommonCallBack != null) {
            Object J = this.b.J();
            if (J instanceof com.xunmeng.pinduoduo.mall.entity.n) {
                com.xunmeng.pinduoduo.mall.entity.n nVar = (com.xunmeng.pinduoduo.mall.entity.n) J;
                String optString = bridgeRequest.optString("mall_id");
                if (!TextUtils.isEmpty(optString) && com.xunmeng.pinduoduo.aop_defensor.l.R(optString, nVar.d())) {
                    if (TextUtils.isEmpty(nVar.e())) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073Tq", "0");
                        iCommonCallBack.invoke(60000, null);
                        return;
                    }
                    try {
                        iCommonCallBack.invoke(0, com.xunmeng.pinduoduo.aop_defensor.k.a(nVar.e()));
                        return;
                    } catch (JSONException unused) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00073Tr", "0");
                        iCommonCallBack.invoke(60000, null);
                        return;
                    }
                }
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073SW", "0");
                iCommonCallBack.invoke(60000, null);
            }
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073SU", "0");
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void mallDecoratedFav(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Tv", "0");
        if (!a(this.c)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073ST", "0");
        } else if (bridgeRequest != null && iCommonCallBack != null) {
            Object J = this.b.J();
            JSONObject optJSONObject = bridgeRequest.optJSONObject("extra");
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("page_el_sn");
                if (J instanceof com.xunmeng.pinduoduo.mall.entity.n) {
                    com.xunmeng.pinduoduo.mall.a.r f = ((com.xunmeng.pinduoduo.mall.entity.n) J).f();
                    if (f != null) {
                        f.d(optString, iCommonCallBack);
                        return;
                    }
                    return;
                }
                iCommonCallBack.invoke(60000, null);
                return;
            }
            iCommonCallBack.invoke(60000, null);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073SU", "0");
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void mallDecoratedUnFav(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073U1", "0");
        if (!a(this.c)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073ST", "0");
        } else if (bridgeRequest != null && iCommonCallBack != null) {
            Object J = this.b.J();
            JSONObject optJSONObject = bridgeRequest.optJSONObject("extra");
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("page_el_sn");
                if (J instanceof com.xunmeng.pinduoduo.mall.entity.n) {
                    com.xunmeng.pinduoduo.mall.a.r f = ((com.xunmeng.pinduoduo.mall.entity.n) J).f();
                    if (f != null) {
                        f.e(optString, iCommonCallBack);
                        return;
                    }
                    return;
                }
                iCommonCallBack.invoke(60000, null);
                return;
            }
            iCommonCallBack.invoke(60000, null);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073SU", "0");
        }
    }

    public JSMall(Page page) {
        this.b = page;
        this.c = page.l();
    }
}
