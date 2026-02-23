package com.xunmeng.pinduoduo.category.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.category.entity.CategoryGoods;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.util.c;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String c(RecyclerView.ViewHolder viewHolder, List<Object> list, int i, int i2) {
        if (i < 0) {
            return com.pushsdk.a.d;
        }
        Object y = l.y(list, i);
        if (y instanceof CategoryGoods) {
            String e = e((b) viewHolder, (CategoryGoods) y);
            viewHolder.itemView.setTag(Integer.valueOf(i2));
            return e;
        }
        return com.pushsdk.a.d;
    }

    public static boolean d(Goods goods) {
        if (goods == null) {
            return false;
        }
        return !TextUtils.isEmpty(goods.long_thumb_url);
    }

    private static String e(b bVar, CategoryGoods categoryGoods) {
        boolean z;
        if (categoryGoods == null) {
            return com.pushsdk.a.d;
        }
        bVar.bindTagWithStyle(categoryGoods, true);
        boolean z2 = false;
        if (categoryGoods.need_ad_logo && c.b(categoryGoods)) {
            z = true;
        } else {
            z = false;
        }
        boolean d = d(categoryGoods);
        Goods.HdUrlInfo hdUrlInfo = categoryGoods.getHdUrlInfo();
        if (hdUrlInfo != null && hdUrlInfo.getWidth() > 0 && hdUrlInfo.getHeight() > hdUrlInfo.getWidth()) {
            z2 = true;
        }
        com.xunmeng.android_ui.transforms.b bVar2 = new com.xunmeng.android_ui.transforms.b(bVar.itemView.getContext(), 0.0f, z, -328966, categoryGoods.mall_style, categoryGoods.mall_name, true, a(), categoryGoods.getGoodsSpecialText(), z2);
        bVar.bindImageBottomCover(z2, 0.0f, z, -328966, categoryGoods.mall_style, categoryGoods.mall_name, true, a(), categoryGoods.getGoodsSpecialText());
        String M = bVar.M(categoryGoods, bVar2, d);
        bVar.bindPriceAndSalesAndNearByGroup(categoryGoods);
        bVar.bindTitle(categoryGoods);
        bVar.g(categoryGoods);
        if (AbTest.isTrue("ab_category_image_banner_6950", true) && !z && !TextUtils.isEmpty(M)) {
            bVar.bindImageBannerIfNeeded(categoryGoods);
        }
        return M;
    }

    public static int a() {
        return (ScreenUtil.getDisplayWidth() / 2) - ScreenUtil.dip2px(17.5f);
    }

    public static RecyclerView.ViewHolder b(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return b.L(layoutInflater, viewGroup, i);
    }
}
