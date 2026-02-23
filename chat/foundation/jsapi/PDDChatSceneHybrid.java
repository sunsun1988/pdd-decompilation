package com.xunmeng.pinduoduo.chat.foundation.jsapi;

import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDChatSceneHybrid {
    private BaseFragment fragment;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void createGroup(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        PLog.logI("PDDChatSceneHybrid", "check request: " + bridgeRequest + "callback " + iCommonCallBack, "0");
        if (bridgeRequest != null && iCommonCallBack != null) {
            if (!check(this.fragment)) {
                PLog.logI(a.d, "\u0005\u00072XY", "0");
                iCommonCallBack.invoke(60000, new JSONObject());
                return;
            }
            PLog.logI(a.d, "\u0005\u00072XZ", "0");
            return;
        }
        PLog.logI(a.d, "\u0005\u00072Y0", "0");
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, new JSONObject());
        }
    }

    public PDDChatSceneHybrid(Page page) {
        this.fragment = (BaseFragment) page.l();
    }
}
