package com.xunmeng.pinduoduo.social.topic.base;

import android.arch.lifecycle.LiveData;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class i<T> extends LiveData<T> {
    public static <T> LiveData<T> a() {
        return new i();
    }

    public i() {
        postValue(null);
    }
}
