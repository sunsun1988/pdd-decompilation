package com.xunmeng.pinduoduo.app_swipe;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_swipe.view.BackView;
import com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.l;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements d {
    private static int H;
    private final int A;
    private boolean B;
    private float C;
    private final f D;
    private FrameLayout E;
    private InputMethodManager F;
    private com.xunmeng.pinduoduo.app_swipe.a G;
    private boolean I;
    private boolean J;

    /* renamed from: a  reason: collision with root package name */
    public final int f7970a;
    public final int b;
    public int c;
    public boolean d;
    public boolean e;
    public float f;
    public float g;
    public final Activity h;
    public Fragment i;
    public AnimatorSet j;
    public com.xunmeng.pinduoduo.app_swipe.a.b k;
    private final int z;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private class a implements f {
        private Activity i;
        private PreviousPageView j;
        private View k;
        private View l;

        private a() {
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public boolean b() {
            int f;
            FrameLayout q = c.this.q();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072im\u0005\u0007%s", "0", String.valueOf(q));
            if (q.getChildCount() == 0) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noChildView");
                return false;
            }
            Activity a2 = e.a();
            this.i = a2;
            if (a2 == null) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noPreviousActivity");
                return false;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072iY\u0005\u0007%s", "0", String.valueOf(a2));
            Activity activity = this.i;
            if ((activity instanceof com.xunmeng.pinduoduo.app_swipe.a) && !((com.xunmeng.pinduoduo.app_swipe.a) activity).n()) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "canNotBeSlideBack");
                return false;
            }
            FrameLayout r = c.this.r(this.i);
            if (r != null && r.getChildCount() != 0) {
                ShadowView shadowView = new ShadowView(c.this.h);
                this.k = shadowView;
                shadowView.setX(-30.0f);
                q.addView(this.k, 0, new FrameLayout.LayoutParams(30, -1));
                View childAt = r.getChildAt(0);
                if (c.v(c.this.h, this.i)) {
                    childAt = r;
                }
                this.j = new PreviousPageView(this.i);
                if (Build.VERSION.SDK_INT >= 16 && q.getHeight() != r.getHeight() && Math.abs(r.getHeight() - q.getHeight()) == (f = l.f(childAt))) {
                    this.j.setHeight(f);
                }
                if (this.j.b(childAt)) {
                    q.addView(this.j, 0, new FrameLayout.LayoutParams(childAt.getMeasuredWidth(), childAt.getMeasuredHeight()));
                    return true;
                }
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "PreviousCacheViewAddError");
                return false;
            }
            this.i = null;
            this.j = null;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noPreviousActivityContainer");
            return false;
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public boolean c() {
            FrameLayout q = c.this.q();
            PLog.logI("Pdd.Swipe.SwipeHelper", String.valueOf(q), "0");
            if (q.getChildCount() == 0) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noChildView");
                return false;
            }
            Activity a2 = e.a();
            this.i = a2;
            if (a2 == null) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noPreviousActivity");
                return false;
            }
            PLog.logI("Pdd.Swipe.SwipeHelper", String.valueOf(a2), "0");
            Activity activity = this.i;
            if ((activity instanceof com.xunmeng.pinduoduo.app_swipe.a) && !((com.xunmeng.pinduoduo.app_swipe.a) activity).n()) {
                this.i = null;
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "canNotBeSlideBack");
                return false;
            }
            FrameLayout r = c.this.r(this.i);
            if (r != null && r.getChildCount() != 0) {
                BackView backView = new BackView(c.this.h);
                this.l = backView;
                backView.setX(0.0f);
                q.addView(this.l, 0, new FrameLayout.LayoutParams(-1, -1));
                View childAt = r.getChildAt(0);
                if (!c.v(c.this.h, this.i)) {
                    r = childAt;
                }
                PreviousPageView previousPageView = new PreviousPageView(this.i);
                this.j = previousPageView;
                if (previousPageView.b(r)) {
                    q.addView(this.j, 0, new FrameLayout.LayoutParams(r.getMeasuredWidth(), r.getMeasuredHeight()));
                    return true;
                }
                this.j = null;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "PreviousCacheViewAddError");
                return false;
            }
            this.i = null;
            this.j = null;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072iM\u0005\u0007%s", "0", "noPreviousActivityContainer");
            return false;
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public void d() {
            FrameLayout q = c.this.q();
            View view = this.k;
            if (view != null) {
                q.removeView(view);
                this.k = null;
            }
            View view2 = this.l;
            if (view2 != null) {
                q.removeView(view2);
                this.l = null;
            }
            PreviousPageView previousPageView = this.j;
            if (previousPageView != null) {
                previousPageView.b(null);
                q.removeView(this.j);
                this.j = null;
            }
            this.i = null;
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public View e() {
            int i;
            if (this.j != null) {
                i = 1;
            } else {
                i = 0;
            }
            if (this.k != null) {
                i++;
            }
            if (this.l != null) {
                i++;
            }
            return c.this.q().getChildAt(i);
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public View f() {
            return this.j;
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public View g() {
            return this.k;
        }

        @Override // com.xunmeng.pinduoduo.app_swipe.f
        public View h() {
            return this.l;
        }
    }

    public static boolean u(Activity activity) {
        if (activity != null && activity.getWindow() != null) {
            View decorView = activity.getWindow().getDecorView();
            if (decorView instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) decorView;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    if (viewGroup.getChildAt(i) instanceof SlideFinishView) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void o() {
        this.f = 0.0f;
        this.g = 0.0f;
        this.e = false;
        this.d = false;
        this.D.d();
    }

    private void L() {
        int a2;
        if (H == 0 && (a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().y("swipe.default_edge_size", "0"))) > 0) {
            H = a2;
        }
    }

    private void M() {
        float f = this.g;
        if (f == 0.0f) {
            o();
        } else if (f > this.f7970a / 4) {
            N(false);
        } else {
            N(true);
        }
    }

    private void N(final boolean z) {
        float f;
        long j;
        final View h = this.D.h();
        View e = this.D.e();
        if (e != null && h != null) {
            DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.0f);
            ObjectAnimator objectAnimator = new ObjectAnimator();
            objectAnimator.setInterpolator(decelerateInterpolator);
            objectAnimator.setProperty(View.TRANSLATION_Y);
            float f2 = this.g;
            Rect rect = new Rect();
            Activity activity = this.h;
            if (activity != null) {
                activity.getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
            }
            final int i = rect.top;
            if (z) {
                f = 0.0f;
            } else {
                f = this.f7970a + i;
            }
            objectAnimator.setFloatValues(f2, f);
            objectAnimator.setTarget(e);
            objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.app_swipe.c.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c.this.g = p.d((Float) valueAnimator.getAnimatedValue());
                    if (c.this.g > c.this.b) {
                        double d = c.this.g - c.this.b;
                        Double.isNaN(d);
                        double d2 = (c.this.f7970a + i) - c.this.b;
                        Double.isNaN(d2);
                        h.getBackground().mutate().setAlpha((int) ((1.0d - ((d * 1.0d) / (d2 * 1.0d))) * 204.0d));
                    } else {
                        h.getBackground().mutate().setAlpha(204);
                    }
                    if (c.this.k != null) {
                        c.this.k.b((int) c.this.g);
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            this.j = animatorSet;
            if (z) {
                j = 150;
            } else {
                j = 300;
            }
            animatorSet.setDuration(j);
            this.j.playTogether(objectAnimator);
            this.j.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.app_swipe.c.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072it\u0005\u0007%s", "0", Boolean.valueOf(z));
                    c.this.p();
                    animator.removeAllListeners();
                    if (c.this.j != null) {
                        c.this.j.cancel();
                    }
                    if (z) {
                        c.this.o();
                        return;
                    }
                    if (c.this.i instanceof BaseFragment) {
                        ((BaseFragment) c.this.i).onSwipeToFinish();
                    }
                    if (Build.VERSION.SDK_INT < 28 && Build.VERSION.SDK_INT != 25) {
                        c cVar = c.this;
                        cVar.t(cVar.h);
                        if (c.this.h != null) {
                            c.this.h.finish();
                            c.this.h.overridePendingTransition(R.anim.pdd_res_0x7f01000a, R.anim.pdd_res_0x7f01000b);
                        }
                    } else {
                        c cVar2 = c.this;
                        cVar2.t(cVar2.h);
                        if (c.this.h != null) {
                            c.this.h.finish();
                            c.this.h.overridePendingTransition(0, 0);
                        }
                    }
                    c.this.e = false;
                    c.this.d = false;
                    c.this.g = 0.0f;
                    c.this.f = 0.0f;
                    c.this.j = null;
                }
            });
            this.j.start();
            this.d = true;
        }
    }

    private void O(float f) {
        View h = this.D.h();
        View e = this.D.e();
        View f2 = this.D.f();
        if (e != null && h != null && f2 != null) {
            float f3 = f - this.C;
            this.C = f;
            float f4 = this.f + f3;
            this.f = f4;
            if (f4 < 0.0f) {
                this.f = 0.0f;
            }
            double d = this.f7970a;
            double d2 = this.f;
            double d3 = this.A;
            Double.isNaN(d3);
            Double.isNaN(d2);
            Double.isNaN(d);
            float f5 = (float) (d * (d2 / (d3 * 1.0d)));
            this.g = f5;
            com.xunmeng.pinduoduo.app_swipe.a.b bVar = this.k;
            if (bVar != null) {
                bVar.b((int) f5);
            }
            float f6 = this.g;
            int i = this.b;
            if (f6 > i) {
                double d4 = f6 - i;
                Double.isNaN(d4);
                double d5 = this.f7970a - i;
                Double.isNaN(d5);
                h.getBackground().mutate().setAlpha((int) ((1.0d - ((d4 * 1.0d) / (d5 * 1.0d))) * 204.0d));
            } else {
                h.getBackground().mutate().setAlpha(204);
            }
            e.setY(this.g);
            return;
        }
        o();
    }

    private boolean P() {
        com.xunmeng.pinduoduo.app_swipe.a aVar = this.G;
        if (aVar != null && aVar.m() && Build.VERSION.SDK_INT >= 21) {
            return true;
        }
        return false;
    }

    private boolean Q() {
        Fragment fragment = this.i;
        if (fragment == null) {
            return true;
        }
        if (fragment instanceof BaseFragment) {
            return ((BaseFragment) fragment).supportSlideBack();
        }
        return false;
    }

    private void R() {
        int i;
        Activity activity = this.h;
        if (activity != null) {
            i = activity.getResources().getDisplayMetrics().widthPixels;
        } else {
            i = 0;
        }
        float f = this.f;
        if (f == 0.0f) {
            o();
        } else if (f > i / 4) {
            T(false);
        } else {
            T(true);
        }
    }

    private void S(float f) {
        int i;
        Activity activity = this.h;
        if (activity != null) {
            i = activity.getResources().getDisplayMetrics().widthPixels;
        } else {
            i = 0;
        }
        View f2 = this.D.f();
        View g = this.D.g();
        View e = this.D.e();
        if (f2 != null && e != null && g != null) {
            Fragment fragment = this.i;
            if (fragment instanceof BaseFragment) {
                ICommonCallBack swipeBackInterceptor = ((BaseFragment) fragment).getSwipeBackInterceptor();
                if (swipeBackInterceptor != null) {
                    swipeBackInterceptor.invoke(0, null);
                    o();
                    return;
                } else if (((BaseFragment) this.i).onInterceptSlide((int) this.f)) {
                    o();
                    return;
                } else {
                    ((BaseFragment) this.i).onSlide((int) this.f);
                }
            }
            float f3 = f - this.C;
            this.C = f;
            float f4 = this.f + f3;
            this.f = f4;
            if (f4 < 0.0f) {
                this.f = 0.0f;
            }
            com.xunmeng.pinduoduo.app_swipe.a.b bVar = this.k;
            if (bVar != null) {
                bVar.b((int) this.f);
            }
            f2.setX(((-i) / 3) + (this.f / 3.0f));
            g.setX(this.f - 30.0f);
            e.setX(this.f);
            return;
        }
        o();
    }

    private void T(final boolean z) {
        int i;
        float f;
        long j;
        View f2 = this.D.f();
        View g = this.D.g();
        View e = this.D.e();
        if (f2 != null && e != null) {
            Activity activity = this.h;
            if (activity != null) {
                i = activity.getResources().getDisplayMetrics().widthPixels;
            } else {
                i = 0;
            }
            DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(2.0f);
            ObjectAnimator objectAnimator = new ObjectAnimator();
            objectAnimator.setInterpolator(decelerateInterpolator);
            objectAnimator.setProperty(View.TRANSLATION_X);
            float f3 = (this.f / 3.0f) - (i / 3);
            float f4 = 0.0f;
            if (z) {
                f = (-i) / 3;
            } else {
                f = 0.0f;
            }
            objectAnimator.setFloatValues(f3, f);
            objectAnimator.setTarget(f2);
            ObjectAnimator objectAnimator2 = new ObjectAnimator();
            objectAnimator2.setInterpolator(decelerateInterpolator);
            objectAnimator2.setProperty(View.TRANSLATION_X);
            float f5 = 30.0f;
            float f6 = this.f - 30.0f;
            if (!z) {
                f5 = i + 30;
            }
            objectAnimator2.setFloatValues(f6, f5);
            objectAnimator2.setTarget(g);
            ObjectAnimator objectAnimator3 = new ObjectAnimator();
            objectAnimator3.setInterpolator(decelerateInterpolator);
            objectAnimator3.setProperty(View.TRANSLATION_X);
            float f7 = this.f;
            if (!z) {
                f4 = i;
            }
            objectAnimator3.setFloatValues(f7, f4);
            objectAnimator3.setTarget(e);
            objectAnimator3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.app_swipe.c.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    c.this.f = p.d((Float) valueAnimator.getAnimatedValue());
                    if (c.this.i instanceof BaseFragment) {
                        ((BaseFragment) c.this.i).onSlide((int) c.this.f);
                    }
                    if (c.this.k != null) {
                        c.this.k.b((int) c.this.f);
                    }
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            this.j = animatorSet;
            if (z) {
                j = 150;
            } else {
                j = 300;
            }
            animatorSet.setDuration(j);
            this.j.playTogether(objectAnimator, objectAnimator2, objectAnimator3);
            this.j.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.app_swipe.c.4
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00072it\u0005\u0007%s", "0", Boolean.valueOf(z));
                    c.this.p();
                    animator.removeAllListeners();
                    if (c.this.j != null) {
                        c.this.j.cancel();
                    }
                    if (z) {
                        c.this.o();
                    } else {
                        if (c.this.i instanceof BaseFragment) {
                            ((BaseFragment) c.this.i).onSwipeToFinish();
                        }
                        if (Build.VERSION.SDK_INT < 28 && Build.VERSION.SDK_INT != 25) {
                            c cVar = c.this;
                            cVar.t(cVar.h);
                            if (c.this.h != null) {
                                c.this.h.finish();
                                c.this.h.overridePendingTransition(R.anim.pdd_res_0x7f01000a, R.anim.pdd_res_0x7f01000b);
                            }
                        } else {
                            c cVar2 = c.this;
                            cVar2.t(cVar2.h);
                            if (c.this.h != null) {
                                c.this.h.finish();
                                c.this.h.overridePendingTransition(0, 0);
                            }
                        }
                    }
                    EventTrackSafetyUtils.with(c.this.h).rightSlide().track();
                }
            });
            this.j.start();
            this.d = true;
        }
    }

    public static boolean v(Activity activity, Activity activity2) {
        Intent intent;
        if ((activity instanceof com.aimi.android.common.interfaces.b) || !y() || (intent = activity2.getIntent()) == null) {
            return false;
        }
        Serializable i = j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
        if (i instanceof ForwardProps) {
            String url = ((ForwardProps) i).getUrl();
            String configuration = Configuration.getInstance().getConfiguration("swipe.use_decorview_by_url", "{}");
            if (!TextUtils.isEmpty(configuration) && !TextUtils.isEmpty(url)) {
                try {
                    JSONArray optJSONArray = new JSONObject(configuration).optJSONArray("list");
                    int length = optJSONArray.length();
                    for (int i2 = 0; i2 < length; i2++) {
                        String optString = optJSONArray.optString(i2, com.pushsdk.a.d);
                        if (url != null && !TextUtils.isEmpty(optString) && url.startsWith(optString)) {
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    Logger.logE("Pdd.Swipe.SwipeHelper", Log.getStackTraceString(th), "0");
                }
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.d
    public boolean l(MotionEvent motionEvent) {
        boolean z;
        boolean z2;
        if (this.f == 0.0f && (!P() || !Q())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072ic", "0");
            return false;
        } else if (this.d) {
            return true;
        } else {
            int action = motionEvent.getAction() & 255;
            if (action == 0) {
                float rawX = motionEvent.getRawX();
                this.C = rawX;
                if (rawX >= 0.0f && rawX <= this.c) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.B = z2;
            }
            if (!this.B) {
                return false;
            }
            if (this.J && System.currentTimeMillis() - com.xunmeng.pinduoduo.fragment_slide.a.a.l < 250) {
                return false;
            }
            Activity s = s();
            if (x() && this.h != null && s != null) {
                try {
                    if (s.getResources().getConfiguration().orientation != this.h.getResources().getConfiguration().orientation) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ir", "0");
                        return false;
                    }
                } catch (Exception e) {
                    Logger.logI("Pdd.Swipe.SwipeHelper", "diff orientation error " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                }
            }
            int actionIndex = motionEvent.getActionIndex();
            switch (action) {
                case 0:
                    if (this.I) {
                        if (!this.D.c()) {
                            return false;
                        }
                    } else if (!this.D.b()) {
                    }
                    break;
                case 1:
                case 3:
                case 4:
                case 6:
                    if (this.f == 0.0f) {
                        this.e = false;
                        if (this.I) {
                            M();
                        } else {
                            R();
                        }
                        return false;
                    }
                    boolean z3 = this.e;
                    if (z3 && actionIndex == 0) {
                        this.e = false;
                        if (this.I) {
                            M();
                        } else {
                            R();
                        }
                        return true;
                    } else if (z3) {
                        return true;
                    }
                    break;
                case 2:
                    if (actionIndex != 0) {
                        return this.e;
                    }
                    float rawX2 = motionEvent.getRawX();
                    boolean z4 = this.e;
                    if (!z4) {
                        if (Math.abs(rawX2 - this.C) < this.z) {
                            return false;
                        }
                        this.e = true;
                    }
                    if (this.I) {
                        O(rawX2);
                    } else {
                        S(rawX2);
                    }
                    if (z4 == this.e) {
                        return true;
                    }
                    MotionEvent obtain = MotionEvent.obtain(motionEvent);
                    obtain.setAction(3);
                    Activity activity = this.h;
                    if (activity != null) {
                        activity.getWindow().superDispatchTouchEvent(obtain);
                    }
                    return true;
                case 5:
                    if (this.e) {
                        return true;
                    }
                    break;
                default:
                    this.e = false;
                    break;
            }
            return false;
        }
    }

    public void p() {
        Activity activity;
        if (this.F == null && (activity = this.h) != null) {
            this.F = (InputMethodManager) activity.getSystemService("input_method");
        }
        View view = null;
        Activity activity2 = this.h;
        if (activity2 != null) {
            view = activity2.getCurrentFocus();
        }
        InputMethodManager inputMethodManager = this.F;
        if (inputMethodManager != null && view != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public FrameLayout q() {
        if (this.E == null) {
            FrameLayout frameLayout = null;
            Fragment fragment = this.i;
            if (fragment instanceof com.xunmeng.pinduoduo.app_swipe.a.a) {
                frameLayout = ((com.xunmeng.pinduoduo.app_swipe.a.a) fragment).a();
            }
            if (frameLayout == null) {
                this.E = r(this.h);
            } else {
                this.E = frameLayout;
            }
        }
        return this.E;
    }

    public c(com.xunmeng.pinduoduo.app_swipe.a aVar) {
        Bundle arguments;
        ForwardProps forwardProps;
        this.G = aVar;
        Activity b = aVar.b();
        this.h = b;
        if (b instanceof BaseFragmentActivity) {
            this.i = ((BaseFragmentActivity) b).currentFragment();
        }
        this.D = new a();
        this.z = ViewConfiguration.get(b).getScaledTouchSlop();
        float f = b.getResources().getDisplayMetrics().density;
        this.c = (int) ((40.0f * f) + 0.5f);
        L();
        int i = H;
        if (i > 0) {
            this.c = (int) ((i * f) + 0.5f);
        }
        Fragment fragment = this.i;
        if (fragment != null && (arguments = fragment.getArguments()) != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            String props = forwardProps.getProps();
            try {
                if (!TextUtils.isEmpty(props)) {
                    this.I = k.a(props).optBoolean("can_swipe_top_to_bottom");
                }
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        K();
        int i2 = this.h.getResources().getDisplayMetrics().heightPixels;
        this.f7970a = i2;
        this.A = this.h.getResources().getDisplayMetrics().widthPixels;
        double d = i2;
        Double.isNaN(d);
        this.b = (int) (d * 0.3333333333333333d);
    }

    private void K() {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_activity_swipe_check_fragment_slide_time_6010", true)) {
            Intent intent = null;
            Activity activity = this.h;
            if (activity != null) {
                intent = activity.getIntent();
            }
            if (intent != null && intent.hasExtra(BaseFragment.EXTRA_KEY_PROPS)) {
                Serializable i = j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
                if (i instanceof ForwardProps) {
                    ForwardProps forwardProps = (ForwardProps) i;
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("search", forwardProps.getType()) || com.xunmeng.pinduoduo.aop_defensor.l.R("search_view", forwardProps.getType())) {
                        this.J = true;
                        return;
                    }
                    return;
                }
                return;
            }
            this.J = false;
        }
    }

    public static Activity s() {
        return e.a();
    }

    public static boolean w() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_slide_activity_finish_dis_event_5620", true);
    }

    public static boolean x() {
        return AbTest.instance().isFlowControl("ab_disable_slide_activity_dif_orientation__5160", true);
    }

    public static boolean y() {
        return AbTest.instance().isFlowControl("ab_swipe_enable_use_decorview_5580", false);
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.d
    public void m() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            AnimatorSet animatorSet = this.j;
            if (animatorSet != null) {
                animatorSet.cancel();
                return;
            }
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072iG", "0");
    }

    public FrameLayout r(Activity activity) {
        return (FrameLayout) activity.getWindow().getDecorView().getRootView();
    }

    public void t(Activity activity) {
        if (w() && activity != null) {
            try {
                if (activity.getWindow() != null) {
                    if (activity instanceof BaseFragmentActivity) {
                        ((BaseFragmentActivity) activity).aq = 1;
                    }
                    View decorView = activity.getWindow().getDecorView();
                    if (decorView instanceof ViewGroup) {
                        SlideFinishView slideFinishView = new SlideFinishView(activity);
                        slideFinishView.setVisibility(8);
                        ((ViewGroup) decorView).addView(slideFinishView, 0);
                    }
                }
            } catch (Exception e) {
                PLog.logI("Pdd.Swipe.SwipeHelper", com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_swipe.d
    public void n(com.xunmeng.pinduoduo.app_swipe.a.b bVar) {
        this.k = bVar;
    }
}
