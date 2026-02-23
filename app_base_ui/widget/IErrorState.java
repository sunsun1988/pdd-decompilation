package com.xunmeng.pinduoduo.app_base_ui.widget;

import android.content.Context;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IErrorState {
    void init(Context context);

    void setHint(String str);

    void setHintDrawableResource(int i);

    void setOnRetryListener(OnRetryListener onRetryListener);
}
