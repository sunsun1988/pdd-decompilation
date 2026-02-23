package com.xunmeng.pinduoduo.goods.f.a;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class b implements com.xunmeng.pinduoduo.goods.f.b.c {
    public static com.android.efix.a d;
    protected String e;
    public int f = 1;

    public static void k(ViewStub viewStub, LayoutInflater layoutInflater) {
        if (!com.android.efix.d.c(new Object[]{viewStub, layoutInflater}, null, d, true, 7218).f1422a && Build.VERSION.SDK_INT >= 16) {
            viewStub.setLayoutInflater(layoutInflater);
        }
    }

    public ViewGroup.LayoutParams c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, d, false, 7216);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        return new ViewGroup.LayoutParams(-2, -2);
    }

    public View h(LayoutInflater layoutInflater) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater}, this, d, false, 7207);
        if (c.f1422a) {
            return (View) c.b;
        }
        View a2 = a(layoutInflater);
        j(a2);
        return a2;
    }

    public View i(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, this, d, false, 7209);
        if (c.f1422a) {
            return (View) c.b;
        }
        View b = b(layoutInflater, viewGroup);
        j(b);
        return b;
    }

    public void j(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, d, false, 7211).f1422a && view.getLayoutParams() == null) {
            view.setLayoutParams(c());
        }
    }

    public b(String str) {
        this.e = str;
    }

    public String g() {
        return this.e;
    }
}
