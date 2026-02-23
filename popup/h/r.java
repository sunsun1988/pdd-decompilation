package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r implements j {
    private com.xunmeng.pinduoduo.popup.s.a b;

    public r(com.xunmeng.pinduoduo.popup.s.a aVar) {
        this.b = aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        boolean z;
        Long l;
        boolean z2 = false;
        if (popupEntity.getOccasion() == 2 && popupEntity.getRepeatCount() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (popupEntity.getOccasion() == 1 && !popupEntity.isRepeatable()) {
            z2 = true;
        }
        if (this.b.getShownPopups().containsKey(popupEntity) && ((z || z2) && (l = (Long) com.xunmeng.pinduoduo.aop_defensor.l.h(this.b.getShownPopups(), popupEntity)) != null && com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) - com.xunmeng.pinduoduo.aop_defensor.p.c(l) < com.xunmeng.pinduoduo.popup.config.b.b())) {
            return f.s("already shown once");
        }
        return lVar.c(popupEntity);
    }
}
