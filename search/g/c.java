package com.xunmeng.pinduoduo.search.g;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.android_ui.RecRatioImageView;
import com.xunmeng.android_ui.util.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.fragment.bg;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20262a;

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener, bg bgVar) {
        RecyclerView.ViewHolder viewHolder = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, onClickListener, bgVar}, null, f20262a, true, 11108);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        if (u.n() && bgVar != null) {
            viewHolder = bgVar.f(ConversationInfo.CONVERSATION_SUB_TYPE_MALL);
        }
        if (viewHolder == null) {
            viewHolder = com.xunmeng.pinduoduo.search.holder.f.M(layoutInflater, viewGroup, k.f2284a);
        }
        ((com.xunmeng.pinduoduo.search.holder.f) viewHolder).L();
        viewHolder.itemView.setOnClickListener(onClickListener);
        return viewHolder;
    }

    public static void c(com.xunmeng.pinduoduo.search.holder.f fVar, int i, List<com.xunmeng.pinduoduo.search.entity.b.a> list, SearchResultEntity searchResultEntity, com.xunmeng.pinduoduo.search.c cVar, com.xunmeng.pinduoduo.search.viewmodel.a aVar, SearchResultApmViewModel searchResultApmViewModel, int i2) {
        Context context;
        com.xunmeng.pinduoduo.search.entity.b.a A;
        DynamicViewEntity dynamicViewEntity;
        DynamicTemplateEntity dynamicTemplateEntity;
        boolean z = false;
        boolean z2 = true;
        String str = null;
        if (com.android.efix.d.c(new Object[]{fVar, new Integer(i), list, searchResultEntity, cVar, aVar, searchResultApmViewModel, new Integer(i2)}, null, f20262a, true, 11113).f1422a || searchResultEntity == null || (context = fVar.itemView.getContext()) == null) {
            return;
        }
        int g = g(aVar);
        if (fVar.i != null) {
            ViewGroup.LayoutParams layoutParams = fVar.i.getLayoutParams();
            if (layoutParams instanceof RelativeLayout.LayoutParams) {
                ((RelativeLayout.LayoutParams) layoutParams).addRule(1, R.id.pdd_res_0x7f091a6f);
            }
        }
        fVar.G(g);
        fVar.N();
        e(context, fVar, searchResultEntity, searchResultApmViewModel, cVar, aVar);
        e.e(searchResultEntity, true, fVar, g);
        fVar.O(searchResultEntity);
        fVar.P(searchResultEntity);
        int i3 = i2 + 1;
        if (aVar.ae()) {
            int itemViewType = cVar.getItemViewType(i3);
            if (itemViewType != 105 && itemViewType < 40000) {
                z2 = false;
            }
            if (itemViewType < 40000 || (A = cVar.A(i3)) == null || (dynamicViewEntity = (DynamicViewEntity) com.xunmeng.pinduoduo.search.entity.b.a.j(A, DynamicViewEntity.class)) == null || (dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity()) == null || !l.R("pdd.search.single.brandzone", dynamicTemplateEntity.getTemplateSn())) {
                z = z2;
            }
        } else if (i != l.u(list) - 1) {
            z = true;
        }
        fVar.C(z);
        fVar.itemView.setTag(Integer.valueOf(i2));
        fVar.Q(searchResultEntity);
        fVar.itemView.setTag(R.id.pdd_res_0x7f090294, Integer.valueOf(i2));
        TextView S = fVar.S();
        if (S != null) {
            CharSequence text = S.getText();
            if (text != null) {
                str = text.toString();
            }
            searchResultEntity.setPrefixText(str);
            return;
        }
        searchResultEntity.setPrefixText(null);
    }

    private static boolean f(Goods goods) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{goods}, null, f20262a, true, 11122);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (goods == null) {
            return false;
        }
        return l.R("1", goods.getMallStyle());
    }

    private static int g(com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar}, null, f20262a, true, 11123);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int i2 = k.f2284a;
        if (aVar.aH()) {
            i = com.xunmeng.pinduoduo.search.left_brand_bar.c.e();
        }
        return i2 - i;
    }

    private static void e(Context context, final com.xunmeng.pinduoduo.search.holder.f fVar, SearchResultEntity searchResultEntity, final SearchResultApmViewModel searchResultApmViewModel, final com.xunmeng.pinduoduo.search.c cVar, com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        String str3 = null;
        if (com.android.efix.d.c(new Object[]{context, fVar, searchResultEntity, searchResultApmViewModel, cVar, aVar}, null, f20262a, true, 11121).f1422a) {
            return;
        }
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getImageUrl();
            str2 = searchResultEntity.getHd_thumb_wm();
        } else {
            str = null;
            str2 = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getHd_url();
            str2 = searchResultEntity.getHd_thumb_wm();
            z = !TextUtils.isEmpty(str);
        } else {
            z = false;
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getThumb_url();
            str2 = searchResultEntity.getThumb_wm();
        }
        if (searchResultEntity.need_ad_logo && com.xunmeng.pinduoduo.util.c.b(searchResultEntity)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (fVar.d instanceof RecRatioImageView) {
            RecRatioImageView recRatioImageView = (RecRatioImageView) fVar.d;
            Goods.HdUrlInfo hdUrlInfo = searchResultEntity.getHdUrlInfo();
            if (z && hdUrlInfo != null && hdUrlInfo.getWidth() != 0 && hdUrlInfo.getHeight() != 0) {
                double width = hdUrlInfo.getWidth();
                Double.isNaN(width);
                double height = hdUrlInfo.getHeight();
                Double.isNaN(height);
                recRatioImageView.setRecRatio((float) ((width * 1.0d) / height));
            } else {
                recRatioImageView.setRecRatio(1.0f);
            }
            if (!e.i(searchResultEntity.getGoodsSpecialText()) && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            fVar.D(z3, z2, searchResultEntity.getGoodsSpecialText(), com.xunmeng.pinduoduo.app_search_common.b.a.d);
            recRatioImageView.setImageViewWidth(com.xunmeng.pinduoduo.search.d.b.at);
        }
        searchResultEntity.setDisplayedImageUrl(str);
        fVar.p(str, str2, null, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.g.c.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20263a;

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z4, boolean z5) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{obj, obj2, target, new Byte(z4 ? (byte) 1 : (byte) 0), new Byte(z5 ? (byte) 1 : (byte) 0)}, this, f20263a, false, 11095);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                SearchResultApmViewModel searchResultApmViewModel2 = SearchResultApmViewModel.this;
                if (searchResultApmViewModel2 != null && searchResultApmViewModel2.w() && com.xunmeng.pinduoduo.app_apm_page.apm.a.d(l.q(fVar.itemView.getContext()))) {
                    SearchResultApmViewModel.this.v();
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z4) {
                return false;
            }
        });
        if (creativeAdInfo != null) {
            str3 = creativeAdInfo.getTitle();
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = searchResultEntity.getGoods_name();
        }
        if (searchResultEntity.iconList != null && !searchResultEntity.iconList.isEmpty()) {
            fVar.r(searchResultEntity.iconList, str3, searchResultEntity.getTagStyle());
        } else {
            fVar.s(searchResultEntity.icon, str3, searchResultEntity.getTagStyle());
        }
        fVar.u(fVar.e, searchResultEntity.isBrowsed());
        fVar.T();
        if (u.z() && SearchTagCoupon.f(searchResultEntity.getCouponInfo())) {
            if (u.T()) {
                NewSearchTagCouponView W = fVar.W();
                com.xunmeng.pinduoduo.search.entity.c couponInfo = searchResultEntity.getCouponInfo();
                W.c(fVar.l, couponInfo.d().a(), couponInfo.e().a(), new NewSearchTagCouponView.a(fVar, cVar) { // from class: com.xunmeng.pinduoduo.search.g.d
                    private final com.xunmeng.pinduoduo.search.holder.f b;
                    private final com.xunmeng.pinduoduo.search.c c;

                    @Override // com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView.a
                    public void a() {
                        e.j(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = fVar;
                        this.c = cVar;
                    }
                });
            } else {
                SearchTagCoupon V = fVar.V();
                if (V != null) {
                    ViewGroup.LayoutParams layoutParams = V.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && searchResultEntity.getTagStyle() == 1) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = com.xunmeng.pinduoduo.search.d.b.j;
                    }
                    V.d(searchResultEntity.getCouponInfo(), g(aVar));
                    V.setFinishCallback(new CountDownListener() { // from class: com.xunmeng.pinduoduo.search.g.c.2

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20264a;

                        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                        public void onFinish() {
                            if (com.android.efix.d.c(new Object[0], this, f20264a, false, 11094).f1422a) {
                                return;
                            }
                            e.j(com.xunmeng.pinduoduo.search.holder.f.this, cVar);
                        }
                    });
                }
            }
        }
        fVar.v(searchResultEntity, false);
        fVar.H(searchResultEntity.getMall_name(), f(searchResultEntity));
    }
}
