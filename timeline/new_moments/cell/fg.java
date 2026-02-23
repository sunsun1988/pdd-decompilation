package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.SimpleGoodsView;
import com.xunmeng.pinduoduo.timeline.view.LiveTipView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class fg extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<com.xunmeng.pinduoduo.social.new_moments.a.l> {
    public static com.android.efix.a o;
    private static final int t = ScreenUtil.dip2px(8.0f);
    private int Q;
    private final FrameLayout R;
    private final RoundedImageView S;
    private final ImageView T;
    private final FlexibleTextView U;
    private final LiveTipView V;
    private final SimpleGoodsView W;
    private final View X;
    private String Y;

    private void Z() {
        float f;
        float f2;
        if (com.android.efix.d.c(new Object[0], this, o, false, 17067).f1422a) {
            return;
        }
        if (this.x != null && this.x.u()) {
            f2 = ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.56f;
            f = (4.0f * f2) / 3.0f;
        } else {
            float displayWidth = ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.69f;
            f = displayWidth;
            f2 = (3.0f * displayWidth) / 4.0f;
        }
        ViewGroup.LayoutParams layoutParams = this.R.getLayoutParams();
        int i = (int) f2;
        layoutParams.width = i;
        layoutParams.height = (int) f;
        this.R.setLayoutParams(layoutParams);
        this.Q = i;
    }

    private void aa(Moment.LiveOrder liveOrder, Moment.Goods goods, String str, boolean z) {
        boolean z2;
        boolean z3;
        if (com.android.efix.d.c(new Object[]{liveOrder, goods, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, o, false, 23684).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(liveOrder.getCoverImageUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(liveOrder.getCoverImageUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.S);
        }
        int liveStatus = liveOrder.getLiveStatus();
        if (liveStatus == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 0);
            this.U.setVisibility(8);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(ImString.getString((int) R.string.app_timeline_mall_update_icon_tag)).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).fitXY().into(this.T);
        } else if (liveStatus == 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 8);
            this.U.setVisibility(0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.T, 8);
            this.U.setVisibility(8);
        }
        if (this.x != null && this.x.u()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.V.o(liveOrder.getLiveStatus(), liveOrder.getRoomRewardType(), z2);
        int i = this.Q - t;
        if (this.x != null && this.x.u()) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.W.a(goods, z3, z, com.xunmeng.pinduoduo.timeline.extension.b.b.a(str), i);
    }

    private void ab(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, o, false, 23685).f1422a) {
            return;
        }
        ac(view, z, false);
    }

    private void ac(View view, boolean z, boolean z2) {
        Moment moment;
        String clickCoverLinkUrl;
        int i;
        String str;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, o, false, 23686).f1422a) {
            return;
        }
        PLog.logI("TrendsLiveOrderGoodsCell", "jumpLivePage isGoods = " + z, "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.l) this.i).f22316a) != null && moment.getLiveOrder() != null) {
            Moment.LiveOrder liveOrder = moment.getLiveOrder();
            if (z) {
                clickCoverLinkUrl = liveOrder.getClickGoodsLinkUrl();
            } else {
                clickCoverLinkUrl = liveOrder.getClickCoverLinkUrl();
            }
            if (z) {
                clickCoverLinkUrl = com.xunmeng.pinduoduo.aop_defensor.r.a(liveOrder.getClickGoodsLinkUrl()).buildUpon().appendQueryParameter("live_enter_unique_id", String.valueOf(TimeStamp.getRealLocalTime())).toString();
            }
            if (z) {
                if (z2) {
                    i = 8660781;
                } else {
                    i = 8672178;
                }
            } else {
                i = 8672177;
            }
            if (!TextUtils.isEmpty(clickCoverLinkUrl)) {
                RouterService.getInstance().builder(view.getContext(), clickCoverLinkUrl).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(i).append("live_status", liveOrder.getLiveStatus()).click().track()).r();
                if (z) {
                    String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(fk.f24014a).h(fl.f24015a).j(com.pushsdk.a.d);
                    if (moment.getGoods() != null) {
                        str = moment.getGoods().getGoodsId();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.Y, String.valueOf(i), str2, str, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(fn.f24017a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(fm.f24016a).j(com.pushsdk.a.d));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.l lVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{lVar}, this, o, false, 23681).f1422a) {
            return;
        }
        Moment moment = lVar.f22316a;
        if (moment != null && moment.getLiveOrder() != null) {
            if (this.y != null) {
                str = this.y.g();
            } else {
                str = "-1";
            }
            this.Y = str;
            z(true);
            Z();
            aa(moment.getLiveOrder(), moment.getGoods(), moment.getMomentScid(), moment.isShowFollowBuyRed());
            this.W.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.X, ImString.get(R.string.app_timeline_goods_favorite_desc_text), ScreenUtil.dip2px(95.0f), moment.getGoods(), moment, this.Y, 0));
            return;
        }
        z(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        ac(view, true, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        ab(view, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        ab(view, false);
    }

    public fg(View view) {
        super(view);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09072e);
        this.R = frameLayout;
        this.S = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091391);
        this.T = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b07);
        this.U = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907e1);
        this.V = (LiveTipView) view.findViewById(R.id.pdd_res_0x7f090dab);
        SimpleGoodsView simpleGoodsView = (SimpleGoodsView) view.findViewById(R.id.pdd_res_0x7f091548);
        this.W = simpleGoodsView;
        this.X = view.findViewById(R.id.pdd_res_0x7f091de7);
        frameLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fh
            private final fg b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.s(view2);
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
        simpleGoodsView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fi
            private final fg b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.r(view2);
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
        simpleGoodsView.setFollowBuyOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.fj
            private final fg b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.q(view2);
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
