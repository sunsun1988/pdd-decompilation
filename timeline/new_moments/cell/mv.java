package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.amui.clip.impl.ClipFrameLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.SimpleGoodsView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class mv extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<com.xunmeng.pinduoduo.social.new_moments.a.ao> {
    private static final int W = ScreenUtil.dip2px(8.0f);
    private static final int X = ScreenUtil.dip2px(61.0f);
    private static final boolean Y = com.xunmeng.pinduoduo.timeline.b.ap.as();
    private static final boolean Z = com.xunmeng.pinduoduo.timeline.b.ap.aO();
    public static com.android.efix.a o;
    private int aa;
    private final ClipFrameLayout ab;
    private final ImageView ac;
    private final FrameLayout ad;
    private final ImageView ae;
    private final FrameLayout af;
    private final ImageView ag;
    private final SimpleGoodsView ah;
    private final View ai;
    private String aj;
    public IPlayController p;
    public int q;
    public final ImageView r;

    private void ak() {
        if (com.android.efix.d.c(new Object[0], this, o, false, 23826).f1422a || !Y) {
            return;
        }
        this.p = new com.xunmeng.pdd_av_foundation.playcontrol.control.d(this.af.getContext());
        PLog.logI("TrendsVideoOrderGoodsCell", "initPlayController mPlayController = " + this.p, "0");
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.c("int32_fill_mode", 1);
        this.p.B(1001, cVar);
        this.p.q(1);
        this.p.q(0);
        this.p.a(new IPlayEventListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mz

            /* renamed from: a  reason: collision with root package name */
            private final mv f24169a;

            @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
            public void onPlayerEvent(int i, Bundle bundle) {
                this.f24169a.S(i, bundle);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24169a = this;
            }
        });
        this.p.b(new IPlayErrorListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.na

            /* renamed from: a  reason: collision with root package name */
            private final mv f24171a;

            @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
            public void onError(int i, Bundle bundle) {
                this.f24171a.R(i, bundle);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24171a = this;
            }
        });
        al();
    }

    private void al() {
        IPlayController iPlayController;
        if (!com.android.efix.d.c(new Object[0], this, o, false, 23828).f1422a && (iPlayController = this.p) != null) {
            iPlayController.g(this.af);
        }
    }

    private void am(boolean z) {
        int i;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, o, false, 23829).f1422a) {
            return;
        }
        PLog.logI("TrendsVideoOrderGoodsCell", "setCoverVisibility isVisible = " + z, "0");
        ImageView imageView = this.r;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        ImageView imageView2 = this.ag;
        if (!z) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, i2);
    }

    private void an() {
        float f;
        float f2;
        if (com.android.efix.d.c(new Object[0], this, o, false, 23840).f1422a) {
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
        ViewGroup.LayoutParams layoutParams = this.ab.getLayoutParams();
        int i = (int) f2;
        layoutParams.width = i;
        int i2 = (int) f;
        layoutParams.height = i2;
        this.ab.setLayoutParams(layoutParams);
        this.q = i;
        this.aa = i2;
    }

    private void ao(Moment.VideoOrder videoOrder, Moment.Goods goods, String str, boolean z) {
        int i;
        final int i2;
        int i3;
        List<BitStream> A;
        BitStream bitStream;
        if (com.android.efix.d.c(new Object[]{videoOrder, goods, str, new Byte(z ? (byte) 1 : (byte) 0)}, this, o, false, 23842).f1422a) {
            return;
        }
        int width = videoOrder.getWidth();
        int height = videoOrder.getHeight();
        if (width > height && !TextUtils.isEmpty(videoOrder.getBlurCoverImageUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(videoOrder.getBlurCoverImageUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.ac);
        } else if (width <= height && !TextUtils.isEmpty(videoOrder.getCoverImageUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(videoOrder.getCoverImageUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.ae);
        }
        ImageView imageView = this.ac;
        int i4 = 8;
        if (width > height) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        ImageView imageView2 = this.ae;
        if (width <= height) {
            i4 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, i4);
        if (width > height) {
            i2 = (int) (((this.q * height) * 1.0f) / width);
        } else {
            i2 = this.aa;
        }
        if (width > height) {
            i3 = ((this.aa - i2) - X) / 2;
        } else {
            i3 = 0;
        }
        if (this.ad.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ad.getLayoutParams();
            marginLayoutParams.height = i2;
            marginLayoutParams.width = this.q;
            marginLayoutParams.topMargin = i3;
            this.ad.setLayoutParams(marginLayoutParams);
        }
        if (!TextUtils.isEmpty(videoOrder.getCoverImageUrl())) {
            if (Z) {
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(videoOrder.getCoverImageUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).decodeDesiredSize(this.q, i2).into(this.r);
            } else {
                com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext()).load(videoOrder.getCoverImageUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(new com.bumptech.glide.request.target.l<ImageView, Drawable>(this.r) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mv.1
                    public static com.android.efix.a b;

                    @Override // com.bumptech.glide.request.target.Target
                    /* renamed from: e */
                    public void onResourceReady(Drawable drawable, com.bumptech.glide.request.a.e<? super Drawable> eVar) {
                        if (com.android.efix.d.c(new Object[]{drawable, eVar}, this, b, false, 23824).f1422a) {
                            return;
                        }
                        mv.this.r.setImageDrawable(drawable);
                    }

                    @Override // com.bumptech.glide.request.target.l, com.bumptech.glide.request.target.Target
                    public void getSize(com.bumptech.glide.request.target.i iVar) {
                        if (com.android.efix.d.c(new Object[]{iVar}, this, b, false, 23825).f1422a) {
                            return;
                        }
                        iVar.q(mv.this.q, i2);
                    }
                });
            }
        }
        IPlayController iPlayController = this.p;
        boolean z2 = iPlayController == null || (A = iPlayController.A()) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(A) <= 0 || (bitStream = (BitStream) com.xunmeng.pinduoduo.aop_defensor.l.y(A, 0)) == null || !TextUtils.equals(bitStream.getPlayUrl(), videoOrder.getNativeAutoPlayUrl());
        PLog.logI("TrendsVideoOrderGoodsCell", "isCoverVisible = " + z2, "0");
        am(z2);
        this.ah.a(goods, this.x != null && this.x.u(), z, com.xunmeng.pinduoduo.timeline.extension.b.b.a(str), this.q - W);
    }

    private void ap(View view, boolean z) {
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, o, false, 23843).f1422a) {
            return;
        }
        aq(view, z, false);
    }

    private void aq(View view, boolean z, boolean z2) {
        Moment moment;
        String clickCoverLinkUrl;
        int i;
        String str;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, o, false, 23844).f1422a) {
            return;
        }
        PLog.logI("TrendsVideoOrderGoodsCell", "jumpLivePage isGoods = " + z, "0");
        if (this.i != 0 && (moment = ((com.xunmeng.pinduoduo.social.new_moments.a.ao) this.i).f22316a) != null && moment.getVideoOrder() != null) {
            Moment.VideoOrder videoOrder = moment.getVideoOrder();
            if (z) {
                clickCoverLinkUrl = videoOrder.getClickGoodsLinkUrl();
            } else {
                clickCoverLinkUrl = videoOrder.getClickCoverLinkUrl();
            }
            if (z) {
                if (z2) {
                    i = 8660781;
                } else {
                    i = 8672179;
                }
            } else {
                i = 8672180;
            }
            if (!TextUtils.isEmpty(clickCoverLinkUrl)) {
                RouterService.getInstance().builder(view.getContext(), clickCoverLinkUrl).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), moment).pageElSn(i).click().track()).r();
            }
            if (z) {
                String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(nb.f24172a).h(nc.f24173a).j(com.pushsdk.a.d);
                if (moment.getGoods() != null) {
                    str = moment.getGoods().getGoodsId();
                } else {
                    str = com.pushsdk.a.d;
                }
                com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.aj, String.valueOf(i), str2, str, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ne.f24175a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(nd.f24174a).j(com.pushsdk.a.d));
            }
        }
    }

    public void Q() {
        if (com.android.efix.d.c(new Object[0], this, o, false, 23850).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jz", "0");
        am(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(int i, Bundle bundle) {
        if (i != -1 && i != 1010) {
            PLog.logI("TrendsVideoOrderGoodsCell", "onPlayerEvent eventCode = " + i + ", extra = " + bundle, "0");
        }
        if (i == 1018) {
            am(false);
        } else if (i == 1014) {
            am(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(View view) {
        aq(view, true, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(View view) {
        ap(view, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(View view) {
        ap(view, false);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: s */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ao aoVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{aoVar}, this, o, false, 23830).f1422a) {
            return;
        }
        Moment moment = aoVar.f22316a;
        if (moment != null && moment.getVideoOrder() != null) {
            if (this.y != null) {
                str = this.y.g();
            } else {
                str = "-1";
            }
            this.aj = str;
            z(true);
            an();
            ao(moment.getVideoOrder(), moment.getGoods(), moment.getMomentScid(), moment.isShowFollowBuyRed());
            this.ah.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.ai, ImString.get(R.string.app_timeline_goods_favorite_desc_text), ScreenUtil.dip2px(95.0f), moment.getGoods(), moment, this.aj, 0));
            return;
        }
        z(false);
    }

    public Pair<String, Moment.VideoOrder> t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, o, false, 23849);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (this.i != 0 && ((com.xunmeng.pinduoduo.social.new_moments.a.ao) this.i).f22316a != null) {
            Moment moment = ((com.xunmeng.pinduoduo.social.new_moments.a.ao) this.i).f22316a;
            String broadcastSn = moment.getBroadcastSn();
            Moment.VideoOrder videoOrder = moment.getVideoOrder();
            if (!TextUtils.isEmpty(broadcastSn) && videoOrder != null && !TextUtils.isEmpty(videoOrder.getNativeAutoPlayUrl())) {
                return new Pair<>(broadcastSn, videoOrder);
            }
            return null;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(int i, Bundle bundle) {
        PLog.logI("TrendsVideoOrderGoodsCell", "onError errorCode = " + i + ", extra = " + bundle, "0");
        am(true);
    }

    public mv(View view) {
        super(view);
        ClipFrameLayout clipFrameLayout = (ClipFrameLayout) view.findViewById(R.id.pdd_res_0x7f090415);
        this.ab = clipFrameLayout;
        this.ac = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c6b);
        this.ad = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09078e);
        this.ae = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c6a);
        this.af = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09078f);
        this.r = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c6c);
        this.ag = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c72);
        SimpleGoodsView simpleGoodsView = (SimpleGoodsView) view.findViewById(R.id.pdd_res_0x7f091548);
        this.ah = simpleGoodsView;
        this.ai = view.findViewById(R.id.pdd_res_0x7f091de7);
        clipFrameLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mw
            private final mv b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.V(view2);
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
        simpleGoodsView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mx
            private final mv b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.U(view2);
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
        simpleGoodsView.setFollowBuyOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.my
            private final mv b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.T(view2);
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
        ak();
    }
}
