package com.xunmeng.pinduoduo.popup.z.c;

import com.xunmeng.pinduoduo.popup.PopupManager;
import com.xunmeng.pinduoduo.popup.base.f;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.z.b.b;
import com.xunmeng.pinduoduo.popup.z.b.c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {
    private List<b> d;

    @Override // com.xunmeng.pinduoduo.popup.z.b.b
    public boolean a(PopupEntity popupEntity) {
        try {
            for (b bVar : this.d) {
                if (bVar.a(popupEntity)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            f.b("UniPopup.PopupHandlerChain", e, popupEntity);
            return false;
        }
    }

    private void e(b bVar) {
        this.d.add(bVar);
    }

    public a(PopupManager popupManager, l lVar) {
        super(popupManager, lVar);
        this.d = new ArrayList();
        e(new com.xunmeng.pinduoduo.popup.z.b.a(popupManager, lVar));
        e(new c(popupManager, lVar));
    }
}
