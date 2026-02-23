package com.xunmeng.pinduoduo.classification.g;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private static boolean e;

    public static void b(g gVar, List<Goods> list, int i, int i2) {
        if (i >= 0 && i < l.u(list)) {
            f(gVar, (Goods) l.y(list, i), i, list);
            gVar.itemView.setTag(Integer.valueOf(i2));
        }
    }

    public static boolean c(Goods goods) {
        if (goods == null) {
            return false;
        }
        return !TextUtils.isEmpty(goods.long_thumb_url);
    }

    private static void f(g gVar, Goods goods, int i, List<Goods> list) {
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        NearbyGroup nearbyGroup;
        if (goods == null) {
            return;
        }
        boolean z5 = false;
        if (l.u(goods.getTagList()) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (i % 2 == 0) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        if (i2 >= 0 && i2 < l.u(list)) {
            Goods goods2 = (Goods) l.y(list, i2);
            z3 = c(goods2);
            if (l.u(goods2.getTagList()) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
            z3 = false;
        }
        if (goods.need_ad_logo && com.xunmeng.pinduoduo.util.c.b(goods)) {
            z4 = true;
        } else {
            z4 = false;
        }
        boolean c = c(goods);
        if (c) {
            e = true;
        }
        if (!e) {
            if (!z3 && (z || z2)) {
                z = true;
            } else {
                z = false;
            }
        }
        gVar.f13312a.bindTagWithStyle(goods, z);
        gVar.c(goods, new com.xunmeng.android_ui.transforms.b(gVar.itemView.getContext(), 0.0f, z4, -328966, goods.mall_style, goods.mall_name, true, com.xunmeng.pinduoduo.app_search_common.b.a.ac, goods.getGoodsSpecialText()), c);
        DoubleColumnCommonProductViewHolder doubleColumnCommonProductViewHolder = gVar.f13312a;
        if (goods.getPriceType() == 2) {
            nearbyGroup = null;
        } else {
            nearbyGroup = goods.nearbyGroup;
        }
        doubleColumnCommonProductViewHolder.bindNearby(nearbyGroup);
        DoubleColumnCommonProductViewHolder doubleColumnCommonProductViewHolder2 = gVar.f13312a;
        if (goods.getPriceType() == 2) {
            z5 = true;
        }
        doubleColumnCommonProductViewHolder2.bindPriceInfo(z5);
        gVar.d(goods, com.xunmeng.android_ui.util.d.d(goods), null);
        gVar.f13312a.bindTitle(goods);
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, View.OnClickListener onClickListener) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0816, viewGroup, false);
        inflate.setOnClickListener(onClickListener);
        return new g(inflate, i);
    }

    public static void d(boolean z) {
        e = z;
    }
}
