package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o implements j {
    private com.xunmeng.pinduoduo.popup.c.a b;

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        com.xunmeng.pinduoduo.popup.base.c showingFullscreenTemplate = this.b.getShowingFullscreenTemplate();
        if (showingFullscreenTemplate != null && com.xunmeng.pinduoduo.popup.u.d.j(popupEntity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074sa", "0");
            showingFullscreenTemplate.dismiss(-9);
        }
        return lVar.c(popupEntity);
    }

    public o(com.xunmeng.pinduoduo.popup.c.a aVar) {
        this.b = aVar;
    }
}
