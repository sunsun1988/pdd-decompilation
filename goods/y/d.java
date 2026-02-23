package com.xunmeng.pinduoduo.goods.y;

import android.content.Context;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.goods.entity.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private final Context g;
    private a h;
    private final ViewStub i;
    private final ViewStub j;

    public void a() {
        if (this.h == null) {
            this.h = new a();
        }
        ViewStub viewStub = this.i;
        if (viewStub != null && this.j != null && viewStub.getParent() != null) {
            this.h.d(this.g, this.i, this.j);
        }
    }

    public void b(float f) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.f(f);
        }
    }

    public void c(p pVar) {
        a aVar = this.h;
        if (aVar != null) {
            aVar.e(pVar);
        }
    }

    public void d() {
        a aVar = this.h;
        if (aVar != null) {
            aVar.g();
        }
    }

    public void e() {
        a aVar = this.h;
        if (aVar != null) {
            aVar.l();
        }
    }

    public void f() {
        a aVar = this.h;
        if (aVar != null) {
            aVar.h();
        }
    }

    public d(Context context, ViewStub viewStub, ViewStub viewStub2) {
        this.g = context;
        this.i = viewStub;
        this.j = viewStub2;
    }
}
