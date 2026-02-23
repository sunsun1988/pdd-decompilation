package com.xunmeng.pinduoduo.adapter_sdk.component;

import android.net.Uri;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IBotContentObserver {
    boolean deliverSelfNotifications();

    void onChange(boolean z);

    void onChange(boolean z, Uri uri);
}
