package com.xunmeng.pinduoduo.audio;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDAudio_volume extends com.aimi.android.hybrid.f.c {
    private static boolean mABVolumeChange = com.xunmeng.pinduoduo.apollo.a.l().s("ab_pdd_audio_volume_change_6530", true);
    private Fragment fragment;
    private VolumeBroadcastReceiver mVolumeBroadcastReceiver;
    private boolean mRegistered = false;
    private ICommonCallBack mVolumeCallback = null;
    private float _preVolume = 0.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class VolumeBroadcastReceiver extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<PDDAudio_volume> f8627a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            PDDAudio_volume pDDAudio_volume;
            Logger.logI("PDDAudio_volume", "onReceive:" + intent.getAction(), "0");
            if (l.R("android.media.VOLUME_CHANGED_ACTION", intent.getAction()) && com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (pDDAudio_volume = this.f8627a.get()) != null) {
                pDDAudio_volume.onVolumeChanged();
            }
        }

        public VolumeBroadcastReceiver(PDDAudio_volume pDDAudio_volume) {
            this.f8627a = new WeakReference<>(pDDAudio_volume);
        }
    }

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    private float getCurrentVolume() {
        Context context = this.fragment.getContext();
        if (context == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072F2", "0");
            return 0.5f;
        }
        AudioManager audioManager = (AudioManager) l.P(context.getApplicationContext(), "audio");
        float streamMaxVolume = audioManager.getStreamMaxVolume(3);
        float streamVolume = audioManager.getStreamVolume(3);
        Logger.logI("PDDAudio_volume", "volume change:" + streamVolume + ",max:" + streamMaxVolume, "0");
        return streamVolume / streamMaxVolume;
    }

    @Override // com.aimi.android.hybrid.f.c, com.aimi.android.hybrid.f.a
    public void onDestroy() {
        Logger.logI("PDDAudio_volume", "onDestroy:" + this, "0");
        unregisterReceiver();
        this.fragment = null;
        this.mVolumeBroadcastReceiver = null;
    }

    public void registerReceiver() {
        if (!this.mRegistered && check(this.fragment)) {
            Logger.logI("PDDAudio_volume", "registerReceiver:" + this, "0");
            this.mVolumeBroadcastReceiver = new VolumeBroadcastReceiver(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            n.a(this.fragment.getContext(), this.mVolumeBroadcastReceiver, intentFilter);
            this.mRegistered = true;
        }
    }

    public void unregisterReceiver() {
        if (this.mRegistered && check(this.fragment)) {
            try {
                Logger.logI("PDDAudio_volume", "unregisterReceiver:" + this, "0");
                this.fragment.getContext().unregisterReceiver(this.mVolumeBroadcastReceiver);
                this.mRegistered = false;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @JsInterface(interruptWhenDestroyed = true)
    public void volumeChangeHandler(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        if (!mABVolumeChange) {
            iCommonCallBack.invoke(0, null);
            return;
        }
        this.fragment = getFragment();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072F0", "0");
        if (!check(this.fragment)) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        ICommonCallBack<JSONObject> optBridgeCallback = bridgeRequest.optBridgeCallback("callback");
        this.mVolumeCallback = optBridgeCallback;
        this._preVolume = getCurrentVolume();
        registerReceiver();
        Logger.logI("PDDAudio_volume", "volumeChangeHandler:" + optBridgeCallback, "0");
        iCommonCallBack.invoke(0, null);
    }

    public void onVolumeChanged() {
        Fragment fragment = getFragment();
        this.fragment = fragment;
        if (fragment == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072F3", "0");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            float currentVolume = getCurrentVolume();
            jSONObject.put("volume", currentVolume);
            jSONObject.put("preVolume", this._preVolume);
            ICommonCallBack iCommonCallBack = this.mVolumeCallback;
            if (iCommonCallBack != null) {
                iCommonCallBack.invoke(0, jSONObject);
            }
            this._preVolume = currentVolume;
        } catch (JSONException e) {
            Logger.logI("PDDAudio_volume", "onVolumeChanged JSONException:" + e, "0");
        }
    }
}
