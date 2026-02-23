package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if ((com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000) - com.xunmeng.pinduoduo.popup.j.n().h(popupEntity.getReadableKey()) <= 30) {
            return f.s("float popup has been closed by user");
        }
        return lVar.c(popupEntity);
    }
}
