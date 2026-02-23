package com.xunmeng.pinduoduo.timeline.extension.interfaces;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface ModuleServiceCallback<T> {
    void onAction(T t);

    void onError(int i, String str);

    void onError(int i, String str, String str2);
}
