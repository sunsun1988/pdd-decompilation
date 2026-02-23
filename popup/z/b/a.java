package com.xunmeng.pinduoduo.popup.z.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.j;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends b {
    @Override // com.xunmeng.pinduoduo.popup.z.b.b
    public boolean a(PopupEntity popupEntity) {
        Iterator V = l.V(this.b.getShowingFloatTemplates());
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            PopupEntity popupEntity2 = cVar.getPopupEntity();
            if (TextUtils.equals(popupEntity2.getReadableKey(), popupEntity.getReadableKey())) {
                if (popupEntity2.isRepeatable()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074wf\u0005\u0007%s", "0", popupEntity2.getReadableKey());
                    com.xunmeng.pinduoduo.popup.l.a q = j.q();
                    q.b("热更新", popupEntity, "弹窗[" + popupEntity.getPopupName() + "], 执行热更新");
                    cVar.onPopupEntityUpdate(popupEntity);
                    j.i().c(cVar, 1);
                    if (cVar.isImpring()) {
                        j.i().d(cVar, 1);
                    }
                }
                return true;
            }
        }
        return false;
    }

    public a(com.xunmeng.pinduoduo.popup.s.a aVar, com.xunmeng.pinduoduo.popup.template.base.l lVar) {
        super(aVar, lVar);
    }
}
