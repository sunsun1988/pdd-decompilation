package com.xunmeng.pinduoduo.goods.dynamic.section.mall;

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonObject;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.comment.MallReviewEntranceInfo;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallEntity;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallOnlineStatus;
import com.xunmeng.pinduoduo.goods.holder.av;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.a.d;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.goods.util.q;
import com.xunmeng.pinduoduo.goods.util.v;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends av implements View.OnClickListener, com.xunmeng.pinduoduo.goods.holder.c, com.xunmeng.pinduoduo.goods.o.b<GoodsMallOnlineStatus> {
    private static final int N = ScreenUtil.dip2px(12.5f);

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15758a;
    private TextView A;
    private int B;
    private ViewGroup C;
    private View D;
    private com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b E;
    private int F;
    private int G;
    private String H;
    private String I;
    private String J;
    private String K;
    private String L;
    private c M;
    private final e O;
    private d.b P;
    public Context b;
    public ae c;
    public String d;
    public FavoriteService e;
    public String f;
    public boolean g;
    private LayoutInflater p;
    private int q;
    private View r;
    private ImageView s;
    private View t;
    private View u;
    private ImageView v;
    private TextView w;
    private TextView x;
    private View y;
    private LinearLayout z;

    private void Q(ae aeVar, m mVar) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{aeVar, mVar}, this, f15758a, false, 7352).f1422a) {
            return;
        }
        X(aeVar);
        if (this.F == 3) {
            z = true;
        }
        V(aeVar, z);
        Z(aeVar);
        ab(aeVar, (this.q - com.xunmeng.pinduoduo.goods.utils.a.aI) - ScreenUtil.dip2px(50.0f), ScreenUtil.dip2px(1.0f));
        ay.r(this.y, ScreenUtil.dip2px(13.5f));
        com.xunmeng.pinduoduo.goods.utils.b.z(this.w, ScreenUtil.dip2px(56.0f));
        com.xunmeng.pinduoduo.goods.utils.b.j(this.x, 8);
        ay.r(this.w, com.xunmeng.pinduoduo.goods.utils.a.y);
        this.O.a(mVar);
    }

    private void S(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7356).f1422a) {
            return;
        }
        ay.l(this.D, com.xunmeng.pinduoduo.goods.utils.a.ax);
        ay.r(this.y, com.xunmeng.pinduoduo.goods.utils.a.t);
        int aj = aj();
        Y(aeVar);
        aa(aeVar, aj);
        ad(aeVar);
        ae(aeVar);
        af(aeVar);
        ah().b(aeVar, true, aj);
    }

    private void T(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7359).f1422a) {
            return;
        }
        int aj = aj();
        Y(aeVar);
        aa(aeVar, aj);
        ad(aeVar);
        ae(aeVar);
        af(aeVar);
        ay.l(this.D, com.xunmeng.pinduoduo.goods.utils.a.as);
        ay.r(this.y, N);
        ah().b(aeVar, false, aj);
    }

    private void U(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7361).f1422a) {
            return;
        }
        int aj = aj();
        Y(aeVar);
        aa(aeVar, aj);
        ad(aeVar);
        ae(aeVar);
        af(aeVar);
        ay.l(this.D, com.xunmeng.pinduoduo.goods.utils.a.as);
        ay.r(this.y, N);
        this.C.setVisibility(0);
        ah().c(aeVar);
    }

    private void V(ae aeVar, boolean z) {
        if (com.android.efix.d.c(new Object[]{aeVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f15758a, false, 7362).f1422a) {
            return;
        }
        GoodsMallEntity goodsMallEntity = aeVar.r;
        int displayWidth = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(152.0f);
        if (goodsMallEntity != null && goodsMallEntity.mallEndorseVo != null) {
            List<GoodsMallEntity.a.c> list = goodsMallEntity.mallEndorseVo.b;
            ah().f15764a.removeAllViews();
            LinearLayout linearLayout = new LinearLayout(this.b);
            linearLayout.setGravity(16);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            marginLayoutParams.topMargin = ScreenUtil.dip2px(1.0f);
            ah().f15764a.addView(linearLayout, marginLayoutParams);
            int dip2px = ScreenUtil.dip2px(2.0f);
            if (!TextUtils.isEmpty(goodsMallEntity.mallEndorseVo.f15814a)) {
                FlexibleTextView flexibleTextView = new FlexibleTextView(linearLayout.getContext());
                flexibleTextView.setText(goodsMallEntity.mallEndorseVo.f15814a);
                flexibleTextView.setGravity(16);
                flexibleTextView.getRender().ai(dip2px);
                flexibleTextView.setPadding(dip2px, 0, dip2px, 0);
                flexibleTextView.setIncludeFontPadding(false);
                flexibleTextView.setTextSize(1, 12.0f);
                TextPaint paint = flexibleTextView.getPaint();
                if (paint != null) {
                    paint.setFakeBoldText(true);
                }
                if (z) {
                    flexibleTextView.setTextColor(-5419);
                    flexibleTextView.getRender().T(0);
                    flexibleTextView.getRender().ab(-5419);
                } else {
                    flexibleTextView.setTextColor(-5739722);
                    flexibleTextView.getRender().T(-3353);
                    flexibleTextView.getRender().ab(-10583);
                }
                flexibleTextView.getRender().aa(1);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams2.rightMargin = ScreenUtil.dip2px(4.0f);
                marginLayoutParams2.topMargin = ScreenUtil.dip2px(0.5f);
                displayWidth -= (int) (ak.b(flexibleTextView, goodsMallEntity.mallEndorseVo.f15814a) + marginLayoutParams2.rightMargin);
                linearLayout.addView(flexibleTextView, marginLayoutParams2);
            }
            if (list != null) {
                boolean z2 = true;
                for (int i = 0; i < l.u(list); i++) {
                    GoodsMallEntity.a.c cVar = (GoodsMallEntity.a.c) l.y(list, i);
                    if (cVar.f15817a == 5) {
                        float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(cVar.b);
                        if (displayWidth <= ScreenUtil.dip2px(76.0f)) {
                            break;
                        }
                        if (0.0f < c && c <= 5.0f) {
                            if (z2) {
                                z2 = false;
                            } else {
                                W(linearLayout, z);
                            }
                            ah().d(c, linearLayout);
                            displayWidth -= ScreenUtil.dip2px(82.0f);
                        }
                    } else {
                        if (!TextUtils.isEmpty(cVar.b)) {
                            TextView textView = new TextView(linearLayout.getContext());
                            textView.setMaxLines(1);
                            textView.setTextSize(1, 13.0f);
                            l.O(textView, cVar.b);
                            if (z) {
                                textView.setTextColor(-3355444);
                            } else {
                                textView.setTextColor(-10987173);
                            }
                            float b = ak.b(textView, cVar.b);
                            if (displayWidth <= b) {
                                break;
                            }
                            if (z2) {
                                displayWidth -= (int) (b + ScreenUtil.dip2px(1.0f));
                                z2 = false;
                            } else {
                                displayWidth -= (int) (b + ScreenUtil.dip2px(9.0f));
                                W(linearLayout, z);
                            }
                            linearLayout.addView(textView);
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        ay.l(this.D, com.xunmeng.pinduoduo.goods.utils.a.as);
        ay.r(this.y, N);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 0);
    }

    private static void W(ViewGroup viewGroup, boolean z) {
        if (com.android.efix.d.c(new Object[]{viewGroup, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15758a, true, 7364).f1422a) {
            return;
        }
        View view = new View(viewGroup.getContext());
        if (z) {
            view.setBackgroundColor(1728053247);
        } else {
            view.setBackgroundColor(1712657686);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ScreenUtil.dip2px(0.5f), ScreenUtil.dip2px(12.0f));
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(4.0f);
        marginLayoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
        viewGroup.addView(view, marginLayoutParams);
    }

    private void X(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7367).f1422a) {
            return;
        }
        int aj = aj();
        Y(aeVar);
        aa(aeVar, aj);
        ad(aeVar);
        ae(aeVar);
        af(aeVar);
        ay.l(this.D, com.xunmeng.pinduoduo.goods.utils.a.as);
        String str = aeVar.p;
        if (!TextUtils.isEmpty(str)) {
            ay.r(this.y, N);
            ah().e(str);
            return;
        }
        ay.r(this.y, com.xunmeng.pinduoduo.goods.utils.a.A);
        ai();
    }

    private void Y(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7371).f1422a) {
            return;
        }
        if (this.F == 3) {
            l.U(this.v, 8);
            return;
        }
        l.U(this.v, 0);
        GlideUtils.with(this.b).load(aeVar.f).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).into(this.v);
    }

    private void Z(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7379).f1422a) {
            return;
        }
        l.U(this.v, 0);
        ViewGroup.LayoutParams layoutParams = this.v.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            layoutParams.height = ScreenUtil.dip2px(50.0f);
            layoutParams.width = ScreenUtil.dip2px(50.0f);
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = ScreenUtil.dip2px(8.0f);
        }
        ImageView imageView = this.v;
        if (imageView instanceof RoundedImageView) {
            ((RoundedImageView) imageView).setCornerRadius(ScreenUtil.dip2px(4.0f));
            ((RoundedImageView) this.v).setBorderColor(335544320);
        }
        ay.l(this.D, -2);
        GlideUtils.with(this.b).load(aeVar.f).placeHolder(R.drawable.pdd_res_0x7f0700d2).error(R.drawable.pdd_res_0x7f0700d2).into(this.v);
    }

    private void aa(ae aeVar, int i) {
        if (com.android.efix.d.c(new Object[]{aeVar, new Integer(i)}, this, f15758a, false, 7383).f1422a) {
            return;
        }
        ab(aeVar, i, 0);
    }

    private void ab(ae aeVar, int i, int i2) {
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{aeVar, new Integer(i), new Integer(i2)}, this, f15758a, false, 7388).f1422a) {
            return;
        }
        if (this.F == 3) {
            this.A.setTextSize(1, 16.0f);
        } else {
            this.A.setTextSize(1, 15.0f);
        }
        if (this.F == 3) {
            this.A.setTextColor(-1);
        } else {
            this.A.setTextColor(-15395562);
        }
        LinearLayout linearLayout = this.z;
        linearLayout.removeViews(1, linearLayout.getChildCount() - 1);
        List<GoodsMallEntity.MallLogo> C = aeVar.C();
        if (C != null && !C.isEmpty()) {
            Iterator V = l.V(C);
            while (V.hasNext()) {
                GoodsMallEntity.MallLogo mallLogo = (GoodsMallEntity.MallLogo) V.next();
                if (mallLogo != null) {
                    int width = mallLogo.getWidth();
                    int height = mallLogo.getHeight();
                    String logoUrl = mallLogo.getLogoUrl();
                    if (width > 0 && height > 0 && !TextUtils.isEmpty(logoUrl)) {
                        ImageView imageView = new ImageView(this.b);
                        int i4 = com.xunmeng.pinduoduo.goods.utils.a.i;
                        int dip2px = ScreenUtil.dip2px(width / 3.0f);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dip2px, ScreenUtil.dip2px(height / 3.0f));
                        if (i2 > 0) {
                            layoutParams.topMargin = i2;
                        }
                        layoutParams.gravity = 17;
                        layoutParams.leftMargin = i4;
                        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                        this.z.addView(imageView, layoutParams);
                        GlideUtils.with(this.b).load(logoUrl).into(imageView);
                        i -= dip2px + i4;
                    }
                }
            }
        }
        l.O(this.A, aeVar.e);
        GoodsMallEntity.b bVar = aeVar.s;
        if (bVar != null && j.aJ()) {
            i -= ac(bVar);
        }
        float f = i;
        if (h.b(this.A.getPaint(), aeVar.e) > f) {
            i3 = 1;
        }
        this.B = i3;
        if (TextUtils.equals("true", j.aI())) {
            this.A.setMaxWidth(i);
        } else {
            q.k(this.A, f);
        }
    }

    private void ad(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7417).f1422a) {
            return;
        }
        String str = aeVar.h;
        if (!TextUtils.isEmpty(str)) {
            l.O(this.w, str);
        }
        if (this.F == 3) {
            this.w.setTextColor(-1);
            this.w.setBackgroundResource(R.drawable.pdd_res_0x7f07053b);
            return;
        }
        this.w.setTextColor(-15395562);
        this.w.setBackgroundResource(R.drawable.pdd_res_0x7f0704e3);
    }

    private void ae(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7422).f1422a) {
            return;
        }
        if (this.F != 3) {
            l.T(this.r, 8);
            return;
        }
        l.T(this.r, 0);
        if (aeVar.D()) {
            l.T(this.t, 8);
            l.T(this.u, 8);
        } else {
            l.T(this.t, 0);
            l.T(this.u, 0);
        }
        String str = aeVar.k;
        if (str != null) {
            com.xunmeng.pinduoduo.goods.util.a.d z = aeVar.z();
            z.c(ag());
            z.e(this.b, str);
        }
    }

    private void af(ae aeVar) {
        if (com.android.efix.d.c(new Object[]{aeVar}, this, f15758a, false, 7428).f1422a) {
            return;
        }
        if (aeVar.A()) {
            this.x.setVisibility(0);
            l.O(this.x, aeVar.j);
            if (this.F == 3) {
                this.x.setTextColor(-855638017);
                ay.r(this.w, com.xunmeng.pinduoduo.goods.utils.a.p);
                return;
            }
            this.x.setTextColor(-6513508);
            ay.r(this.w, com.xunmeng.pinduoduo.goods.utils.a.o);
            return;
        }
        this.x.setVisibility(8);
        if (this.F == 3) {
            ay.r(this.w, com.xunmeng.pinduoduo.goods.utils.a.B);
        } else {
            ay.r(this.w, com.xunmeng.pinduoduo.goods.utils.a.v);
        }
    }

    private d.b ag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15758a, false, 7442);
        if (c.f1422a) {
            return (d.b) c.b;
        }
        if (this.P == null) {
            this.P = new d.b(this.s);
        }
        return this.P;
    }

    private com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b ah() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15758a, false, 7445);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b) c.b;
        }
        if (this.E == null) {
            this.E = new com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b(this.p, this.C);
        }
        return this.E;
    }

    private void ai() {
        com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, f15758a, false, 7448).f1422a && (bVar = this.E) != null) {
            bVar.f();
        }
    }

    private int aj() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15758a, false, 7452);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.F == 3) {
            return (this.q - com.xunmeng.pinduoduo.goods.utils.a.aI) - ak();
        }
        return (this.q - com.xunmeng.pinduoduo.goods.utils.a.aK) - ak();
    }

    private int ak() {
        int z;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15758a, false, 7454);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ae aeVar = this.c;
        if (aeVar == null || !aeVar.A() || (z = ay.z(this.x, this.c.j)) <= com.xunmeng.pinduoduo.goods.utils.a.as) {
            return 0;
        }
        return z - com.xunmeng.pinduoduo.goods.utils.a.as;
    }

    public static b h(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f15758a, true, 7339);
        if (c.f1422a) {
            return (b) c.b;
        }
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c078d, viewGroup, false), layoutInflater);
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: j */
    public void update(GoodsMallOnlineStatus goodsMallOnlineStatus) {
        ae aeVar;
        if (!com.android.efix.d.c(new Object[]{goodsMallOnlineStatus}, this, f15758a, false, 7438).f1422a && (aeVar = this.c) != null) {
            af(aeVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment) {
        if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment}, this, f15758a, false, 7457).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.holder.d.b(this, mVar, productDetailFragment);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void onBind(m mVar, ProductDetailFragment productDetailFragment, int i) {
        String tag;
        int i2;
        boolean z;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment, new Integer(i)}, this, f15758a, false, 7344).f1422a) {
            return;
        }
        if (mVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        if (productDetailFragment == null) {
            tag = com.pushsdk.a.d;
        } else {
            tag = productDetailFragment.getTag();
        }
        this.f = tag;
        ae ak = mVar.ak();
        if (j.z() && !ak.I()) {
            return;
        }
        GoodsMallEntity goodsMallEntity = mVar.c;
        if (goodsMallEntity != null) {
            this.J = goodsMallEntity.getMallSn();
            this.K = goodsMallEntity.getGlobalMallSn();
            this.L = mVar.u();
        }
        R(ak);
        if (j.ar() && this.M != null) {
            GoodsResponse d = mVar.d();
            if (d != null) {
                i2 = d.getStatus();
            } else {
                i2 = 0;
            }
            HashMap hashMap = new HashMap();
            l.K(hashMap, "goods_id", mVar.u());
            l.K(hashMap, "goods_status", String.valueOf(i2));
            l.K(hashMap, "mall_id", ak.d);
            l.K(hashMap, "new_vern", "1");
            c cVar = this.M;
            GoodsMallEntity.c cVar2 = ak.i;
            if (this.F == 3) {
                z = true;
            } else {
                z = false;
            }
            cVar.c(ak, cVar2, z, false, hashMap);
        }
        if (this.F == -1) {
            l.T(this.itemView, 8);
            return;
        }
        l.T(this.itemView, 0);
        this.q = ScreenUtil.getDisplayWidth(this.b);
        int i3 = this.F;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    X(ak);
                } else {
                    S(ak);
                }
            } else {
                T(ak);
            }
        } else {
            U(ak);
        }
        ak.t = this.B;
        if (ak.r != null) {
            z2 = ak.r.isNewMallStyle();
        }
        if (z2) {
            Q(ak, mVar);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Map<String, String> p;
        boolean z;
        Object obj;
        boolean z2 = false;
        if (com.android.efix.d.c(new Object[]{view}, this, f15758a, false, 7430).f1422a || aa.a()) {
            return;
        }
        String str = "0";
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073B1", "0");
        if (view == this.w) {
            p = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.b).b(96515).f("mall_show_type", this.G).n().p();
        } else {
            p = com.xunmeng.pinduoduo.goods.utils.track.b.b(this.b).b(96514).f("mall_show_type", this.G).f("mallname_overlength", this.B).n().p();
        }
        Map<String, String> map = p;
        JSONObject jSONObject = new JSONObject();
        if (j.aq()) {
            if (this.l != null) {
                z2 = this.l.i();
                z = this.l.j();
            } else {
                z = false;
            }
            try {
                if (view == this.w) {
                    jSONObject.putOpt("refer_page_el_sn", 96515);
                } else {
                    jSONObject.putOpt("refer_page_el_sn", 96514);
                }
                if (!z2) {
                    obj = "0";
                } else {
                    obj = "1";
                }
                jSONObject.putOpt("has_played_cycle_photo", obj);
                if (z) {
                    str = "1";
                }
                jSONObject.putOpt("has_played_video", str);
            } catch (JSONException e) {
                Logger.e("GoodsDetail.MallHeaderHolder", e);
            }
        }
        v.a(view.getContext(), this.H, this.I, map, this.d, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c
    public void setItemFlex(ItemFlex itemFlex) {
        if (com.android.efix.d.c(new Object[]{itemFlex}, this, f15758a, false, 7459).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.holder.d.c(this, itemFlex);
    }

    private void R(ae aeVar) {
        this.c = aeVar;
        this.F = aeVar.b;
        this.G = aeVar.c;
        this.H = aeVar.f16049a;
        this.d = aeVar.d;
        this.I = aeVar.g;
    }

    private int ac(final GoodsMallEntity.b bVar) {
        boolean z;
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bVar}, this, f15758a, false, 7397);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!bVar.b) {
            return 0;
        }
        if (this.F == 3) {
            z = true;
        } else {
            z = false;
        }
        final FlexibleLinearLayout flexibleLinearLayout = new FlexibleLinearLayout(this.itemView.getContext());
        flexibleLinearLayout.setOrientation(0);
        flexibleLinearLayout.setGravity(16);
        com.xunmeng.pinduoduo.amui.flexibleview.a.a render = flexibleLinearLayout.getRender();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(49.0f), ScreenUtil.dip2px(21.0f));
        layoutParams.leftMargin = ScreenUtil.dip2px(6.0f);
        render.ai(ScreenUtil.dip2px(3.0f));
        render.aa(ScreenUtil.dip2px(0.5f));
        render.ac(ScreenUtil.dip2px(0.5f));
        final IconSVGView iconSVGView = new IconSVGView(this.itemView.getContext());
        float f = com.xunmeng.pinduoduo.goods.utils.a.o;
        String str2 = "#FFFFFFFF";
        if (z) {
            str = "#FFFFFFFF";
        } else {
            str = "#FFE02E24";
        }
        if (!z) {
            str2 = "#FFC51E14";
        }
        iconSVGView.setSVG("\ue9c6", f, str, str2);
        final LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(9.0f));
        layoutParams2.leftMargin = ScreenUtil.dip2px(6.0f);
        final FlexibleTextView flexibleTextView = new FlexibleTextView(this.itemView.getContext());
        flexibleTextView.setGravity(17);
        flexibleTextView.setTextSize(1, 13.0f);
        final LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        com.xunmeng.pinduoduo.amui.flexibleview.a.b render2 = flexibleTextView.getRender();
        if (z) {
            flexibleTextView.setTextColor(-1);
            render.T(0);
            render.V(1728053247);
            render.ab(-1);
            render.ad(-1);
        } else {
            render2.aI(-2085340);
            render2.aJ(-3858924);
            render.T(-1);
            render.V(-134158);
            render.ab(-2085340);
            render.ad(-2085340);
        }
        final String string = ImString.getString((int) R.string.goods_detail_text_mall_unfollow);
        final String string2 = ImString.getString((int) R.string.goods_detail_text_mall_followed);
        boolean z2 = bVar.c;
        this.g = z2;
        i(flexibleLinearLayout, iconSVGView, layoutParams2, flexibleTextView, layoutParams3, string, string2, z2);
        LinearLayout linearLayout = this.z;
        if (linearLayout != null) {
            linearLayout.addView(flexibleLinearLayout, layoutParams);
        }
        final HashMap hashMap = new HashMap();
        String str3 = this.J;
        if (str3 != null) {
            l.I(hashMap, "mall_sn", str3);
            l.I(hashMap, "page_sn", "10014");
        }
        flexibleLinearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15759a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f15759a, false, 7286).f1422a) {
                    return;
                }
                if (aa.a()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bf", "0");
                    return;
                }
                com.xunmeng.pinduoduo.goods.utils.track.b.b(b.this.itemView.getContext()).n().b(8058325).p();
                if (!b.this.g) {
                    Logger.logI("GoodsDetail.MallHeaderHolder", "点击去关注", "0");
                    b.this.e.unifyPut(b.this.f, 2, b.this.d, new ICommonCallBack() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.1.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f15760a;

                        @Override // com.aimi.android.common.callback.ICommonCallBack
                        public void invoke(int i, Object obj) {
                            JsonObject a2;
                            if (!com.android.efix.d.c(new Object[]{new Integer(i), obj}, this, f15760a, false, 7288).f1422a && i == 0) {
                                b.this.g = true;
                                if (b.this.c != null) {
                                    b.this.c.u(true);
                                }
                                b.i(flexibleLinearLayout, iconSVGView, layoutParams2, flexibleTextView, layoutParams3, string, string2, b.this.g);
                                MallReviewEntranceInfo.a aVar = bVar.f15820a;
                                if (aVar != null && (a2 = aVar.a()) != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(a2.toString());
                                        Logger.logI("GoodsDetail.MallHeaderHolder", "legoData: " + jSONObject, "0");
                                        if (b.this.b instanceof Activity) {
                                            q.n(null, jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL), null, (Activity) b.this.b, jSONObject.optString("name"), false);
                                        }
                                    } catch (Exception e) {
                                        Logger.logE("GoodsDetail.MallHeaderHolder", "Exception: " + e, "0");
                                    }
                                }
                            }
                        }
                    }, hashMap);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073Bs", "0");
                b.this.e.unifyCancel(b.this.f, 2, b.this.d, new ICommonCallBack() { // from class: com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.1.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f15761a;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i, Object obj) {
                        if (!com.android.efix.d.c(new Object[]{new Integer(i), obj}, this, f15761a, false, 7284).f1422a && i == 0) {
                            b.this.g = false;
                            if (b.this.c != null) {
                                b.this.c.u(false);
                            }
                            b.i(flexibleLinearLayout, iconSVGView, layoutParams2, flexibleTextView, layoutParams3, string, string2, b.this.g);
                            String string3 = ImString.getString((int) R.string.goods_detail_text_mall_cancel_follow_toast);
                            if (!TextUtils.isEmpty(string3) && (b.this.b instanceof Activity)) {
                                ActivityToastUtil.showActivityToast((Activity) b.this.b, string3);
                            }
                        }
                    }
                }, hashMap);
            }
        });
        return ScreenUtil.dip2px(55.0f);
    }

    public static void i(FlexibleLinearLayout flexibleLinearLayout, IconSVGView iconSVGView, LinearLayout.LayoutParams layoutParams, FlexibleTextView flexibleTextView, LinearLayout.LayoutParams layoutParams2, String str, String str2, boolean z) {
        if (com.android.efix.d.c(new Object[]{flexibleLinearLayout, iconSVGView, layoutParams, flexibleTextView, layoutParams2, str, str2, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15758a, true, 7409).f1422a) {
            return;
        }
        flexibleLinearLayout.removeAllViews();
        if (!z) {
            flexibleLinearLayout.addView(iconSVGView, layoutParams);
            layoutParams2.leftMargin = ScreenUtil.dip2px(2.0f);
            flexibleTextView.setText(str);
            flexibleLinearLayout.addView(flexibleTextView, layoutParams2);
            return;
        }
        flexibleTextView.setText(str2);
        layoutParams2.leftMargin = ScreenUtil.dip2px(5.0f);
        flexibleLinearLayout.addView(flexibleTextView, layoutParams2);
    }

    public b(View view, LayoutInflater layoutInflater) {
        super(view);
        this.B = 0;
        this.F = -1;
        this.p = layoutInflater;
        this.b = view.getContext();
        this.D = view.findViewById(R.id.pdd_res_0x7f0904a1);
        this.r = view.findViewById(R.id.pdd_res_0x7f090695);
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909dd);
        this.t = view.findViewById(R.id.pdd_res_0x7f091d3b);
        this.u = view.findViewById(R.id.pdd_res_0x7f091ce1);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        this.w = (TextView) view.findViewById(R.id.tv_enter_mall);
        this.y = view.findViewById(R.id.pdd_res_0x7f0904d2);
        this.z = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ecd);
        this.A = (TextView) view.findViewById(R.id.pdd_res_0x7f09197f);
        this.C = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090782);
        this.x = (TextView) view.findViewById(R.id.tv_mall_active_time);
        this.M = new c(view);
        if (j.q()) {
            com.xunmeng.pinduoduo.goods.utils.b.F(this.s, ImageView.ScaleType.FIT_XY);
        }
        this.e = (FavoriteService) Router.build("route_module_service_favorite").getModuleService(FavoriteService.class);
        com.xunmeng.pinduoduo.goods.utils.b.t(this.A, true);
        view.setOnClickListener(this);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.w, this);
        GoodsViewModel fromContext = GoodsViewModel.fromContext(this.b);
        if (fromContext != null) {
            fromContext.getMallOnlineStatusObservable().a(this);
        }
        this.O = new e(view);
    }
}
