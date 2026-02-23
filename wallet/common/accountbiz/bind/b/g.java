package com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import com.xunmeng.pinduoduo.wallet.common.keyboard.WalletKeyboardView;
import com.xunmeng.pinduoduo.wallet.common.keyboard.o;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25357a;
    public final int c;
    public final com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e e;
    public Animator f;
    private final WalletKeyboardView p;
    private o q;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> r;

    public static int g(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f25357a, true, 23960);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return (((ScreenUtil.getDisplayWidth(context) * 334) + (ScreenUtil.dip2px(6.0f) * 873)) / 625) + ScreenUtil.dip2px(54.0f);
    }

    private void s(final RecyclerView recyclerView, final LinearLayoutManager linearLayoutManager, final int i, int i2, int i3) {
        Animator animator;
        if (com.android.efix.d.c(new Object[]{recyclerView, linearLayoutManager, new Integer(i), new Integer(i2), new Integer(i3)}, this, f25357a, false, 23968).f1422a) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofInt = ValueAnimator.ofInt(i2, i3);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, linearLayoutManager, i) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.h

            /* renamed from: a  reason: collision with root package name */
            private final g f25361a;
            private final LinearLayoutManager b;
            private final int c;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f25361a.o(this.b, this.c, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25361a = this;
                this.b = linearLayoutManager;
                this.c = i;
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.g.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25358a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25358a, false, 23963).f1422a) {
                    return;
                }
                onAnimationEnd(animator2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25358a, false, 23964).f1422a) {
                    return;
                }
                LinearLayoutManager linearLayoutManager2 = linearLayoutManager;
                if (linearLayoutManager2 != null) {
                    linearLayoutManager2.scrollToPosition(i);
                }
                RecyclerView recyclerView2 = recyclerView;
                if (recyclerView2 != null) {
                    recyclerView2.smoothScrollToPosition(i);
                }
                g.this.e.c(1);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25358a, false, 23957).f1422a) {
                    return;
                }
                g.this.e.a(1);
            }
        });
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d dVar = this.r.get();
        if (dVar != null) {
            animator = dVar.a(i3 - i2, false, false);
        } else {
            animator = null;
        }
        if (animator != null) {
            animatorSet.playTogether(animator);
        }
        animatorSet.playTogether(ofInt);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.start();
    }

    private void t(final View view, int i, final int i2, final Runnable runnable) {
        Animator animator;
        if (com.android.efix.d.c(new Object[]{view, new Integer(i), new Integer(i2), runnable}, this, f25357a, false, 23970).f1422a) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        final ValueAnimator ofInt = ValueAnimator.ofInt(i, i2);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this, view) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.i

            /* renamed from: a  reason: collision with root package name */
            private final g f25362a;
            private final View b;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f25362a.n(this.b, valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25362a = this;
                this.b = view;
            }
        });
        ofInt.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.g.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25359a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25359a, false, 23961).f1422a) {
                    return;
                }
                onAnimationEnd(animator2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25359a, false, 23962).f1422a) {
                    return;
                }
                if (view.getLayoutParams() != null) {
                    view.getLayoutParams().height = i2;
                }
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator2 == g.this.f) {
                    g.this.f = null;
                }
                g.this.e.c(2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25359a, false, 23959).f1422a) {
                    return;
                }
                g.this.f = ofInt;
                g.this.e.a(2);
            }
        });
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d dVar = this.r.get();
        if (dVar != null) {
            animator = dVar.a(i - i2, false, false);
        } else {
            animator = null;
        }
        if (animator != null) {
            animatorSet.playTogether(animator);
        }
        animatorSet.playTogether(ofInt);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.setDuration(300L);
        animatorSet.start();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.e
    public void b(CardBindInfo cardBindInfo, int i) {
        if (com.android.efix.d.c(new Object[]{cardBindInfo, new Integer(i)}, this, f25357a, false, 23966).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = -2;
        }
        if (cardBindInfo.keyboardStyle != null) {
            this.q = cardBindInfo.keyboardStyle;
        }
        this.p.h(this.q.f25571a);
        this.p.setCallback(cardBindInfo.keyboardCallback);
        this.p.j(this.q.c);
        this.p.k(this.q.b);
    }

    public void h(RecyclerView recyclerView, int i) {
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i)}, this, f25357a, false, 23967).f1422a) {
            return;
        }
        s(recyclerView, (LinearLayoutManager) recyclerView.getLayoutManager(), i, recyclerView.computeVerticalScrollRange() - recyclerView.computeVerticalScrollOffset(), recyclerView.getHeight() - this.c);
    }

    public void i(Runnable runnable) {
        if (com.android.efix.d.c(new Object[]{runnable}, this, f25357a, false, 23969).f1422a) {
            return;
        }
        View view = this.itemView;
        t(view, view.getHeight(), 0, runnable);
    }

    public boolean m(final Runnable runnable) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{runnable}, this, f25357a, false, 23971);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Animator animator = this.f;
        if (animator == null) {
            return false;
        }
        animator.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.g.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25360a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator2) {
                if (com.android.efix.d.c(new Object[]{animator2}, this, f25360a, false, 23958).f1422a) {
                    return;
                }
                onAnimationEnd(animator2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator2) {
                if (!com.android.efix.d.c(new Object[]{animator2}, this, f25360a, false, 23965).f1422a && runnable != null) {
                    ThreadPool.getInstance().postTaskWithView(g.this.itemView, ThreadBiz.Wallet, "#enqueueCurAnim", runnable);
                }
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(LinearLayoutManager linearLayoutManager, int i, ValueAnimator valueAnimator) {
        if (linearLayoutManager != null) {
            linearLayoutManager.scrollToPositionWithOffset(i, p.b((Integer) valueAnimator.getAnimatedValue()));
        }
        this.e.b(1, valueAnimator.getAnimatedFraction());
    }

    public g(View view, com.xunmeng.pinduoduo.wallet.common.base.services.c cVar, com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.e eVar, com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.d> eVar2) {
        super(view, cVar);
        this.q = new o();
        this.e = eVar;
        WalletKeyboardView walletKeyboardView = new WalletKeyboardView(view.getContext());
        this.p = walletKeyboardView;
        this.r = eVar2;
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090cba);
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                layoutParams.width = -1;
            }
            frameLayout.addView(walletKeyboardView);
        }
        walletKeyboardView.setClickable(true);
        walletKeyboardView.setNoDispatch(true);
        this.c = g(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view, ValueAnimator valueAnimator) {
        if (view.getLayoutParams() != null) {
            view.getLayoutParams().height = p.b((Integer) valueAnimator.getAnimatedValue());
            view.requestLayout();
        }
        this.e.b(2, valueAnimator.getAnimatedFraction());
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.b.e
    public boolean d(CardBindInfo cardBindInfo, int i) {
        return true;
    }
}
