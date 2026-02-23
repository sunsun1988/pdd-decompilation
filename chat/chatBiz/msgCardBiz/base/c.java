package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.base;

import android.util.SparseArray;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private SparseArray<a> c = new SparseArray<>();

    public void a() {
        this.c.put(64, new f());
    }

    public a b(int i) {
        return this.c.get(i);
    }
}
