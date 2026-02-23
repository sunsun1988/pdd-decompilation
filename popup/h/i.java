package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (com.xunmeng.pinduoduo.popup.c.a.h().getShowingFullscreenTemplate() != null && popupEntity.getDisplayType() == 0) {
            return f.g;
        }
        return lVar.c(popupEntity);
    }
}
