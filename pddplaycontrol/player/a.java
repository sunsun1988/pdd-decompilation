package com.xunmeng.pinduoduo.pddplaycontrol.player;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final List<IPlayController> g = new ArrayList();

    /* renamed from: a  reason: collision with root package name */
    public static IPlayController f19032a = null;
    private static int h = 1;

    public static void c() {
        d(null);
    }

    public static void b(IPlayController iPlayController) {
        IPlayController iPlayController2;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074k6", "0");
        if (iPlayController != null && com.xunmeng.pinduoduo.pddplaycontrol.a.b() && ((iPlayController2 = f19032a) == null || iPlayController2.C(1025).b("bool_has_releasing"))) {
            PLog.logI("IDELPlayerSessionPool", "reset in cachePlayerInstance " + iPlayController, "0");
            iPlayController.g(null);
            iPlayController.a(null);
            iPlayController.c(null);
            iPlayController.b(null);
            iPlayController.F(null);
            f19032a = iPlayController;
        } else if (iPlayController != null) {
            List<IPlayController> list = g;
            if (!list.contains(iPlayController)) {
                if (l.u(list) < h) {
                    PLog.logI("IDELPlayerSessionPool", "IDELPlayerSessionPool real reset,player:" + l.q(iPlayController), "0");
                    if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_attach_null_in_reset_player_5970", false)) {
                        iPlayController.g(null);
                    }
                    list.add(iPlayController);
                    return;
                }
                PLog.logI("IDELPlayerSessionPool", "IDELPlayerSessionPool stop and release,player:" + l.q(iPlayController), "0");
                iPlayController.n();
                iPlayController.o();
            }
        }
    }

    public static void d(List<IPlayController> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074kd", "0");
        Iterator V = l.V(g);
        while (V.hasNext()) {
            IPlayController iPlayController = (IPlayController) V.next();
            if (iPlayController != null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074kF", "0");
                if (list == null || !list.contains(iPlayController)) {
                    PLog.logI("LivePlayEngine", "real clear release playsession:" + l.q(iPlayController), "0");
                    iPlayController.o();
                }
            }
        }
        g.clear();
    }

    public static void e(IPlayController iPlayController) {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("IDELPlayerSessionPool remove player: ");
        if (iPlayController != null) {
            obj = Integer.valueOf(l.q(iPlayController));
        } else {
            obj = "null";
        }
        sb.append(obj);
        PLog.logI("LivePlayEngine", sb.toString(), "0");
        g.remove(iPlayController);
    }

    public static IPlayController f() {
        Iterator V = l.V(g);
        IPlayController iPlayController = null;
        while (V.hasNext()) {
            IPlayController iPlayController2 = (IPlayController) V.next();
            if (iPlayController2 != null) {
                iPlayController = iPlayController2;
            }
        }
        if (iPlayController != null) {
            PLog.logI("LivePlayEngine", "IDELPlayerSessionPool remove,playsession hashcode:" + l.q(iPlayController), "0");
            g.remove(iPlayController);
            return iPlayController;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074kN", "0");
        return null;
    }
}
