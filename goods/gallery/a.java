package com.xunmeng.pinduoduo.goods.gallery;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.os.Build;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.goods.gallery.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0668a {
        void a();
    }

    public static void b(View view, View view2, int i, final InterfaceC0668a interfaceC0668a) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, 0.0f, 0.5f);
        ofFloat.setDuration(200L);
        ofFloat.start();
        view2.setTranslationY((-(ScreenUtil.getDisplayHeight() - i)) / 2.0f);
        view2.animate().translationY(0.0f).setDuration(200L).setInterpolator(new AccelerateInterpolator()).setListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.goods.gallery.a.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                InterfaceC0668a interfaceC0668a2 = InterfaceC0668a.this;
                if (interfaceC0668a2 != null) {
                    interfaceC0668a2.a();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(View view, float f, long j, AnimatorListenerAdapter animatorListenerAdapter) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, f, 0.0f);
        ofFloat.setDuration(j);
        if (animatorListenerAdapter != null) {
            ofFloat.addListener(animatorListenerAdapter);
        }
        ofFloat.start();
    }

    private static void e(final View view, final View view2, final EasyTransitionOptions.ViewAttrs viewAttrs, final long j, final TimeInterpolator timeInterpolator, final int i, final InterfaceC0668a interfaceC0668a) {
        if (view != null && view2 != null && viewAttrs != null) {
            view2.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.goods.gallery.a.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    view2.getViewTreeObserver().removeOnPreDrawListener(this);
                    int[] c = EasyTransitionOptions.c(view2);
                    view2.setPivotX(0.0f);
                    view2.setPivotY(0.0f);
                    view2.setTranslationX(viewAttrs.b - c[0]);
                    view2.setTranslationY((viewAttrs.c - c[1]) - ((view2.getHeight() - i) / 2));
                    view2.animate().translationX(0.0f).translationY(0.0f).setDuration(j).setInterpolator(timeInterpolator).setListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.goods.gallery.a.1.1
                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animator) {
                            if (interfaceC0668a != null) {
                                interfaceC0668a.a();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public void onAnimationStart(Animator animator) {
                        }
                    });
                    return true;
                }
            });
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, 0.0f, 0.5f);
            ofFloat.setDuration(j);
            ofFloat.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.goods.gallery.a.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    view.setAlpha(1.0f);
                }
            });
            ofFloat.start();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073iP", "0");
    }

    public static void a(View view, View view2, EasyTransitionOptions.ViewAttrs viewAttrs, int i, InterfaceC0668a interfaceC0668a) {
        e(view, view2, viewAttrs, 200L, new AccelerateInterpolator(), i, interfaceC0668a);
    }

    public static void c(View view, View view2, EasyTransitionOptions.ViewAttrs viewAttrs, AnimatorListenerAdapter animatorListenerAdapter, float f, float f2, float f3, boolean z, boolean z2, int i, boolean z3) {
        f(view, view2, viewAttrs, 150L, new AccelerateInterpolator(), animatorListenerAdapter, f, f2, f3, z, z2, i, z3);
    }

    private static void f(final View view, View view2, EasyTransitionOptions.ViewAttrs viewAttrs, final long j, TimeInterpolator timeInterpolator, final AnimatorListenerAdapter animatorListenerAdapter, final float f, float f2, float f3, boolean z, boolean z2, int i, boolean z3) {
        long j2 = j;
        if (view != null && view2 != null) {
            if (com.xunmeng.pinduoduo.drag.a.a(view.getContext()) && animatorListenerAdapter != null) {
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, 1.0f, 1.0f);
                ofFloat.setDuration(0L);
                ofFloat.addListener(animatorListenerAdapter);
                ofFloat.start();
                return;
            } else if (viewAttrs == null) {
                view2.animate().alpha(0.0f).setDuration(j2).setInterpolator(timeInterpolator).start();
                ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, f, 0.0f);
                ofFloat2.setDuration(j2);
                if (animatorListenerAdapter != null) {
                    ofFloat2.addListener(animatorListenerAdapter);
                }
                ofFloat2.start();
                return;
            } else {
                int[] c = EasyTransitionOptions.c(view2);
                ViewPropertyAnimator duration = view2.animate().translationX((((viewAttrs.b + (viewAttrs.d / 2.0f)) - c[0]) - ((view2.getWidth() * f) / 2.0f)) + f2).translationY((((viewAttrs.c + (viewAttrs.e / 2.0f)) - c[1]) - ((view2.getHeight() * f) / 2.0f)) + f3).scaleX(viewAttrs.d / view2.getWidth()).scaleY(viewAttrs.e / i).alpha(z ? 0.0f : 1.0f).setInterpolator(timeInterpolator).setDuration(j2);
                if (Build.VERSION.SDK_INT >= 19) {
                    duration.setUpdateListener(null);
                }
                PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.Goods);
                Runnable runnable = new Runnable(view, f, j, animatorListenerAdapter) { // from class: com.xunmeng.pinduoduo.goods.gallery.b

                    /* renamed from: a  reason: collision with root package name */
                    private final View f15864a;
                    private final float b;
                    private final long c;
                    private final AnimatorListenerAdapter d;

                    @Override // java.lang.Runnable
                    public void run() {
                        a.d(this.f15864a, this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f15864a = view;
                        this.b = f;
                        this.c = j;
                        this.d = animatorListenerAdapter;
                    }
                };
                if (z2) {
                    j2 = 0;
                }
                mainHandler.postDelayed("EasyTransition#runExitAnimation", runnable, j2);
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073Bx", "0");
    }
}
