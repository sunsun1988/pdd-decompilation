package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements j {
    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        PopupEntity.ValidRule validRule;
        Map<String, PopupEntity.ValidRule> valid = popupEntity.getValid();
        if (valid != null && com.xunmeng.pinduoduo.aop_defensor.l.M(valid) > 0 && (validRule = (PopupEntity.ValidRule) com.xunmeng.pinduoduo.aop_defensor.l.h(valid, "token")) != null) {
            int i = validRule.op;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        if (!com.aimi.android.common.auth.b.K()) {
                            return f.l;
                        }
                        return lVar.c(popupEntity);
                    }
                } else if (!com.aimi.android.common.auth.b.K()) {
                    return lVar.c(popupEntity);
                } else {
                    return f.l;
                }
            } else {
                return lVar.c(popupEntity);
            }
        }
        return lVar.c(popupEntity);
    }
}
