package com.xunmeng.pinduoduo.base_pinbridge;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.interfaces.ISettingService;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSUserSetting {
    private BaseFragment fragment;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface
    public void bindWx(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072I7", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        ((ISettingService) Router.build("router_user_setting").getModuleService(ISettingService.class)).bindWx(bridgeRequest, iCommonCallBack);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void getElderMode(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072I9", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        boolean S = com.aimi.android.common.auth.b.S();
        Logger.logI("Uno.JSUserSetting", "getElderMode " + S, "0");
        jSONObject.putOpt("mode", Integer.valueOf(S ? 1 : 0));
        iCommonCallBack.invoke(0, jSONObject);
    }

    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v7 */
    @JsInterface(threadMode = JsThreadMode.UI)
    public void setElderMode(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072I8", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        Logger.logI("Uno.JSUserSetting", "setElderMode " + bridgeRequest, "0");
        ?? r2 = 1;
        if (bridgeRequest.optInt("mode") != 1) {
            r2 = 0;
        }
        com.aimi.android.common.auth.b.T(r2);
        Bundle bundle = new Bundle();
        bundle.putInt("elder_mode_change", r2);
        RouterService.getInstance().builder(this.fragment.getContext(), "index.html").A(bundle).B(268468224).r();
        MessageCenter.getInstance().send(new Message0("app_elder_mode_change"));
        iCommonCallBack.invoke(0, null);
    }

    public JSUserSetting(Page page) {
        this.fragment = (BaseFragment) page.l();
    }
}
