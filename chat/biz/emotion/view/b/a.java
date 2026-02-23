package com.xunmeng.pinduoduo.chat.biz.emotion.view.b;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected static final int f9161a = h.a("#f4f4f4");

    public abstract View b(Context context);

    public abstract Object c();

    public abstract int d();

    public boolean e() {
        if (d() == 1) {
            return true;
        }
        return false;
    }

    public boolean f() {
        if (d() == 2) {
            return true;
        }
        return false;
    }
}
