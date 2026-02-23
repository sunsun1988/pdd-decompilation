package com.xunmeng.pinduoduo.pddplaycontrol.player;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    public static void a(IPlayController iPlayController, boolean z) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("initPlayController: ");
        if (iPlayController != null) {
            obj = Integer.valueOf(l.q(iPlayController));
        } else {
            obj = "null";
        }
        sb.append(obj);
        PLog.logI("LivePlayEngine", sb.toString(), "0");
        if (iPlayController == null) {
            return;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar.c("int32_fill_mode", 1);
        iPlayController.B(1001, cVar);
        int i = 4;
        iPlayController.q(4);
        iPlayController.q(8);
        if (!com.xunmeng.pinduoduo.pddplaycontrol.data.a.c) {
            i = 3;
        }
        int i2 = 5;
        if (com.xunmeng.pinduoduo.pddplaycontrol.data.a.d && !z) {
            i = 5;
        }
        if (!com.xunmeng.pinduoduo.pddplaycontrol.b.i.e()) {
            i2 = i;
        }
        com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar2 = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
        cVar2.c("int32_set_render_type", i2);
        iPlayController.B(1015, cVar2);
    }
}
