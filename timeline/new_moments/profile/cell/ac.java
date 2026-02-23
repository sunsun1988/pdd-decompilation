package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.GoodsEntity;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.view.GoodsCardContainerLayout;
import com.xunmeng.pinduoduo.timeline.view.GoodsCardView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ac extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.j> {
    private final TextView h;
    private final ImageView l;
    private final TextView m;
    private final GoodsCardContainerLayout n;
    private MomentsUserProfileInfo o;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.j jVar) {
        MomentsUserProfileInfo momentsUserProfileInfo = jVar.b;
        this.o = momentsUserProfileInfo;
        if (momentsUserProfileInfo != null) {
            String couponIconUrl = momentsUserProfileInfo.getTopRecGoodsModule().getCouponIconUrl();
            GlideUtils.Builder with = GlideUtils.with(this.itemView.getContext());
            if (TextUtils.isEmpty(couponIconUrl)) {
                couponIconUrl = p();
            }
            with.load(couponIconUrl).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.l);
            if (this.h != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, this.o.getTopRecGoodsModule().getTitle());
                this.h.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ad
                    private final ac b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.g(view);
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
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                    }
                });
            }
            if (this.m != null) {
                String btnText = this.o.getTopRecGoodsModule().getBtnText();
                TextView textView = this.m;
                if (TextUtils.isEmpty(btnText)) {
                    btnText = ImString.getString((int) R.string.app_timeline_profile_goods_coupon);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, btnText);
                this.m.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ae
                    private final ac b;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.f(view);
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
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                    }
                });
            }
            if (this.n != null) {
                this.n.b(this.o.getTopRecGoodsModule().getGoodsList(), new GoodsCardView.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ac.1
                    @Override // com.xunmeng.pinduoduo.timeline.view.GoodsCardView.a
                    public void c(GoodsEntity goodsEntity) {
                        NewEventTrackerUtils.with(ac.this.itemView.getContext()).pageElSn(7790458).click().track();
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.view.GoodsCardView.a
                    public void d(String str) {
                        if (!TextUtils.isEmpty(str)) {
                            RouterService.getInstance().builder(ac.this.itemView.getContext(), str).r();
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(7790459).click().track();
        RouterService.getInstance().builder(this.itemView.getContext(), this.o.getTopRecGoodsModule().getJumpUrl()).r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(7790459).click().track();
        RouterService.getInstance().builder(this.itemView.getContext(), this.o.getTopRecGoodsModule().getJumpUrl()).r();
    }

    public ac(View view) {
        super(view);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b9);
        this.l = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aaa);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091927);
        this.n = (GoodsCardContainerLayout) view.findViewById(R.id.pdd_res_0x7f090e73);
    }

    private static String p() {
        return Configuration.getInstance().getConfiguration("timeline.profile_default_goods_coupon_icon", "https://commimg.pddpic.com/upload/pxqgmv/cd0a9809-e279-4063-899c-18a120d05776.png.slim.png");
    }
}
