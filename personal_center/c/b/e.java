package com.xunmeng.pinduoduo.personal_center.c.b;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Scroller;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;
import com.xunmeng.pinduoduo.personal_center.entity.k;
import com.xunmeng.pinduoduo.personal_center.util.h;
import com.xunmeng.pinduoduo.personal_center.widget.SpringListView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends a implements View.OnClickListener {
    public static double C = 0.2830188679245283d;
    public boolean D;
    private com.xunmeng.pinduoduo.personal_center.view.d E;
    private f F;
    private SpringListView.a G;

    private void H() {
        l.T(this.g, 0);
        if (!this.l) {
            l.T(this.i, 0);
        }
        this.i.setOnClickListener(this);
    }

    private void I(IntroInfo introInfo) {
        if (introInfo != null) {
            this.h = introInfo;
            if (TextUtils.isEmpty(this.h.getSkinTextcolor())) {
                this.h.setSkinTextcolor(this.m);
            }
            z();
            return;
        }
        if (this.l) {
            this.h = null;
        }
        A();
    }

    private void K() {
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(r(this.D));
        this.c.setLayoutParams(layoutParams);
    }

    private void L() {
        if (this.D != h.c()) {
            this.D = h.c();
            M();
            N();
        }
    }

    private void M() {
        if (this.b instanceof SpringListView) {
            K();
            if (((SpringListView) this.b).b()) {
                this.c.getLayoutParams().height += ScreenUtil.dip2px(30.0f);
            }
            ((SpringListView) this.b).f();
        }
    }

    private void N() {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        boolean z = this.D;
        float f7 = 75.0f;
        if (z) {
            f = 46.0f;
        } else {
            f = 75.0f;
        }
        float f8 = 10.0f;
        if (z) {
            f2 = 12.0f;
        } else {
            f2 = 10.0f;
        }
        if (z) {
            f3 = 46.0f;
        } else {
            f3 = 67.0f;
        }
        if (z) {
            f7 = 46.0f;
        }
        float f9 = 18.0f;
        if (z) {
            f4 = 6.0f;
        } else {
            f4 = 18.0f;
        }
        if (z) {
            f5 = 0.0f;
        } else {
            f5 = 1.5f;
        }
        float f10 = 4.0f;
        if (z) {
            f6 = 4.0f;
        } else {
            f6 = 3.0f;
        }
        if (!z) {
            f9 = 17.0f;
        }
        float f11 = 9.0f;
        if (!z) {
            f10 = 9.0f;
        }
        if (z) {
            f11 = 1.0f;
        }
        if (!z) {
            f8 = 11.0f;
        }
        View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f090eea);
        if (findViewById == null) {
            return;
        }
        findViewById.getLayoutParams().height = ScreenUtil.dip2px(f);
        ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).leftMargin = ScreenUtil.dip2px(f2);
        View findViewById2 = this.itemView.findViewById(R.id.pdd_res_0x7f090b83);
        findViewById2.getLayoutParams().height = ScreenUtil.dip2px(f3);
        findViewById2.getLayoutParams().width = ScreenUtil.dip2px(f3);
        int dip2px = ScreenUtil.dip2px(f5);
        findViewById2.setPadding(dip2px, dip2px, dip2px, dip2px);
        View findViewById3 = this.itemView.findViewById(R.id.pdd_res_0x7f090fa9);
        findViewById3.getLayoutParams().height = ScreenUtil.dip2px(f7);
        ((ViewGroup.MarginLayoutParams) findViewById3.getLayoutParams()).topMargin = ScreenUtil.dip2px(f4);
        ((ViewGroup.MarginLayoutParams) this.itemView.findViewById(R.id.pdd_res_0x7f090fc4).getLayoutParams()).topMargin = ScreenUtil.dip2px(f8);
        ((ViewGroup.MarginLayoutParams) this.itemView.findViewById(R.id.pdd_res_0x7f090b1d).getLayoutParams()).leftMargin = ScreenUtil.dip2px(f6);
        ((TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091a41)).setTextSize(1, f9);
        this.i.setPadding(this.i.getPaddingLeft(), ScreenUtil.dip2px(f10), this.i.getPaddingRight(), ScreenUtil.dip2px(f11));
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a, com.xunmeng.pinduoduo.personal_center.widget.a
    public boolean f() {
        if (this.c.getHeight() >= ScreenUtil.dip2px(t(this.D)) - 30) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public void n() {
        this.E.i();
        this.h = null;
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public void x(k kVar, JSONObject jSONObject, com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        if (kVar.c) {
            if (this.b instanceof SpringListView) {
                ((SpringListView) this.b).a(this.G);
            }
            K();
            if (kVar.f19191a == null) {
                this.E.g();
            }
        }
        J();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074lM", "0");
        if (this.F == null) {
            f fVar2 = new f(q());
            this.F = fVar2;
            fVar2.a(this.k.inflate());
        }
        this.F.b(fVar, jSONObject);
        I(kVar.b);
        this.E.h(kVar.f19191a);
        L();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(View view, ProductListView productListView) {
        super(view);
        this.D = false;
        this.G = new SpringListView.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.e.1
            @Override // com.xunmeng.pinduoduo.personal_center.widget.SpringListView.a
            public void b(Context context) {
                this.i = new Scroller(context, new com.xunmeng.pinduoduo.personal_center.widget.d());
                this.h = 1150;
                c();
                this.j = 1.0d - e.C;
                this.l = true;
                this.k = true;
                Logger.logI("MonthCardViewHolder", "minHeaderHeight:" + this.f + " ,maxHeaderHeight:" + this.g + " ,reboundScale:" + this.j + " ,height: " + ScreenUtil.getDisplayHeight() + " ,width:" + ScreenUtil.getDisplayWidth(), "0");
            }

            @Override // com.xunmeng.pinduoduo.personal_center.widget.SpringListView.a
            public void c() {
                this.f = ScreenUtil.dip2px(a.r(e.this.D));
                this.g = ScreenUtil.dip2px(a.t(e.this.D));
            }
        };
        this.b = productListView;
        this.E = new com.xunmeng.pinduoduo.personal_center.view.d(q(), view);
        this.h = com.xunmeng.pinduoduo.personal_center.util.l.p();
        H();
        z();
        L();
    }

    private void J() {
        v();
        H();
    }
}
