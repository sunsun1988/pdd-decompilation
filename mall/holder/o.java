package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.q;
import com.xunmeng.pinduoduo.mall.model.CouponInfoViewModel;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends dh implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17749a;
    private static int o = ScreenUtil.dip2px(4.0f);
    private static int p = ScreenUtil.dip2px(37.0f);
    private static int q = ScreenUtil.dip2px(28.0f);
    private static int r = ScreenUtil.dip2px(31.0f);
    private static int s = ScreenUtil.dip2px(56.0f);
    private static int x = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(42.0f);
    private TextView g;
    private TextView h;
    private LinearLayout i;
    private LinearLayout j;
    private View k;
    private boolean l;
    private Context m;
    private com.xunmeng.pinduoduo.mall.a.f n;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private CouponInfoViewModel y;
    private boolean z;

    public o(boolean z, boolean z2, boolean z3, View view, com.xunmeng.pinduoduo.mall.a.f fVar) {
        this(z, z2, view, fVar, false, z3);
    }

    private void A() {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[0], this, f17749a, false, 22363).f1422a) {
            return;
        }
        this.g = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f09060b);
        this.i = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f09161d);
        this.k = this.itemView.findViewById(R.id.pdd_res_0x7f090608);
        this.j = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f090607);
        this.h = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090609);
        if (!this.u) {
            this.itemView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.p

                /* renamed from: a  reason: collision with root package name */
                private final o f17750a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f17750a.f(view, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17750a = this;
                }
            });
        }
        this.itemView.setOnClickListener(this);
        if (this.z) {
            TextView textView = this.g;
            if (this.u && !this.v) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            textView.setVisibility(i2);
            x = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(42.0f);
        } else {
            com.xunmeng.pinduoduo.mall.c.o.a(this.g, 8);
            if (!this.u) {
                x = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(6.0f);
            }
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (this.u) {
            i = r;
        } else {
            i = p;
        }
        layoutParams.height = i;
        if (this.u) {
            this.itemView.setPadding(0, ScreenUtil.dip2px(12.0f), 0, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, 8);
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(java.util.List<com.xunmeng.pinduoduo.mall.entity.q.a> r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.holder.o.e(java.util.List, boolean):void");
    }

    private void C(q.a aVar, int i) {
        int i2;
        if (!com.android.efix.d.c(new Object[]{aVar, new Integer(i)}, this, f17749a, false, 22373).f1422a && this.t) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.itemView.getContext());
            if (this.w) {
                i2 = 5555657;
            } else {
                i2 = 4632790;
            }
            with.pageElSn(i2).append("coupon_type", aVar.f17612a).append("coupon_idx", i).append("batch_sn", aVar.b).impr().track();
        }
    }

    public void b(CouponInfoViewModel couponInfoViewModel) {
        if (com.android.efix.d.c(new Object[]{couponInfoViewModel}, this, f17749a, false, 22364).f1422a) {
            return;
        }
        c(this.l, couponInfoViewModel);
    }

    public void c(final boolean z, CouponInfoViewModel couponInfoViewModel) {
        int i;
        String str;
        int i2;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), couponInfoViewModel}, this, f17749a, false, 22365).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.mall.a.f fVar = this.n;
        if (fVar != null) {
            fVar.t(couponInfoViewModel, this.w);
        }
        if (couponInfoViewModel == null) {
            return;
        }
        this.y = couponInfoViewModel;
        com.xunmeng.pinduoduo.mall.entity.q i4 = couponInfoViewModel.i();
        if (i4 == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        final List<q.a> list = i4.b;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            String str2 = i4.f17611a;
            int i5 = -1;
            if (z) {
                i = 0;
            } else {
                i = -1;
            }
            this.l = z;
            this.j.setBackgroundColor(i);
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, str2);
            }
            if (com.xunmeng.pinduoduo.mall.c.s.ag()) {
                if (!TextUtils.isEmpty(str2)) {
                    this.g.setVisibility(0);
                } else {
                    this.g.setVisibility(8);
                }
            }
            TextView textView = this.g;
            String str3 = "#99ffffff";
            if (z) {
                str = "#99ffffff";
            } else {
                str = "#9c9c9c";
            }
            textView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
            TextView textView2 = this.h;
            if (!z) {
                str3 = "#9c9c9c";
            }
            textView2.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str3));
            View view = this.k;
            Resources resources = this.m.getResources();
            int i6 = R.color.pdd_res_0x7f06016f;
            if (z) {
                i2 = R.color.pdd_res_0x7f06016f;
            } else {
                i2 = R.color.pdd_res_0x7f06016e;
            }
            view.setBackgroundColor(resources.getColor(i2));
            com.xunmeng.pinduoduo.mall.c.aj.a(this.i, new Runnable(this, list, z) { // from class: com.xunmeng.pinduoduo.mall.holder.q

                /* renamed from: a  reason: collision with root package name */
                private final o f17751a;
                private final List b;
                private final boolean c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f17751a.e(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17751a = this;
                    this.b = list;
                    this.c = z;
                }
            });
            this.t = false;
            View view2 = this.itemView;
            if (z) {
                i5 = 0;
            }
            view2.setBackgroundColor(i5);
            View view3 = this.k;
            Resources resources2 = this.m.getResources();
            if (!z) {
                i6 = R.color.pdd_res_0x7f06016e;
            }
            view3.setBackgroundColor(resources2.getColor(i6));
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, (!z || this.u) ? 8 : 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17749a, false, 22375).f1422a) {
            return;
        }
        this.l = z;
        c(z, this.y);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        if (!com.android.efix.d.c(new Object[]{view}, this, f17749a, false, 22376).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && this.n != null) {
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.itemView.getContext());
            if (this.w) {
                i = 5555655;
            } else if (this.u) {
                i = 5286497;
            } else {
                i = 4632790;
            }
            with.pageElSn(i).click().track();
            this.n.s();
        }
    }

    public o(boolean z, boolean z2, View view, com.xunmeng.pinduoduo.mall.a.f fVar, boolean z3, boolean z4) {
        super(view);
        this.t = true;
        this.z = true;
        this.n = fVar;
        this.m = view.getContext();
        this.u = z3;
        this.v = z;
        this.w = z2;
        this.z = z4;
        A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        if (motionEvent.getAction() != 0) {
            if (this.l) {
                i2 = 0;
            } else {
                i2 = -1;
            }
            this.j.setBackgroundColor(i2);
        } else {
            LinearLayout linearLayout = this.j;
            if (this.l) {
                i = com.xunmeng.pinduoduo.mall.c.af.i;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.h;
            }
            linearLayout.setBackgroundColor(i);
        }
        return false;
    }
}
