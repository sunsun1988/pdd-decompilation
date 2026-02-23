package com.xunmeng.pinduoduo.audio;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDAudio implements android.arch.lifecycle.f, com.xunmeng.pinduoduo.web.modules.listener.a {
    private static boolean mABLoop = com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_audio_player_loop", true);
    private BaseFragment fragment;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private void playAudio(JSONObject jSONObject, ICommonCallBack iCommonCallBack, ICommonCallBack iCommonCallBack2) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("audio_id");
        String optString2 = jSONObject.optString("audio_url");
        boolean z = true;
        if (jSONObject.optInt("audio_check_settings") != 1) {
            z = false;
        }
        boolean optBoolean = jSONObject.optBoolean("audio_loop", false);
        if (mABLoop) {
            Logger.logI("PDDAudio", "playAudio:" + optString + ",url:" + optString2 + ",loop:" + optBoolean, "0");
        }
        if (TextUtils.isEmpty(optString2)) {
            Logger.logI("PDDAudio", "play audioId when url empty " + optString, "0");
            b.a().d(this.fragment.getActivity(), optString, iCommonCallBack, iCommonCallBack2);
        } else if (!TextUtils.isEmpty(optString)) {
            Logger.logI("PDDAudio", "play audioId " + optString, "0");
            b.a().c(this.fragment.getActivity(), optString, optString2, iCommonCallBack, iCommonCallBack2);
        } else {
            Logger.logI("PDDAudio", "play url " + optString2, "0");
            if (z) {
                b.a().g(this.fragment.getActivity(), optString2, iCommonCallBack2);
            } else {
                b.a().h(this.fragment.getActivity(), optString2, iCommonCallBack2);
            }
        }
        if (mABLoop) {
            b.a().f(optBoolean);
        }
    }

    @JsInterface
    public void play(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        try {
            playAudio(bridgeRequest.getData(), iCommonCallBack, bridgeRequest.optBridgeCallback("complete"));
        } catch (Exception unused) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ev", "0");
        }
    }

    @JsInterface
    public void preLoad(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
        } else {
            c.b(bridgeRequest.optString("audio_id"), bridgeRequest.optString("audio_url"), iCommonCallBack);
        }
    }

    @JsInterface
    public void stop(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        b.a().k();
        iCommonCallBack.invoke(0, null);
    }

    public PDDAudio(Page page) {
        BaseFragment baseFragment = (BaseFragment) page.l();
        this.fragment = baseFragment;
        if (baseFragment != null) {
            baseFragment.getLifecycle().a(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        b.a().k();
    }

    @Override // com.xunmeng.pinduoduo.web.modules.listener.a
    public boolean onBackPressed() {
        return false;
    }
}
