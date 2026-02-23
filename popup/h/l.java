package com.xunmeng.pinduoduo.popup.h;

import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {
    private int d = 0;
    private List<j> e = new ArrayList();

    public f b(PopupEntity popupEntity) {
        this.d = 0;
        if (popupEntity != null) {
            return c(popupEntity);
        }
        return f.s("entity is null");
    }

    public void a(j jVar) {
        this.e.add(jVar);
    }

    public f c(PopupEntity popupEntity) {
        if (this.d >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.e)) {
            return f.f19430a;
        }
        this.d++;
        return ((j) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, this.d)).a(popupEntity, this);
    }
}
