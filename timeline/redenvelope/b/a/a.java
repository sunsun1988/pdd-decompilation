package com.xunmeng.pinduoduo.timeline.redenvelope.b.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.support.constraint.ConstraintLayout;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.util.au;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.b.ai;
import com.xunmeng.pinduoduo.timeline.entity.PublishBroadcastModuleData;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.view.bn;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public PublishBroadcastModuleData f24442a;
    public boolean b;
    public boolean c;
    private final ConstraintLayout m;
    private final TextView n;
    private final BaseSocialFragment<?, ?, ?, ?> o;
    private ValueAnimator p;

    public void d() {
        this.b = false;
        this.m.setVisibility(8);
    }

    public void e() {
        this.b = true;
        this.m.setVisibility(0);
    }

    public void h() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.p = ofFloat;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.b.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f24444a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24444a.l(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24444a = this;
            }
        });
        this.p.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        });
        this.p.setDuration(300L);
        this.p.setInterpolator(new AccelerateDecelerateInterpolator());
    }

    public void f(boolean z) {
        boolean z2;
        if (this.b && z != (z2 = this.c)) {
            if (z2) {
                this.p.reverse();
            } else {
                this.p.start();
            }
            this.c = !this.c;
            k();
        }
    }

    public void g(boolean z) {
        this.c = z;
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        if (this.c) {
            layoutParams.width = ScreenUtil.dip2px(62.0f);
            this.m.setPadding(ScreenUtil.dip2px(23.0f), 0, ScreenUtil.dip2px(23.0f), 0);
            this.m.setLayoutParams(layoutParams);
            this.n.setAlpha(0.0f);
            this.n.setVisibility(8);
            return;
        }
        layoutParams.width = ScreenUtil.dip2px(118.0f);
        this.m.setPadding(ScreenUtil.dip2px(25.0f), 0, ScreenUtil.dip2px(25.0f), 0);
        this.m.setLayoutParams(layoutParams);
        this.n.setAlpha(1.0f);
        this.n.setVisibility(0);
    }

    public void i(PublishBroadcastModuleData publishBroadcastModuleData) {
        this.f24442a = publishBroadcastModuleData;
        g(this.c);
    }

    public void j() {
        EventTrackSafetyUtils.with(this.o).pageElSn(7022780).append("module_style", this.c).click().track();
    }

    public void k() {
        EventTrackSafetyUtils.with(this.o).pageElSn(7022780).append("module_style", this.c).impr().track();
    }

    public a(BaseSocialFragment<?, ?, ?, ?> baseSocialFragment, final View view) {
        this.o = baseSocialFragment;
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09074f);
        this.m = constraintLayout;
        TextView textView = (TextView) view.findViewById(R.id.tv_float_publish);
        this.n = textView;
        bn.a(constraintLayout, -1, ScreenUtil.dip2px(22.0f), 1191182336, ScreenUtil.dip2px(10.0f), 0, ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(9.0f));
        h();
        l.O(textView, ImString.getString((int) R.string.app_timeline_float_publish_text));
        constraintLayout.setOnClickListener(new q() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.b.a.a.1
            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                a.this.j();
                if (a.this.f24442a != null) {
                    ai.i(au.a(view.getContext()), a.this.f24442a.getUgcEntity(), 101);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                r.a(this, view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(ValueAnimator valueAnimator) {
        float d = p.d((Float) valueAnimator.getAnimatedValue());
        ViewGroup.LayoutParams layoutParams = this.m.getLayoutParams();
        float dip2px = (ScreenUtil.dip2px(56.0f) * d) + ScreenUtil.dip2px(62.0f);
        layoutParams.width = (int) dip2px;
        int i = 0;
        if (dip2px <= ScreenUtil.dip2px(66.0f)) {
            this.m.setPadding(ScreenUtil.dip2px(23.0f), 0, ScreenUtil.dip2px(23.0f), 0);
        } else {
            this.m.setPadding(ScreenUtil.dip2px(25.0f), 0, ScreenUtil.dip2px(25.0f), 0);
        }
        this.m.setLayoutParams(layoutParams);
        float max = Math.max((d * 3.0f) - 2.0f, 0.0f);
        this.n.setAlpha(max);
        TextView textView = this.n;
        if (max <= 0.0f) {
            i = 8;
        }
        textView.setVisibility(i);
    }
}
