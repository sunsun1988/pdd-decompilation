package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.rich.EllipsizedTextView;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.entity.MallForwardReview;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.view.MallUpdateBriefView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class fr extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.n> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24020a;
    private static final boolean l = com.xunmeng.pinduoduo.timeline.b.ap.ar();
    private static final int m = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(94.0f);
    private final EllipsizedTextView n;
    private final RecyclerView o;
    private final MallUpdateBriefView p;
    private final com.xunmeng.pinduoduo.timeline.c.ak q;
    private final GridLayoutManager r;

    private void P(MallForwardReview mallForwardReview) {
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f24020a, false, 23716).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (mallForwardReview.getGoodsInfo() != null) {
            arrayList.add(mallForwardReview.getGoodsInfo());
        }
        this.p.a(arrayList, m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public void h(View view) {
        Moment moment;
        if (com.android.efix.d.c(new Object[]{view}, this, f24020a, false, 23717).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iD", "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.n) this.i).f22316a) != null && moment.getMallForwardReview() != null) {
            MallForwardReview mallForwardReview = moment.getMallForwardReview();
            if (!TextUtils.isEmpty(mallForwardReview.getReviewDetailUrl())) {
                RouterService.getInstance().builder(view.getContext(), mallForwardReview.getReviewDetailUrl()).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(8637959).click().track()).r();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void g(View view) {
        Moment moment;
        Moment.Goods goodsInfo;
        if (com.android.efix.d.c(new Object[]{view}, this, f24020a, false, 23718).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iE", "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.n) this.i).f22316a) != null && moment.getMallForwardReview() != null && (goodsInfo = moment.getMallForwardReview().getGoodsInfo()) != null && !TextUtils.isEmpty(goodsInfo.getGoodsLinkUrl())) {
            RouterService.getInstance().builder(view.getContext(), goodsInfo.getGoodsLinkUrl()).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(8074943).appendSafely("goods_id", goodsInfo.getGoodsId()).click().track()).r();
        }
    }

    private void s(MallForwardReview mallForwardReview) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f24020a, false, 23707).f1422a) {
            return;
        }
        Review.ReviewVideo reviewVideo = mallForwardReview.getReviewVideo();
        List<ReviewPicInfo> reviewPicInfoList = mallForwardReview.getReviewPicInfoList();
        this.n.setMaxWidth(m);
        EllipsizedTextView ellipsizedTextView = this.n;
        if (reviewVideo == null && com.xunmeng.pinduoduo.aop_defensor.l.u(reviewPicInfoList) <= 0) {
            i = 4;
        } else {
            i = 2;
        }
        ellipsizedTextView.setMaxLines(i);
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(mallForwardReview.getName())) {
            String e = com.xunmeng.pinduoduo.social.common.util.ar.e(mallForwardReview.getName(), 8);
            sb.append(e);
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(e), sb.length(), new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.d.a.c));
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mallForwardReview.getReviewTagList());
        while (V.hasNext()) {
            MallForwardReview.ReviewTag reviewTag = (MallForwardReview.ReviewTag) V.next();
            String text = reviewTag.getText();
            if (reviewTag.getTagType() == 2 && !TextUtils.isEmpty(text)) {
                sb.append("#");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)));
                sb.append("#");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), com.xunmeng.pinduoduo.rich.span.i.m().c(ScreenUtil.dip2px(2.0f)).f(ScreenUtil.dip2px(2.0f)).g(ScreenUtil.dip2px(2.0f)).i(ScreenUtil.dip2px(0.5f)).h(com.xunmeng.pinduoduo.social.common.d.a.b).j(text).k(ScreenUtil.dip2px(12.0f)).l(com.xunmeng.pinduoduo.social.common.d.a.b).m(false).a());
            }
        }
        sb.append("#");
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)));
        if (com.xunmeng.pinduoduo.social.topic.b.a.b(mallForwardReview.getTime(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000) > 180) {
            i2 = R.string.app_social_common_mall_forward_review_public_review;
        } else {
            i2 = R.string.app_social_common_mall_forward_review_recently_review;
        }
        String str = ImString.get(i2);
        sb.append(str);
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb.length(), new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.d.a.c));
        if (!TextUtils.isEmpty(mallForwardReview.getComment())) {
            sb.append(mallForwardReview.getComment());
        }
        d.d(sb.toString()).c().q(this.n);
    }

    private void t(MallForwardReview mallForwardReview) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f24020a, false, 23708).f1422a) {
            return;
        }
        Review.ReviewVideo reviewVideo = mallForwardReview.getReviewVideo();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(mallForwardReview.getReviewPicInfoList());
        if (reviewVideo != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = u + i;
        RecyclerView recyclerView = this.o;
        if (i3 <= 0) {
            i2 = 8;
        }
        recyclerView.setVisibility(i2);
        if (l) {
            if (i3 == 1) {
                this.r.setSpanCount(1);
            } else if (i3 == 2) {
                this.r.setSpanCount(2);
            } else {
                this.r.setSpanCount(3);
            }
        } else if (i3 == 1) {
            this.r.setSpanCount(1);
        } else if (i3 != 2 && i3 != 4) {
            this.r.setSpanCount(3);
        } else {
            this.r.setSpanCount(2);
        }
        this.q.a(mallForwardReview.getReviewVideo(), mallForwardReview.getReviewPicInfoList());
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.n nVar) {
        if (com.android.efix.d.c(new Object[]{nVar}, this, f24020a, false, 23692).f1422a) {
            return;
        }
        Moment moment = nVar.f22316a;
        if (moment != null && moment.getMallForwardReview() != null) {
            z(true);
            MallForwardReview mallForwardReview = moment.getMallForwardReview();
            s(mallForwardReview);
            t(mallForwardReview);
            P(mallForwardReview);
            return;
        }
        z(false);
    }

    public fr(View view) {
        super(view);
        EllipsizedTextView ellipsizedTextView = (EllipsizedTextView) view.findViewById(R.id.pdd_res_0x7f0917a9);
        this.n = ellipsizedTextView;
        ellipsizedTextView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fs
            private final fr b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09147d);
        this.o = recyclerView;
        com.xunmeng.pinduoduo.timeline.c.ak akVar = new com.xunmeng.pinduoduo.timeline.c.ak(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ft
            private final fr b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.h(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
        this.q = akVar;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 2);
        this.r = gridLayoutManager;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f)));
        recyclerView.setAdapter(akVar);
        MallUpdateBriefView mallUpdateBriefView = (MallUpdateBriefView) view.findViewById(R.id.pdd_res_0x7f09105c);
        this.p = mallUpdateBriefView;
        mallUpdateBriefView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fu
            private final fr b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.g(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }
}
