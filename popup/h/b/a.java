package com.xunmeng.pinduoduo.popup.h.b;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.h.f;
import com.xunmeng.pinduoduo.popup.h.j;
import com.xunmeng.pinduoduo.popup.h.l;
import com.xunmeng.pinduoduo.popup.r.g;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements j {
    private com.xunmeng.pinduoduo.popup.s.a b;
    private String c;

    @Override // com.xunmeng.pinduoduo.popup.h.j
    public f a(PopupEntity popupEntity, l lVar) {
        if (b.a(this.c)) {
            g.g(this.c);
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074sd", "0");
            return f.p;
        }
        return lVar.c(popupEntity);
    }

    public a(com.xunmeng.pinduoduo.popup.s.a aVar) {
        this.b = aVar;
        this.c = aVar.getPageSn();
    }
}
