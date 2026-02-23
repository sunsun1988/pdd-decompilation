package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallFeedVideo;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ga extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.q> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24025a;
    private static final boolean h = com.xunmeng.pinduoduo.timeline.b.ap.aH();
    private final RoundedImageView l;

    private void m() {
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, f24025a, false, 23722).f1422a) {
            return;
        }
        String str = com.pushsdk.a.d;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iW", "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.q) this.i).f22316a) != null && !TextUtils.isEmpty(moment.getRouteUrl())) {
            String routeUrl = moment.getRouteUrl();
            MallFeedVideo mallFeedVideo = moment.getMallFeedVideo();
            if (mallFeedVideo != null) {
                str = mallFeedVideo.getFeedId();
            }
            MallUpdateInfo mallUpdateInfo = moment.getMallUpdateInfo();
            StringBuilder sb = new StringBuilder();
            if (mallUpdateInfo != null && !mallUpdateInfo.getGoodsList().isEmpty()) {
                List<Moment.Goods> goodsList = mallUpdateInfo.getGoodsList();
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList); i++) {
                    Moment.Goods goods = (Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, i);
                    if (i != 0) {
                        sb.append(",");
                    }
                    sb.append(goods.getGoodsId());
                }
            }
            RouterService.getInstance().builder(this.itemView.getContext(), routeUrl).t(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).append("feed_id", str).append("goods_list", sb.toString()).pageElSn(8591744).click().track()).r();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.q qVar) {
        if (com.android.efix.d.c(new Object[]{qVar}, this, f24025a, false, 23701).f1422a) {
            return;
        }
        Moment moment = qVar.f22316a;
        if (moment != null && moment.getMallFeedVideo() != null) {
            z(true);
            MallFeedVideo mallFeedVideo = moment.getMallFeedVideo();
            Pair<Integer, Integer> c = com.xunmeng.pinduoduo.social.common.util.as.c(mallFeedVideo.getCoverImageWidth(), mallFeedVideo.getCoverImageHeight());
            if (c.first != null && c.second != null) {
                ViewGroup.LayoutParams layoutParams = this.l.getLayoutParams();
                layoutParams.width = com.xunmeng.pinduoduo.aop_defensor.p.b(c.first);
                layoutParams.height = com.xunmeng.pinduoduo.aop_defensor.p.b(c.second);
                this.l.setLayoutParams(layoutParams);
                if (h) {
                    com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(mallFeedVideo.getCoverImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).decodeDesiredSize(com.xunmeng.pinduoduo.aop_defensor.p.b(c.first), com.xunmeng.pinduoduo.aop_defensor.p.b(c.second)).centerCrop().into(this.l);
                    return;
                } else {
                    com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(mallFeedVideo.getCoverImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).centerCrop().into(this.l);
                    return;
                }
            }
            return;
        }
        z(false);
    }

    public ga(View view) {
        super(view);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091399);
        this.l = roundedImageView;
        roundedImageView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gb
            private final ga b;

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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        m();
    }
}
