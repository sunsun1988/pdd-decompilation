package com.xunmeng.pinduoduo.adapter_sdk.component;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotReceiver extends BroadcastReceiver {
    private IBotReceiver mImpl;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        IBotReceiver iBotReceiver = this.mImpl;
        if (iBotReceiver != null) {
            iBotReceiver.onReceive(context, intent);
        }
    }

    public BotReceiver(IBotReceiver iBotReceiver) {
        this.mImpl = iBotReceiver;
    }
}
