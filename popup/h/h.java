package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        int renderId = popupEntity.getRenderId();
        if (renderId != 5 && renderId != 6 && renderId != 7) {
            if (com.aimi.android.common.build.a.q && popupEntity.getRenderId() == 8) {
                return f.j;
            }
            return lVar.c(popupEntity);
        }
        return f.s("filter for deprecate render id");
    }
}
