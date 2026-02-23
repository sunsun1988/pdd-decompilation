package com.xunmeng.pinduoduo.mall.combiner_order.c;

import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.c.s;
import com.xunmeng.pinduoduo.mall.combiner_order.MallCombinedOrderView;
import com.xunmeng.pinduoduo.mall.combiner_order.o;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.aq;
import com.xunmeng.pinduoduo.mall.view.NewCouponTagView;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17479a;
    private static final int k = ScreenUtil.getDisplayWidth();
    private static final int l = ScreenUtil.dip2px(4.0f);
    private static final int m = ScreenUtil.dip2px(12.0f);
    private final MallCombinedOrderView o;
    private final ConstraintLayout p;
    private final TextView q;
    private final LinearLayout r;
    private PDDFragment s;
    private final boolean n = s.r();
    public boolean b = false;
    public boolean c = false;
    private List<String> t = new ArrayList();

    private boolean u(List<String> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, f17479a, false, 22282);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (s.bO() && !com.xunmeng.pinduoduo.fastjs.utils.b.a(list) && l.u(list) == l.u(this.t)) {
            for (int i = 0; i < l.u(this.t); i++) {
                if (!l.R((String) l.y(this.t, i), l.y(list, i))) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private void v() {
        if (com.android.efix.d.c(new Object[0], this, f17479a, false, 22284).f1422a) {
            return;
        }
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("点击收藏可享");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.mall.n.d(-2085340, -1, ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(3.0f), 1, ScreenUtil.dip2px(1.0f)), 2, 4, 33);
        TextView textView = this.q;
        if (textView != null) {
            l.O(textView, spannableStringBuilder);
        }
    }

    private void w() {
        if (com.android.efix.d.c(new Object[0], this, f17479a, false, 22290).f1422a || aa.a()) {
            return;
        }
        PDDFragment pDDFragment = this.s;
        if (pDDFragment instanceof o) {
            ((o) pDDFragment).cb();
        }
    }

    private void x() {
        TextView textView;
        if (com.android.efix.d.c(new Object[0], this, f17479a, false, 22298).f1422a) {
            return;
        }
        LinearLayout linearLayout = this.r;
        if (linearLayout != null && linearLayout.getChildCount() == 0 && (textView = this.q) != null && textView.getVisibility() != 0) {
            ConstraintLayout constraintLayout = this.p;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                return;
            }
            return;
        }
        ConstraintLayout constraintLayout2 = this.p;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
    }

    private List<String> y(MallCombinationInfo.e eVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{eVar}, this, f17479a, false, 22306);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (eVar == null || eVar.b == null) {
            return null;
        }
        return com.xunmeng.pinduoduo.mall.p.a.a(eVar.b.b).b(d.f17480a).f();
    }

    public void d(MallCombinationInfo.e eVar) {
        if (com.android.efix.d.c(new Object[]{eVar}, this, f17479a, false, 22277).f1422a) {
            return;
        }
        this.b = true;
        v();
        e(y(eVar));
    }

    public void e(List<String> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f17479a, false, 22278).f1422a || !u(list)) {
            return;
        }
        LinearLayout linearLayout = this.r;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(list)) {
            this.t.clear();
            x();
            return;
        }
        this.t.clear();
        this.t.addAll(list);
        Iterator V = l.V(list);
        int i = 0;
        boolean z = false;
        int i2 = 0;
        while (V.hasNext()) {
            aq.a aVar = new aq.a(5, (String) V.next(), null, "#FFE02E24", "0.08");
            NewCouponTagView newCouponTagView = new NewCouponTagView(this.o.getContext(), false);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            int i3 = l;
            layoutParams.leftMargin = i3;
            i = ((int) (i + newCouponTagView.b(aVar))) + i3;
            newCouponTagView.setLayoutParams(layoutParams);
            int i4 = m;
            int i5 = i + i4;
            int i6 = k;
            if (i5 < i6) {
                this.r.addView(newCouponTagView);
            } else if (!z && this.n) {
                NewCouponTagView newCouponTagView2 = new NewCouponTagView(this.o.getContext(), false);
                if (newCouponTagView2.c(aVar, (i6 - i2) - i4)) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.leftMargin = i3;
                    newCouponTagView2.setLayoutParams(layoutParams2);
                    this.r.addView(newCouponTagView2);
                }
                z = true;
            }
            i2 = i;
        }
        x();
    }

    public void f(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17479a, false, 22289).f1422a && this.b) {
            if (this.o.l != null) {
                this.o.l.l(z);
            }
            if (z) {
                this.c = true;
            }
        }
    }

    public void g() {
        if (!com.android.efix.d.c(new Object[0], this, f17479a, false, 22291).f1422a && this.b) {
            if (this.o.l != null && !this.c) {
                this.o.l.k(false);
            }
            PDDFragment pDDFragment = this.s;
            if (pDDFragment instanceof o) {
                ((o) pDDFragment).cZ();
            }
        }
    }

    public void h() {
        if (!com.android.efix.d.c(new Object[0], this, f17479a, false, 22297).f1422a && this.b) {
            if (this.o.l != null) {
                this.o.l.k(true);
                this.c = true;
            }
            TextView textView = this.q;
            if (textView != null) {
                textView.setVisibility(8);
            }
            PDDFragment pDDFragment = this.s;
            if (pDDFragment instanceof o) {
                ((o) pDDFragment).cZ();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f17479a, false, 22275).f1422a) {
            return;
        }
        w();
    }

    public c(MallCombinedOrderView mallCombinedOrderView, View view) {
        this.o = mallCombinedOrderView;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09055e);
        this.p = constraintLayout;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(this);
        }
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f090567);
        this.r = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e32);
    }

    public void i(PDDFragment pDDFragment) {
        this.s = pDDFragment;
    }
}
