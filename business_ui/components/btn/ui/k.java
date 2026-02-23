package com.xunmeng.pinduoduo.business_ui.components.btn.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import com.xunmeng.pinduoduo.business_ui.components.btn.a;
import com.xunmeng.pinduoduo.util.ap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k implements o {
    private Context j;

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int b(int i) {
        return View.MeasureSpec.makeMeasureSpec(a.InterfaceC0506a.c, 1073741824);
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public ColorStateList c(boolean z) {
        return ap.a(this.j, R.color.pdd_res_0x7f0602a4, R.color.pdd_res_0x7f0602a3, R.color.pdd_res_0x7f0602c2, R.color.pdd_res_0x7f0602a2);
    }

    public k(Context context) {
        this.j = context;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int a(int i) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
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
    public int d() {
        return 14;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int e() {
        return R.drawable.pdd_res_0x7f0704e3;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int f() {
        return a.InterfaceC0506a.o;
    }

    @Override // com.xunmeng.pinduoduo.business_ui.components.btn.ui.o
    public int g() {
        return a.InterfaceC0506a.j;
    }
}
