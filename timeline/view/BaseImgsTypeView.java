package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.os.Build;
import android.support.v4.util.Pair;
import android.support.v7.widget.GridLayoutManager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.util.bu;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseImgsTypeView extends FlexibleLinearLayout {

    /* renamed from: a  reason: collision with root package name */
    private float f24947a;
    private com.xunmeng.pinduoduo.arch.foundation.a.a<View> b;
    private float c;
    protected PDDRecyclerView o;
    protected GridLayoutManager p;
    protected com.xunmeng.pinduoduo.social.common.j.a q;
    protected int r;
    protected String s;

    public BaseImgsTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo x(List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    protected abstract com.xunmeng.pinduoduo.social.common.j.a getImgsAdapter();

    protected abstract boolean n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(View view) {
        com.xunmeng.pinduoduo.arch.foundation.a.a<View> aVar = this.b;
        if (aVar != null) {
            aVar.a(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AtomicReference<Float> t(Review review, int i) {
        Pair<Integer, Integer> d;
        final AtomicReference<Float> atomicReference = new AtomicReference<>(Float.valueOf(1.0f));
        final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.o.getLayoutParams();
        if (Build.VERSION.SDK_INT >= 17) {
            layoutParams.removeRule(9);
            layoutParams.removeRule(15);
            layoutParams.removeRule(14);
        }
        if (i == 1) {
            layoutParams.addRule(15);
            layoutParams.addRule(9);
            this.p.setSpanCount(1);
            layoutParams.width = ScreenUtil.dip2px(174.0f);
            if (bu.a(review.getReviewVideo())) {
                if (n()) {
                    d = com.xunmeng.pinduoduo.social.common.util.as.h(review.getReviewVideo().getWidth(), review.getReviewVideo().getHeight());
                } else {
                    d = com.xunmeng.pinduoduo.social.common.util.as.d(review.getReviewVideo().getWidth(), review.getReviewVideo().getHeight(), this.c);
                }
                if (d.first != null && d.second != null) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b(d.first);
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(d.second);
                    layoutParams.width = b;
                    atomicReference.set(Float.valueOf((b2 * 1.0f) / b));
                    review.getReviewVideo().setOverrideWidth(b);
                    review.getReviewVideo().setOverrideHeight(b2);
                }
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(review.getReviewPicInfos()).g(c.f25003a).h(d.f25016a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, layoutParams, atomicReference) { // from class: com.xunmeng.pinduoduo.timeline.view.e
                    private final BaseImgsTypeView b;
                    private final RelativeLayout.LayoutParams c;
                    private final AtomicReference d;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        this.b.w(this.c, this.d, (ReviewPicInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = layoutParams;
                        this.d = atomicReference;
                    }
                });
            }
        } else if (i != 2 && i != 4) {
            layoutParams.addRule(15);
            layoutParams.addRule(14);
            this.p.setSpanCount(3);
            int displayWidth = (ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(this.f24947a)) - ScreenUtil.dip2px(12.0f);
            layoutParams.width = displayWidth;
            v(review, (displayWidth - ScreenUtil.dip2px(8.0f)) / 3);
        } else {
            layoutParams.addRule(15);
            layoutParams.addRule(14);
            this.p.setSpanCount(2);
            int displayWidth2 = (ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px(this.f24947a)) - ScreenUtil.dip2px(12.0f);
            layoutParams.width = displayWidth2;
            v(review, (displayWidth2 - ScreenUtil.dip2px(4.0f)) >> 1);
        }
        this.o.setVisibility(0);
        this.o.setLayoutParams(layoutParams);
        return atomicReference;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u() {
        this.o.setVisibility(8);
    }

    public BaseImgsTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f24947a = 62.0f;
        this.c = 0.69f;
        f(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0574, (ViewGroup) this, true));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean y(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(View view) {
        this.o = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f09144d);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 2);
        this.p = gridLayoutManager;
        this.o.setLayoutManager(gridLayoutManager);
        this.q = getImgsAdapter();
        this.o.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f)));
        this.o.setAdapter(this.q);
        setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.a

            /* renamed from: a  reason: collision with root package name */
            private final BaseImgsTypeView f24970a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24970a.A(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24970a = this;
            }
        });
        this.o.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.b

            /* renamed from: a  reason: collision with root package name */
            private final BaseImgsTypeView f24988a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f24988a.z(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24988a = this;
            }
        });
    }

    protected void v(Review review, int i) {
        List<ReviewPicInfo> reviewPicInfos = review.getReviewPicInfos();
        if (bu.a(review.getReviewVideo())) {
            review.getReviewVideo().setOverrideWidth(i);
            review.getReviewVideo().setOverrideHeight(i);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(reviewPicInfos);
        while (V.hasNext()) {
            ReviewPicInfo reviewPicInfo = (ReviewPicInfo) V.next();
            if (reviewPicInfo != null) {
                reviewPicInfo.setOverrideWidth(i);
                reviewPicInfo.setOverrideHeight(i);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(RelativeLayout.LayoutParams layoutParams, AtomicReference atomicReference, ReviewPicInfo reviewPicInfo) {
        Pair<Integer, Integer> g;
        if (n()) {
            g = com.xunmeng.pinduoduo.social.common.util.as.h(reviewPicInfo.getWidth(), reviewPicInfo.getHeight());
        } else {
            g = com.xunmeng.pinduoduo.social.common.util.as.g(reviewPicInfo.getWidth(), reviewPicInfo.getHeight(), this.c);
        }
        if (g.first != null && g.second != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(g.first);
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(g.second);
            layoutParams.width = b;
            atomicReference.set(Float.valueOf((b2 * 1.0f) / b));
            reviewPicInfo.setOverrideWidth(b);
            reviewPicInfo.setOverrideHeight(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean z(View view, MotionEvent motionEvent) {
        if (view.getId() != 0 && motionEvent.getAction() == 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075q1\u0005\u0007%s", "0", Integer.valueOf(view.getId()));
            com.xunmeng.pinduoduo.arch.foundation.a.a<View> aVar = this.b;
            if (aVar != null) {
                aVar.a(view);
            }
        }
        return false;
    }

    public void setEmptyAreaClickConsumer(com.xunmeng.pinduoduo.arch.foundation.a.a<View> aVar) {
        this.b = aVar;
    }

    public void setMarginLeft(float f) {
        this.f24947a = f;
    }

    public void setRadioMaxWidth(float f) {
        this.c = f;
    }
}
