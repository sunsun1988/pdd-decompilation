package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private com.xunmeng.pinduoduo.personal_center.entity.a d;

    public void a() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074md", "0");
        l.a();
    }

    public void b(com.xunmeng.pinduoduo.personal_center.entity.a aVar) {
        this.d = aVar;
        l.c(aVar);
    }

    public boolean c(b bVar) {
        if (this.d == null) {
            this.d = bVar.d();
        }
        com.xunmeng.pinduoduo.personal_center.entity.a aVar = this.d;
        if (aVar == null || aVar.a() == 0 || this.d.b() == 0) {
            return true;
        }
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000;
        Logger.logI("IconCacheStrategy", "isIconCacheInTime, currentTime:" + c + ", startTime:" + this.d.a() + ", endTime:" + this.d.b(), "0");
        if (this.d.b() >= c && this.d.a() <= c) {
            return true;
        }
        return false;
    }
}
