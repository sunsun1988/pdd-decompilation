package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000;
        long startTime = popupEntity.getStartTime();
        long endTime = popupEntity.getEndTime();
        if (startTime <= c && c < endTime) {
            return lVar.c(popupEntity);
        }
        return f.k;
    }
}
