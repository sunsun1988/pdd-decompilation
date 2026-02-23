package com.xunmeng.pinduoduo.timeline.view.template;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.ae;
import com.xunmeng.pinduoduo.social.common.util.ap;
import com.xunmeng.pinduoduo.social.common.view.template.ImgsTypeView;
import com.xunmeng.pinduoduo.timeline.c.v;
import com.xunmeng.pinduoduo.util.aa;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsImgsTypeView extends ImgsTypeView {
    private Moment C;

    private void D() {
        Moment moment = this.C;
        if (moment == null) {
            return;
        }
        Review review = moment.getReview();
        int i = 0;
        if (review != null) {
            i = review.getShowCount();
        }
        u();
        if (i <= 0) {
            return;
        }
        AtomicReference<Float> t = t(review, i);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "moment", this.C);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ratio", t.get());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "moment_review", review);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "track_mark", this.s);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "photo_browser_nav_type", Integer.valueOf(this.r));
        this.q.i(hashMap);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(View view) {
        if (this.f22211a && !TextUtils.isEmpty(this.d) && !aa.a()) {
            Map<String, String> map = null;
            if (this.e != null && this.e.clickTrackRequired()) {
                map = j().pageElSn(this.e.getPageElSn()).append(ae.e(this.e.getParams())).click().track();
            }
            RouterService.getInstance().go(getContext(), this.d, map);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.view.BaseImgsTypeView
    protected com.xunmeng.pinduoduo.social.common.j.a getImgsAdapter() {
        return new v();
    }

    public void m(UniversalDetailConDef universalDetailConDef, Moment moment) {
        if (universalDetailConDef != null && moment != null) {
            this.C = moment;
            Review review = moment.getReview();
            if (review == null) {
                review = new Review();
            }
            moment.setReview(h(review, moment.getDefaultReviewId(), universalDetailConDef));
            super.g(universalDetailConDef);
            return;
        }
        i();
        setVisibility(8);
    }

    @Override // com.xunmeng.pinduoduo.timeline.view.BaseImgsTypeView
    protected boolean n() {
        return ap.b(this.C);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.ImgsTypeView, com.xunmeng.pinduoduo.timeline.view.BaseImgsTypeView
    protected void f(View view) {
        super.f(view);
        setEmptyAreaClickConsumer(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.view.template.h
            private final MomentsImgsTypeView b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.B((View) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.ImgsTypeView
    protected EventTrackSafetyUtils.Builder j() {
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(getContext());
        if (this.C != null) {
            return com.xunmeng.pinduoduo.social.common.util.h.c(getContext(), this.C);
        }
        return with;
    }

    public MomentsImgsTypeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.template.ImgsTypeView
    protected void k() {
        D();
    }
}
