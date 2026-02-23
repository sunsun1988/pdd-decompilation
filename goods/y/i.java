package com.xunmeng.pinduoduo.goods.y;

import android.arch.lifecycle.LiveData;
import android.os.Looper;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class i extends LiveData<i> {

    /* renamed from: a  reason: collision with root package name */
    float f16320a;
    float b;
    float c;
    float d;
    float e;
    float f;
    float g;
    float h;
    float i;
    float j;
    int k;
    int l;
    int m;
    int n;
    int o;
    int p;
    int q;
    int r = 8;
    public int s;

    public i(boolean z) {
        this.s = z ? 0 : 8;
    }

    public void t() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            setValue(this);
        } else {
            postValue(this);
        }
    }
}
