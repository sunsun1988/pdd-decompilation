package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.AvatarFooter;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.social.common.view.PriceAndFollowBuyView;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ls extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<com.xunmeng.pinduoduo.social.new_moments.a.an> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a Q;
    protected final View R;
    protected final TextAreaTypeView S;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l aA;
    private final ConstraintLayout al;
    private final View am;
    private final RatioRoundedImageView an;
    private final TextView ao;
    private final TextView ap;
    private final TextView aq;
    private final LinearLayout ar;
    private final ViewStub as;
    private ConstraintLayout at;
    private final AvatarListLayoutV2 au;
    private final TextView av;
    private final PriceAndFollowBuyView aw;
    private Moment ax;
    private String ay;
    private int az;

    private void aB() {
        if (com.android.efix.d.c(new Object[0], this, Q, false, 17237).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.al.getLayoutParams();
        if (this.x != null && this.x.u()) {
            this.az = (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.56f);
        } else {
            this.az = (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.59f);
        }
        layoutParams.width = this.az;
        this.al.setLayoutParams(layoutParams);
    }

    private void aC() {
        if (com.android.efix.d.c(new Object[0], this, Q, false, 17226).f1422a) {
            return;
        }
        final Moment.LiveOrder liveOrder = (Moment.LiveOrder) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ax).h(mo.f24164a).j(null);
        if (liveOrder == null) {
            ConstraintLayout constraintLayout = this.at;
            if (constraintLayout != null) {
                constraintLayout.setVisibility(8);
                aE(R.id.pdd_res_0x7f09084d);
                return;
            }
            return;
        }
        View view = this.R;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        TextAreaTypeView textAreaTypeView = this.S;
        if (textAreaTypeView != null) {
            textAreaTypeView.setVisibility(8);
        }
        if (this.at == null) {
            this.as.setOnInflateListener(new ViewStub.OnInflateListener(this, liveOrder) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mp

                /* renamed from: a  reason: collision with root package name */
                private final ls f24165a;
                private final Moment.LiveOrder b;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub, View view2) {
                    this.f24165a.ah(this.b, viewStub, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24165a = this;
                    this.b = liveOrder;
                }
            });
            this.as.inflate();
            return;
        }
        aD(liveOrder);
    }

    private void aD(final Moment.LiveOrder liveOrder) {
        ConstraintLayout constraintLayout;
        if (com.android.efix.d.c(new Object[]{liveOrder}, this, Q, false, 23823).f1422a || (constraintLayout = this.at) == null) {
            return;
        }
        RoundedImageView roundedImageView = (RoundedImageView) constraintLayout.findViewById(R.id.pdd_res_0x7f0909c6);
        final ImageView imageView = (ImageView) this.at.findViewById(R.id.pdd_res_0x7f0908e4);
        FlexibleTextView flexibleTextView = (FlexibleTextView) this.at.findViewById(R.id.pdd_res_0x7f091955);
        if (flexibleTextView != null) {
            flexibleTextView.setText(liveOrder.getName());
        }
        aE(R.id.pdd_res_0x7f09049e);
        this.at.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, liveOrder) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mq
            private final ls b;
            private final Moment.LiveOrder c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                this.b.ae(this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = liveOrder;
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
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(liveOrder.getAvatar()).centerCrop().into(roundedImageView);
        if (liveOrder.getLiveStatus() == 1) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(liveOrder).h(mr.f24166a).h(ms.f24167a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, imageView) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mt
                private final ls b;
                private final ImageView c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.ad(this.c, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = imageView;
                }
            });
        } else if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        }
    }

    private void aE(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, Q, false, 23832).f1422a) {
            return;
        }
        android.support.constraint.a aVar = new android.support.constraint.a();
        aVar.a(this.al);
        if (this.x != null && this.x.u()) {
            aVar.f(R.id.pdd_res_0x7f091252, 3, i, 4);
        } else {
            aVar.f(R.id.pdd_res_0x7f091a6f, 3, i, 4);
        }
        aVar.c(this.al);
    }

    private void aF(View view, Moment moment) {
        if (com.android.efix.d.c(new Object[]{view, moment}, this, Q, false, 23836).f1422a) {
            return;
        }
        aG(view, moment, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aH */
    public void ak(String str, int i, final boolean z, Map<String, String> map) {
        Activity a2;
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), map}, this, Q, false, 23839).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.an) this.i).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ma
                private final ls b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.ab(this.c, (com.xunmeng.pinduoduo.social.new_moments.a.an) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = z;
                }
            });
        } else if (1 != i && 4 != i) {
            if (2 == i) {
                RouterService.getInstance().go(this.itemView.getContext(), str, map);
            }
        } else {
            Context context = this.itemView.getContext();
            if (com.xunmeng.pinduoduo.util.x.a(context) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context)) != null) {
                com.xunmeng.pinduoduo.social.common.util.bj.a(a2, str, "TrendsVerticalGoodsCell");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: T */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.an anVar) {
        String str;
        CharSequence e;
        float f;
        String formatGroupSales;
        CharSequence g;
        if (com.android.efix.d.c(new Object[]{anVar}, this, Q, false, 23819).f1422a) {
            return;
        }
        Moment moment = anVar.f22316a;
        this.ax = moment;
        if (moment == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.ay = str;
        aB();
        Moment.Goods goods = this.ax.getGoods();
        if (goods != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.aq, goods.getGoodsName());
            com.xunmeng.pinduoduo.social.common.util.ad.f(this.ar, this.ax.getTags().getLeft());
            if (this.x != null && this.x.u()) {
                this.ap.setVisibility(8);
                this.ao.setVisibility(8);
                this.aw.setVisibility(0);
                this.aw.a(this.ax.getGoods(), this.ax.isShowFollowBuyRed(), com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.ax.getMomentScid()), this.ax.getType(), this.az - com.xunmeng.pinduoduo.social.new_moments.a.an.f);
            } else {
                this.ap.setVisibility(0);
                this.ao.setVisibility(0);
                this.aw.setVisibility(8);
                String goodsReservation = goods.getGoodsReservation();
                boolean isEmpty = TextUtils.isEmpty(goodsReservation);
                float f2 = anVar.g;
                if (f2 > 0.0f) {
                    int i = anVar.j;
                    int i2 = anVar.k;
                    int i3 = anVar.l;
                    if (i <= 0) {
                        i = 12;
                    }
                    if (i2 <= 0) {
                        i2 = 13;
                    }
                    if (i3 <= 0) {
                        i3 = 13;
                    }
                    TextView textView = this.ap;
                    if (!isEmpty) {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.c(goodsReservation, i);
                    } else {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.g(goods, i, i2, i3);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, g);
                    this.ap.setTextSize(1, f2);
                } else {
                    TextView textView2 = this.ap;
                    if (!isEmpty) {
                        e = com.xunmeng.pinduoduo.social.common.util.aa.b(goodsReservation);
                    } else {
                        e = com.xunmeng.pinduoduo.social.common.util.aa.e(goods);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, e);
                    TextView textView3 = this.ap;
                    if (!isEmpty) {
                        f = 15.0f;
                    } else {
                        f = 18.0f;
                    }
                    textView3.setTextSize(1, f);
                }
                if (goods.getGoodsStatus() == 1) {
                    TextView textView4 = this.ao;
                    if (goods.getSalesTip() != null) {
                        formatGroupSales = goods.getSalesTip();
                    } else {
                        formatGroupSales = SourceReFormat.formatGroupSales(goods.getSoldQuantity());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, formatGroupSales);
                } else if (goods.getGoodsStatus() == 2) {
                    this.ao.setText(R.string.app_timeline_not_on_sale);
                } else if (goods.getGoodsStatus() == 3) {
                    this.ao.setText(R.string.app_timeline_sold_out);
                } else if (goods.getGoodsStatus() == 4) {
                    this.ao.setText(R.string.app_timeline_deleted);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.ao, com.pushsdk.a.d);
                }
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(goods.getMostHdThumbUrl()).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).diskCacheStrategy(DiskCacheStrategy.SOURCE).into(this.an);
        }
        Moment.Order order = this.ax.getOrder();
        if (order != null && order.getStatus() == 0 && order.getMissing_num() < 0) {
            order.setStatus(1);
        }
        this.al.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mf

            /* renamed from: a  reason: collision with root package name */
            private final ls f24157a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24157a.ai(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24157a = this;
            }
        });
        this.al.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.am, ImString.get(R.string.app_timeline_goods_favorite_desc_text), ScreenUtil.dip2px(95.0f), this.ax.getGoods(), this.ax, this.ay, 0));
        if (this.S != null && goods != null && goods.getGoodsSubTitle() != null) {
            View view = this.R;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            UniversalDetailConDef goodsSubTitle = goods.getGoodsSubTitle();
            int clipStrategy = goodsSubTitle.getClipStrategy();
            com.xunmeng.pinduoduo.social.common.view.template.b.a textViewRender = this.S.getTextViewRender();
            textViewRender.c(goodsSubTitle).e(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), this.ax));
            if (clipStrategy == 1) {
                textViewRender.h(V()).g(1);
            } else {
                textViewRender.h(Integer.MAX_VALUE).g(0);
            }
            textViewRender.j();
        } else {
            TextAreaTypeView textAreaTypeView = this.S;
            if (textAreaTypeView != null) {
                textAreaTypeView.setVisibility(8);
            }
            U(this.ax.getAvatarGoods(), this.R, this.au, this.av);
        }
        aC();
        this.aA = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.al).b(this.ax);
    }

    public boolean U(AvatarFooter avatarFooter, View view, AvatarListLayoutV2 avatarListLayoutV2, TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{avatarFooter, view, avatarListLayoutV2, textView}, this, Q, false, 23820);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (view != null && avatarListLayoutV2 != null && textView != null) {
            if (avatarFooter != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
                avatarListLayoutV2.setImages(avatarFooter.getAvatarList());
                com.xunmeng.pinduoduo.rich.g.a(avatarFooter.getText()).c().q(textView);
                return true;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
        return false;
    }

    public int V() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 23838);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return Math.min(ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(148.0f), (int) (ScreenUtil.getDisplayWidth(this.itemView.getContext()) * 0.59f)) - ScreenUtil.dip2px(16.0f);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 23841);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(mb.f24153a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23852);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mc

            /* renamed from: a  reason: collision with root package name */
            private final String f24154a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24154a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24154a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23853);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.md

            /* renamed from: a  reason: collision with root package name */
            private final String f24155a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24155a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24155a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23857);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.me

            /* renamed from: a  reason: collision with root package name */
            private final String f24156a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24156a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24156a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23861);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mg

            /* renamed from: a  reason: collision with root package name */
            private final String f24158a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24158a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24158a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23863);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aA).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mh

            /* renamed from: a  reason: collision with root package name */
            private final String f24159a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24159a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24159a = str;
            }
        }).j(null);
    }

    private void aG(View view, final Moment moment, boolean z) {
        String str;
        String str2;
        int i;
        String str3;
        if (com.android.efix.d.c(new Object[]{view, moment, new Byte(z ? (byte) 1 : (byte) 0)}, this, Q, false, 23837).f1422a) {
            return;
        }
        Moment.Order order = moment.getOrder();
        if (order != null) {
            str = order.getGroup_order_id();
        } else {
            str = com.pushsdk.a.d;
        }
        String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(mu.f24168a).h(lv.f24148a).j(com.pushsdk.a.d);
        if (moment.getGoods() != null) {
            str2 = moment.getGoods().getGoodsId();
        } else {
            str2 = com.pushsdk.a.d;
        }
        String str5 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(lw.f24149a).j(com.pushsdk.a.d);
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(lx.f24150a).j(-1L));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075j3\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.ay, str4, str5, Long.valueOf(c));
        if (z) {
            i = 8660781;
        } else {
            i = 99162;
        }
        Map<String, String> map = null;
        if (!TextUtils.isEmpty(str5) || !com.xunmeng.pinduoduo.social.common.util.ci.ag()) {
            map = com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).pageElSn(i).append("group_order_id", str).append("goods_id", str2).append("module_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getExtraInfo()).h(ly.f24151a).j(-1)).click().track();
        }
        Map<String, String> map2 = map;
        if (L_() && !TextUtils.equals(this.ay, "-1")) {
            str3 = str5;
            com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.ay, String.valueOf(i), str4, str2, c, str3);
        } else {
            str3 = str5;
        }
        com.xunmeng.pinduoduo.timeline.b.ar.i(view.getContext(), moment, str4, str, map2, new RouterService.a(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.lz
            private final ls b;
            private final Moment c;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i2, Intent intent) {
                this.b.ac(this.c, i2, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = moment;
            }
        });
        if (this.y != null) {
            this.y.f(str3);
        }
        f(view.getContext(), moment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(boolean z, com.xunmeng.pinduoduo.social.new_moments.a.an anVar) {
        boolean z2;
        Activity a2;
        if (anVar instanceof com.xunmeng.pinduoduo.social.new_moments.a.a) {
            Map<String, String> map = null;
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(anVar.f22316a).h(mi.f24160a).h(mj.f24161a).j(null);
            if (universalDetailConDef == null) {
                return;
            }
            TextAreaTypeView textAreaTypeView = this.S;
            if (textAreaTypeView != null && textAreaTypeView.d()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String linkUrl = universalDetailConDef.getLinkUrl();
            if ((!z2 || z) && !TextUtils.isEmpty(linkUrl)) {
                UniversalTemplateTrackInfo b = com.xunmeng.pinduoduo.social.common.util.ae.b(universalDetailConDef);
                int jumpType = universalDetailConDef.getJumpType();
                EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.itemView.getContext());
                if (with != null && b != null && b.clickTrackRequired()) {
                    map = with.pageElSn(b.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(b.getParams())).click().track();
                }
                if (1 != jumpType && 4 != jumpType) {
                    if (2 == jumpType) {
                        RouterService.getInstance().go(this.itemView.getContext(), linkUrl, map);
                        return;
                    }
                    return;
                }
                Context context = this.itemView.getContext();
                if (com.xunmeng.pinduoduo.util.x.a(context) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context)) != null) {
                    com.xunmeng.pinduoduo.social.common.util.bj.a(a2, linkUrl, "TrendsVerticalGoodsCell");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad(ImageView imageView, String str) {
        if (imageView != null) {
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).centerCrop().into(imageView);
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(Moment.LiveOrder liveOrder, Moment.Goods goods) {
        com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), this.ax).pageElSn(6080439).append("goods_id", goods.getGoodsId()).append("live_status", liveOrder.getLiveStatus()).append("room_id", liveOrder.getRoomId()).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(Moment.LiveOrder liveOrder, ViewStub viewStub, View view) {
        this.at = (ConstraintLayout) view;
        aD(liveOrder);
    }

    public ls(View view) {
        super(view);
        int dip2px;
        this.ap = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.ao = (TextView) view.findViewById(R.id.pdd_res_0x7f091b96);
        this.an = (RatioRoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909e1);
        this.al = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7e);
        this.am = view.findViewById(R.id.pdd_res_0x7f091de7);
        this.aq = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.ar = linearLayout;
        TextAreaTypeView textAreaTypeView = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f09084d);
        this.S = textAreaTypeView;
        if (textAreaTypeView != null) {
            textAreaTypeView.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.lt
                private final ls d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.ak(str, i, z, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.d = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void c(TextView textView, String str) {
                    com.xunmeng.pinduoduo.social.common.view.template.s.b(this, textView, str);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void b(int i) {
                    com.xunmeng.pinduoduo.social.common.view.template.s.a(this, i);
                }
            });
        }
        this.as = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e8f);
        this.R = view.findViewById(R.id.pdd_res_0x7f090e6e);
        this.au = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090184);
        this.av = (TextView) view.findViewById(R.id.pdd_res_0x7f091890);
        PriceAndFollowBuyView priceAndFollowBuyView = (PriceAndFollowBuyView) view.findViewById(R.id.pdd_res_0x7f091252);
        this.aw = priceAndFollowBuyView;
        priceAndFollowBuyView.setFollowBuyOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.lu

            /* renamed from: a  reason: collision with root package name */
            private final ls f24147a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24147a.aj(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24147a = this;
            }
        });
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            if (!RomOsUtil.d() && !RomOsUtil.c()) {
                dip2px = 0;
            } else {
                dip2px = ScreenUtil.dip2px(1.0f);
            }
            layoutParams2.topMargin = dip2px;
            linearLayout.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(Moment moment, int i, Intent intent) {
        m(moment);
        g(moment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae(final Moment.LiveOrder liveOrder, View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(liveOrder).h(mk.f24162a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ml
            private final ls b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.ag((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ax).h(mm.f24163a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, liveOrder) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.mn
            private final ls b;
            private final Moment.LiveOrder c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.af(this.c, (Moment.Goods) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = liveOrder;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(String str) {
        RouterService.getInstance().builder(this.itemView.getContext(), str).r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(View view) {
        Moment moment;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (moment = this.ax) != null) {
            aF(view, moment);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj(View view) {
        Moment moment;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (moment = this.ax) != null) {
            aG(view, moment, true);
        }
    }
}
