package com.xunmeng.pinduoduo.pay_ui.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.pay_core.interfaces.c;
import com.xunmeng.pinduoduo.ui.widget.IconFontUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements c {
    public Fragment e;
    public AnimatorSet f;
    private FragmentManager h;
    private ViewGroup i;
    private View j;
    private TextView k;
    private View l;
    private View m;
    private View n;
    private int o;
    private boolean p;
    private final FragmentManager.b q = new FragmentManager.b() { // from class: com.xunmeng.pinduoduo.pay_ui.b.a.1
        @Override // android.support.v4.app.FragmentManager.b
        public void c(FragmentManager fragmentManager, Fragment fragment) {
            if (a.this.e == fragment && a.this.f != null && !a.this.f.isStarted()) {
                a.this.f.start();
            }
        }

        @Override // android.support.v4.app.FragmentManager.b
        public void k(FragmentManager fragmentManager, Fragment fragment) {
            if (a.this.e == fragment && a.this.f != null) {
                a.this.f.cancel();
            }
        }
    };

    private Animator t(int i, View view) {
        float f;
        TimeInterpolator decelerateInterpolator;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    f = view.getAlpha();
                    decelerateInterpolator = null;
                } else {
                    f = 1.0f;
                    decelerateInterpolator = new DecelerateInterpolator();
                }
            } else {
                f = 0.6f;
                decelerateInterpolator = new AccelerateInterpolator();
            }
        } else {
            f = 0.3f;
            decelerateInterpolator = new DecelerateInterpolator();
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(decelerateInterpolator);
        return ofFloat;
    }

    private void r(String str, String str2, String str3) {
        int i;
        boolean z = false;
        View inflate = LayoutInflater.from(this.i.getContext()).inflate(R.layout.pdd_res_0x7f0c03c6, this.i, false);
        this.j = inflate;
        this.i.addView(inflate);
        IconSVGView iconSVGView = (IconSVGView) this.j.findViewById(R.id.pdd_res_0x7f090b19);
        this.k = (TextView) this.j.findViewById(R.id.pdd_res_0x7f09195e);
        if (com.xunmeng.pinduoduo.pay_core.c.a(this.o)) {
            i = R.string.app_pay_payment_credit_pay_result;
        } else {
            i = R.string.app_pay_signed_paying_msg;
        }
        String string = ImString.getString(i);
        if (TextUtils.isEmpty(str2)) {
            if (com.xunmeng.pinduoduo.pay_core.c.a(this.o) && !this.p) {
                z = true;
                str2 = "e742";
            } else {
                str2 = "e9e6";
            }
        }
        if (z) {
            if (TextUtils.isEmpty(str3)) {
                str3 = "#4CDB2B";
            }
            GlideUtils.with(this.i.getContext()).load("https://funimg.pddpic.com/common/transac_subsidiary/863ff256-89b2-4b7b-906f-8e8c6b9e2b22.png.slim.png").placeholder(IconFontUtils.getCommonIconFontDrawable(28.0f, str2, str3)).fitCenter().into(iconSVGView);
        } else {
            float dip2px = ScreenUtil.dip2px(28.0f);
            if (TextUtils.isEmpty(str3)) {
                str3 = "#4CDB2B";
            }
            iconSVGView.setSVG(str2, dip2px, str3);
        }
        if (!TextUtils.isEmpty(str)) {
            l.O(this.k, str);
        } else {
            l.O(this.k, string);
        }
        this.l = this.j.findViewById(R.id.pdd_res_0x7f091cff);
        this.m = this.j.findViewById(R.id.pdd_res_0x7f091d00);
        this.n = this.j.findViewById(R.id.pdd_res_0x7f091d01);
        this.l.setAlpha(1.0f);
        this.m.setAlpha(0.6f);
        this.n.setAlpha(0.3f);
        s();
    }

    private void s() {
        this.f = new AnimatorSet();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(t(0, this.l), t(1, this.l), t(2, this.l));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playSequentially(t(2, this.m), t(0, this.m), t(1, this.m));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(t(1, this.n), t(2, this.n), t(0, this.n));
        this.f.playTogether(animatorSet, animatorSet2, animatorSet3);
        this.f.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.pay_ui.b.a.2

            /* renamed from: a  reason: collision with root package name */
            boolean f18921a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                this.f18921a = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                this.f18921a = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!this.f18921a) {
                    a.this.f.start();
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.c
    public void a(c.a aVar) {
        this.o = aVar.d;
        this.p = aVar.l();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iB\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.o), Boolean.valueOf(this.p));
        g(aVar.f18912a, aVar.b, aVar.c, aVar.e, aVar.f);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.c
    public void b(int i) {
        int i2;
        if (this.j != null && this.k != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iC\u0005\u0007%s", "0", Integer.valueOf(i));
            TextView textView = this.k;
            if (com.xunmeng.pinduoduo.pay_core.c.a(i)) {
                i2 = R.string.app_pay_payment_credit_pay_result;
            } else {
                i2 = R.string.app_pay_signed_paying_msg;
            }
            l.O(textView, ImString.getString(i2));
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.c
    public void c(String str) {
        TextView textView;
        if (this.j != null && (textView = this.k) != null) {
            l.O(textView, str);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.c
    public void d() {
        View view;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074iO", "0");
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f = null;
        }
        ViewGroup viewGroup = this.i;
        if (viewGroup != null && (view = this.j) != null) {
            viewGroup.removeView(view);
            this.j = null;
        }
        FragmentManager fragmentManager = this.h;
        if (fragmentManager != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(this.q);
            this.h = null;
        }
    }

    public void g(Fragment fragment, ViewGroup viewGroup, String str, String str2, String str3) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074hB", "0");
        if (this.j == null) {
            if (viewGroup != null && viewGroup.getContext() != null) {
                if (!(viewGroup instanceof FrameLayout) && !(viewGroup instanceof RelativeLayout) && !(viewGroup instanceof ConstraintLayout)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074ib", "0");
                    return;
                }
                this.i = viewGroup;
                r(str, str2, str3);
                AnimatorSet animatorSet = this.f;
                if (animatorSet != null) {
                    animatorSet.start();
                }
                this.e = fragment;
                if (fragment != null && fragment.isAdded()) {
                    FragmentManager fragmentManager = fragment.getFragmentManager();
                    this.h = fragmentManager;
                    if (fragmentManager != null) {
                        fragmentManager.registerFragmentLifecycleCallbacks(this.q, false);
                        return;
                    }
                    return;
                }
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074hY", "0");
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074ic", "0");
    }
}
