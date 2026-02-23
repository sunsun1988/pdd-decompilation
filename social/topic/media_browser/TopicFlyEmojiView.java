package com.xunmeng.pinduoduo.social.topic.media_browser;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.social.topic.media_browser.TopicFlyEmojiView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicFlyEmojiView extends RelativeLayout {
    private final int l;
    private int m;
    private final int n;
    private final int o;
    private List<String> p;
    private final ArrayList<an> q;

    /* JADX INFO: Access modifiers changed from: private */
    public Animator v(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -ScreenUtil.dip2px(200.0f));
        ofFloat.setDuration(1200L);
        ofFloat.setInterpolator(new LinearInterpolator());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator w(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new LinearInterpolator());
        animatorSet.play(ofFloat).with(ofFloat2);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator x(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new LinearInterpolator());
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator y(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
        ofFloat.setDuration(300L);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.setStartDelay(900L);
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator z(View view) {
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "rotation", 0.0f, (float) (Math.random() * 20.0d));
        ofFloat.setDuration(1200L);
        ofFloat.setInterpolator(new CycleInterpolator((float) (Math.random() * 3.0d)));
        return ofFloat;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c() {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.p); i++) {
            final String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.p, i);
            this.q.add(ThreadPool.getInstance().postDelayTaskWithView(this, ThreadBiz.PXQ, "TopicFlyEmojiView#autoStartAnimation", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.d

                /* renamed from: a  reason: collision with root package name */
                private final TopicFlyEmojiView f22655a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22655a.d(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22655a = this;
                    this.b = str;
                }
            }, i * CommandConfig.VIDEO_DUMP));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str) {
        s(0, str);
    }

    private void s(int i, final String str) {
        PLog.logI("TopicFlyEmojiView", "startFlyAnimation: " + i, "0");
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, str) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.c
            private final TopicFlyEmojiView b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.b(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        }).c("TopicFlyEmojiView");
    }

    private void t() {
        PLog.logI("TopicFlyEmojiView", "clearFlyAnimalRunnable: begin remove, size is " + com.xunmeng.pinduoduo.aop_defensor.l.v(this.q), "0");
        Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(this.q);
        while (W.hasNext()) {
            ThreadPool.getInstance().removeCallbacksWithView(this, (an) W.next());
        }
    }

    public void a() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.b
            private final TopicFlyEmojiView b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("TopicFlyEmojiView");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(String str) {
        final ImageView imageView = new ImageView(getContext());
        int i = this.l;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
        layoutParams.addRule(12);
        double dip2px = ScreenUtil.dip2px(48.0f);
        double dip2px2 = ScreenUtil.dip2px(30.0f);
        Double.isNaN(dip2px2);
        Double.isNaN(dip2px);
        layoutParams.leftMargin = (int) (dip2px + (dip2px2 * (Math.random() - 0.5d) * 2.0d));
        imageView.setLayoutParams(layoutParams);
        r(getContext(), str, new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.TopicFlyEmojiView.1

            /* compiled from: Pdd */
            /* renamed from: com.xunmeng.pinduoduo.social.topic.media_browser.TopicFlyEmojiView$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes6.dex */
            public class C08891 extends AnimatorListenerAdapter {
                C08891() {
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                public final /* synthetic */ void b(ImageView imageView) {
                    if (!com.xunmeng.pinduoduo.util.a.c(TopicFlyEmojiView.this.getContext()) && imageView != null) {
                        TopicFlyEmojiView.this.removeView(imageView);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    final ImageView imageView = imageView;
                    b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, imageView) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.e
                        private final TopicFlyEmojiView.AnonymousClass1.C08891 b;
                        private final ImageView c;

                        @Override // com.xunmeng.pinduoduo.amui.a.c
                        public void a() {
                            this.b.b(this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = imageView;
                        }
                    }).c("TopicFlyEmojiView");
                }
            }

            @Override // com.bumptech.glide.request.target.Target
            /* renamed from: c */
            public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e<? super Drawable> eVar) {
                imageView.setImageDrawable(drawable);
                TopicFlyEmojiView.this.addView(imageView);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(TopicFlyEmojiView.this.u(imageView)).with(TopicFlyEmojiView.this.v(imageView)).with(TopicFlyEmojiView.this.z(imageView)).with(TopicFlyEmojiView.this.w(imageView)).with(TopicFlyEmojiView.this.x(imageView)).with(TopicFlyEmojiView.this.y(imageView));
                animatorSet.start();
                animatorSet.addListener(new C08891());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(List list) {
        this.p.clear();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            arrayList.add(com.xunmeng.pinduoduo.rich.emoji.i.d(((String) V.next()).replace("[", com.pushsdk.a.d).replace("]", com.pushsdk.a.d)));
        }
        for (int i = 0; i < 6; i++) {
            this.p.addAll(arrayList);
        }
    }

    public void setData(final List<String> list) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list) { // from class: com.xunmeng.pinduoduo.social.topic.media_browser.a
            private final TopicFlyEmojiView b;
            private final List c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.e(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = list;
            }
        }).c("TopicFlyEmojiView");
    }

    public TopicFlyEmojiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.l = ScreenUtil.dip2px(28.0f);
        this.m = CommandConfig.VIDEO_DUMP;
        this.n = 1200;
        this.o = CommandConfig.VIDEO_DUMP;
        this.p = new ArrayList();
        this.q = new ArrayList<>();
    }

    private void r(Context context, String str, com.bumptech.glide.request.target.h<Drawable> hVar) {
        if (x.a(context)) {
            com.xunmeng.pinduoduo.social.common.util.e.c(context).load(str).centerCrop().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator u(View view) {
        double random = Math.random();
        double d = this.m;
        Double.isNaN(d);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "translationX", 0.0f, (float) ((d * random) / 4.0d));
        ofFloat.setDuration(1200L);
        ofFloat.setInterpolator(new CycleInterpolator(1.3f));
        return ofFloat;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t();
    }
}
