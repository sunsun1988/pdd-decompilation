package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.PopupManager;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class w implements j {
    private PopupManager b;

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (this.b.isDestroyed()) {
            return f.s("popup manager destroyed");
        }
        return lVar.c(popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public w(PopupManager popupManager) {
        this.b = popupManager;
    }
}
