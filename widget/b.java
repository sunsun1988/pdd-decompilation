package com.xunmeng.pinduoduo.widget;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b extends c {
    private View.OnLayoutChangeListener d;
    private LoadingViewHolder e;
    protected View m;
    protected FrameLayout n;
    protected RelativeLayout o;
    public int p;
    public boolean q;

    protected abstract int a();

    protected int b() {
        return ScreenUtil.dip2px(320.0f);
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        RelativeLayout relativeLayout = this.o;
        if (relativeLayout != null) {
            relativeLayout.removeOnLayoutChangeListener(this.d);
        }
        super.dismiss();
    }

    public b(Context context, int i) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.BaseDialog");
        this.d = new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.widget.b.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                if (b.this.m != null && b.this.o != null && b.this.p != b.this.o.getTop()) {
                    b bVar = b.this;
                    bVar.p = bVar.o.getTop();
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) b.this.m.getLayoutParams();
                    layoutParams.topMargin = b.this.o.getTop() - ScreenUtil.dip2px(14.5f);
                    layoutParams.leftMargin = b.this.o.getRight() - ScreenUtil.dip2px(14.5f);
                    b.this.m.setLayoutParams(layoutParams);
                }
            }
        };
        this.e = new LoadingViewHolder();
    }

    private void g() {
        FrameLayout frameLayout = (FrameLayout) com.xunmeng.pinduoduo.aop_defensor.l.N(getContext(), R.layout.pdd_res_0x7f0c00c5, null);
        this.n = frameLayout;
        if (frameLayout == null) {
            return;
        }
        if (this.q && AbTest.instance().isFlowControl("ab_enable_show_dialog_close_btn_5640", true)) {
            this.m = this.n.findViewById(R.id.pdd_res_0x7f090a14);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.n.findViewById(R.id.pdd_res_0x7f090032), 8);
        } else {
            this.m = this.n.findViewById(R.id.pdd_res_0x7f090032);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.n.findViewById(R.id.pdd_res_0x7f090a14), 8);
        }
        View view = this.m;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            this.m.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.widget.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    b.this.c();
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) this.n.findViewById(R.id.pdd_res_0x7f0913cd);
        this.o = relativeLayout;
        if (relativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            layoutParams.height = b();
            this.o.setLayoutParams(layoutParams);
            this.o.addOnLayoutChangeListener(this.d);
            com.xunmeng.pinduoduo.aop_defensor.l.N(getContext(), a(), this.o);
        }
        setContentView(this.n);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        dismiss();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        c();
    }
}
