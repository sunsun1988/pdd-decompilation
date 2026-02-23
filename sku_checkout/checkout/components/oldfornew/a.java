package com.xunmeng.pinduoduo.sku_checkout.checkout.components.oldfornew;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.sku.oldForNew.a;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.sku.oldForNew.a f21405a;
    public a.C0860a b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;

    public boolean h() {
        return !TextUtils.isEmpty(this.c);
    }

    public boolean i() {
        a.C0860a c0860a = this.b;
        if (c0860a != null && !TextUtils.isEmpty(c0860a.c)) {
            return true;
        }
        return false;
    }

    public void j(int i) {
        List<a.C0860a> b = this.f21405a.b();
        if (b == null) {
            return;
        }
        if (i == 2) {
            this.g = true;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(b);
        while (V.hasNext()) {
            a.C0860a c0860a = (a.C0860a) V.next();
            if (!TextUtils.isEmpty(c0860a.c)) {
                c0860a.e = 1;
                c0860a.f = true;
                this.b = c0860a;
            } else {
                c0860a.e = 0;
            }
        }
    }

    public a(com.xunmeng.pinduoduo.sku.oldForNew.a aVar) {
        this.f21405a = aVar;
    }
}
