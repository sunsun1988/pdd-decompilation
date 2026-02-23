package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s implements j {
    private int b;

    public s(int i) {
        this.b = i;
    }

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (popupEntity.getOccasion() == this.b) {
            return lVar.c(popupEntity);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074sK", "0");
        return f.q;
    }
}
