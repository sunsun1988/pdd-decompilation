package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ip extends hp<com.xunmeng.pinduoduo.social.new_moments.a.z> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24081a;
    private final ImageView Q;
    private final TextView R;
    private final View S;
    private final TextView T;
    private final View U;
    private final LinearLayout V;
    private final TextView W;
    private final View X;
    private final TextView Y;
    private final View Z;
    private Moment aa;
    private com.xunmeng.pinduoduo.timeline.new_moments.base.l ab;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.z zVar) {
        String str;
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{zVar}, this, f24081a, false, 23744).f1422a) {
            return;
        }
        Moment moment = zVar.f22316a;
        this.aa = moment;
        if (moment == null) {
            return;
        }
        if (this.y != null) {
            str = this.y.g();
        } else {
            str = "-1";
        }
        this.S.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.b(this, this.U, ImString.get(R.string.app_timeline_mall_favorite_desc_text), ScreenUtil.dip2px(95.0f), this.aa.getMall(), this.aa, str, 1));
        Moment.Mall mall = this.aa.getMall();
        if (mall != null) {
            String mallSales = mall.getMallSales();
            String mallFavInfo = mall.getMallFavInfo();
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.W, mallSales);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, mallFavInfo);
            TextView textView = this.W;
            int i3 = 8;
            if (TextUtils.isEmpty(mallSales)) {
                i = 8;
            } else {
                i = 0;
            }
            textView.setVisibility(i);
            TextView textView2 = this.Y;
            if (TextUtils.isEmpty(mallFavInfo)) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            textView2.setVisibility(i2);
            if (!TextUtils.isEmpty(mallFavInfo) && !TextUtils.isEmpty(mallSales)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.X, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.X, 8);
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.Z.getLayoutParams();
            if (TextUtils.isEmpty(mallFavInfo) && TextUtils.isEmpty(mallSales)) {
                layoutParams.addRule(15);
            } else {
                layoutParams.addRule(15, 0);
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(mall.getMallLogo()).j(com.pushsdk.a.d)).into(this.Q);
            TextView textView3 = this.R;
            if (!mall.isOpen()) {
                i3 = 0;
            }
            textView3.setVisibility(i3);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.R, ImString.get(R.string.app_timeline_is_not_open_text));
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2, 1.0f);
            this.T.setSingleLine();
            this.T.setEllipsize(TextUtils.TruncateAt.END);
            this.T.setLayoutParams(layoutParams2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, mall.getMallName());
            com.xunmeng.pinduoduo.social.common.util.ad.f(this.V, this.aa.getTags().getRight());
        }
        this.ab = new com.xunmeng.pinduoduo.timeline.new_moments.base.l().a(this.S).b(this.aa);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24081a, false, 23745);
        if (c.f1422a) {
            return (Set) c.b;
        }
        return (Set) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(ir.f24083a).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24081a, false, 23746);
        if (c.f1422a) {
            return (View) c.b;
        }
        return (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.is

            /* renamed from: a  reason: collision with root package name */
            private final String f24084a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                View p;
                p = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).p(this.f24084a);
                return p;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24084a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24081a, false, 23747);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.it

            /* renamed from: a  reason: collision with root package name */
            private final String f24085a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Boolean valueOf;
                valueOf = Boolean.valueOf(((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).q(this.f24085a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24085a = str;
            }
        }).j(false));
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24081a, false, 23749);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iu

            /* renamed from: a  reason: collision with root package name */
            private final String f24086a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object r;
                r = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).r(this.f24086a);
                return r;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24086a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24081a, false, 23753);
        if (c.f1422a) {
            return (String) c.b;
        }
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iv

            /* renamed from: a  reason: collision with root package name */
            private final String f24087a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                String s;
                s = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).s(this.f24087a);
                return s;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24087a = str;
            }
        }).j(null);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(final String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24081a, false, 23754);
        if (c.f1422a) {
            return c.b;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ab).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iw

            /* renamed from: a  reason: collision with root package name */
            private final String f24088a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                Object t;
                t = ((com.xunmeng.pinduoduo.timeline.new_moments.base.l) obj).t(this.f24088a);
                return t;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24088a = str;
            }
        }).j(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P(View view) {
        Moment moment;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (moment = this.aa) != null) {
            Moment.Mall mall = moment.getMall();
            if (mall == null) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075iM", "0");
                return;
            }
            String mallId = mall.getMallId();
            try {
                new JSONObject().put("mall_id", mallId);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            Map<String, String> track = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.aa).pageElSn(495851).append("mall_id", mallId).click().track();
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aa).h(ix.f24089a).j(com.pushsdk.a.d);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iN\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075iO\u0005\u0007%s", "0", str);
            } else {
                str = PageUrlJoint.mall("pdd_new_mall", mallId);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jf\u0005\u0007%s", "0", str);
            }
            RouterService.getInstance().go(view.getContext(), str, track);
        }
    }

    public ip(View view) {
        super(view);
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b1f);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb0);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e7d);
        this.S = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iq

                /* renamed from: a  reason: collision with root package name */
                private final ip f24082a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f24082a.P(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24082a = this;
                }
            });
        }
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.U = view.findViewById(R.id.pdd_res_0x7f091de7);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.V = linearLayout;
        this.Z = view.findViewById(R.id.pdd_res_0x7f090ee9);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b8);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0c);
        this.X = view.findViewById(R.id.pdd_res_0x7f0914b0);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = ScreenUtil.dip2px(3.0f);
            linearLayout.setLayoutParams(layoutParams2);
        }
    }
}
