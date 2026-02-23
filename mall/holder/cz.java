package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.NearbyGroup;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import java.lang.ref.WeakReference;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cz {

    /* renamed from: a  reason: collision with root package name */
    public static final int f17728a = ((ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(3.0f)) / 2) - ScreenUtil.dip2px(16.0f);
    public static final int b = (ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(3.0f)) / 2;

    public static void f(RecyclerView.ViewHolder viewHolder, int i, List<MallGoods> list, boolean z, boolean z2, boolean z3, GlideUtils.Listener listener, boolean z4) {
        g(viewHolder, i, list, z, z2, false, z3, listener, z4);
    }

    public static RecyclerView.ViewHolder c(LayoutInflater layoutInflater, ViewGroup viewGroup, String str, com.xunmeng.pinduoduo.mall.entity.p pVar, WeakReference<BaseFragment> weakReference) {
        if (layoutInflater == null) {
            return null;
        }
        return n.d(layoutInflater, viewGroup, f17728a, str, pVar, weakReference);
    }

    public static void e(RecyclerView.ViewHolder viewHolder, int i, List<MallGoods> list, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, GlideUtils.Listener listener, boolean z6) {
        g(viewHolder, i, list, z, z2, (z3 && !z5) || (z4 && z5), z5, listener, z6);
    }

    private static void g(RecyclerView.ViewHolder viewHolder, int i, List<MallGoods> list, boolean z, boolean z2, boolean z3, boolean z4, GlideUtils.Listener listener, boolean z5) {
        MallGoods mallGoods;
        MallGoods mallGoods2;
        boolean isEmpty;
        boolean z6;
        boolean z7;
        boolean z8;
        if (d(viewHolder)) {
            n nVar = (n) viewHolder;
            if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (mallGoods = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)) == null) {
                return;
            }
            int i2 = i + 1;
            int i3 = i - 1;
            if (z4 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                MallGoods mallGoods3 = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                if (mallGoods3 != null) {
                    isEmpty = mallGoods3.getTagList().isEmpty();
                    z6 = !isEmpty;
                }
                z6 = false;
            } else {
                if (!z4 && i3 >= 0 && (mallGoods2 = (MallGoods) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3)) != null) {
                    isEmpty = mallGoods2.getTagList().isEmpty();
                    z6 = !isEmpty;
                }
                z6 = false;
            }
            if (!z3 && !z6) {
                z7 = false;
            } else {
                z7 = true;
            }
            if (z7 && !z && !z2) {
                z8 = true;
            } else {
                z8 = false;
            }
            nVar.g(mallGoods, z8);
            nVar.e(mallGoods, listener, new com.xunmeng.android_ui.transforms.b(viewHolder.itemView.getContext(), 0.0f, false, -328966, mallGoods.mall_style, com.pushsdk.a.d, true, f17728a, mallGoods.getGoodsSpecialText()), z, z5);
            nVar.j(mallGoods, z5);
            String b2 = com.xunmeng.pinduoduo.mall.c.ae.b(mallGoods);
            String i4 = n.i(mallGoods);
            NearbyGroup nearbyGroup = null;
            if (!z5) {
                if (mallGoods.getPricePrefixType() == 1) {
                    nVar.m(mallGoods, b2, i4);
                } else {
                    nVar.l(mallGoods, b2, i4);
                    if (mallGoods.getPriceType() != 2) {
                        nearbyGroup = mallGoods.nearbyGroup;
                    }
                    nVar.h(nearbyGroup);
                }
                nVar.s(mallGoods, false);
            } else {
                nVar.s(mallGoods, true);
                nVar.k(mallGoods, b2, i4);
                nVar.h(null);
            }
            mallGoods.iconList = mallGoods.getGoodsIconList();
            if (mallGoods.iconList != null && !mallGoods.iconList.isEmpty()) {
                nVar.f(mallGoods);
            } else {
                nVar.f(mallGoods);
            }
            nVar.o(mallGoods);
        }
    }

    public static boolean d(RecyclerView.ViewHolder viewHolder) {
        return viewHolder instanceof n;
    }
}
