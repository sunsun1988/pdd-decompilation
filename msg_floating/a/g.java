package com.xunmeng.pinduoduo.msg_floating.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.Router;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g {
    private static g e;
    private IScreenShotService f;
    private volatile boolean g = !AbTest.instance().isFlowControl("ab_floating_disable_listen_screenshot_5550", false);

    public static g a() {
        if (e == null) {
            synchronized (g.class) {
                if (e == null) {
                    e = new g();
                }
            }
        }
        return e;
    }

    public void b(final FloatingData floatingData) {
        Logger.logI("LFS.ScreenShotUtil", "start listenScreenShot: " + this.g, "0");
        if (!this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742b", "0");
            return;
        }
        IScreenShotService iScreenShotService = (IScreenShotService) Router.build("screen_service").getModuleService(IScreenShotService.class);
        this.f = iScreenShotService;
        iScreenShotService.initService(NewBaseApplication.getContext(), IScreenShotService.a.g().c(new IScreenShotService.c() { // from class: com.xunmeng.pinduoduo.msg_floating.a.g.1
            @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService.c
            public void h(String str, Map<String, Object> map) {
                if (floatingData == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u000742J", "0");
                    return;
                }
                Logger.logI("LFS.ScreenShotUtil", "trackSnapshot, isViewShowing " + floatingData.isMsgShowing(), "0");
                long j = -1;
                if (map != null) {
                    Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "date_token");
                    if (h instanceof Long) {
                        j = p.c((Long) h);
                    }
                }
                com.xunmeng.pinduoduo.msg_floating.biz.j.f(floatingData, j);
            }
        }));
        this.f.start();
    }

    public void c(final FloatingData floatingData) {
        com.xunmeng.pinduoduo.msg_base_resource.util.g.a("ScreenShotUtil#listenScreenAsync", new Runnable() { // from class: com.xunmeng.pinduoduo.msg_floating.a.g.2
            @Override // java.lang.Runnable
            public void run() {
                g.this.b(floatingData);
            }
        });
    }

    public void d() {
        Logger.logI("LFS.ScreenShotUtil", "snapshotManager destroy: " + this.g + ", " + this.f, "0");
        if (!this.g) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000742b", "0");
            return;
        }
        IScreenShotService iScreenShotService = this.f;
        if (iScreenShotService != null) {
            iScreenShotService.destroy();
        }
    }

    private g() {
    }
}
