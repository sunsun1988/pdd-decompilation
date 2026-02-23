package com.xunmeng.pinduoduo.business_ui.components.btn.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import com.xunmeng.pinduoduo.business_ui.components.btn.a;
import com.xunmeng.pinduoduo.util.ap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements o {
    private Context j;
    private boolean k;

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int b(int i) {
        int i2;
        if (this.k) {
            i2 = a.InterfaceC0506a.f;
        } else {
            i2 = a.InterfaceC0506a.e;
        }
        return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int d() {
        if (this.k) {
            return 18;
        }
        return 14;
    }

    public f(Context context, boolean z) {
        this.j = context;
        this.k = z;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int a(int i) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public ColorStateList c(boolean z) {
        if (z) {
            return ap.a(this.j, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602bd, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602be);
        }
        return ap.a(this.j, R.color.pdd_res_0x7f0602bf, R.color.pdd_res_0x7f0602c0, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602be);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int h() {
        return p.a(this);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int i() {
        return p.b(this);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int e() {
        return R.drawable.pdd_res_0x7f0704ea;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int f() {
        return a.InterfaceC0506a.p;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int g() {
        return 0;
    }
}
