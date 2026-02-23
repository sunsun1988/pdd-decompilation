package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.PopupManager;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements j {
    private PopupManager b;

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (this.b.isBlocked() && popupEntity.getDisplayType() == 0) {
            this.b.setEverBlocked(true);
            return f.h;
        }
        return lVar.c(popupEntity);
    }

    public e(PopupManager popupManager) {
        this.b = popupManager;
    }
}
