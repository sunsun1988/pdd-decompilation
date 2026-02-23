package com.xunmeng.pinduoduo.social.mall.a.b;

import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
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
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends com.xunmeng.pinduoduo.social.mall.base.a.a.c<com.xunmeng.pinduoduo.social.mall.a.c.c> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22270a;
    private static final int h = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(44.0f);
    private float A;
    private float B;
    private final EllipsizedTextView i;
    private final RecyclerView j;
    private final MallUpdateBriefView x;
    private final com.xunmeng.pinduoduo.social.mall.a.b.a.g y;
    private final GridLayoutManager z;

    private void D(MallForwardReview mallForwardReview) {
        int i;
        int i2;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f22270a, false, 14167).f1422a) {
            return;
        }
        Review.ReviewVideo reviewVideo = mallForwardReview.getReviewVideo();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(mallForwardReview.getReviewPicInfoList());
        if (reviewVideo != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i4 = u + i;
        RecyclerView recyclerView = this.j;
        if (i4 <= 0) {
            i3 = 8;
        }
        recyclerView.setVisibility(i3);
        GridLayoutManager gridLayoutManager = this.z;
        if (i4 > 1) {
            i2 = 3;
        } else {
            i2 = 2;
        }
        gridLayoutManager.setSpanCount(i2);
        this.y.a(mallForwardReview.getReviewVideo(), mallForwardReview.getReviewPicInfoList());
    }

    private void E(MallForwardReview mallForwardReview) {
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f22270a, false, 14172).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (mallForwardReview.getGoodsInfo() != null) {
            arrayList.add(mallForwardReview.getGoodsInfo());
        }
        this.x.a(arrayList, h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F */
    public void f(View view) {
        Moment.Goods goodsInfo;
        if (!com.android.efix.d.c(new Object[]{view}, this, f22270a, false, 14174).f1422a && this.s != null && this.s.getMallForwardReview() != null && (goodsInfo = this.s.getMallForwardReview().getGoodsInfo()) != null && !TextUtils.isEmpty(goodsInfo.getGoodsLinkUrl())) {
            RouterService.getInstance().builder(view.getContext(), goodsInfo.getGoodsLinkUrl()).t(com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8542271).appendSafely("goods_id", goodsInfo.getGoodsId()).click().track()).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G */
    public void g(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f22270a, false, 14175).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752r", "0");
        if (this.s != null && this.s.getMallForwardReview() != null) {
            MallForwardReview mallForwardReview = this.s.getMallForwardReview();
            if (!TextUtils.isEmpty(mallForwardReview.getReviewDetailUrl())) {
                RouterService.getInstance().builder(view.getContext(), mallForwardReview.getReviewDetailUrl()).t(com.xunmeng.pinduoduo.social.mall.c.c.b(view.getContext(), this.s, this.o).pageElSn(8636596).click().track()).r();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.a.c, com.xunmeng.pinduoduo.social.mall.base.a.a.a
    /* renamed from: b */
    public void d(com.xunmeng.pinduoduo.social.mall.a.c.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, this, f22270a, false, 14153).f1422a) {
            return;
        }
        super.d(cVar);
        MallForwardReview mallForwardReview = cVar.f22280a;
        C(mallForwardReview);
        D(mallForwardReview);
        E(mallForwardReview);
    }

    private void C(MallForwardReview mallForwardReview) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{mallForwardReview}, this, f22270a, false, 14156).f1422a) {
            return;
        }
        Review.ReviewVideo reviewVideo = mallForwardReview.getReviewVideo();
        List<ReviewPicInfo> reviewPicInfoList = mallForwardReview.getReviewPicInfoList();
        this.i.setMaxWidth(h);
        EllipsizedTextView ellipsizedTextView = this.i;
        if (reviewVideo == null && com.xunmeng.pinduoduo.aop_defensor.l.u(reviewPicInfoList) <= 0) {
            i = 4;
        } else {
            i = 2;
        }
        ellipsizedTextView.setMaxLines(i);
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(mallForwardReview.getAvatar())) {
            sb.append("#");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.rich.span.a(this.i, Collections.singletonList(mallForwardReview.getAvatar()), ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(20.0f), 0, new CircleAvatarTransform(this.itemView.getContext(), ScreenUtil.dip2px(0.5f), this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060205), ScreenUtil.dip2px(1.0f), -1)));
            sb.append("#");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(4.0f)));
        }
        if (!TextUtils.isEmpty(mallForwardReview.getName())) {
            String e = com.xunmeng.pinduoduo.social.common.util.ar.e(mallForwardReview.getName(), 8);
            sb.append(e);
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(e), sb.length(), new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.d.a.e));
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(mallForwardReview.getReviewTagList());
        while (V.hasNext()) {
            MallForwardReview.ReviewTag reviewTag = (MallForwardReview.ReviewTag) V.next();
            String text = reviewTag.getText();
            if (reviewTag.getTagType() == 2 && !TextUtils.isEmpty(text)) {
                sb.append("#");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(4.0f)));
                sb.append("#");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), com.xunmeng.pinduoduo.rich.span.i.m().c(ScreenUtil.dip2px(2.0f)).f(ScreenUtil.dip2px(2.0f)).g(ScreenUtil.dip2px(2.0f)).i(ScreenUtil.dip2px(0.5f)).h(com.xunmeng.pinduoduo.social.common.d.a.b).j(text).k(ScreenUtil.dip2px(12.0f)).l(com.xunmeng.pinduoduo.social.common.d.a.b).m(false).a());
            }
        }
        sb.append("#");
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(4.0f)));
        if (com.xunmeng.pinduoduo.social.topic.b.a.b(mallForwardReview.getTime(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000) > 180) {
            i2 = R.string.app_social_common_mall_forward_review_public_review;
        } else {
            i2 = R.string.app_social_common_mall_forward_review_recently_review;
        }
        String str = ImString.get(i2);
        sb.append(str);
        d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb.length(), new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.d.a.e));
        if (!TextUtils.isEmpty(mallForwardReview.getComment())) {
            sb.append(mallForwardReview.getComment());
        }
        d.d(sb.toString()).c().q(this.i);
    }

    public k(View view, RecyclerView recyclerView) {
        super(view, recyclerView);
        this.i = (EllipsizedTextView) view.findViewById(R.id.pdd_res_0x7f0917a9);
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09147d);
        this.j = recyclerView2;
        com.xunmeng.pinduoduo.social.mall.a.b.a.g gVar = new com.xunmeng.pinduoduo.social.mall.a.b.a.g();
        this.y = gVar;
        GridLayoutManager gridLayoutManager = new GridLayoutManager(view.getContext(), 2);
        this.z = gridLayoutManager;
        recyclerView2.setLayoutManager(gridLayoutManager);
        recyclerView2.addItemDecoration(new com.xunmeng.pinduoduo.widget.f(ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(3.0f)));
        recyclerView2.setAdapter(gVar);
        MallUpdateBriefView mallUpdateBriefView = (MallUpdateBriefView) view.findViewById(R.id.pdd_res_0x7f09105c);
        this.x = mallUpdateBriefView;
        mallUpdateBriefView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.l
            private final k b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(view2);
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
        ((FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a2)).setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.m
            private final k b;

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
        recyclerView2.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.b.n

            /* renamed from: a  reason: collision with root package name */
            private final k f22271a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f22271a.e(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22271a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.A = motionEvent.getX();
            this.B = motionEvent.getY();
            return false;
        } else if (motionEvent.getAction() == 1 && view.getId() != 0 && Math.abs(this.A - motionEvent.getX()) <= 5.0f && Math.abs(this.B - motionEvent.getY()) <= 5.0f) {
            g(view);
            return false;
        } else {
            return false;
        }
    }
}
