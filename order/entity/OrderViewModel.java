package com.xunmeng.pinduoduo.order.entity;

import android.arch.lifecycle.ViewModel;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderViewModel extends ViewModel {
    private int f = 0;
    private String g;

    public boolean c() {
        if (this.f == 1) {
            return true;
        }
        return false;
    }

    public void a(int i) {
        this.f = i;
    }

    public void d(String str) {
        this.g = str;
    }

    public int b() {
        return this.f;
    }

    public String e() {
        return this.g;
    }
}
