package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cu extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<com.xunmeng.pinduoduo.social.new_moments.a.i> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a Q;
    public static final int R = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(74.0f);
    public static final int S = ScreenUtil.dip2px(92.0f);
    protected final View T;
    protected final View U;
    protected final TextAreaTypeView V;
    private final View aj;
    private final ImageView ak;
    private final TextView al;
    private final TextView am;
    private final TextView an;
    private final LinearLayout ao;
    private final AvatarListLayoutV2 ap;
    private final TextView aq;
    private final PriceAndFollowBuyView ar;
    private final RelativeLayout as;
    private Moment at;
    private String au;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l av;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aw */
    public void ah(String str, int i, final boolean z, Map<String, String> map) {
        Activity a2;
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), map}, this, Q, false, 23655).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.i) this.i).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dn
                private final cu b;
                private final boolean c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.af(this.c, (com.xunmeng.pinduoduo.social.new_moments.a.i) obj);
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
                com.xunmeng.pinduoduo.social.common.util.bj.a(a2, str, "TrendsHorizontalGoodsCell");
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: W */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.i iVar) {
        String str;
        CharSequence e;
        float f;
        String formatGroupSales;
        CharSequence g;
        if (com.android.efix.d.c(new Object[]{iVar}, this, Q, false, 23648).f1422a) {
            return;
        }
        Moment moment = iVar.f22316a;
        this.at = moment;
        if (moment == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.au = str;
        Moment.Goods goods = this.at.getGoods();
        if (goods != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, goods.getGoodsName());
            com.xunmeng.pinduoduo.social.common.util.ad.f(this.ao, this.at.getTags().getLeft());
            if (this.x != null && this.x.u()) {
                this.as.setVisibility(8);
                this.ar.setVisibility(0);
                this.ar.a(this.at.getGoods(), this.at.isShowFollowBuyRed(), com.xunmeng.pinduoduo.timeline.extension.b.b.a(this.at.getMomentScid()), this.at.getType(), (R - S) - com.xunmeng.pinduoduo.social.new_moments.a.e.f);
            } else {
                this.as.setVisibility(0);
                this.ar.setVisibility(8);
                String goodsReservation = goods.getGoodsReservation();
                boolean isEmpty = TextUtils.isEmpty(goodsReservation);
                float f2 = iVar.g;
                if (f2 > 0.0f) {
                    int i = iVar.j;
                    int i2 = iVar.k;
                    int i3 = iVar.l;
                    if (i <= 0) {
                        i = 12;
                    }
                    if (i2 <= 0) {
                        i2 = 13;
                    }
                    if (i3 <= 0) {
                        i3 = 13;
                    }
                    TextView textView = this.an;
                    if (!isEmpty) {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.c(goodsReservation, i);
                    } else {
                        g = com.xunmeng.pinduoduo.social.common.util.aa.g(goods, i, i2, i3);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, g);
                    this.an.setTextSize(1, f2);
                } else {
                    TextView textView2 = this.an;
                    if (!isEmpty) {
                        e = com.xunmeng.pinduoduo.social.common.util.aa.b(goodsReservation);
                    } else {
                        e = com.xunmeng.pinduoduo.social.common.util.aa.e(goods);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, e);
                    TextView textView3 = this.an;
                    if (!isEmpty) {
                        f = 15.0f;
                    } else {
                        f = 18.0f;
                    }
                    textView3.setTextSize(1, f);
                }
                int goodsStatus = goods.getGoodsStatus();
                if (goodsStatus != 1) {
                    if (goodsStatus != 2) {
                        if (goodsStatus != 3) {
                            if (goodsStatus != 4) {
                                com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, com.pushsdk.a.d);
                            } else {
                                this.al.setText(R.string.app_timeline_deleted);
                            }
                        } else {
                            this.al.setText(R.string.app_timeline_sold_out);
                        }
                    } else {
                        this.al.setText(R.string.app_timeline_not_on_sale);
                    }
                } else {
                    TextView textView4 = this.al;
                    if (goods.getSalesTip() != null) {
                        formatGroupSales = goods.getSalesTip();
                    } else {
                        formatGroupSales = SourceReFormat.formatGroupSales(goods.getSoldQuantity());
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, formatGroupSales);
                }
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods.getHdThumbUrl()).j(com.pushsdk.a.d)).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.ak);
        }
        if (204 == com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(dm.f23969a).j(-1))) {
            this.T.setOnLongClickListener(null);
        } else {
            this.T.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.aj, ImString.get(R.string.app_timeline_goods_favorite_desc_text), ScreenUtil.dip2px(95.0f), this.at.getGoods(), this.at, this.au, 0));
        }
        if (this.V != null && goods != null && goods.getGoodsSubTitle() != null) {
            View view = this.U;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            UniversalDetailConDef goodsSubTitle = goods.getGoodsSubTitle();
            int clipStrategy = goodsSubTitle.getClipStrategy();
            com.xunmeng.pinduoduo.social.common.view.template.b.a textViewRender = this.V.getTextViewRender();
            textViewRender.c(goodsSubTitle).e(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), this.at));
            if (clipStrategy == 1) {
                textViewRender.h(Y()).g(1);
            } else {
                textViewRender.h(Integer.MAX_VALUE).g(0);
            }
            textViewRender.j();
        } else {
            TextAreaTypeView textAreaTypeView = this.V;
            if (textAreaTypeView != null) {
                textAreaTypeView.setVisibility(8);
            }
            X(this.at.getAvatarGoods(), this.U, this.ap, this.aq);
        }
        this.av = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.T).b(this.at);
    }

    public boolean X(AvatarFooter avatarFooter, View view, AvatarListLayoutV2 avatarListLayoutV2, TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{avatarFooter, view, avatarListLayoutV2, textView}, this, Q, false, 23652);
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

    public int Y() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 23654);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ScreenUtil.getDisplayWidth(this.itemView.getContext()) - ScreenUtil.dip2px(182.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(View view) {
        ax(view, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(View view) {
        ax(view, false);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, Q, false, 23657);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(Cdo.f23970a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23659);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dp

            /* renamed from: a  reason: collision with root package name */
            private final String f23971a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f23971a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23971a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23662);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dq

            /* renamed from: a  reason: collision with root package name */
            private final String f23972a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f23972a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23972a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23663);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dr

            /* renamed from: a  reason: collision with root package name */
            private final String f23973a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f23973a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23973a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23664);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ds

            /* renamed from: a  reason: collision with root package name */
            private final String f23974a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f23974a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23974a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, Q, false, 23676);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.av).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cx

            /* renamed from: a  reason: collision with root package name */
            private final String f23954a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f23954a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23954a = str;
            }
        }).j(null);
    }

    private void ax(View view, boolean z) {
        Moment moment;
        int i;
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, Q, false, 23679).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && (moment = this.at) != null) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(cy.f23955a).j(com.pushsdk.a.d);
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at.getGoods()).h(cz.f23956a).j(com.pushsdk.a.d);
            Map<String, String> map = null;
            if (z) {
                i = 8660781;
            } else if (this.at.getType() == 107) {
                i = 495850;
            } else if (this.at.getType() == 601) {
                i = 8706486;
            } else {
                i = 99161;
            }
            if (!TextUtils.isEmpty(str) || !com.xunmeng.pinduoduo.social.common.util.ci.ag()) {
                map = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.at).pageElSn(i).append("goods_id", str2).append("review_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at.getReview()).h(da.f23958a).j(-1)).append("module_type", com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at.getExtraInfo()).h(db.f23959a).j(-1)).click().track();
            }
            com.xunmeng.pinduoduo.timeline.b.ar.i(view.getContext(), this.at, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at.getUser()).h(dd.f23961a).j(com.pushsdk.a.d), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at.getOrder()).h(dc.f23960a).j(com.pushsdk.a.d), map, new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.de
                private final cu b;

                @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
                public void a(int i2, Intent intent) {
                    this.b.Z(i2, intent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            f(view.getContext(), this.at);
            if (L_() && !TextUtils.equals(this.au, "-1")) {
                com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.au, String.valueOf(i), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(df.f23962a).h(dg.f23963a).j(com.pushsdk.a.d), str2, com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(di.f23965a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.at).h(dj.f23966a).j(com.pushsdk.a.d));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(int i, Intent intent) {
        m(this.at);
        g(this.at);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(boolean z, com.xunmeng.pinduoduo.social.new_moments.a.i iVar) {
        boolean z2;
        Activity a2;
        if (iVar instanceof com.xunmeng.pinduoduo.social.new_moments.a.a) {
            Map<String, String> map = null;
            UniversalDetailConDef universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.arch.foundation.b.f.c(iVar.f22316a).h(dk.f23967a).h(dl.f23968a).j(null);
            if (universalDetailConDef == null) {
                return;
            }
            TextAreaTypeView textAreaTypeView = this.V;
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
                    com.xunmeng.pinduoduo.social.common.util.bj.a(a2, linkUrl, "TrendsHorizontalGoodsCell");
                }
            }
        }
    }

    public cu(View view) {
        super(view);
        int dip2px;
        this.an = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.al = (TextView) view.findViewById(R.id.pdd_res_0x7f091b96);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0913d5);
        this.T = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cv

                /* renamed from: a  reason: collision with root package name */
                private final cu f23953a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f23953a.ai(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23953a = this;
                }
            });
        }
        this.aj = view.findViewById(R.id.pdd_res_0x7f091de7);
        this.ak = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ac6);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.ao = linearLayout;
        this.am = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.U = view.findViewById(R.id.pdd_res_0x7f090e6e);
        this.ap = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090184);
        this.aq = (TextView) view.findViewById(R.id.pdd_res_0x7f091890);
        TextAreaTypeView textAreaTypeView = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f09084d);
        this.V = textAreaTypeView;
        if (textAreaTypeView != null) {
            textAreaTypeView.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.cw
                private final cu d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.ah(str, i, z, map);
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
        PriceAndFollowBuyView priceAndFollowBuyView = (PriceAndFollowBuyView) view.findViewById(R.id.pdd_res_0x7f091252);
        this.ar = priceAndFollowBuyView;
        priceAndFollowBuyView.setFollowBuyOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.dh

            /* renamed from: a  reason: collision with root package name */
            private final cu f23964a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23964a.ag(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23964a = this;
            }
        });
        this.as = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091400);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (!RomOsUtil.d() && !RomOsUtil.c()) {
                dip2px = 0;
            } else {
                dip2px = ScreenUtil.dip2px(1.0f);
            }
            layoutParams2.topMargin = dip2px;
            linearLayout.setLayoutParams(layoutParams2);
        }
    }
}
