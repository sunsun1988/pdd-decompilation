package com.xunmeng.pinduoduo.popup.u;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    public static boolean a(com.xunmeng.pinduoduo.popup.base.c cVar) {
        Boolean bool = cVar.getPopupTemplateConfig().enableConsumeBack;
        if (bool == null) {
            if (cVar.getPopupEntity().getDisplayType() == 1 && cVar.getPopupEntity().getFloatControl().isAllowConsumeBackPress()) {
                return true;
            }
            return com.xunmeng.pinduoduo.popup.constant.a.d(cVar.getPopupEntity());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public static boolean b(com.xunmeng.pinduoduo.popup.base.c cVar) {
        Boolean bool = cVar.getPopupTemplateConfig().loadableAfterAppHighLayerImpr;
        if (bool == null) {
            return !com.xunmeng.pinduoduo.popup.constant.a.d(cVar.getPopupEntity());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
    }

    public static boolean c(com.xunmeng.pinduoduo.popup.base.c cVar) {
        if (cVar.getPopupEntity().getSource() == 1) {
            return true;
        }
        return false;
    }
}
