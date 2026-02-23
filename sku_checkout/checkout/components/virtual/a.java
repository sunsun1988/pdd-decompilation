package com.xunmeng.pinduoduo.sku_checkout.checkout.components.virtual;

import android.text.TextUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f21462a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public boolean h;
    private List<String> j;

    public a(com.xunmeng.pinduoduo.sku_checkout.checkout.data.f.b bVar) {
        boolean z;
        this.f21462a = bVar.b;
        this.b = bVar.c;
        this.c = bVar.d;
        this.d = bVar.e;
        this.e = bVar.f;
        this.f = bVar.g;
        this.j = bVar.i();
        this.g = bVar.h;
        if (!TextUtils.isEmpty(this.b) && (com.xunmeng.pinduoduo.aop_defensor.l.R(this.b, "USER_CONTACT_MOBILE") || com.xunmeng.pinduoduo.aop_defensor.l.R(this.b, "USER_CHARGE_MOBILE"))) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
    }

    public List<String> i() {
        return this.j;
    }
}
