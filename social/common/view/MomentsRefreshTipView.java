package com.xunmeng.pinduoduo.social.common.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.NewTimelineInfo;
import com.xunmeng.pinduoduo.social.common.util.bz;
import com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MomentsRefreshTipView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    public static final long f22158a = com.xunmeng.pinduoduo.basekit.commonutil.b.f(Configuration.getInstance().getConfiguration("timeline.refresh_duration_time", "4000"), 4000);
    private PddHandler j;
    private ObjectAnimator k;
    private ObjectAnimator l;
    private AvatarListLayoutV2 m;
    private ImageView n;
    private TextView o;
    private NewTimelineInfo p;
    private int q;
    private bz r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends AnimatorListenerAdapter {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            MomentsRefreshTipView.this.u();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            MomentsRefreshTipView.this.u();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007518", "0");
            MomentsRefreshTipView.this.setVisibility(0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007519", "0");
            MomentsRefreshTipView.this.p = null;
            if (AbTest.instance().isFlowControl("app_timeline_enable_check_viewState_6340", true)) {
                if (MomentsRefreshTipView.this.j != null && android.support.v4.view.u.ai(MomentsRefreshTipView.this)) {
                    MomentsRefreshTipView.this.j.postDelayed("MomentsRefreshTipView#onAnimationEndV2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.common.view.o

                        /* renamed from: a  reason: collision with root package name */
                        private final MomentsRefreshTipView.AnonymousClass1 f22192a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f22192a.c();
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22192a = this;
                        }
                    }, MomentsRefreshTipView.f22158a);
                }
            } else if (MomentsRefreshTipView.this.j != null) {
                MomentsRefreshTipView.this.j.postDelayed("MomentsRefreshTipView#onAnimationEnd", new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.common.view.p

                    /* renamed from: a  reason: collision with root package name */
                    private final MomentsRefreshTipView.AnonymousClass1 f22193a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f22193a.b();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22193a = this;
                    }
                }, MomentsRefreshTipView.f22158a);
            }
        }
    }

    private boolean t(NewTimelineInfo newTimelineInfo) {
        List<String> avatarList;
        boolean z;
        boolean z2;
        int i = 0;
        if (newTimelineInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751r", "0");
            return false;
        } else if (this.o == null || this.m == null || this.n == null) {
            return false;
        } else {
            String redEnvelopeText = newTimelineInfo.getRedEnvelopeText();
            List<String> redEnvelopeAvatarList = newTimelineInfo.getRedEnvelopeAvatarList();
            if (!TextUtils.isEmpty(redEnvelopeText) && !redEnvelopeAvatarList.isEmpty()) {
                avatarList = redEnvelopeAvatarList;
                z = true;
            } else {
                redEnvelopeText = newTimelineInfo.getNewsText();
                avatarList = newTimelineInfo.getAvatarList();
                z = false;
            }
            PLog.logI("MomentsRefreshTipView", "checkDataAndUpdateView style is " + newTimelineInfo.getNewsStyle() + ", envelopeAvatarList is " + redEnvelopeAvatarList + ", NewText is " + newTimelineInfo.getNewsText() + ", avatarList is " + newTimelineInfo.getAvatarList(), "0");
            if (3 == newTimelineInfo.getNewsStyle()) {
                z2 = TextUtils.isEmpty(redEnvelopeText);
            } else if (!TextUtils.isEmpty(redEnvelopeText) && !avatarList.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751D", "0");
                return false;
            }
            ImageView imageView = this.n;
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, redEnvelopeText);
            this.m.setImages(avatarList);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void u() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751E", "0");
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).f(n.b);
    }

    public boolean b() {
        boolean t = t(this.p);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751a\u0005\u0007%s", "0", Boolean.valueOf(t));
        return t;
    }

    public void c() {
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator == null) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751b\u0005\u0007%s", "0", Boolean.valueOf(objectAnimator.isRunning()));
        if (this.k.isRunning()) {
            return;
        }
        NewTimelineInfo newTimelineInfo = this.p;
        if (newTimelineInfo != null && 3 != newTimelineInfo.getNewsStyle()) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(2370642).appendSafely("avatar_size", (Object) Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.p.getAvatarList()))).appendSafely("news_count", (Object) Integer.valueOf(this.p.getNewsCount())).impr().track();
        }
        this.k.start();
    }

    public void e() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000751F", "0");
        setTimelineInfo(null);
        PddHandler pddHandler = this.j;
        if (pddHandler != null) {
            pddHandler.removeCallbacksAndMessages(null);
        }
        ObjectAnimator objectAnimator = this.k;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            this.k.cancel();
        }
        ObjectAnimator objectAnimator2 = this.l;
        if (objectAnimator2 != null && objectAnimator2.isRunning()) {
            this.l.cancel();
        }
    }

    public MomentsRefreshTipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.q = ScreenUtil.dip2px(38.0f);
    }

    public MomentsRefreshTipView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = ScreenUtil.dip2px(38.0f);
    }

    private void s() {
        this.m = (AvatarListLayoutV2) findViewById(R.id.pdd_res_0x7f09134d);
        this.o = (TextView) findViewById(R.id.pdd_res_0x7f091ad0);
        this.n = (ImageView) findViewById(R.id.pdd_res_0x7f090bc5);
        this.j = ThreadPool.getInstance().newMainHandler(ThreadBiz.PXQ);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this, "translationY", -this.q, 0.0f).setDuration(317L);
        this.k = duration;
        duration.setInterpolator(new DecelerateInterpolator());
        this.k.addListener(new AnonymousClass1());
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this, "translationY", 0.0f, -this.q).setDuration(317L);
        this.l = duration2;
        duration2.setInterpolator(new DecelerateInterpolator());
        this.l.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.social.common.view.MomentsRefreshTipView.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000751t", "0");
                MomentsRefreshTipView.this.d();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007517", "0");
                if (MomentsRefreshTipView.this.r != null) {
                    MomentsRefreshTipView.this.r.e();
                }
            }
        });
    }

    public void d() {
        e();
        setVisibility(8);
        bz bzVar = this.r;
        if (bzVar != null) {
            bzVar.g();
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        s();
    }

    public void setController(bz bzVar) {
        this.r = bzVar;
    }

    public void setRefreshViewHeight(int i) {
        this.q = i;
    }

    public void setTimelineInfo(NewTimelineInfo newTimelineInfo) {
        this.p = newTimelineInfo;
    }

    public int getRefreshViewHeight() {
        return this.q;
    }
}
