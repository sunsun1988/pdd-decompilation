package com.xunmeng.pinduoduo.android_ui_jsapi;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMWindow {
    private BaseFragment fragment;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface
    public void getInfo(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        FragmentActivity activity = this.fragment.getActivity();
        if (activity == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        String str3 = "dark";
        if (!(activity instanceof BaseActivity)) {
            str = "0";
            i = 0;
            i2 = 0;
        } else {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (!baseActivity.isBottomBarHidden()) {
                str = "0";
            } else {
                str = "1";
            }
            i = baseActivity.getBottomBarActualHeightInPx();
            i2 = baseActivity.getBottomBarHeight();
            if (!baseActivity.getIsInDarkMode()) {
                str3 = "light";
            }
        }
        if (activity.getResources().getConfiguration().orientation == 2) {
            str2 = "landscape";
        } else {
            str2 = "portrait";
        }
        if ((activity.getWindow().getAttributes().flags & 1024) == 1024) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bottom_bar_hidden", str);
            jSONObject.put("bottom_bar_bg_height", i);
            jSONObject.put("bottom_bar_height", i2);
            jSONObject.put("orientation", str2);
            jSONObject.put("status_bar_hidden", i3);
            jSONObject.put("status_bar_color", str3);
            iCommonCallBack.invoke(0, jSONObject);
        } catch (Exception e) {
            Logger.logE("JSAPI.AMWindow", l.s(e), "0");
        }
    }

    public AMWindow(Page page) {
        this.fragment = (BaseFragment) page.l();
    }
}
