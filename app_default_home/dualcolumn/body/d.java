package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7141a;
    private static int h;
    private static Integer i;
    private static Boolean j;
    private static com.xunmeng.android_ui.entity.c k;
    private static Boolean l;

    public static int b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7141a, true, 3539);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ScreenUtil.dip2px(22.0f) + ScreenUtil.dip2px(7.0f) + ScreenUtil.dip2px(14.0f) + ScreenUtil.dip2px(8.0f) + ScreenUtil.dip2px(23.0f) + ScreenUtil.dip2px(9.0f);
    }

    public static c c(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, pDDFragment}, null, f7141a, true, 3543);
        if (c.f1422a) {
            return (c) c.b;
        }
        p();
        View o = o(layoutInflater, viewGroup);
        int m = m();
        int n = n();
        Boolean bool = j;
        if (bool != null && p.g(bool)) {
            z = true;
        } else {
            z = false;
        }
        return new c(o, m, n, z, pDDFragment);
    }

    public static b d(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f7141a, true, 3561);
        if (c.f1422a) {
            return (b) c.b;
        }
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c01bc, viewGroup, false), m(), n());
    }

    public static void e(com.xunmeng.android_ui.c cVar, HomeBodyEntity homeBodyEntity, View.OnClickListener onClickListener) {
        HomeGoods homeGoods;
        if (com.android.efix.d.c(new Object[]{cVar, homeBodyEntity, onClickListener}, null, f7141a, true, 3564).f1422a || homeBodyEntity == null || cVar == null || (homeGoods = homeBodyEntity.goods) == null) {
            return;
        }
        String g = cVar.g(homeGoods, true, false, homeGoods.need_ad_logo, true);
        if (!TextUtils.isEmpty(com.xunmeng.pinduoduo.home.base.util.f.c(homeGoods)[1])) {
            g = com.pushsdk.a.d;
        }
        cVar.itemView.setTag(R.id.pdd_res_0x7f091626, g);
        cVar.itemView.setTag(homeGoods);
        cVar.itemView.setOnClickListener(onClickListener);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7141a, true, 3576);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (l == null) {
            l = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_goods_bring_to_front_6910", true));
        }
        return p.g(l);
    }

    private static int m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7141a, true, 3529);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return n() - (ScreenUtil.dip2px(8.0f) * 2);
    }

    private static int n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7141a, true, 3534);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ((ScreenUtil.getDisplayWidth(NewBaseApplication.getContext()) - (ScreenUtil.dip2px(7.0f) * 2)) - ScreenUtil.dip2px(7.0f)) / 2;
    }

    private static View o(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup}, null, f7141a, true, 3556);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.b.l() && h < 4) {
            Context context = viewGroup.getContext();
            View f = com.xunmeng.pinduoduo.home.base.d.e.f(context, "default_home_goods" + h, -1, -2);
            h = h + 1;
            if (f != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000721Q", "0");
                com.xunmeng.pinduoduo.q.b a2 = com.xunmeng.pinduoduo.q.b.a();
                a2.o("goods_xml_cache", "c" + h);
                return f;
            }
        }
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c01bd, viewGroup, false);
    }

    private static void p() {
        if (com.android.efix.d.c(new Object[0], null, f7141a, true, 3558).f1422a) {
            return;
        }
        if (i == null || j == null) {
            int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.e.i.b("ab_home_goods_price_opt_6620", "0"));
            if (a2 == 2) {
                i = 18;
            } else if (a2 == 3) {
                i = 19;
            } else {
                i = 17;
            }
            j = Boolean.valueOf(a2 != 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0177, code lost:
        if (android.text.TextUtils.isEmpty(r19[1]) == false) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.c r20, com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity r21, int r22, android.view.View.OnClickListener r23, com.xunmeng.pinduoduo.app_default_home.HomeBodyViewModel r24, com.xunmeng.pinduoduo.app_default_home.h r25, int r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 443
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.d.f(com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.c, com.xunmeng.pinduoduo.app_default_home.dualcolumn.body.HomeBodyEntity, int, android.view.View$OnClickListener, com.xunmeng.pinduoduo.app_default_home.HomeBodyViewModel, com.xunmeng.pinduoduo.app_default_home.h, int, boolean):void");
    }
}
