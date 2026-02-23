package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.util.Pair;
import android.support.v7.widget.GridLayoutManager;
import android.view.View;
import android.widget.FrameLayout;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class dt extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.j> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23975a;
    private final com.xunmeng.pinduoduo.timeline.c.v m;
    private final GridLayoutManager n;
    private final PDDRecyclerView o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo h(List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    private void p() {
        if (com.android.efix.d.c(new Object[0], this, f23975a, false, 17026).f1422a) {
            return;
        }
        this.o.setVisibility(8);
    }

    private void q(Review review, int i) {
        Review.ReviewVideo reviewVideo;
        if (com.android.efix.d.c(new Object[]{review, new Integer(i)}, this, f23975a, false, 23661).f1422a) {
            return;
        }
        List<ReviewPicInfo> reviewPicInfos = review.getReviewPicInfos();
        if (com.xunmeng.pinduoduo.social.common.util.bu.a(review.getReviewVideo()) && (reviewVideo = review.getReviewVideo()) != null) {
            reviewVideo.setOverrideWidth(i);
            reviewVideo.setOverrideHeight(i);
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

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.j jVar) {
        Moment moment;
        Review review;
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{jVar}, this, f23975a, false, 23660).f1422a || (moment = jVar.f22316a) == null || (review = moment.getReview()) == null) {
            return;
        }
        p();
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(du.f23976a).j(-1));
        if (b > 0) {
            final FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.o.getLayoutParams();
            final AtomicReference atomicReference = new AtomicReference(Float.valueOf(1.0f));
            if (b == 1) {
                this.n.setSpanCount(1);
                layoutParams.width = ScreenUtil.dip2px(174.0f);
                if (com.xunmeng.pinduoduo.social.common.util.bu.a(review.getReviewVideo())) {
                    Review.ReviewVideo reviewVideo = review.getReviewVideo();
                    if (reviewVideo != null) {
                        i = reviewVideo.getWidth();
                    } else {
                        i = 0;
                    }
                    if (reviewVideo != null) {
                        i2 = reviewVideo.getHeight();
                    } else {
                        i2 = 0;
                    }
                    Pair<Integer, Integer> c = com.xunmeng.pinduoduo.social.common.util.as.c(i, i2);
                    if (c.first != null && c.second != null) {
                        int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(c.first);
                        int b3 = com.xunmeng.pinduoduo.aop_defensor.p.b(c.second);
                        layoutParams.width = b2;
                        atomicReference.set(Float.valueOf((b3 * 1.0f) / b2));
                        review.getReviewVideo().setOverrideWidth(b2);
                        review.getReviewVideo().setOverrideHeight(b3);
                    }
                } else {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(review.getReviewPicInfos()).g(dv.f23977a).h(dw.f23978a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(layoutParams, atomicReference) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dx
                        private final FrameLayout.LayoutParams b;
                        private final AtomicReference c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            dt.g(this.b, this.c, (ReviewPicInfo) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = layoutParams;
                            this.c = atomicReference;
                        }
                    });
                }
            } else if (b != 2 && b != 4) {
                this.n.setSpanCount(3);
                int displayWidth = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(62.0f)) - ScreenUtil.dip2px(12.0f);
                layoutParams.width = displayWidth;
                q(review, (displayWidth - ScreenUtil.dip2px(8.0f)) / 3);
            } else {
                this.n.setSpanCount(2);
                layoutParams.width = (ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(62.0f)) - ScreenUtil.dip2px(12.0f);
                q(review, (layoutParams.width - ScreenUtil.dip2px(4.0f)) >> 1);
            }
            this.o.setVisibility(0);
            this.o.setLayoutParams(layoutParams);
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "moment", moment);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ratio", atomicReference.get());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "moment_review", review);
            this.m.i(hashMap);
        }
    }

    public dt(View view) {
        super(view);
        com.xunmeng.pinduoduo.timeline.c.v vVar = new com.xunmeng.pinduoduo.timeline.c.v();
        this.m = vVar;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 2);
        this.n = gridLayoutManager;
        PDDRecyclerView pDDRecyclerView = (PDDRecyclerView) view.findViewById(R.id.pdd_res_0x7f091452);
        this.o = pDDRecyclerView;
        if (pDDRecyclerView != null) {
            pDDRecyclerView.setLayoutManager(gridLayoutManager);
            pDDRecyclerView.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f)));
            pDDRecyclerView.setAdapter(vVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(FrameLayout.LayoutParams layoutParams, AtomicReference atomicReference, ReviewPicInfo reviewPicInfo) {
        Pair<Integer, Integer> f = com.xunmeng.pinduoduo.social.common.util.as.f(reviewPicInfo.getWidth(), reviewPicInfo.getHeight());
        if (f.first != null && f.second != null) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b(f.first);
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b(f.second);
            layoutParams.width = b;
            atomicReference.set(Float.valueOf((b2 * 1.0f) / b));
            reviewPicInfo.setOverrideWidth(b);
            reviewPicInfo.setOverrideHeight(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean l(List list) {
        return !list.isEmpty();
    }
}
