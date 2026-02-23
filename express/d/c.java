package com.xunmeng.pinduoduo.express.d;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private Activity e;
    private boolean f;
    private TextView g;
    private View h;
    private IconSVGView i;
    private IconSVGView j;
    private IconSVGView k;
    private IconSVGView l;
    private View m;
    private View n;
    private IconSVGView o;
    private IconSVGView p;
    private TextView q;
    private TextView r;
    private View s;
    private View t;
    private Context u;
    private boolean v = com.xunmeng.pinduoduo.express.util.a.x();

    private void y(boolean z) {
        if (z) {
            View view = this.m;
            if (view != null) {
                l.T(view, 0);
            }
            View view2 = this.h;
            if (view2 != null) {
                l.T(view2, 0);
            }
            IconSVGView iconSVGView = this.j;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(0);
            }
            IconSVGView iconSVGView2 = this.l;
            if (iconSVGView2 != null) {
                iconSVGView2.setVisibility(0);
            }
            IconSVGView iconSVGView3 = this.k;
            if (iconSVGView3 != null) {
                iconSVGView3.setVisibility(4);
            }
            IconSVGView iconSVGView4 = this.i;
            if (iconSVGView4 != null) {
                iconSVGView4.setVisibility(4);
            }
            IconSVGView iconSVGView5 = this.o;
            if (iconSVGView5 != null) {
                iconSVGView5.setVisibility(4);
            }
            TextView textView = this.g;
            if (textView != null) {
                textView.setVisibility(4);
            }
            View view3 = this.n;
            if (view3 != null) {
                l.T(view3, 0);
            }
            IconSVGView iconSVGView6 = this.p;
            if (iconSVGView6 != null) {
                iconSVGView6.setVisibility(0);
                return;
            }
            return;
        }
        View view4 = this.m;
        if (view4 != null) {
            l.T(view4, 4);
        }
        View view5 = this.h;
        if (view5 != null) {
            l.T(view5, 4);
        }
        View view6 = this.n;
        if (view6 != null) {
            l.T(view6, 4);
        }
        IconSVGView iconSVGView7 = this.j;
        if (iconSVGView7 != null) {
            iconSVGView7.setVisibility(4);
        }
        IconSVGView iconSVGView8 = this.l;
        if (iconSVGView8 != null) {
            iconSVGView8.setVisibility(4);
        }
        IconSVGView iconSVGView9 = this.p;
        if (iconSVGView9 != null) {
            iconSVGView9.setVisibility(4);
        }
        IconSVGView iconSVGView10 = this.o;
        if (iconSVGView10 != null) {
            iconSVGView10.setVisibility(0);
        }
        IconSVGView iconSVGView11 = this.k;
        if (iconSVGView11 != null) {
            iconSVGView11.setVisibility(0);
            this.k.setAlpha(1.0f);
        }
        IconSVGView iconSVGView12 = this.i;
        if (iconSVGView12 != null) {
            iconSVGView12.setVisibility(0);
            this.i.setAlpha(1.0f);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            textView2.setVisibility(0);
            this.g.setAlpha(1.0f);
        }
    }

    private void w(boolean z) {
        if (this.v) {
            View view = this.n;
            if (view != null) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
                layoutParams.width = ScreenUtil.dip2px(92.0f);
                this.n.setLayoutParams(layoutParams);
            }
            IconSVGView iconSVGView = this.o;
            if (iconSVGView != null) {
                iconSVGView.setSVG("\ue821", ScreenUtil.dip2px(22.0f), "#58595B", "#151516");
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.o.getLayoutParams();
                layoutParams2.leftMargin = ScreenUtil.dip2px(8.0f);
                layoutParams2.bottomMargin = 0;
                layoutParams2.rightToRight = -1;
                this.o.setLayoutParams(layoutParams2);
            }
            IconSVGView iconSVGView2 = this.p;
            if (iconSVGView2 != null) {
                iconSVGView2.setSVG("\ue821", ScreenUtil.dip2px(22.0f), "#ffffff", "#ffffff");
                ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.p.getLayoutParams();
                layoutParams3.leftMargin = ScreenUtil.dip2px(8.0f);
                layoutParams3.bottomMargin = 0;
                layoutParams3.rightToRight = -1;
                this.p.setLayoutParams(layoutParams3);
            }
            if (z) {
                TextView textView = this.r;
                if (textView != null) {
                    textView.setVisibility(0);
                    return;
                }
                return;
            }
            TextView textView2 = this.q;
            if (textView2 != null) {
                textView2.setVisibility(0);
                return;
            }
            return;
        }
        TextView textView3 = this.r;
        if (textView3 != null) {
            textView3.setVisibility(8);
        }
        TextView textView4 = this.q;
        if (textView4 != null) {
            textView4.setVisibility(8);
        }
    }

    private void x(boolean z, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        View view = this.s;
        if (view != null) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = i;
        }
        if (z) {
            View view2 = this.t;
            if (view2 != null) {
                l.T(view2, 8);
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.height = a.A;
            }
            this.s.setBackgroundColor(0);
        } else {
            if (marginLayoutParams != null) {
                marginLayoutParams.height = a.A;
            }
            View view3 = this.s;
            if (view3 != null) {
                view3.setBackgroundResource(0);
            }
            View view4 = this.s;
            if (view4 != null) {
                view4.setPadding(0, 0, 0, 0);
            }
            View view5 = this.s;
            if (view5 != null) {
                view5.setBackgroundColor(this.u.getResources().getColor(R.color.pdd_res_0x7f060086));
            }
            View view6 = this.t;
            if (view6 != null) {
                l.T(view6, 0);
            }
        }
        View view7 = this.s;
        if (view7 != null) {
            view7.setLayoutParams(marginLayoutParams);
        }
        View view8 = this.s;
        if (view8 != null) {
            l.T(view8, 0);
        }
    }

    public void a(String str) {
        TextView textView = this.g;
        if (textView != null) {
            l.O(textView, str);
        }
    }

    public void c(float f) {
        TextView textView;
        TextView textView2;
        TextView textView3;
        BaseActivity baseActivity;
        View view = this.s;
        if (view != null) {
            int i = (int) (f * 255.0f);
            if (i > 255) {
                i = 255;
            }
            view.setBackgroundColor(Color.argb(i, 255, 255, 255));
        }
        View view2 = this.h;
        if (view2 != null) {
            l.T(view2, 0);
        }
        View view3 = this.m;
        if (view3 != null) {
            l.T(view3, 0);
        }
        View view4 = this.n;
        if (view4 != null) {
            l.T(view4, 0);
        }
        Activity activity = this.e;
        if ((activity instanceof BaseActivity) && (baseActivity = (BaseActivity) activity) != null) {
            int i2 = (int) (255.0f * f);
            if (i2 > 255) {
                i2 = 255;
            }
            baseActivity.changeStatusBarColor(Color.argb(i2, 255, 255, 255), true);
        }
        double d = f;
        float f2 = 0.0f;
        if (d >= 0.5d) {
            Double.isNaN(d);
            float f3 = (float) (d - 0.5d);
            if (f3 > 1.0f) {
                f3 = 1.0f;
            }
            IconSVGView iconSVGView = this.i;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(0);
            }
            IconSVGView iconSVGView2 = this.k;
            if (iconSVGView2 != null) {
                iconSVGView2.setVisibility(0);
            }
            IconSVGView iconSVGView3 = this.o;
            if (iconSVGView3 != null) {
                iconSVGView3.setVisibility(0);
            }
            TextView textView4 = this.g;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            float f4 = f3 * 2.0f;
            this.i.setAlpha(f4);
            this.k.setAlpha(f4);
            IconSVGView iconSVGView4 = this.o;
            if (iconSVGView4 != null) {
                iconSVGView4.setAlpha(f4);
            }
            if (this.v && (textView3 = this.q) != null) {
                textView3.setVisibility(0);
                this.q.setAlpha(f4);
            }
            this.g.setAlpha(f4);
            View view5 = this.t;
            if (view5 != null) {
                view5.setAlpha(f4);
            }
        } else {
            TextView textView5 = this.g;
            if (textView5 != null) {
                textView5.setAlpha(0.0f);
            }
            View view6 = this.t;
            if (view6 != null) {
                view6.setAlpha(0.0f);
            }
            IconSVGView iconSVGView5 = this.i;
            if (iconSVGView5 != null) {
                iconSVGView5.setVisibility(8);
            }
            IconSVGView iconSVGView6 = this.k;
            if (iconSVGView6 != null) {
                iconSVGView6.setVisibility(8);
            }
            IconSVGView iconSVGView7 = this.o;
            if (iconSVGView7 != null) {
                iconSVGView7.setVisibility(8);
            }
            if (this.v && (textView = this.q) != null) {
                textView.setAlpha(0.0f);
            }
        }
        float f5 = 1.0f - (f * 2.0f);
        if (f5 >= 0.0f) {
            f2 = f5;
        }
        IconSVGView iconSVGView8 = this.j;
        if (iconSVGView8 != null) {
            iconSVGView8.setVisibility(0);
        }
        IconSVGView iconSVGView9 = this.l;
        if (iconSVGView9 != null) {
            iconSVGView9.setVisibility(0);
        }
        IconSVGView iconSVGView10 = this.p;
        if (iconSVGView10 != null) {
            iconSVGView10.setVisibility(0);
        }
        View view7 = this.h;
        if (view7 != null && this.m != null && this.n != null && this.j != null && this.l != null && this.p != null) {
            view7.setAlpha(f2);
            this.m.setAlpha(f2);
            this.n.setAlpha(f2);
            this.j.setAlpha(f2);
            this.l.setAlpha(f2);
            this.p.setAlpha(f2);
            if (this.v && (textView2 = this.r) != null) {
                textView2.setVisibility(0);
                this.r.setAlpha(f2);
            }
        }
    }

    public void d() {
        TextView textView;
        IconSVGView iconSVGView = this.j;
        if (iconSVGView != null && this.l != null && this.p != null && this.h != null && this.m != null && this.n != null) {
            iconSVGView.setVisibility(0);
            this.l.setVisibility(0);
            this.p.setVisibility(0);
            this.h.setAlpha(1.0f);
            this.m.setAlpha(1.0f);
            this.n.setAlpha(1.0f);
            this.j.setAlpha(1.0f);
            this.l.setAlpha(1.0f);
            this.p.setAlpha(1.0f);
            if (this.v && (textView = this.r) != null && this.q != null) {
                textView.setVisibility(0);
                this.r.setAlpha(1.0f);
                this.q.setAlpha(0.0f);
            }
            IconSVGView iconSVGView2 = this.o;
            if (iconSVGView2 != null) {
                iconSVGView2.setVisibility(8);
            }
        }
    }

    public c(View view, RelativeLayout relativeLayout, Activity activity, boolean z) {
        if (view == null) {
            return;
        }
        this.f = z;
        this.u = view.getContext();
        this.e = activity;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09051a);
        this.s = findViewById;
        if (findViewById == null) {
            this.s = relativeLayout;
        }
        this.g = (TextView) view.findViewById(R.id.tv_title);
        this.h = view.findViewById(R.id.pdd_res_0x7f091df3);
        this.i = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090afc);
        this.j = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b01);
        this.m = view.findViewById(R.id.pdd_res_0x7f091e12);
        this.k = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c02);
        this.l = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c05);
        this.n = view.findViewById(R.id.pdd_res_0x7f091dce);
        this.o = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a01);
        this.p = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090a02);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091861);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f091862);
        this.t = view.findViewById(R.id.pdd_res_0x7f091d4c);
    }

    public void b(boolean z, int i) {
        w(z);
        x(z, i);
        y(z);
    }
}
