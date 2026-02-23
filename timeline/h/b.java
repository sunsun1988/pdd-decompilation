package com.xunmeng.pinduoduo.timeline.h;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.AvatarFooter;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.TextTag;
import com.xunmeng.pinduoduo.social.common.util.bi;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.social.common.view.PriceAndFollowBuyView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends be {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23359a;
    private final AvatarListLayoutV2 P;
    private final TextView Q;
    private final PriceAndFollowBuyView R;
    private final Space S;
    private final Space T;
    private Moment U;
    private Moment.Goods V;
    private com.xunmeng.pinduoduo.social.common.g.d W;
    private String X;
    private final RoundedImageView k;
    private final TextView l;
    private final TextView m;
    private final TextView n;
    private final View o;
    private final LinearLayout p;
    private final TextView q;
    private final TextView r;
    private final FlexibleConstraintLayout s;
    private final View t;

    private void Y(View view, boolean z) {
        Moment.Goods goods;
        int i;
        if (!com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, this, f23359a, false, 16333).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && this.U != null && (goods = this.V) != null) {
            if (z) {
                i = 8660781;
            } else {
                i = 4022638;
            }
            String b = bi.b(this.W, goods);
            if (TextUtils.isEmpty(b)) {
                b = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V.getGoodsLinkUrl()).j(com.pushsdk.a.d);
            }
            RouterService.getInstance().builder(view.getContext(), b).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.U).pageElSn(i).append("goods_id", this.V.getGoodsId()).append("goods_position", this.V.getPosition()).click().track()).r();
            if (!TextUtils.equals(this.X, "-1")) {
                com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.X, String.valueOf(i), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(g.f23367a).h(h.f23368a).j(com.pushsdk.a.d), this.V.getGoodsId(), com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(i.f23369a).j(0L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.U).h(j.f23370a).j(com.pushsdk.a.d));
            }
        }
    }

    private void Z(AvatarFooter avatarFooter, View view, AvatarListLayoutV2 avatarListLayoutV2, TextView textView) {
        if (com.android.efix.d.c(new Object[]{avatarFooter, view, avatarListLayoutV2, textView}, this, f23359a, false, 16336).f1422a) {
            return;
        }
        if (avatarFooter != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            avatarListLayoutV2.setImages(avatarFooter.getAvatarList());
            com.xunmeng.pinduoduo.rich.g.a(avatarFooter.getText()).c().q(textView);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
    }

    private void aa(int i, boolean z, boolean z2) {
        float f;
        int i2;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f23359a, false, 16337).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.s.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.k.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = this.q.getLayoutParams();
        if (!z && !z2) {
            f = 88.0f;
        } else {
            f = 92.0f;
        }
        int dip2px = ScreenUtil.dip2px(f);
        int dip2px2 = ScreenUtil.dip2px(80.0f);
        if (i == 1) {
            dip2px = ScreenUtil.dip2px(92.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = ScreenUtil.dip2px(1.0f);
            ((ViewGroup.MarginLayoutParams) this.S.getLayoutParams()).topMargin = 0;
            ((ViewGroup.MarginLayoutParams) this.T.getLayoutParams()).bottomMargin = 0;
            this.k.setBorderWidth(0.0f);
            this.k.setCornerRadius(0.0f);
            dip2px2 = dip2px;
        } else {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = ScreenUtil.dip2px(4.0f);
            this.o.setBackgroundColor(this.itemView.getContext().getResources().getColor(R.color.pdd_res_0x7f060277));
            this.k.setBorderWidth(0.0f);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.S.getLayoutParams();
            if (z) {
                i2 = ScreenUtil.dip2px(4.0f);
            } else {
                i2 = 0;
            }
            marginLayoutParams.topMargin = i2;
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.T.getLayoutParams();
            if (z2) {
                i3 = ScreenUtil.dip2px(4.0f);
            }
            marginLayoutParams2.bottomMargin = i3;
            ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = ScreenUtil.dip2px(8.0f);
            this.k.setCornerRadius(ScreenUtil.dip2px(2.0f));
        }
        layoutParams.height = dip2px;
        layoutParams2.width = dip2px2;
        layoutParams2.height = dip2px2;
        this.s.setLayoutParams(layoutParams);
        this.k.setLayoutParams(layoutParams2);
        this.S.requestLayout();
        this.T.requestLayout();
    }

    public static b e(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, null, f23359a, true, 16334);
        if (c.f1422a) {
            return (b) c.b;
        }
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06d8, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ TextTag g(List list) {
        return (TextTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
    }

    public void f(com.xunmeng.pinduoduo.social.common.g.d dVar, Moment moment, final Moment.Goods goods, String str, boolean z, int i, boolean z2) {
        float f;
        int i2;
        CharSequence f2;
        if (com.android.efix.d.c(new Object[]{dVar, moment, goods, str, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f23359a, false, 23516).f1422a || goods == null) {
            return;
        }
        this.W = dVar;
        this.X = str;
        this.U = moment;
        this.V = goods;
        this.itemView.setTag(goods);
        aa(i, z2, z);
        if (i == 1) {
            f = 92.0f;
        } else {
            f = 66.0f;
        }
        int dip2px = ScreenUtil.dip2px(f);
        com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods.getHdThumbUrl()).j(com.pushsdk.a.d)).override(dip2px, dip2px).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(this.k);
        View view = this.o;
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, goods.getGoodsName());
        com.xunmeng.pinduoduo.social.common.util.ad.f(this.p, goods.getTags().getLeft());
        boolean z3 = ScreenUtil.getDisplayWidth() < ScreenUtil.dip2px(360.0f);
        if (dVar == null || !dVar.u()) {
            String goodsReservation = goods.getGoodsReservation();
            boolean isEmpty = TextUtils.isEmpty(goodsReservation);
            TextView textView = this.n;
            if (!isEmpty) {
                f2 = com.xunmeng.pinduoduo.social.common.util.aa.b(goodsReservation);
            } else {
                f2 = com.xunmeng.pinduoduo.social.common.util.aa.f(goods, !z3);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, f2);
            this.n.setTextSize(1, !isEmpty ? 15.0f : 18.0f);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods.getAppendTags()).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(goods) { // from class: com.xunmeng.pinduoduo.timeline.h.k

            /* renamed from: a  reason: collision with root package name */
            private final Moment.Goods f23371a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
            public boolean test(Object obj) {
                return b.h(this.f23371a, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23371a = goods;
            }
        }).h(l.f23372a).h(m.f23373a).j(com.pushsdk.a.d));
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(n.f23374a).h(e.f23365a).j(null);
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.t, 8);
            String b = com.xunmeng.pinduoduo.social.common.util.ac.b("\"" + str2, "…", 20);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075db\u0005\u0007%s", "0", b);
            com.xunmeng.pinduoduo.rich.g.a(b).a(com.xunmeng.pinduoduo.rich.d.m().q(16)).q(this.q);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, "\"");
            this.q.setVisibility(0);
            this.r.setVisibility(0);
        } else {
            this.q.setVisibility(8);
            this.r.setVisibility(8);
            Z((AvatarFooter) com.xunmeng.pinduoduo.arch.foundation.b.f.c(goods).h(f.f23366a).j(null), this.t, this.P, this.Q);
        }
        if (dVar == null || !dVar.u()) {
            this.n.setVisibility(0);
            this.m.setVisibility(0);
            this.R.setVisibility(8);
            return;
        }
        this.n.setVisibility(8);
        this.m.setVisibility(8);
        this.R.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) this.R.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(i > 1 ? 1.0f : 5.0f);
        this.R.requestLayout();
        this.R.a(goods, goods.isShowFollowBuyRed(), com.xunmeng.pinduoduo.timeline.extension.b.b.a(moment.getMomentScid()), moment.getType(), (com.xunmeng.pinduoduo.social.new_moments.a.g.f - com.xunmeng.pinduoduo.social.new_moments.a.g.g) - com.xunmeng.pinduoduo.social.new_moments.a.g.j);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        Y(view, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        Y(view, true);
    }

    public b(View view) {
        super(view);
        int dip2px;
        this.X = "-1";
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091de7);
        this.S = (Space) view.findViewById(R.id.pdd_res_0x7f091594);
        this.T = (Space) view.findViewById(R.id.pdd_res_0x7f091587);
        this.k = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090aa5);
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f0917c0);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f0917bd);
        this.m = (TextView) view.findViewById(R.id.tv_tag);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.o = view.findViewById(R.id.pdd_res_0x7f091dda);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.p = linearLayout;
        FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090654);
        this.s = flexibleConstraintLayout;
        this.t = view.findViewById(R.id.pdd_res_0x7f090e6e);
        this.P = (AvatarListLayoutV2) view.findViewById(R.id.pdd_res_0x7f090184);
        this.Q = (TextView) view.findViewById(R.id.pdd_res_0x7f091890);
        PriceAndFollowBuyView priceAndFollowBuyView = (PriceAndFollowBuyView) view.findViewById(R.id.pdd_res_0x7f091252);
        this.R = priceAndFollowBuyView;
        priceAndFollowBuyView.setFollowBuyOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.c

            /* renamed from: a  reason: collision with root package name */
            private final b f23363a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23363a.j(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23363a = this;
            }
        });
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
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.h.d

            /* renamed from: a  reason: collision with root package name */
            private final b f23364a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23364a.i(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23364a = this;
            }
        });
        if (com.xunmeng.pinduoduo.timeline.b.ap.aL()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            flexibleConstraintLayout.getRender().V(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean h(Moment.Goods goods, List list) {
        return !goods.getAppendTags().isEmpty();
    }
}
