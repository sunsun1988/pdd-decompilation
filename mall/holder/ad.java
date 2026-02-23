package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ad {
    private static final int d = ((ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(3.0f)) / 2) - ScreenUtil.dip2px(16.0f);

    public static RecyclerView.ViewHolder a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (layoutInflater == null) {
            return null;
        }
        return n.d(layoutInflater, viewGroup, d, null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void c(com.xunmeng.pinduoduo.mall.holder.n r21, java.util.List<com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods> r22, com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods r23, int r24, boolean r25, boolean r26, boolean r27) {
        /*
            r6 = r21
            r0 = r22
            r7 = r23
            r8 = r27
            java.util.List r1 = r23.getTagList()
            boolean r1 = r1.isEmpty()
            r9 = 0
            r10 = 1
            if (r1 != 0) goto L16
        L14:
            r0 = 1
            goto L60
        L16:
            boolean r1 = r23.isLeft()
            int r2 = r24 + 1
            int r3 = r24 + (-1)
            if (r1 == 0) goto L37
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.u(r22)
            if (r2 >= r4) goto L37
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.y(r0, r2)
            com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods r0 = (com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods) r0
            if (r0 == 0) goto L53
            java.util.List r0 = r0.getTagList()
            boolean r0 = r0.isEmpty()
            goto L51
        L37:
            if (r1 != 0) goto L53
            if (r3 < 0) goto L53
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.u(r22)
            if (r3 >= r2) goto L53
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.y(r0, r3)
            com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods r0 = (com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods) r0
            if (r0 == 0) goto L53
            java.util.List r0 = r0.getTagList()
            boolean r0 = r0.isEmpty()
        L51:
            r0 = r0 ^ r10
            goto L54
        L53:
            r0 = 0
        L54:
            if (r0 != 0) goto L14
            if (r1 == 0) goto L5a
            if (r26 != 0) goto L14
        L5a:
            if (r1 != 0) goto L5f
            if (r25 == 0) goto L5f
            goto L14
        L5f:
            r0 = 0
        L60:
            r7.setKeepPlace(r0)
            r6.g(r7, r0)
            com.xunmeng.android_ui.transforms.b r3 = new com.xunmeng.android_ui.transforms.b
            android.view.View r0 = r6.itemView
            android.content.Context r12 = r0.getContext()
            r13 = 0
            r14 = 0
            r15 = -328966(0xfffffffffffafafa, float:NaN)
            java.lang.String r0 = r7.mall_style
            r18 = 1
            int r19 = com.xunmeng.pinduoduo.mall.holder.ad.d
            com.xunmeng.pinduoduo.entity.GoodsSpecialText r20 = r23.getGoodsSpecialText()
            java.lang.String r17 = ""
            r11 = r3
            r16 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17, r18, r19, r20)
            r2 = 0
            r4 = 0
            r0 = r21
            r1 = r23
            r5 = r27
            r0.e(r1, r2, r3, r4, r5)
            r6.j(r7, r8)
            r0 = 0
            if (r8 != 0) goto Lb4
            int r1 = r23.getPricePrefixType()
            if (r1 != r10) goto La0
            r6.m(r7, r0, r0)
            goto Lb0
        La0:
            r6.n(r7)
            int r1 = r23.getPriceType()
            r2 = 2
            if (r1 != r2) goto Lab
            goto Lad
        Lab:
            com.xunmeng.pinduoduo.entity.NearbyGroup r0 = r7.nearbyGroup
        Lad:
            r6.h(r0)
        Lb0:
            r6.s(r7, r9)
            goto Lbd
        Lb4:
            r6.s(r7, r10)
            r6.k(r7, r0, r0)
            r6.h(r0)
        Lbd:
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r0 = r7.iconList
            if (r0 == 0) goto Lc9
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r0 = r7.iconList
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lcf
        Lc9:
            java.util.List r0 = r23.getGoodsIconList()
            r7.iconList = r0
        Lcf:
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r0 = r7.iconList
            if (r0 == 0) goto Ldf
            java.util.List<com.xunmeng.pinduoduo.entity.IconTag> r0 = r7.iconList
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Ldf
            r6.f(r7)
            goto Le2
        Ldf:
            r6.f(r7)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.holder.ad.c(com.xunmeng.pinduoduo.mall.holder.n, java.util.List, com.xunmeng.pinduoduo.mall.recommend.MallRecommendGoods, int, boolean, boolean, boolean):void");
    }

    public static boolean b(RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof n;
    }
}
