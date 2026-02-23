package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements j {
    private com.xunmeng.pinduoduo.popup.s.a b;

    private com.xunmeng.pinduoduo.popup.base.c c(int i) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b.getShowingTemplates());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar.getPopupEntity().getChannel() == i) {
                return cVar;
            }
        }
        return null;
    }

    public g(com.xunmeng.pinduoduo.popup.s.a aVar) {
        this.b = aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        com.xunmeng.pinduoduo.popup.base.c c = c(popupEntity.getChannel());
        if (c == null) {
            return lVar.c(popupEntity);
        }
        if (popupEntity.equals(c.getPopupEntity())) {
            return lVar.c(popupEntity);
        }
        return f.m;
    }
}
