package com.xunmeng.pinduoduo.supplier.a;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.oaid.proxy.RomOsUtil;
import com.xunmeng.pinduoduo.supplier.a.a;
import com.xunmeng.pinduoduo.supplier.b.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e extends com.xunmeng.pinduoduo.supplier.b implements com.xunmeng.pinduoduo.supplier.c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22734a;
    private com.xunmeng.pinduoduo.supplier.b.a i;
    private final a j;

    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f22734a, false, 23403).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.supplier.b.a aVar = this.i;
        if (aVar != null) {
            aVar.b(context);
        }
        this.j.d(context);
    }

    public void c() {
        String d;
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, f22734a, false, 23415).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.supplier.b.a aVar = this.i;
        if (aVar != null) {
            if (aVar.h() && this.j.c) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
        } else {
            this.f = this.j.c;
        }
        if (this.f) {
            com.xunmeng.pinduoduo.supplier.b.a aVar2 = this.i;
            if (aVar2 == null) {
                d = com.pushsdk.a.d;
            } else {
                d = aVar2.d();
            }
            this.e = h.h("%s|%s", d, this.j.b);
            g(this.e);
        }
    }

    public e() {
        this.i = null;
        if (!TextUtils.isEmpty(RomOsUtil.instance().getEmuiVersion())) {
            this.i = new com.xunmeng.pinduoduo.supplier.b.a(new a.InterfaceC0895a() { // from class: com.xunmeng.pinduoduo.supplier.a.e.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f22735a;

                @Override // com.xunmeng.pinduoduo.supplier.b.a.InterfaceC0895a
                public void c() {
                    if (com.android.efix.d.c(new Object[0], this, f22735a, false, 23402).f1422a) {
                        return;
                    }
                    e.this.c();
                }
            });
        }
        this.j = new a(new a.InterfaceC0894a() { // from class: com.xunmeng.pinduoduo.supplier.a.e.2
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.supplier.a.a.InterfaceC0894a
            public void a() {
                if (com.android.efix.d.c(new Object[0], this, b, false, 23400).f1422a) {
                    return;
                }
                e.this.c();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        return this.e;
    }
}
