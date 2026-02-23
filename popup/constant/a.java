package com.xunmeng.pinduoduo.popup.constant;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class a {
    public static boolean a(int i) {
        return i == 1;
    }

    public static boolean c(int i) {
        if (i == 0) {
            return true;
        }
        return false;
    }

    public static boolean b(PopupEntity popupEntity) {
        if (popupEntity.getDisplayType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean d(PopupEntity popupEntity) {
        if (popupEntity.getDisplayType() == 0) {
            return true;
        }
        return false;
    }

    public static boolean e(PopupEntity popupEntity) {
        if (popupEntity.getRenderId() != 0 && (!d(popupEntity) || !popupEntity.getFullscreenControl().isNewWindow())) {
            return false;
        }
        return true;
    }

    public static boolean f(PopupEntity popupEntity) {
        if (popupEntity.getRenderId() != 0 && (!d(popupEntity) || !popupEntity.getFullscreenControl().isActivityWindow())) {
            return false;
        }
        return true;
    }

    public static boolean g(PopupEntity popupEntity) {
        if (d(popupEntity) && popupEntity.getFullscreenControl().isDialogWindow()) {
            return true;
        }
        return false;
    }
}
