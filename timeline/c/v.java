package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.j.a;
import com.xunmeng.pinduoduo.social.common.media_browser.gv;
import com.xunmeng.pinduoduo.ui.widget.RatioImageView;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class v extends com.xunmeng.pinduoduo.social.common.j.a {
    private Moment E;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public class a extends a.C0879a {
        a(View view) {
            super(view);
            boolean z;
            float f;
            RatioImageView ratioImageView = (RatioImageView) view.findViewById(R.id.pdd_res_0x7f090b93);
            if (ratioImageView != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ratioImageView.getLayoutParams();
                if (v.this.b != null && !v.this.b.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    f = 44.0f;
                } else {
                    f = 50.0f;
                }
                layoutParams.width = ScreenUtil.dip2px(f);
                layoutParams.height = ScreenUtil.dip2px(z ? 44.0f : 50.0f);
                ratioImageView.setLayoutParams(layoutParams);
            }
        }

        @Override // com.xunmeng.pinduoduo.social.common.j.a.C0879a
        public void c(List<ReviewPicInfo> list, int i) {
            super.c(list, i);
        }
    }

    private void G(Context context, int i) {
        H(context, i, false);
    }

    private void F(Context context, int i) {
        UniversalTemplateTrackInfo d;
        String str;
        String str2;
        ReviewPicInfo n = n(this.f21830a, this.b, i);
        if (n == null || 8 == n.getJumpType()) {
            return;
        }
        String linkUrl = n.getLinkUrl();
        if (!TextUtils.isEmpty(linkUrl)) {
            EventTrackSafetyUtils.Builder click = com.xunmeng.pinduoduo.social.common.util.h.g(context, this.E).pageElSn(2413097).click();
            if (com.xunmeng.pinduoduo.social.common.util.ap.b(this.E)) {
                EventTrackSafetyUtils.Builder append = com.xunmeng.pinduoduo.social.common.util.h.g(context, this.E).pageElSn(3715997).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E.getAdsConfig()).h(ad.f23031a).j(com.pushsdk.a.d));
                if (!TextUtils.isEmpty(n.getGoodsId())) {
                    str = n.getGoodsId();
                } else {
                    str = com.pushsdk.a.d;
                }
                EventTrackSafetyUtils.Builder append2 = append.append("goods_id", str);
                if (!TextUtils.isEmpty(n.getMallId())) {
                    str2 = n.getMallId();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                click = append2.append("mall_id", str2).append("pic_position", i + 1).click();
            } else {
                JsonObject trackInfo = n.getTrackInfo();
                if (trackInfo != null && (d = com.xunmeng.pinduoduo.social.common.util.ae.d(trackInfo)) != null && d.clickTrackRequired()) {
                    click = com.xunmeng.pinduoduo.social.common.util.h.c(context, this.E).pageElSn(d.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(d.getParams())).click();
                }
            }
            if (com.xunmeng.pinduoduo.timeline.b.al.a(this.E)) {
                String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E).h(ae.f23032a).h(af.f23033a).j(com.pushsdk.a.d);
                if (!TextUtils.isEmpty(str3)) {
                    RouterService.getInstance().go(context, str3, click.track());
                    return;
                }
                return;
            }
            RouterService.getInstance().go(context, linkUrl, click.track());
            return;
        }
        G(context, i);
    }

    private void H(Context context, int i, boolean z) {
        int i2;
        String str;
        PLog.logI("MomentImageAdapter", "jumpBrowser position = " + i + ", byVideo = " + z, "0");
        final EventTrackSafetyUtils.Builder c = com.xunmeng.pinduoduo.social.common.util.h.c(context, this.E);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E).h(ag.f23034a).j(-1));
        if (501 != b && 502 != b) {
            if (503 == b) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E).h(ah.f23035a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(c) { // from class: com.xunmeng.pinduoduo.timeline.c.ai
                    private final EventTrackSafetyUtils.Builder b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        v.B(this.b, (MallUpdateInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = c;
                    }
                });
                if (z) {
                    i2 = 8211391;
                } else {
                    i2 = 8074942;
                }
            } else {
                i2 = 2830986;
            }
        } else {
            i2 = 2413097;
        }
        EventTrackSafetyUtils.Builder pageElSn = c.pageElSn(i2);
        if (!TextUtils.isEmpty(this.f)) {
            str = this.f;
        } else {
            str = com.pushsdk.a.d;
        }
        pageElSn.append("track_mark", str).append("review_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(aj.f23036a).j(-1)).append("review_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.e).h(y.f23081a).j(com.pushsdk.a.d));
        Map<String, String> track = c.click().track();
        if (com.xunmeng.pinduoduo.timeline.b.al.a(this.E)) {
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E).h(z.f23082a).h(aa.f23028a).j(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str2)) {
                RouterService.getInstance().go(context, str2, track);
                return;
            }
        }
        gv.a.L().ah(false).R(i).T(false).Q(this.e).ai(this.E.getGoods()).O(com.xunmeng.pinduoduo.social.common.util.w.b(this.h)).S(track).M("pxq_media_browser").aj(this.E).ak().f(context);
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    public void i(Map<String, Object> map) {
        Moment moment;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "moment");
        if (h instanceof Moment) {
            moment = (Moment) h;
        } else {
            moment = null;
        }
        this.E = moment;
        super.i(map);
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    protected a.C0879a p(ViewGroup viewGroup) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066f, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void B(EventTrackSafetyUtils.Builder builder, MallUpdateInfo mallUpdateInfo) {
        List<Moment.Goods> goodsList = mallUpdateInfo.getGoodsList();
        if (goodsList != null && !goodsList.isEmpty()) {
            builder.appendSafely("goods_id", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Moment.Goods) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsList, 0)).h(ab.f23029a).j(null));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    protected boolean o(Review.ReviewVideo reviewVideo) {
        return com.xunmeng.pinduoduo.social.common.util.bu.a(reviewVideo);
    }

    @Override // com.xunmeng.pinduoduo.social.common.j.a
    protected void q(int i, View view) {
        UniversalTemplateTrackInfo d;
        String str;
        String str2;
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.E != null) {
            if (i == 0) {
                if (this.f21830a) {
                    if (this.d == null || 8 == this.d.getJumpType()) {
                        return;
                    }
                    String linkUrl = this.d.getLinkUrl();
                    if (!TextUtils.isEmpty(linkUrl)) {
                        EventTrackSafetyUtils.Builder click = com.xunmeng.pinduoduo.social.common.util.h.g(view.getContext(), this.E).pageElSn(2413097).click();
                        if (com.xunmeng.pinduoduo.social.common.util.ap.b(this.E)) {
                            EventTrackSafetyUtils.Builder append = com.xunmeng.pinduoduo.social.common.util.h.g(view.getContext(), this.E).pageElSn(3715997).append("ad", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E.getAdsConfig()).h(w.f23079a).j(com.pushsdk.a.d));
                            if (!TextUtils.isEmpty(this.d.getGoodsId())) {
                                str = this.d.getGoodsId();
                            } else {
                                str = com.pushsdk.a.d;
                            }
                            EventTrackSafetyUtils.Builder append2 = append.append("goods_id", str);
                            if (!TextUtils.isEmpty(this.d.getMallId())) {
                                str2 = this.d.getMallId();
                            } else {
                                str2 = com.pushsdk.a.d;
                            }
                            click = append2.append("mall_id", str2).append("pic_position", 1).click();
                        } else {
                            JsonObject trackInfo = this.d.getTrackInfo();
                            if (trackInfo != null && (d = com.xunmeng.pinduoduo.social.common.util.ae.d(trackInfo)) != null) {
                                click = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.E).pageElSn(d.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(d.getParams())).click();
                            }
                        }
                        if (com.xunmeng.pinduoduo.timeline.b.al.a(this.E)) {
                            String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.E).h(x.f23080a).h(ac.f23030a).j(com.pushsdk.a.d);
                            if (!TextUtils.isEmpty(str3)) {
                                RouterService.getInstance().go(view.getContext(), str3, click.track());
                                return;
                            }
                            return;
                        }
                        RouterService.getInstance().go(view.getContext(), linkUrl, click.track());
                        return;
                    }
                    H(view.getContext(), i, true);
                    return;
                }
                F(view.getContext(), i);
                return;
            }
            F(view.getContext(), i);
        }
    }
}
