package com.xunmeng.pinduoduo.chat.sync.messagesynchandler.implemention;

import android.arch.lifecycle.MutableLiveData;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private MutableLiveData<Integer> c = new MutableLiveData<>();

    public void b(int i) {
        this.c.postValue(Integer.valueOf(i));
    }

    public f() {
        b(0);
    }

    public MutableLiveData<Integer> a() {
        return this.c;
    }
}
