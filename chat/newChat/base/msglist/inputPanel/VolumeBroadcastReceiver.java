package com.xunmeng.pinduoduo.chat.newChat.base.msglist.inputPanel;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VolumeBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<a> f12136a;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        int getCurrentMusicVolume();

        boolean isComponentStop();

        void onVolumeNotSilence();
    }

    public VolumeBroadcastReceiver(a aVar) {
        this.f12136a = new WeakReference<>(aVar);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a aVar;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.media.VOLUME_CHANGED_ACTION", intent.getAction()) && com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "android.media.EXTRA_VOLUME_STREAM_TYPE", -1) == 3 && (aVar = this.f12136a.get()) != null && !aVar.isComponentStop() && aVar.getCurrentMusicVolume() > 0) {
            aVar.onVolumeNotSilence();
        }
    }
}
