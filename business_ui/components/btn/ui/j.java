package com.xunmeng.pinduoduo.business_ui.components.btn.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import com.xunmeng.pinduoduo.business_ui.components.btn.a;
import com.xunmeng.pinduoduo.util.ap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j implements o {
    private Context j;
    private boolean k;

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int b(int i) {
        int i2;
        if (this.k) {
            i2 = a.InterfaceC0506a.f;
        } else {
            i2 = a.InterfaceC0506a.c;
        }
        return View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public ColorStateList c(boolean z) {
        return ap.a(this.j, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602b3, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602c2);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int g() {
        if (this.k) {
            return a.InterfaceC0506a.k;
        }
        return a.InterfaceC0506a.j;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int h() {
        if (this.k) {
            return 18;
        }
        return 15;
    }

    public j(Context context, boolean z) {
        this.j = context;
        this.k = z;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int a(int i) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int d() {
        return 14;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int e() {
        return R.drawable.pdd_res_0x7f0704e8;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int f() {
        return a.InterfaceC0506a.o;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int i() {
        return a.InterfaceC0506a.n;
    }
}
