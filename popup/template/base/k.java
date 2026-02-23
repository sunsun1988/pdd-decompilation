package com.xunmeng.pinduoduo.popup.template.base;

import android.app.Activity;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class k extends a {
    public final Map<Activity, a> v;

    public boolean y(com.xunmeng.pinduoduo.popup.base.c cVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.M(this.v) - 1 == x(cVar)) {
            return true;
        }
        return false;
    }

    public k(PopupEntity popupEntity) {
        super(popupEntity);
        this.v = new LinkedHashMap();
    }

    public int x(com.xunmeng.pinduoduo.popup.base.c cVar) {
        int i = 0;
        for (Map.Entry<Activity, a> entry : w().entrySet()) {
            if (entry.getValue() == cVar) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    protected void updatePopupRootVisibility() {
    }

    public Map<Activity, a> w() {
        return this.v;
    }
}
