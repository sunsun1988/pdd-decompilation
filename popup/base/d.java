package com.xunmeng.pinduoduo.popup.base;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class d {
    public static void b(c cVar, PopupEntity popupEntity) {
        cVar.getPopupEntity().setData(popupEntity.getData());
        cVar.getPopupEntity().setStatData(popupEntity.getStatData());
    }

    public static boolean c(c cVar) {
        if (!cVar.isLoading() && !cVar.isImpring()) {
            return false;
        }
        return true;
    }

    public static boolean d(c cVar) {
        if (cVar.getPopupState() == PopupState.LOADING) {
            return true;
        }
        return false;
    }

    public static boolean e(c cVar) {
        if (cVar.getPopupState() == PopupState.IMPRN) {
            return true;
        }
        return false;
    }

    public static boolean f(c cVar) {
        if (cVar.getPopupState() == PopupState.DISMISSED) {
            return true;
        }
        return false;
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.b.c g(c cVar) {
        return null;
    }

    public static void a(c cVar, PopupEntity popupEntity) {
    }
}
