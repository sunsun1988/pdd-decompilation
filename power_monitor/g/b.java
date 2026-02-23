package com.xunmeng.pinduoduo.power_monitor.g;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.power_monitor.data.i;
import com.xunmeng.pinduoduo.power_monitor.data.l;
import com.xunmeng.pinduoduo.power_monitor.frame.d;
import com.xunmeng.pinduoduo.power_monitor.utils.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a {
    public static i b;
    private long c;

    @Override // com.xunmeng.pinduoduo.power_monitor.g.a
    public int a(i iVar) {
        Logger.logI("PowerExceptionUploadStrategy", "execute == " + iVar, "0");
        b = iVar;
        if (iVar.g >= 3) {
            l lVar = new l(iVar);
            Logger.logI("PowerExceptionUploadStrategy", lVar.toString(), "0");
            if (com.xunmeng.pinduoduo.power.base.a.b.p() && iVar.g >= 4) {
                long a2 = c.a();
                if (a2 - this.c >= iVar.e) {
                    this.c = a2;
                    d.a(lVar);
                    return 1;
                }
                return 0;
            }
            return 0;
        }
        return 0;
    }
}
