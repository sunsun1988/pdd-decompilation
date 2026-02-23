package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class hq extends hp<com.xunmeng.pinduoduo.social.new_moments.a.x> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24057a;
    private final ImageView S;
    private final TextView T;
    private final View U;
    private final TextView V;
    private final View W;
    private final TextView X;
    private final TextView Y;
    private final View Z;
    private Moment aa;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l ab;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.x xVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{xVar}, this, f24057a, false, 23733).f1422a) {
            return;
        }
        Moment moment = xVar.f22316a;
        this.aa = moment;
        if (moment == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.U.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.W, ImString.get(R.string.app_timeline_brand_favorite_desc_text), ScreenUtil.dip2px(95.0f), this.aa.getBrand(), this.aa, str, 1));
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aa.getBrand()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hs
            private final hq b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.P((Moment.Brand) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.ab = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.U).b(this.aa);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24057a, false, 17117);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(ht.f24059a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24057a, false, 17118);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hu

            /* renamed from: a  reason: collision with root package name */
            private final String f24060a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24060a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24060a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24057a, false, 17119);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hv

            /* renamed from: a  reason: collision with root package name */
            private final String f24061a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24061a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24061a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24057a, false, 17120);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hw

            /* renamed from: a  reason: collision with root package name */
            private final String f24062a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24062a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24062a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24057a, false, 17121);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hx

            /* renamed from: a  reason: collision with root package name */
            private final String f24063a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24063a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24063a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24057a, false, 17122);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hy

            /* renamed from: a  reason: collision with root package name */
            private final String f24064a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24064a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24064a = str;
            }
        }).j(null);
    }

    public hq(View view) {
        super(view);
        this.S = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b1f);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb0);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e7d);
        this.U = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hr

                /* renamed from: a  reason: collision with root package name */
                private final hq f24058a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f24058a.Q(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24058a = this;
                }
            });
        }
        this.V = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.W = view.findViewById(R.id.pdd_res_0x7f091de7);
        this.X = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b8);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.Z = view.findViewById(R.id.pdd_res_0x7f0914b0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(Moment.Brand brand) {
        int i;
        int i2;
        int i3;
        if (!TextUtils.isEmpty(brand.getIconUrl())) {
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(brand.getIconUrl()).build().into(this.S);
        }
        TextView textView = this.T;
        if (brand.isValid()) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, ImString.get(R.string.app_timeline_is_not_open_text));
        long goodsNum = brand.getGoodsNum();
        TextView textView2 = this.X;
        if (goodsNum > 0) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView2.setVisibility(i2);
        com.xunmeng.pinduoduo.rich.g.a(ImString.format(R.string.app_timeline_brand_goods_count_desc, Long.valueOf(goodsNum))).q(this.X);
        TextView textView3 = this.Y;
        if (!TextUtils.isEmpty(brand.getOrderNumShow())) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        textView3.setVisibility(i3);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, brand.getOrderNumShow());
        if (goodsNum > 0 && !TextUtils.isEmpty(brand.getOrderNumShow())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 8);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.V.getLayoutParams();
        if (goodsNum <= 0 && TextUtils.isEmpty(brand.getOrderNumShow())) {
            layoutParams.addRule(15);
        } else {
            layoutParams.addRule(15, 0);
        }
        if (IconTag.validIconTag(brand.getBrandTag())) {
            com.xunmeng.pinduoduo.timeline.service.dk.c(this.V, ImString.get(R.string.app_timeline_share_brand_tag), brand.getBrandName(), ScreenUtil.dip2px(4.0f), 0, false, brand.getBrandTag());
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.V, brand.getBrandName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(final View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a() && this.aa != null) {
            final Map<String, String> track = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.aa).pageElSn(2664421).click().track();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aa.getBrand()).h(hz.f24065a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, track) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ia
                private final View b;
                private final Map c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    String str = (String) obj;
                    RouterService.getInstance().go(this.b.getContext(), str, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = view;
                    this.c = track;
                }
            });
        }
    }
}
