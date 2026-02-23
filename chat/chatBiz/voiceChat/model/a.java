package com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.model;

import android.app.Activity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {
    private static long c;

    public abstract void a(CallInfo callInfo, Activity activity);

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean b() {
        long currentTimeMillis = System.currentTimeMillis();
        long j = currentTimeMillis - c;
        if (0 < j && j < 500) {
            return true;
        }
        c = currentTimeMillis;
        return false;
    }
}
