package com.xunmeng.pinduoduo.notification_reminder;

import android.app.PddActivityThread;
import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.interfaces.t;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSPushReminder {
    private final BaseFragment fragment;

    private void callbackError(ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void cancelReminder(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().e(bridgeRequest.toString(), iCommonCallBack);
            trackInvoke("cancelReminder", bridgeRequest.toString());
        }
    }

    @JsInterface
    public void query(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().c(bridgeRequest.toString(), iCommonCallBack);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void queryReminder(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().f(bridgeRequest.toString(), iCommonCallBack);
            trackInvoke("queryReminder", bridgeRequest.toString());
        }
    }

    @JsInterface
    public void register(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().a(bridgeRequest.toString(), iCommonCallBack);
        }
    }

    @JsInterface
    public void unregister(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().b(bridgeRequest.toString(), iCommonCallBack);
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void writeReminder(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        if (!check(this.fragment)) {
            callbackError(iCommonCallBack);
        } else if (bridgeRequest == null) {
            callbackError(iCommonCallBack);
        } else {
            t.g().d(bridgeRequest.toString(), iCommonCallBack);
            trackInvoke("writeReminder", bridgeRequest.toString());
        }
    }

    public JSPushReminder(Page page) {
        this.fragment = (BaseFragment) page.l();
    }

    private void trackInvoke(String str, String str2) {
        if (!AbTest.instance().isFlowControl("ab_push_reminder_invoke_track_6050", false)) {
            return;
        }
        ITracker.error().c(PddActivityThread.getApplication()).e(30303).d(300101).f("track reminder invoke").h("method_name", str).h("payload", str2).l();
    }
}
