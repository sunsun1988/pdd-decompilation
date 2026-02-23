package com.xunmeng.pinduoduo.sku_checkout.checkout.components.n;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21395a;
    public boolean b;
    public boolean c;
    private q h;
    private Activity i;
    private ViewGroup j;
    private View k;
    private TextView l;
    private final boolean m = com.xunmeng.pinduoduo.sku_checkout.i.a.cm();

    public void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f21395a, false, 23182).f1422a) {
            return;
        }
        if (this.h.y() != 1 && (!this.m || !z)) {
            f(this.h.P());
        } else {
            this.h.S();
        }
        EventTrackSafetyUtils.with(this.i).pageElSn(6664145).impr().track();
    }

    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f21395a, false, 12920).f1422a) {
            return;
        }
        d(false);
    }

    public void f(CharSequence charSequence) {
        if (com.android.efix.d.c(new Object[]{charSequence}, this, f21395a, false, 12923).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            View view = this.k;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
                this.b = false;
                return;
            }
            return;
        }
        ViewGroup viewGroup = this.j;
        this.k = viewGroup;
        if (viewGroup != null) {
            this.l = (TextView) viewGroup.findViewById(R.id.pdd_res_0x7f091c7f);
        }
        View view2 = this.k;
        if (view2 != null && this.l != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, charSequence);
            this.b = true;
        }
        if (!this.c) {
            View view3 = this.k;
            if (view3 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view3, 0);
                return;
            }
            return;
        }
        View view4 = this.k;
        if (view4 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view4, 8);
        }
    }

    public void g(int i) {
        View view;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f21395a, false, 12926).f1422a && (view = this.k) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public s(ViewGroup viewGroup, q qVar, Activity activity) {
        n(viewGroup);
        this.h = qVar;
        this.i = activity;
    }

    private void n(ViewGroup viewGroup) {
        this.j = viewGroup;
    }
}
