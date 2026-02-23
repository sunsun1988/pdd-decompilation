package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends com.xunmeng.pinduoduo.aop_defensor.o {
    protected boolean m;
    protected boolean n;
    protected View o;

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.m) {
            return;
        }
        this.m = true;
        com.xunmeng.pinduoduo.app_base_ui.c.a.b(this.o, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.widget.j.1
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                j.super.dismiss();
                j.this.n = false;
            }
        });
        I_();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (this.n) {
            return;
        }
        this.n = true;
        super.show();
        com.xunmeng.pinduoduo.app_base_ui.c.a.a(this.o, new com.aimi.android.common.g.a.a() { // from class: com.xunmeng.pinduoduo.widget.j.2
            @Override // com.aimi.android.common.g.a.a, android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                j.this.m = false;
            }
        });
        c();
    }

    public j(Context context, int i) {
        super(context, R.style.pdd_res_0x7f110223);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        a(context, i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Context context, int i) {
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        this.o = inflate;
        setContentView(inflate);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void I_() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
    }
}
