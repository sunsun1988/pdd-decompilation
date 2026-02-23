package com.xunmeng.pinduoduo.popup.z.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.z.b.b;
import com.xunmeng.pinduoduo.popup.z.b.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {
    private List<b> d;

    private void e(b bVar) {
        this.d.add(bVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.z.b.b
    public boolean a(PopupEntity popupEntity) {
        Iterator V = l.V(this.d);
        while (V.hasNext()) {
            if (((b) V.next()).a(popupEntity)) {
                return true;
            }
        }
        return false;
    }

    public a(com.xunmeng.pinduoduo.popup.s.a aVar, com.xunmeng.pinduoduo.popup.template.base.l lVar) {
        super(aVar, lVar);
        this.d = new ArrayList();
        e(new com.xunmeng.pinduoduo.popup.z.b.a(aVar, lVar));
        e(new c(aVar, lVar));
    }
}
