package com.xunmeng.pinduoduo.review.f;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.dialog.BottomDialog;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.review.entity.PgcGoods;
import com.xunmeng.pinduoduo.review.f.aj;
import com.xunmeng.pinduoduo.review.h.d;
import com.xunmeng.pinduoduo.review.utils.l;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ak extends ax implements View.OnClickListener, com.xunmeng.pinduoduo.popup.highlayer.a.a, aj.a {
    private TextView A;
    private TextView B;
    private TextView C;
    private TextView D;
    private TextView E;
    private TextView F;
    private TextView G;
    private TextView H;
    private TextView I;
    private TextView J;
    private TextView[] K;
    private LottieAnimationView L;
    private com.xunmeng.pinduoduo.review.entity.h M;
    private az N;
    private View O;
    private View P;
    private PDDFragment Q;
    private PgcGoods.PgcGoodsData R;
    private float S;
    private int T;
    private int U;
    private int V;
    private int W;
    private int X;
    private int Y;
    private boolean Z;
    private int aa;
    private String ab;
    private int ac;
    private boolean ad;
    private int ae;
    private int af;
    private boolean ag;
    private int ah;
    private int ai;
    private an aj;
    private ai ak;
    private aj al;
    private com.xunmeng.pinduoduo.review.h.c am;
    private View n;
    private View o;
    private View p;
    private View q;
    private com.xunmeng.pinduoduo.review.h.d r;
    private IconSVGView s;
    private LinearLayout t;
    private LinearLayout u;
    private LinearLayout v;
    private LinearLayout w;
    private ImageView x;
    private ImageView y;
    private ImageView z;

    private void an(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.pdd_res_0x7f070383);
            if (drawable == null) {
                this.J.setVisibility(8);
                return;
            }
            int i = 0;
            this.J.setVisibility(0);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            int i2 = this.Y;
            drawable.setBounds(0, 0, i2, i2);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (!TextUtils.isEmpty(str)) {
                    i = (int) (i + com.xunmeng.pinduoduo.util.ak.b(this.J, str));
                    if (spannableStringBuilder.length() > 0) {
                        i += this.Y;
                        if (i > this.ai) {
                            break;
                        }
                        spannableStringBuilder.append((CharSequence) " ");
                        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.rich.span.f(drawable), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        spannableStringBuilder.append((CharSequence) str);
                    } else {
                        if (i > this.ai) {
                            break;
                        }
                        spannableStringBuilder.append((CharSequence) str);
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.J, spannableStringBuilder);
            return;
        }
        this.J.setVisibility(8);
    }

    private void ao(com.xunmeng.pinduoduo.review.entity.h hVar) {
        com.xunmeng.pinduoduo.api_review.entity.a aVar = hVar.q;
        if (aVar != null && aVar.h) {
            List<com.xunmeng.pinduoduo.api_review.entity.a> B = hVar.B();
            if (B == null) {
                B = new ArrayList<>();
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(B);
            if (u == 0) {
                B.add(aVar);
            } else if ((u == 1 || u == 2) && !aVar.equals((com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(B, 0))) {
                com.xunmeng.pinduoduo.aop_defensor.l.C(B, 0, aVar);
            }
            hVar.C(B);
        }
    }

    private void ap(com.xunmeng.pinduoduo.review.entity.h hVar) {
        String valueOf;
        int i;
        if (hVar.r) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 0);
            this.w.setVisibility(0);
            this.q.getLayoutParams().height = this.U;
            int i2 = hVar.p;
            boolean e = com.xunmeng.pinduoduo.review.c.a.e();
            Object obj = com.pushsdk.a.d;
            if (e) {
                String c = com.xunmeng.pinduoduo.review.utils.l.c(i2);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.H, c);
                View view = this.n;
                StringBuilder sb = new StringBuilder();
                sb.append(ImString.getString((int) R.string.app_review_reply_icon_desc));
                String str = obj;
                if (i2 != 0) {
                    str = c;
                }
                sb.append(str);
                com.xunmeng.pinduoduo.review.utils.t.j(view, sb.toString());
            } else {
                TextView textView = this.H;
                if (i2 == 0) {
                    valueOf = ImString.getString((int) R.string.app_review_reply_no_comment);
                } else {
                    valueOf = String.valueOf(i2);
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, valueOf);
                View view2 = this.n;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(ImString.getString((int) R.string.app_review_reply_icon_desc));
                Object obj2 = obj;
                if (i2 != 0) {
                    obj2 = Integer.valueOf(i2);
                }
                sb2.append(obj2);
                com.xunmeng.pinduoduo.review.utils.t.j(view2, sb2.toString());
            }
            List<com.xunmeng.pinduoduo.api_review.entity.a> B = hVar.B();
            if (B != null && !B.isEmpty()) {
                this.w.setVisibility(0);
                i = 0;
                for (int i3 = 0; i3 < this.ae; i3++) {
                    if (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(B)) {
                        this.K[i3].setVisibility(0);
                        com.xunmeng.pinduoduo.api_review.entity.a aVar = (com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(B, i3);
                        if (aVar == null) {
                            this.K[i3].setVisibility(8);
                        } else {
                            i++;
                            aq(this.K[i3], aVar);
                        }
                    } else {
                        this.K[i3].setVisibility(8);
                    }
                }
                if (i2 > 2) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.I, new SpannableString(ImString.format(R.string.app_review_reply_go_reply_text, Integer.valueOf(i2))));
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
                }
            } else {
                this.q.getLayoutParams().height = this.V;
                this.w.setVisibility(8);
                i = 0;
            }
            if (i == 1) {
                this.K[0].setMaxLines(2);
                return;
            } else {
                this.K[0].setMaxLines(1);
                return;
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.n, 8);
        this.w.setVisibility(8);
        this.q.getLayoutParams().height = this.V;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void aq(android.widget.TextView r17, com.xunmeng.pinduoduo.api_review.entity.a r18) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.review.f.ak.aq(android.widget.TextView, com.xunmeng.pinduoduo.api_review.entity.a):void");
    }

    private void ar(int i, boolean z, boolean z2) {
        if (!z2) {
            if (z) {
                i++;
            } else if (i != 0) {
                i--;
            }
        }
        com.xunmeng.pinduoduo.review.entity.h hVar = this.M;
        if (hVar != null) {
            hVar.e = i;
            this.M.f = z;
            if (z2) {
                this.r.k(this.M.j, this.ab, this.M.f19782a);
            }
        }
        this.Z = z;
        this.aa = i;
        if (z) {
            this.s.setSVG(ImString.get(R.string.app_review_reply_like_icon), this.S, ImString.get(R.string.app_review_reply_like_icon_select_color), ImString.get(R.string.app_review_reply_like_icon_select_pressed_color));
            com.xunmeng.pinduoduo.review.utils.g.c(this.G, -2085340, -3858924);
            if (!z2 && this.ad) {
                com.xunmeng.pinduoduo.review.utils.l.e(this.L, this.s);
            }
        } else {
            this.s.setSVG(ImString.get(R.string.app_review_reply_no_like_icon), this.S, ImString.get(R.string.app_review_pgc_like_icon_no_select_color), ImString.get(R.string.app_review_pgc_like_icon_no_select_pressed_color));
            com.xunmeng.pinduoduo.review.utils.g.c(this.G, -15395562, -10987173);
            this.L.setVisibility(8);
            this.s.setVisibility(0);
        }
        String d = com.xunmeng.pinduoduo.review.utils.l.d(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.G, d);
        LinearLayout linearLayout = this.u;
        StringBuilder sb = new StringBuilder();
        sb.append(ImString.getString((int) R.string.app_review_favour_icon_desc));
        if (i == 0) {
            d = com.pushsdk.a.d;
        }
        sb.append(d);
        com.xunmeng.pinduoduo.review.utils.t.j(linearLayout, sb.toString());
    }

    private void as() {
        this.P.setOnClickListener(this);
        this.p.setOnClickListener(this);
    }

    private void at(com.xunmeng.pinduoduo.review.h.c cVar) {
        PgcGoods.PgcGoodsData pgcGoodsData;
        this.R = cVar.j;
        if (cVar.i && (pgcGoodsData = this.R) != null && !TextUtils.isEmpty(pgcGoodsData.getHdUrl())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.O, 0);
            this.O.setOnClickListener(this);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 0);
            this.D.setVisibility(0);
            this.E.setVisibility(0);
            this.F.setVisibility(0);
            GlideUtils.with(this.itemView.getContext()).load(this.R.getHdUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.y);
            com.xunmeng.pinduoduo.review.utils.g.g(this.D, this.ah, this.R.getGoodsName());
            SpannableString spannableString = new SpannableString(ImString.format(R.string.app_review_pgc_price_symbol, new Object[0]) + this.R.getPrice());
            spannableString.setSpan(new AbsoluteSizeSpan(12, true), 0, 1, 33);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.E, spannableString);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.F, this.R.getSalesTip());
            return;
        }
        this.O.setOnClickListener(null);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.O, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.y, 8);
        this.D.setVisibility(8);
        this.E.setVisibility(8);
        this.F.setVisibility(8);
    }

    private void au(View view) {
        com.xunmeng.pinduoduo.review.entity.h hVar = this.M;
        if (hVar == null) {
            return;
        }
        if (TextUtils.isEmpty(hVar.v)) {
            av(this.M.m);
            return;
        }
        EventTrackSafetyUtils.with(this.Q).pageElSn(2349989).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074G9", "0");
        RouterService.getInstance().go(view.getContext(), this.M.v, null);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        Logger.logI("CommentPgcHolder", jSONObject.toString(), "0");
        String optString = jSONObject.optString("reply_list");
        if (!TextUtils.isEmpty(optString)) {
            int optInt = jSONObject.optInt("reply_count");
            List fromJson2List = JSONFormatUtils.fromJson2List(optString, com.xunmeng.pinduoduo.api_review.entity.a.class);
            com.xunmeng.pinduoduo.review.entity.h hVar = this.M;
            if (hVar != null) {
                com.xunmeng.pinduoduo.review.utils.l.b(hVar, optInt, fromJson2List);
                ap(this.M);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.review.f.aj.a
    public void b(boolean z) {
        EventTrackSafetyUtils.with(this.Q).pageElSn(4402183).click().track();
        this.ak.c(z);
        BottomDialog.i(this.Q.getFragmentManager()).m(true).n(0.8f).o(R.style.pdd_res_0x7f110214).l(R.layout.pdd_res_0x7f0c0450).k(this.ak).p();
    }

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public void c(com.xunmeng.pinduoduo.review.h.c cVar, PDDFragment pDDFragment, int i) {
        int i2;
        if (cVar == null) {
            k();
            return;
        }
        this.am = cVar;
        com.xunmeng.pinduoduo.review.entity.h B = cVar.B(i);
        this.M = B;
        if (B == null) {
            k();
            return;
        }
        l();
        this.ag = cVar.i;
        this.Q = pDDFragment;
        ai aiVar = new ai(this.M, pDDFragment);
        this.ak = aiVar;
        this.al.e(aiVar.b(), this.M, this, this.Q);
        this.aj.b(this.M.G(), this.Q);
        this.ab = cVar.f19866a;
        this.N.a(i, cVar, this.M, pDDFragment);
        if (!TextUtils.isEmpty(this.M.c)) {
            GlideUtils.with(this.itemView.getContext()).load(this.M.c).error(R.drawable.pdd_res_0x7f0704a5).into(this.z);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, this.M.d);
        com.xunmeng.pinduoduo.review.utils.t.j(this.P, this.M.d);
        if (this.M.l) {
            com.xunmeng.pinduoduo.review.utils.g.f(this.x, this.itemView.getContext(), this.M.k, com.xunmeng.pinduoduo.review.utils.g.f19890a, com.xunmeng.pinduoduo.review.utils.g.b);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.x, 8);
        }
        if (!TextUtils.isEmpty(this.M.o)) {
            this.B.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, this.M.o);
        } else {
            this.B.setVisibility(8);
        }
        if (this.C.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.C.getLayoutParams();
            if (this.B.getVisibility() == 0) {
                i2 = this.W;
            } else {
                i2 = this.X;
            }
            marginLayoutParams.topMargin = i2;
        }
        this.C.setMaxLines(this.ac);
        com.xunmeng.pinduoduo.review.utils.p.a(this.C, this.v, com.xunmeng.pinduoduo.review.utils.h.e(this.M.h), this.ac);
        at(cVar);
        as();
        if (!this.M.t) {
            ao(this.M);
        }
        ar(this.M.e, this.M.f, true);
        ap(this.M);
        an(this.M.H());
    }

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public void e() {
        this.N.b();
        this.al.g();
    }

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public boolean f() {
        return this.N.d();
    }

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public boolean g(int i) {
        return this.N.e(i);
    }

    @Override // com.xunmeng.pinduoduo.review.f.ax
    public void h() {
        this.N.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(boolean z) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.Q)) {
            return;
        }
        if (z) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_review_default_fav_toast_success));
        }
        ar(this.aa, z, false);
    }

    public ak(View view, LayoutInflater layoutInflater) {
        super(view);
        this.S = ScreenUtil.dip2px(16.0f);
        this.T = ScreenUtil.dip2px(24.0f);
        this.U = ScreenUtil.dip2px(19.0f);
        this.V = ScreenUtil.dip2px(10.0f);
        this.W = ScreenUtil.dip2px(6.0f);
        this.X = ScreenUtil.dip2px(9.0f);
        this.Y = ScreenUtil.dip2px(13.0f);
        this.ac = 20;
        this.ae = 2;
        this.af = 6;
        this.z = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.n = view.findViewById(R.id.pdd_res_0x7f090f3f);
        this.s = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908de);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.x = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a70);
        this.p = view.findViewById(R.id.pdd_res_0x7f091de1);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f0917ed);
        this.v = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e55);
        this.C = (TextView) view.findViewById(R.id.tv_content);
        this.O = view.findViewById(R.id.pdd_res_0x7f090332);
        this.y = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aad);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.E = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c5);
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f0918be);
        this.al = new aj(view);
        this.t = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f5a);
        this.u = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e4e);
        this.G = (TextView) view.findViewById(R.id.pdd_res_0x7f09186d);
        this.J = (TextView) view.findViewById(R.id.pdd_res_0x7f091bd5);
        this.q = view.findViewById(R.id.pdd_res_0x7f091dda);
        this.P = view.findViewById(R.id.pdd_res_0x7f090333);
        this.o = view.findViewById(R.id.pdd_res_0x7f090e6d);
        this.I = (TextView) view.findViewById(R.id.pdd_res_0x7f0918b0);
        this.K = new TextView[]{(TextView) view.findViewById(R.id.pdd_res_0x7f091ae5), (TextView) view.findViewById(R.id.pdd_res_0x7f091ae6)};
        this.w = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e8c);
        this.H = (TextView) view.findViewById(R.id.pdd_res_0x7f091363);
        this.aj = new an(view, layoutInflater);
        this.N = new az(view);
        com.xunmeng.pinduoduo.review.h.d dVar = new com.xunmeng.pinduoduo.review.h.d(true);
        this.r = dVar;
        dVar.l("24306");
        this.n.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.u.setOnClickListener(this);
        this.o.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.B.getPaint().setFakeBoldText(true);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f090181);
        this.L = lottieAnimationView;
        lottieAnimationView.setRepeatCount(0);
        if (!this.ad) {
            com.xunmeng.pinduoduo.review.utils.l.f(this.L, 0, new l.a(this) { // from class: com.xunmeng.pinduoduo.review.f.al
                private final ak b;

                @Override // com.xunmeng.pinduoduo.review.utils.l.a
                public void a(boolean z) {
                    this.b.j(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        this.y.setColorFilter(new PorterDuffColorFilter(134217728, PorterDuff.Mode.SRC_OVER));
        this.ah = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(104.0f);
        this.ai = ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(156.0f);
    }

    private void av(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap(2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "current_sn", "24306");
        EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.Q).pageElSn(2349989);
        com.xunmeng.pinduoduo.review.entity.h hVar = this.M;
        if (hVar == null) {
            str2 = com.pushsdk.a.d;
        } else {
            str2 = hVar.f19782a;
        }
        pageElSn.appendSafely("pgc_id", str2).appendSafely("goods_id", this.ab).click().track();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074GM\u0005\u0007%s", "0", str);
        com.xunmeng.pinduoduo.review.utils.f.b(str, this.Q, "reviews_task_modal", hashMap);
    }

    public static ak d(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return new ak(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0446, viewGroup, false), layoutInflater);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Context context;
        if (com.xunmeng.pinduoduo.util.aa.a() || !com.xunmeng.pinduoduo.util.x.c(this.Q) || this.M == null || (context = this.Q.getContext()) == null) {
            return;
        }
        if (view != this.P && view != this.p) {
            if (view == this.t) {
                EventTrackSafetyUtils.with(this.Q).pageElSn(3010631).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ek", "0");
                com.xunmeng.pinduoduo.review.utils.c.a(this.itemView.getContext(), this.M, this.R, true, this.ag);
                return;
            } else if (view == this.u) {
                EventTrackSafetyUtils.with(this.Q).pageElSn(3010782).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
                if (!com.aimi.android.common.auth.b.K()) {
                    com.xunmeng.pinduoduo.review.utils.i.a(context, null);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074EQ\u0005\u0007%b", "0", Boolean.valueOf(this.Z));
                this.r.i(com.xunmeng.pinduoduo.review.utils.r.e(this.Q), this.Z, true, new d.a(this) { // from class: com.xunmeng.pinduoduo.review.f.am
                    private final ak b;

                    @Override // com.xunmeng.pinduoduo.review.h.d.a
                    public void a(boolean z) {
                        this.b.i(z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                    }
                });
                return;
            } else if (view == this.O) {
                EventTrackSafetyUtils.with(this.Q).pageElSn(3015091).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
                PgcGoods.PgcGoodsData pgcGoodsData = this.R;
                if (pgcGoodsData != null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074Fw", "0", pgcGoodsData.getJumpUrl());
                    RouterService.getInstance().go(this.itemView.getContext(), this.R.getJumpUrl(), null);
                    return;
                }
                return;
            } else if (view == this.n || view == this.o || view == this.w) {
                if (view == this.w || view == this.o) {
                    EventTrackSafetyUtils.with(this.Q).pageElSn(3672835).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
                }
                if (view == this.n) {
                    EventTrackSafetyUtils.with(this.Q).pageElSn(3672776).appendSafely("pgc_id", this.M.f19782a).appendSafely("goods_id", this.ab).click().track();
                }
                if (!com.aimi.android.common.auth.b.K()) {
                    com.xunmeng.pinduoduo.review.utils.i.a(context, null);
                    return;
                }
                HashMap hashMap = new HashMap(4);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", this.M.j);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pgc_id", this.M.f19782a);
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", this.ab);
                com.xunmeng.pinduoduo.review.utils.f.e(com.xunmeng.pinduoduo.review.utils.r.c(context), hashMap, this);
                return;
            } else {
                return;
            }
        }
        au(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(boolean z) {
        this.ad = z;
    }
}
