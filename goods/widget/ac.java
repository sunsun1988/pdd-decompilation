package com.xunmeng.pinduoduo.goods.widget;

import android.content.Context;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ac extends com.xunmeng.pinduoduo.aop_defensor.o {
    private FrameLayout b;
    private LoadingViewHolder c;

    public static ac a(Context context, boolean z) {
        ac acVar = new ac(context, R.style.pdd_res_0x7f110245);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.goods.widget.GoodsLoadingDialog");
        acVar.setContentView(R.layout.pdd_res_0x7f0c0288);
        acVar.setCancelable(z);
        return acVar;
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null && com.xunmeng.pinduoduo.util.x.a(frameLayout.getContext())) {
            super.dismiss();
            this.c.hideLoading();
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        FrameLayout frameLayout = this.b;
        if (frameLayout != null && com.xunmeng.pinduoduo.util.x.a(frameLayout.getContext())) {
            super.show();
            this.c.showLoading(this.b);
        }
    }

    private ac(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.c = new LoadingViewHolder();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        super.setContentView(i);
        this.b = (FrameLayout) findViewById(R.id.pdd_res_0x7f090731);
    }
}
