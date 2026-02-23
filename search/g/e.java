package com.xunmeng.pinduoduo.search.g;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.SimpleNearbyViewNew;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GoodsSpecialText;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.u;
import com.xunmeng.pinduoduo.search.holder.s;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.r;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20265a;

    private static int A(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar, int i, int i2, int i3, boolean z, boolean z2) {
        TextView b;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, cVar, new Integer(i), new Integer(i2), new Integer(i3), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f20265a, true, 11151);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        TextView f = cVar.f();
        if (f == null) {
            return 0;
        }
        f.setTextSize(1, 13);
        f.setVisibility(0);
        l.O(f, com.xunmeng.android_ui.util.c.l(searchResultEntity));
        int r = r(f, 13, i);
        if (r > i && i2 > 0 && (b = cVar.b()) != null && z) {
            String charSequence = b.getText().toString();
            float b2 = ak.b(b, charSequence) + i3;
            String str = z2 ? "券后" : com.pushsdk.a.d;
            if (b2 > ak.b(b, str)) {
                int i4 = i + i2;
                int x = x(cVar, str, i4);
                i = i4 - x;
                int r2 = r(f, 13, i);
                if (r2 > i) {
                    l.O(b, charSequence);
                    r = r2;
                } else {
                    r = r2 - (i2 - x);
                    if (u.u()) {
                        y(cVar, null, 0);
                    }
                }
            }
        }
        if (r > i) {
            f.setVisibility(8);
            return 0;
        }
        return r;
    }

    private static void B(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar) {
        SimpleNearbyViewNew g;
        List<NearbyGroup.GroupDetail> list;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, cVar}, null, f20265a, true, 11152).f1422a || (g = cVar.g()) == null) {
            return;
        }
        g.setVisibility(8);
        NearbyGroup nearbyGroup = searchResultEntity.getNearbyGroup();
        if (nearbyGroup != null && (list = nearbyGroup.list) != null && l.u(list) > 0) {
            g.e(-1, com.xunmeng.pinduoduo.search.d.b.b);
            g.setGroups(nearbyGroup);
            g.setVisibility(0);
        }
    }

    private static int C(TextView textView, View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, view}, null, f20265a, true, 11154);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null || view == null) {
            return 0;
        }
        int b = p.b(u.S());
        if (b == 1) {
            int i = com.xunmeng.pinduoduo.search.d.b.H;
            textView.setVisibility(0);
            l.O(textView, ImString.getString((int) R.string.app_search_last_line_button_text_one));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = i;
            textView.setLayoutParams(layoutParams);
            l.T(view, 0);
            return i + com.xunmeng.pinduoduo.search.d.b.g;
        } else if (b == 2) {
            int i2 = com.xunmeng.pinduoduo.search.d.b.K;
            textView.setVisibility(0);
            l.O(textView, ImString.getString((int) R.string.app_search_last_line_button_text_two));
            ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
            layoutParams2.width = i2;
            textView.setLayoutParams(layoutParams2);
            l.T(view, 8);
            return i2;
        } else {
            textView.setVisibility(8);
            l.T(view, 8);
            return 0;
        }
    }

    private static void D(com.xunmeng.pinduoduo.search.holder.c cVar, TextView textView, TextView textView2) {
        if (!com.android.efix.d.c(new Object[]{cVar, textView, textView2}, null, f20265a, true, 11156).f1422a && (cVar instanceof com.xunmeng.pinduoduo.search.holder.f) && p.b(u.S()) == 1) {
            ImageView c = cVar.c();
            if (F(c)) {
                E(c, ScreenUtil.dip2px(4.0f));
            } else if (F(textView2) && !TextUtils.isEmpty(textView2.getText())) {
                E(textView2, ScreenUtil.dip2px(4.0f));
            } else if (F(textView)) {
                E(textView, ScreenUtil.dip2px(4.0f));
            }
        }
    }

    private static void E(View view, int i) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, null, f20265a, true, 11158).f1422a || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
        }
    }

    private static boolean F(View view) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, null, f20265a, true, 11160);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return view != null && view.getVisibility() == 0;
    }

    private static boolean G(Goods.PricePrefixIconEntity pricePrefixIconEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{pricePrefixIconEntity}, null, f20265a, true, 11172);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return u.u() && pricePrefixIconEntity != null && pricePrefixIconEntity.getWidth() > 0 && pricePrefixIconEntity.getHeight() > 0 && !TextUtils.isEmpty(pricePrefixIconEntity.getUrl());
    }

    private static String H(SearchResultEntity searchResultEntity, boolean z) {
        boolean z2 = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20265a, true, 11174);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (searchResultEntity.getPriceType() == 2 && !TextUtils.isEmpty(searchResultEntity.getPriceInfo())) {
            z2 = true;
        }
        String pricePrefix = searchResultEntity.getPricePrefix();
        if (z && SearchTagCoupon.f(searchResultEntity.getCouponInfo())) {
            return "限时";
        }
        if (TextUtils.isEmpty(pricePrefix) && z2) {
            return "券后";
        }
        return pricePrefix;
    }

    public static int b(TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView}, null, f20265a, true, 11125);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null) {
            return 0;
        }
        return c(textView, textView.getText().toString());
    }

    public static int c(TextView textView, String str) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, str}, null, f20265a, true, 11126);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null) {
            return 0;
        }
        float b = ak.b(textView, str);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            i = 0 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
        }
        double ceil = Math.ceil(b);
        double paddingLeft = i + textView.getPaddingLeft() + textView.getPaddingRight();
        Double.isNaN(paddingLeft);
        return (int) (ceil + paddingLeft);
    }

    public static void d(View view, int i) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, null, f20265a, true, 11139).f1422a || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i;
        }
    }

    public static TextView f(SearchResultEntity searchResultEntity, Context context, ViewGroup viewGroup, TextView textView, int i) {
        float b;
        float f;
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, context, viewGroup, textView, new Integer(i)}, null, f20265a, true, 11163);
        if (c.f1422a) {
            return (TextView) c.b;
        }
        if (textView != null) {
            textView.setTag(R.id.pdd_res_0x7f090292, false);
            textView.setVisibility(8);
        }
        if (!i(searchResultEntity.getGoodsSpecialText()) && !a.i(searchResultEntity.getImageBanner())) {
            SearchResultEntity.a mallNameTag = searchResultEntity.getMallNameTag();
            if (mallNameTag == null) {
                return textView;
            }
            String str2 = mallNameTag.f20123a;
            if (str2 != null && !str2.isEmpty()) {
                if (textView == null) {
                    textView = new TextView(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, com.xunmeng.pinduoduo.search.d.b.v);
                    layoutParams.gravity = 83;
                    textView.setLayoutParams(layoutParams);
                    textView.setIncludeFontPadding(false);
                    textView.setGravity(17);
                    textView.setTextSize(1, 12.0f);
                    textView.setBackgroundColor(r.b(mallNameTag.c, -67345));
                    textView.setTextColor(r.b(mallNameTag.b, -6135275));
                    textView.setPadding(com.xunmeng.pinduoduo.search.d.b.j, 0, com.xunmeng.pinduoduo.search.d.b.j, 0);
                    z.d(textView);
                    if (viewGroup != null) {
                        viewGroup.addView(textView);
                    }
                }
                float f2 = i * 0.84f;
                if (ak.b(textView, str2) > f2) {
                    TextPaint paint = textView.getPaint();
                    if (l.m(str2) > 3) {
                        str = i.a(str2, l.m(str2) - 3);
                    }
                    float measureText = paint.measureText("...");
                    if (str != null) {
                        f = paint.measureText(str);
                    } else {
                        f = 0.0f;
                    }
                    float f3 = f2 - (measureText + f);
                    int floor = (int) Math.floor(f3 / (b / l.m(str2)));
                    if (ak.b(textView, i.b(str2, 0, floor)) > f3) {
                        int i2 = floor;
                        while (true) {
                            if (i2 <= 0) {
                                break;
                            } else if (ak.b(textView, i.b(str2, 0, i2)) <= f3) {
                                floor = i2;
                                break;
                            } else {
                                i2--;
                            }
                        }
                    } else {
                        int i3 = floor;
                        while (true) {
                            if (i3 >= l.m(str2)) {
                                break;
                            } else if (ak.b(textView, i.b(str2, 0, i3)) > f3) {
                                floor = i3 - 1;
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                    l.O(textView, i.b(str2, 0, floor) + "..." + str);
                } else {
                    l.O(textView, str2);
                }
                textView.setVisibility(0);
                textView.setTag(R.id.pdd_res_0x7f090292, true);
            }
        }
        return textView;
    }

    public static INewSkuHelper g(Context context, u.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, aVar}, null, f20265a, true, 11167);
        if (c.f1422a) {
            return (INewSkuHelper) c.b;
        }
        if (context == null || !(context instanceof Activity) || !h(aVar)) {
            return null;
        }
        String b = aVar.b();
        String e = aVar.e();
        if (b != null && e != null) {
            return new com.xunmeng.pinduoduo.sku_service.helper.a((Activity) context, b, e).J(aVar.c()).T(Math.max(aVar.f(), 1L)).S(aVar.d()).ac();
        }
        return null;
    }

    public static boolean h(u.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f20265a, true, 11170);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar == null || TextUtils.isEmpty(aVar.c()) || TextUtils.isEmpty(aVar.e())) {
            return false;
        }
        return !TextUtils.isEmpty(aVar.b());
    }

    public static boolean i(GoodsSpecialText goodsSpecialText) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goodsSpecialText}, null, f20265a, true, 11176);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (goodsSpecialText == null || TextUtils.isEmpty(goodsSpecialText.getContentText())) ? false : true;
    }

    public static void j(RecyclerView.ViewHolder viewHolder, final com.xunmeng.pinduoduo.search.c cVar) {
        if (com.android.efix.d.c(new Object[]{viewHolder, cVar}, null, f20265a, true, 22763).f1422a) {
            return;
        }
        Object d = com.xunmeng.pinduoduo.arch.foundation.b.f.c(viewHolder).h(f.f20266a).h(g.f20267a).d();
        if (cVar != null && (d instanceof Integer)) {
            cVar.notifyItemChanged(p.b((Integer) d));
        }
        ThreadPool.getInstance().postDelayTaskWithView(viewHolder.itemView, ThreadBiz.Search, "CouponInfoTagView#onFinish", new Runnable(cVar) { // from class: com.xunmeng.pinduoduo.search.g.h

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.search.c f20268a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20268a.ad(true, false);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20268a = cVar;
            }
        }, 500L);
    }

    private static boolean m(SearchResultEntity searchResultEntity) {
        String b;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, null, f20265a, true, 11128);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.search.entity.u repurchaseInfo = searchResultEntity.getRepurchaseInfo();
        return (repurchaseInfo == null || !repurchaseInfo.a() || (b = repurchaseInfo.b()) == null || b.isEmpty()) ? false : true;
    }

    private static void n(View view) {
        if (com.android.efix.d.c(new Object[]{view}, null, f20265a, true, 11130).f1422a || view == null) {
            return;
        }
        l.T(view, 8);
    }

    private static void o(TextView textView, int i) {
        if (com.android.efix.d.c(new Object[]{textView, new Integer(i)}, null, f20265a, true, 11131).f1422a || textView == null) {
            return;
        }
        textView.setTextSize(1, i);
    }

    private static void p(TextView textView) {
        if (com.android.efix.d.c(new Object[]{textView}, null, f20265a, true, 11132).f1422a) {
            return;
        }
        q(textView, 0, 0);
    }

    private static void q(TextView textView, int i, int i2) {
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{textView, new Integer(i), new Integer(i2)}, null, f20265a, true, 11133).f1422a || textView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            z = (textView.getVisibility() != 0 || TextUtils.isEmpty(textView.getText())) ? false : false;
            if (!z) {
                i = 0;
            }
            marginLayoutParams.leftMargin = i;
            if (!z) {
                i2 = 0;
            }
            marginLayoutParams.rightMargin = i2;
        }
    }

    private static int r(TextView textView, int i, int i2) {
        int i3 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, new Integer(i), new Integer(i2)}, null, f20265a, true, 11135);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (textView == null) {
            return 0;
        }
        textView.setTextSize(1, i);
        int b = b(textView);
        while (b > i2) {
            i3--;
            if (i3 < -3) {
                break;
            }
            textView.setTextSize(1, i + i3);
            b = b(textView);
        }
        return b;
    }

    private static void s(com.xunmeng.pinduoduo.search.holder.c cVar) {
        if (com.android.efix.d.c(new Object[]{cVar}, null, f20265a, true, 11136).f1422a) {
            return;
        }
        ImageView c = cVar.c();
        if (com.xunmeng.pinduoduo.search.s.u.u() && c != null) {
            ViewGroup.LayoutParams layoutParams = c.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (cVar instanceof com.xunmeng.pinduoduo.search.holder.f)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
            }
            l.U(c, 4);
            layoutParams.width = 0;
        }
    }

    private static void t(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar) {
        int i;
        if (com.android.efix.d.c(new Object[]{searchResultEntity, cVar}, null, f20265a, true, 11137).f1422a) {
            return;
        }
        n(cVar.a());
        TextView b = cVar.b();
        n(b);
        v(cVar, false);
        s(cVar);
        p(b);
        TextView e = cVar.e();
        if (searchResultEntity.getPriceType() == 1) {
            i = 15;
        } else {
            i = 17;
        }
        o(e, i);
        o(cVar.d(), 12);
        TextView f = cVar.f();
        n(f);
        o(f, 13);
        if (f != null) {
            ViewGroup.LayoutParams layoutParams = f.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                layoutParams2.addRule(1, R.id.pdd_res_0x7f091a6f);
                layoutParams2.leftMargin = com.xunmeng.pinduoduo.search.d.b.e;
            }
        }
        n(cVar.g());
        cVar.h();
        n(cVar.i());
        n(cVar.j());
    }

    private static void u(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity, cVar, new Integer(i), new Integer(i2)}, null, f20265a, true, 11141).f1422a) {
            return;
        }
        TextView e = cVar.e();
        TextView d = cVar.d();
        if (e != null && d != null) {
            d.setTextSize(1, i);
            e.setTextSize(1, i2);
            int priceType = searchResultEntity.getPriceType();
            String priceInfo = searchResultEntity.getPriceInfo();
            if ((priceType != 1 && priceType != 2) || TextUtils.isEmpty(priceInfo)) {
                priceInfo = SourceReFormat.regularFormatPrice(com.xunmeng.android_ui.util.d.c(searchResultEntity));
            }
            l.O(e, com.xunmeng.android_ui.util.c.o(priceInfo, i2));
        }
    }

    private static void v(com.xunmeng.pinduoduo.search.holder.c cVar, boolean z) {
        TextView d;
        int i;
        int i2 = 0;
        if (!com.android.efix.d.c(new Object[]{cVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20265a, true, 11142).f1422a && (d = cVar.d()) != null && (cVar instanceof com.xunmeng.pinduoduo.search.holder.f)) {
            ViewGroup.LayoutParams layoutParams = d.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = 0;
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (z) {
                    i = R.id.pdd_res_0x7f0916c9;
                } else {
                    i = 0;
                }
                layoutParams2.addRule(1, i);
                if (!z) {
                    i2 = R.id.pdd_res_0x7f090780;
                }
                layoutParams2.addRule(5, i2);
            }
        }
    }

    private static int w(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar, int i) {
        int i2;
        int i3 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, cVar, new Integer(i)}, null, f20265a, true, 11143);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        TextView e = cVar.e();
        TextView d = cVar.d();
        if (e == null || d == null) {
            return 0;
        }
        if (searchResultEntity.getPriceType() == 1) {
            i2 = 15;
        } else {
            i2 = 17;
        }
        u(searchResultEntity, cVar, 12, i2);
        int b = b(d);
        int b2 = b(e);
        if (b + b2 > i) {
            while (b + b2 > i) {
                i3--;
                e.setTextSize(1, i2 + i3);
                b2 = b(e);
                d.setTextSize(1, 12 + i3);
                b = b(d);
            }
        }
        return b2 + b;
    }

    private static int x(com.xunmeng.pinduoduo.search.holder.c cVar, String str, int i) {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, str, new Integer(i)}, null, f20265a, true, 11145);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        TextView b = cVar.b();
        if (b == null) {
            return 0;
        }
        if (TextUtils.isEmpty(str)) {
            b.setVisibility(8);
            p(b);
        }
        b.setTextSize(1, 13.0f);
        b.setVisibility(0);
        l.O(b, str);
        q(b, 0, com.xunmeng.pinduoduo.search.d.b.d);
        int b2 = b(b);
        if (b2 > i) {
            b.setVisibility(8);
            p(b);
            b2 = 0;
        }
        if (b2 > 0) {
            z = true;
        }
        v(cVar, z);
        return b2;
    }

    private static int y(com.xunmeng.pinduoduo.search.holder.c cVar, Goods.PricePrefixIconEntity pricePrefixIconEntity, int i) {
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, pricePrefixIconEntity, new Integer(i)}, null, f20265a, true, 11147);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        ImageView c2 = cVar.c();
        if (c2 == null) {
            return 0;
        }
        boolean G = G(pricePrefixIconEntity);
        int i6 = com.xunmeng.pinduoduo.search.d.b.p;
        if (G) {
            i2 = (pricePrefixIconEntity.getWidth() * i6) / pricePrefixIconEntity.getHeight();
        } else {
            i2 = 0;
        }
        if (G && com.xunmeng.pinduoduo.search.d.b.d + i2 <= i) {
            i3 = com.xunmeng.pinduoduo.search.d.b.d + i2;
            GlideUtils.with(c2.getContext()).load(pricePrefixIconEntity.getUrl()).into(c2);
        } else {
            i3 = 0;
        }
        ViewGroup.LayoutParams layoutParams = c2.getLayoutParams();
        layoutParams.width = i2;
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i2 > 0) {
                i4 = com.xunmeng.pinduoduo.search.d.b.d;
            } else {
                i4 = 0;
            }
            marginLayoutParams.rightMargin = i4;
        }
        if (i3 <= 0) {
            i5 = 4;
        }
        l.U(c2, i5);
        return i3;
    }

    private static int z(SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.holder.c cVar, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, cVar, new Integer(i)}, null, f20265a, true, 11149);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!(cVar instanceof s) || !m(searchResultEntity) || com.xunmeng.pinduoduo.search.d.b.ar > i) {
            return 0;
        }
        ((s) cVar).T(searchResultEntity, true);
        return com.xunmeng.pinduoduo.search.d.b.ar;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x016c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.xunmeng.pinduoduo.search.entity.SearchResultEntity r17, boolean r18, android.support.v7.widget.RecyclerView.ViewHolder r19, int r20) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.g.e.e(com.xunmeng.pinduoduo.search.entity.SearchResultEntity, boolean, android.support.v7.widget.RecyclerView$ViewHolder, int):void");
    }
}
