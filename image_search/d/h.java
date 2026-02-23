package com.xunmeng.pinduoduo.image_search.d;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.j;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static void b(RecyclerView.ViewHolder viewHolder, int i, List<ImageSearchResultEntity> list, ImageSearchResultEntity imageSearchResultEntity, com.xunmeng.pinduoduo.image_search.a.g gVar, int i2, boolean z, LayoutInflater layoutInflater, boolean z2) {
        if (viewHolder instanceof d) {
            f((d) viewHolder, imageSearchResultEntity, i, list, i2, gVar, z, z2);
            viewHolder.itemView.setTag(Integer.valueOf(i2));
        }
    }

    public static boolean c(List<ImageSearchResultEntity> list, boolean z, int i) {
        int i2;
        ImageSearchResultEntity imageSearchResultEntity;
        if (z) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        return i2 >= 0 && i2 < l.u(list) && (imageSearchResultEntity = (ImageSearchResultEntity) l.y(list, i2)) != null && l.u(imageSearchResultEntity.getTagList()) > 0;
    }

    public static boolean d(List<ImageSearchResultEntity> list, boolean z, int i) {
        int i2;
        ImageSearchResultEntity imageSearchResultEntity;
        if (z) {
            i2 = i + 1;
        } else {
            i2 = i - 1;
        }
        return i2 >= 0 && i2 < l.u(list) && (imageSearchResultEntity = (ImageSearchResultEntity) l.y(list, i2)) != null && l.u(imageSearchResultEntity.c()) > 0;
    }

    private static void f(d dVar, ImageSearchResultEntity imageSearchResultEntity, int i, List<ImageSearchResultEntity> list, int i2, com.xunmeng.pinduoduo.image_search.a.g gVar, boolean z, boolean z2) {
        boolean z3;
        int i3;
        int i4;
        if (imageSearchResultEntity == null) {
            return;
        }
        List<Goods.TagEntity> tagList = imageSearchResultEntity.getTagList();
        boolean z4 = false;
        if (tagList != null && l.u(tagList) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z5 = !imageSearchResultEntity.c().isEmpty();
        boolean c = c(list, z, i);
        boolean d = d(list, z, i);
        boolean l = gVar.l(z, i2);
        PLog.logD("SearchDoubleViewHolderHelper", "adapterPos=" + dVar.getAdapterPosition() + ";isLeft=" + z + ";hasTag=" + z3 + ";hasPropTag=" + z5 + ";hasNeighborTag=" + c + ";hasNeighborPropTag=" + d + ";isKeepSpace=" + l + ";dataPosition=" + i + ";goodListSize=" + l.u(list), "0");
        if (l) {
            i4 = 1;
        } else {
            if (c) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (d) {
                i3++;
            }
            i4 = i3;
        }
        g(dVar, imageSearchResultEntity, gVar, z2, z3, z5, l, i4);
        h(dVar, imageSearchResultEntity);
        String str = null;
        if (imageSearchResultEntity.getPriceType() == 2 && !TextUtils.isEmpty(imageSearchResultEntity.getPriceInfo())) {
            dVar.bindNearby(null);
            dVar.bindPriceAndScalesWithoutNearbyGroup(imageSearchResultEntity);
            z4 = true;
        } else {
            dVar.bindNearby(imageSearchResultEntity.nearbyGroup);
            dVar.bindPriceAndScales(imageSearchResultEntity);
        }
        dVar.d(z4);
        Goods.CreativeAdInfo creativeAdInfo = imageSearchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getTitle();
        }
        if (TextUtils.isEmpty(str)) {
            str = imageSearchResultEntity.goods_name;
        }
        if (imageSearchResultEntity.iconList != null && !imageSearchResultEntity.iconList.isEmpty()) {
            dVar.bindTitle(imageSearchResultEntity.iconList, imageSearchResultEntity.goods_name);
        } else {
            dVar.bindTitle(imageSearchResultEntity.icon, str);
        }
        dVar.setTitleBrowsed(imageSearchResultEntity.a());
    }

    public static boolean e(Goods.HdUrlInfo hdUrlInfo) {
        if (hdUrlInfo != null && hdUrlInfo.getWidth() < hdUrlInfo.getHeight() && hdUrlInfo.getWidth() > 0) {
            return true;
        }
        return false;
    }

    private static void g(d dVar, ImageSearchResultEntity imageSearchResultEntity, com.xunmeng.pinduoduo.image_search.a.g gVar, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        LinearLayout linearLayout = dVar.f16425a;
        LinearLayout linearLayout2 = dVar.b;
        if (linearLayout != null && linearLayout2 != null) {
            if (z) {
                if (z3) {
                    linearLayout.setVisibility(0);
                    dVar.e(gVar.d(imageSearchResultEntity.c()), false);
                } else {
                    linearLayout.setVisibility(8);
                }
                dVar.bindTagWithStyle(imageSearchResultEntity, false);
            } else if (!z2 && !z3) {
                if (i == 0) {
                    linearLayout.setVisibility(8);
                    l.T(linearLayout2, 8);
                } else if (i == 1) {
                    linearLayout.setVisibility(8);
                    l.T(linearLayout2, 4);
                } else {
                    linearLayout.setVisibility(4);
                    l.T(linearLayout2, 4);
                    i(linearLayout, true);
                }
            } else if (z2 && z3) {
                if (z4) {
                    dVar.bindTagWithStyle(imageSearchResultEntity, true);
                    linearLayout.setVisibility(8);
                    return;
                }
                dVar.bindTagWithStyle(imageSearchResultEntity, true);
                dVar.e(gVar.d(imageSearchResultEntity.c()), true);
                i(linearLayout, true);
            } else if (z2) {
                dVar.bindTagWithStyle(imageSearchResultEntity, true);
                if (i == 2) {
                    linearLayout.setVisibility(4);
                    i(linearLayout, true);
                    return;
                }
                linearLayout.setVisibility(8);
            } else {
                dVar.e(gVar.d(imageSearchResultEntity.c()), i != 0);
                if (i == 2) {
                    l.T(linearLayout2, 4);
                    i(linearLayout, true);
                    return;
                }
                l.T(linearLayout2, 8);
                i(linearLayout, false);
            }
        }
    }

    private static void h(j jVar, ImageSearchResultEntity imageSearchResultEntity) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        com.xunmeng.android_ui.transforms.b bVar;
        if (imageSearchResultEntity.need_ad_logo && com.xunmeng.pinduoduo.util.c.b(imageSearchResultEntity)) {
            z = true;
        } else {
            z = false;
        }
        Goods.CreativeAdInfo creativeAdInfo = imageSearchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getImageUrl();
            str2 = imageSearchResultEntity.hd_thumb_wm;
        } else {
            str = null;
            str2 = null;
        }
        imageSearchResultEntity.setDisplayedImageUrl(str);
        if (TextUtils.isEmpty(str)) {
            str = imageSearchResultEntity.hd_url;
            str2 = imageSearchResultEntity.hd_thumb_wm;
            if (!TextUtils.isEmpty(str) && GlideUtils.checkTencentyunOsUrl(str)) {
                imageSearchResultEntity.setDisplayedImageUrl(str);
                int[] widthAndQuality = GlideUtils.getWidthAndQuality(com.xunmeng.pinduoduo.app_search_common.b.a.ad);
                if (!TextUtils.isEmpty(str2)) {
                    str2 = GlideUtils.modifyTencentYunWaterMark(str2, l.b(widthAndQuality, 0) / 4);
                }
                str = GlideUtils.getTencentYunWaterMarkUrl(imageSearchResultEntity.hd_url, l.b(widthAndQuality, 0), l.b(widthAndQuality, 1), 1, str2);
                str2 = null;
            }
        }
        if (TextUtils.isEmpty(str)) {
            str = imageSearchResultEntity.thumb_url;
            str2 = imageSearchResultEntity.thumb_wm;
            imageSearchResultEntity.setDisplayedImageUrl(str);
        }
        String str3 = str2;
        String str4 = str;
        if (com.xunmeng.pinduoduo.image_search.h.d.K()) {
            boolean as = com.xunmeng.android_ui.util.a.as();
            if (!as && !e(imageSearchResultEntity.getHdUrlInfo())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!as) {
                bVar = new com.xunmeng.android_ui.transforms.b(jVar.itemView.getContext(), 0.0f, z, -328966, imageSearchResultEntity.mall_style, imageSearchResultEntity.mall_name, com.xunmeng.pinduoduo.app_search_common.b.a.ac, ScreenUtil.dip2px(8.0f), imageSearchResultEntity.getGoodsSpecialText(), z2);
            } else {
                bVar = null;
            }
            jVar.bindLongImage(str4, str3, null, bVar, false);
            jVar.bindImageBottomCover(z2, 0.0f, z, -328966, imageSearchResultEntity.mall_style, imageSearchResultEntity.mall_name, true, DoubleHolderDefaultHelper.b, imageSearchResultEntity.getGoodsSpecialText());
            return;
        }
        jVar.bindLongImage(str4, str3, null, new com.xunmeng.android_ui.transforms.b(jVar.itemView.getContext(), 0.0f, z, -328966, imageSearchResultEntity.mall_style, imageSearchResultEntity.mall_name, com.xunmeng.pinduoduo.app_search_common.b.a.ac, ScreenUtil.dip2px(8.0f)), false);
    }

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return d.c(layoutInflater, viewGroup, i);
    }

    private static void i(LinearLayout linearLayout, boolean z) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        if (z) {
            layoutParams.topMargin = com.xunmeng.pinduoduo.app_search_common.b.a.b;
            layoutParams.bottomMargin = com.xunmeng.pinduoduo.app_search_common.b.a.j;
        } else {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        }
        if (linearLayout.getVisibility() == 8) {
            return;
        }
        if (z) {
            layoutParams.height = com.xunmeng.pinduoduo.app_search_common.b.a.q;
        } else {
            layoutParams.height = -2;
        }
        linearLayout.setLayoutParams(layoutParams);
    }
}
