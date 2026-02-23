package com.xunmeng.pinduoduo.search.g;

import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.entity.i;
import com.xunmeng.pinduoduo.search.fragment.bg;
import com.xunmeng.pinduoduo.search.holder.s;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20258a;
    private static TextPaint l;

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener, MainSearchViewModel mainSearchViewModel, bg bgVar) {
        RecyclerView.ViewHolder viewHolder = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, onClickListener, mainSearchViewModel, bgVar}, null, f20258a, true, 11124);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (mainSearchViewModel.a()) {
            com.xunmeng.android_ui.c b = com.xunmeng.android_ui.c.b(layoutInflater, viewGroup, com.xunmeng.pinduoduo.app_search_common.b.a.ac);
            b.itemView.setOnClickListener(onClickListener);
            return b;
        }
        if (u.n() && bgVar != null) {
            viewHolder = bgVar.f(1);
        }
        if (viewHolder == null) {
            viewHolder = s.K(layoutInflater, viewGroup, com.xunmeng.pinduoduo.app_search_common.b.a.ac);
        }
        ((s) viewHolder).J();
        viewHolder.itemView.setOnClickListener(onClickListener);
        return viewHolder;
    }

    public static void e(SearchResultEntity searchResultEntity, s sVar, com.xunmeng.pinduoduo.search.c cVar) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity, sVar, cVar}, null, f20258a, true, 11153).f1422a) {
            return;
        }
        searchResultEntity.setOnImageBottomViewType(i.f20129a);
        e.j(sVar, cVar);
    }

    public static boolean f(com.xunmeng.pinduoduo.search.viewmodel.a aVar, SearchResultEntity searchResultEntity) {
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, searchResultEntity}, null, f20258a, true, 11155);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (aVar.af() || searchResultEntity == null) {
            return false;
        }
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getImageUrl();
        }
        if (!TextUtils.isEmpty(str) || TextUtils.isEmpty(searchResultEntity.getLong_thumb_url())) {
            return false;
        }
        return true;
    }

    public static boolean g(List<com.xunmeng.pinduoduo.search.entity.b.a> list, boolean z, int i, int i2) {
        int i3;
        SearchResultEntity e;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2)}, null, f20258a, true, 11157);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (z) {
            i3 = i + 1;
        } else {
            i3 = i - 1;
        }
        if (i3 < 0 || i3 >= l.u(list) || (e = ((com.xunmeng.pinduoduo.search.entity.b.a) l.y(list, i3)).e()) == null) {
            return false;
        }
        if (l.u(e.getTagList()) <= 0 && !e.hasValidSkuFilterInfo() && !e.isShowRepurchaseInfo() && ((!z || !p(e, i2)) && !SearchTagCoupon.f(e.getCouponInfo()))) {
            return false;
        }
        return true;
    }

    public static boolean h(Goods.HdUrlInfo hdUrlInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{hdUrlInfo}, null, f20258a, true, 11159);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return hdUrlInfo != null && hdUrlInfo.getWidth() < hdUrlInfo.getHeight() && hdUrlInfo.getWidth() > 0;
    }

    public static boolean j(SearchResultEntity.a aVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f20258a, true, 11161);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (aVar == null || TextUtils.isEmpty(aVar.f20123a)) ? false : true;
    }

    private static void m(SearchResultEntity searchResultEntity) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, null, f20258a, true, 11138).f1422a || searchResultEntity.getOnImageBottomViewType() != i.f20129a) {
            return;
        }
        if (e.i(searchResultEntity.getGoodsSpecialText())) {
            searchResultEntity.setOnImageBottomViewType(i.b);
        } else if (searchResultEntity.hasValidSkuFilterInfo()) {
            searchResultEntity.setOnImageBottomViewType(i.c);
        } else if (u.z() && SearchTagCoupon.f(searchResultEntity.getCouponInfo())) {
            searchResultEntity.setOnImageBottomViewType(i.d);
        } else if (!searchResultEntity.getTagList().isEmpty()) {
            searchResultEntity.setOnImageBottomViewType(i.e);
        } else if (i(searchResultEntity.getImageBanner())) {
            searchResultEntity.setOnImageBottomViewType(i.f);
        } else if (j(searchResultEntity.getMallNameTag())) {
            searchResultEntity.setOnImageBottomViewType(i.g);
        }
    }

    private static boolean o(SearchResultEntity searchResultEntity) {
        String b;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, null, f20258a, true, 11144);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.search.entity.u repurchaseInfo = searchResultEntity.getRepurchaseInfo();
        return (repurchaseInfo == null || !repurchaseInfo.a() || (b = repurchaseInfo.b()) == null || b.isEmpty()) ? false : true;
    }

    private static boolean p(SearchResultEntity searchResultEntity, int i) {
        boolean z;
        int i2;
        boolean z2;
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity, new Integer(i)}, null, f20258a, true, 11146);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!o(searchResultEntity)) {
            return false;
        }
        if (l == null) {
            l = new TextPaint();
        }
        float f = 0.0f;
        if (searchResultEntity.getPriceType() == 2 && !TextUtils.isEmpty(searchResultEntity.getPriceInfo())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = searchResultEntity.getPriceInfo();
        }
        if (TextUtils.isEmpty(str)) {
            str = com.xunmeng.android_ui.util.d.b(searchResultEntity);
        }
        if (z) {
            l.setTextSize(com.xunmeng.pinduoduo.search.d.b.ai);
            f = 0.0f + l.measureText("券后") + com.xunmeng.pinduoduo.search.d.b.d;
        }
        l.setTextSize(com.xunmeng.pinduoduo.search.d.b.p);
        float measureText = f + l.measureText("¥") + com.xunmeng.pinduoduo.search.d.b.b;
        TextPaint textPaint = l;
        if (searchResultEntity.getPriceType() == 1) {
            i2 = com.xunmeng.pinduoduo.search.d.b.r;
        } else {
            i2 = com.xunmeng.pinduoduo.search.d.b.u;
        }
        textPaint.setTextSize(i2);
        float measureText2 = i - (measureText + l.measureText(str));
        if (measureText2 >= com.xunmeng.pinduoduo.search.d.b.ar) {
            z2 = true;
        } else {
            z2 = false;
        }
        searchResultEntity.setShowRepurchaseInfo(z2);
        if (measureText2 < com.xunmeng.pinduoduo.search.d.b.ar) {
            return false;
        }
        return true;
    }

    private static boolean q(SearchResultEntity searchResultEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, null, f20258a, true, 11148);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.search.entity.u repurchaseInfo = searchResultEntity.getRepurchaseInfo();
        if (repurchaseInfo == null) {
            return false;
        }
        return !TextUtils.isEmpty(repurchaseInfo.c());
    }

    public static void c(final RecyclerView.ViewHolder viewHolder, SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.viewmodel.a aVar, int i, final SearchResultApmViewModel searchResultApmViewModel, boolean z) {
        boolean z2;
        String str;
        String str2;
        boolean z3;
        Goods.HdUrlInfo hdUrlInfo;
        if (com.android.efix.d.c(new Object[]{viewHolder, searchResultEntity, aVar, new Integer(i), searchResultApmViewModel, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20258a, true, 11127).f1422a || !(viewHolder instanceof com.xunmeng.android_ui.c) || searchResultEntity == null) {
            return;
        }
        boolean f = f(aVar, searchResultEntity);
        if (searchResultEntity.need_ad_logo && com.xunmeng.pinduoduo.util.c.b(searchResultEntity)) {
            z2 = true;
        } else {
            z2 = false;
        }
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getImageUrl();
            str2 = searchResultEntity.getHd_thumb_wm();
        } else {
            str = null;
            str2 = null;
        }
        if (f && TextUtils.isEmpty(str)) {
            str = searchResultEntity.getLong_thumb_url();
            str2 = searchResultEntity.getLong_thumb_wm();
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getHd_url();
            str2 = searchResultEntity.getHd_thumb_wm();
            z3 = !TextUtils.isEmpty(str);
        } else {
            z3 = false;
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getThumb_url();
            str2 = searchResultEntity.getThumb_wm();
        }
        String str3 = str;
        String str4 = str2;
        com.xunmeng.android_ui.c cVar = (com.xunmeng.android_ui.c) viewHolder;
        cVar.e(searchResultEntity, z, f, z2, false, true);
        viewHolder.itemView.setTag(Integer.valueOf(i));
        Goods.HdUrlInfo hdUrlInfo2 = searchResultEntity.getHdUrlInfo();
        if (!z3) {
            hdUrlInfo = null;
        } else {
            hdUrlInfo = hdUrlInfo2;
        }
        boolean h = h(hdUrlInfo);
        boolean z4 = z2;
        cVar.bindImageBottomCover(h, 0.0f, z4, -328966, searchResultEntity.mall_style, searchResultEntity.mall_name, true, DoubleHolderDefaultHelper.b, searchResultEntity.getGoodsSpecialText());
        searchResultEntity.setDisplayedImageUrl(str3);
        cVar.f(hdUrlInfo, str3, str4, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.g.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20259a;

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z5, boolean z6) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z5 ? (byte) 1 : (byte) 0), new Byte(z6 ? (byte) 1 : (byte) 0)}, this, f20259a, false, 22715);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (SearchResultApmViewModel.this.w() && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(l.q(viewHolder.itemView.getContext()))) {
                    SearchResultApmViewModel.this.v();
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z5) {
                return false;
            }
        }, f, new com.xunmeng.android_ui.transforms.b(viewHolder.itemView.getContext(), 0.0f, z4, -328966, searchResultEntity.mall_style, searchResultEntity.mall_name, com.xunmeng.pinduoduo.app_search_common.b.a.ac, ScreenUtil.dip2px(8.0f), searchResultEntity.getGoodsSpecialText(), h));
        TextView textView = cVar.f2104a;
        if (textView != null && textView.getVisibility() == 0) {
            CharSequence text = textView.getText();
            searchResultEntity.setPrefixText(text != null ? text.toString() : null);
            return;
        }
        searchResultEntity.setPrefixText(null);
    }

    public static boolean i(Goods.ImageBanner imageBanner) {
        if (imageBanner != null) {
            return true;
        }
        return false;
    }

    private static void n(final s sVar, SearchResultEntity searchResultEntity, int i, List<com.xunmeng.pinduoduo.search.entity.b.a> list, int i2, com.xunmeng.pinduoduo.search.c cVar, boolean z, com.xunmeng.pinduoduo.search.viewmodel.a aVar, final SearchResultApmViewModel searchResultApmViewModel) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{sVar, searchResultEntity, new Integer(i), list, new Integer(i2), cVar, new Byte(z ? (byte) 1 : (byte) 0), aVar, searchResultApmViewModel}, null, f20258a, true, 11140).f1422a || searchResultEntity == null) {
            return;
        }
        boolean N = u.N();
        if (N) {
            m(searchResultEntity);
        }
        sVar.U(aVar.aH());
        e.e(searchResultEntity, false, sVar, sVar.u);
        if (sVar.A != null && sVar.A.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        searchResultEntity.setShowRepurchaseInfo(z2);
        if (!N && z2 && q(searchResultEntity)) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean hasValidSkuFilterInfo = searchResultEntity.hasValidSkuFilterInfo();
        if (!N && g(list, z, i, sVar.u)) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!N && cVar.t(z, i2)) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (hasValidSkuFilterInfo || z3) {
            searchResultEntity.setTagList(null);
        }
        r(sVar, searchResultEntity, aVar.af(), !searchResultEntity.getTagList().isEmpty(), z4, z5, z3, hasValidSkuFilterInfo, cVar);
        if (searchResultEntity.need_ad_logo && com.xunmeng.pinduoduo.util.c.b(searchResultEntity)) {
            z6 = true;
        } else {
            z6 = false;
        }
        sVar.L(searchResultEntity, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.g.a.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20260a;

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z7, boolean z8) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z7 ? (byte) 1 : (byte) 0), new Byte(z8 ? (byte) 1 : (byte) 0)}, this, f20260a, false, 22714);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                if (SearchResultApmViewModel.this.w() && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(l.q(sVar.itemView.getContext()))) {
                    SearchResultApmViewModel.this.v();
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z7) {
                return false;
            }
        }, f(aVar, searchResultEntity), searchResultEntity.getHdUrlInfo(), z6, aVar.aH());
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo == null) {
            str = null;
        } else {
            str = creativeAdInfo.getTitle();
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getGoods_name();
        }
        if (searchResultEntity.iconList != null && !searchResultEntity.iconList.isEmpty()) {
            sVar.N(searchResultEntity.iconList, searchResultEntity.goods_name, searchResultEntity.getTagStyle());
        } else {
            sVar.O(searchResultEntity.icon, str, searchResultEntity.getTagStyle());
        }
        sVar.P(searchResultEntity.isBrowsed());
        sVar.itemView.setTag(R.id.pdd_res_0x7f090294, Integer.valueOf(i2));
        if (sVar.v != null && sVar.v.getVisibility() == 0) {
            CharSequence text = sVar.v.getText();
            if (text == null) {
                str2 = null;
            } else {
                str2 = text.toString();
            }
            searchResultEntity.setPrefixText(str2);
        } else {
            searchResultEntity.setPrefixText(null);
        }
        if (N) {
            if (sVar.o != null) {
                sVar.o.setVisibility(8);
            }
            sVar.Z(com.xunmeng.pinduoduo.search.d.b.c);
        }
    }

    private static void r(final s sVar, final SearchResultEntity searchResultEntity, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, final com.xunmeng.pinduoduo.search.c cVar) {
        boolean z7;
        int i;
        if (com.android.efix.d.c(new Object[]{sVar, searchResultEntity, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0), new Byte(z4 ? (byte) 1 : (byte) 0), new Byte(z5 ? (byte) 1 : (byte) 0), new Byte(z6 ? (byte) 1 : (byte) 0), cVar}, null, f20258a, true, 11150).f1422a) {
            return;
        }
        if (u.z() && !z6 && SearchTagCoupon.f(searchResultEntity.getCouponInfo())) {
            if (u.T()) {
                com.xunmeng.pinduoduo.search.entity.c couponInfo = searchResultEntity.getCouponInfo();
                NewSearchTagCouponView Y = sVar.Y(searchResultEntity);
                sVar.Z(com.xunmeng.pinduoduo.search.d.b.e);
                if (u.N()) {
                    i = sVar.t;
                } else {
                    i = sVar.t - (com.xunmeng.pinduoduo.search.d.b.m * 2);
                }
                Y.c(i, couponInfo.d().a(), couponInfo.e().a(), new NewSearchTagCouponView.a(searchResultEntity, sVar, cVar) { // from class: com.xunmeng.pinduoduo.search.g.b
                    private final SearchResultEntity b;
                    private final s c;
                    private final com.xunmeng.pinduoduo.search.c d;

                    @Override // com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.a
                    public void a() {
                        a.e(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = searchResultEntity;
                        this.c = sVar;
                        this.d = cVar;
                    }
                });
            } else {
                SearchTagCoupon X = sVar.X(searchResultEntity);
                if (X != null) {
                    X.d(searchResultEntity.getCouponInfo(), sVar.u);
                    X.setFinishCallback(new CountDownListener() { // from class: com.xunmeng.pinduoduo.search.g.a.3

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20261a;

                        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                        public void onFinish() {
                            if (com.android.efix.d.c(new Object[0], this, f20261a, false, 11093).f1422a) {
                                return;
                            }
                            a.e(SearchResultEntity.this, sVar, cVar);
                        }
                    });
                }
            }
        } else {
            sVar.W();
        }
        if (!u.N()) {
            if (z) {
                if (!z4 && !z3) {
                    z7 = false;
                } else {
                    z7 = true;
                }
                if (z2) {
                    sVar.Q(searchResultEntity, true);
                } else if (!z7) {
                    sVar.o.setVisibility(8);
                } else {
                    sVar.o.setVisibility(4);
                }
            } else {
                sVar.Q(searchResultEntity, false);
            }
        }
        if (z6 || z5) {
            sVar.o.setVisibility(8);
        }
        if (z6) {
            sVar.S(searchResultEntity);
        }
    }

    public static void d(RecyclerView.ViewHolder viewHolder, int i, List<com.xunmeng.pinduoduo.search.entity.b.a> list, SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.c cVar, com.xunmeng.pinduoduo.search.viewmodel.a aVar, int i2, boolean z, SearchResultApmViewModel searchResultApmViewModel) {
        if (!com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list, searchResultEntity, cVar, aVar, new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0), searchResultApmViewModel}, null, f20258a, true, 11134).f1422a && (viewHolder instanceof s)) {
            n((s) viewHolder, searchResultEntity, i, list, i2, cVar, z, aVar, searchResultApmViewModel);
            viewHolder.itemView.setTag(Integer.valueOf(i2));
        }
    }
}
