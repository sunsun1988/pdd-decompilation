package com.xunmeng.pinduoduo.pay_ui.unipayment.c;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.a;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.g;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ab;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends g implements View.OnClickListener {
    private final View n;
    private final View o;
    private final ImageView p;
    private final TextView q;
    private final TextView r;
    private final IconSVGView s;
    private int t;

    private void v() {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hZ", "0");
        if (this.j != null) {
            g.a aVar = this.j;
            if (this.i != null && this.i.P) {
                z = true;
            } else {
                z = false;
            }
            aVar.a(z);
        }
        if (this.i instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) {
            com.xunmeng.pinduoduo.pay_ui.unipayment.item.a aVar2 = (com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) this.i;
            if (!aVar2.P) {
                aVar2.u().h();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.g
    protected void d(com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar, a.C0772a c0772a) {
        int i;
        int i2;
        int i3;
        float f;
        if ((eVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) && this.q != null && this.r != null && this.p != null && this.s != null) {
            int i4 = 16;
            if (this.h) {
                i = 16;
            } else {
                i = 15;
            }
            if (this.h) {
                i2 = 16;
            } else {
                i2 = 14;
            }
            if (!this.h) {
                i4 = 13;
            }
            com.xunmeng.pinduoduo.pay_ui.unipayment.item.a aVar = (com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) eVar;
            if (!aVar.D) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, aVar.B);
                this.q.setTextColor(-10987173);
                this.q.setTextSize(1, i);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.p, 8);
                u(this.r, -10987173, -15395562);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, ImString.getString((int) R.string.app_pay_credit_btn_add_card));
                this.r.setTextSize(1, i2);
                this.s.setFontSize(ScreenUtil.dip2px(f));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, aVar.B);
                this.q.setTextColor(-15395562);
                float f2 = i4;
                this.q.setTextSize(1, f2);
                u(this.r, -6513508, -10987173);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, ImString.getString((int) R.string.app_pay_credit_btn_change_card));
                this.r.setTextSize(1, f2);
                this.s.setFontSize(ScreenUtil.dip2px(f2));
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.p, 0);
                if (this.p.getLayoutParams() != null) {
                    this.p.getLayoutParams().width = ScreenUtil.dip2px(f2);
                    this.p.getLayoutParams().height = ScreenUtil.dip2px(f2);
                }
                String str = aVar.C;
                if (str != null) {
                    GlideUtils.with(this.itemView.getContext()).load(str).into(this.p);
                }
            }
            if (this.h) {
                i3 = 46;
            } else if (aVar.D) {
                i3 = 37;
            } else {
                i3 = 43;
            }
            this.t = i3;
            View view = this.n;
            if (view != null && view.getLayoutParams() != null) {
                this.n.getLayoutParams().height = ScreenUtil.dip2px(this.t);
            }
            View view2 = this.n;
            if (view2 != null) {
                view2.setOnClickListener(this);
            }
            View view3 = this.o;
            if (view3 != null) {
                view3.setOnClickListener(this);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.g
    protected boolean e() {
        if ((this.i instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) && !((com.xunmeng.pinduoduo.pay_ui.unipayment.item.a) this.i).D) {
            v();
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.g
    protected int f() {
        return ScreenUtil.dip2px(this.t);
    }

    public b(View view) {
        super(view);
        this.n = view.findViewById(R.id.pdd_res_0x7f090545);
        this.o = view.findViewById(R.id.pdd_res_0x7f090546);
        this.p = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909e0);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f09173f);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091b2f);
        this.s = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090bf1);
    }

    private void u(TextView textView, int i, int i2) {
        textView.setTextColor(ab.b(i, i2));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        v();
    }
}
