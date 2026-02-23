package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7137a;
    private static Boolean j;
    private static Boolean k;
    private static Boolean l;
    private static Boolean m;
    boolean b = false;
    boolean c = false;

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7137a, true, 20479);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (j == null) {
            j = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("ab_home_goods_change_layout_6870", false));
        }
        return p.g(j);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7137a, true, 20480);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (k == null) {
            k = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("exp_home_goods_shrink_layout_6880", false));
        }
        return p.g(k);
    }

    public static boolean g() {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7137a, true, 20488);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (l == null) {
            l = Boolean.valueOf((com.xunmeng.pinduoduo.e.i.a("exp_home_goods_move_tag_6970", false) || h()) ? true : true);
        }
        return p.g(l);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f7137a, true, 20503);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (m == null) {
            m = Boolean.valueOf(com.xunmeng.pinduoduo.e.i.a("exp_home_tags_view_dark_bg_7010", false));
        }
        return p.g(m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f(HomeBodyData homeBodyData) {
        boolean z;
        boolean z2 = true;
        if (com.android.efix.d.c(new Object[]{homeBodyData}, this, f7137a, false, 20482).f1422a) {
            return;
        }
        if (homeBodyData.getExt() != null) {
            if (homeBodyData.getExt().isOnlyShowGoods() && g()) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
            this.b = (!g() && homeBodyData.getExt().isOnlyShowGoods() && e()) ? false : false;
            return;
        }
        this.b = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(List<HomeBodyEntity> list) {
        if (com.android.efix.d.c(new Object[]{list}, this, f7137a, false, 20518).f1422a) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            HomeBodyEntity homeBodyEntity = (HomeBodyEntity) V.next();
            if (homeBodyEntity.type == 1) {
                Logger.logW("ChangeLayoutHelper", "remove dynamic entity " + homeBodyEntity.getGoodsId(), "0");
                V.remove();
            }
        }
    }
}
