package com.xunmeng.pinduoduo.common.screenshot;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_album_resource.IScreenShotService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ScreenHelper implements IScreenShotService {
    private e register;

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void destroy() {
        if (this.register != null) {
            ScreenshotManagerV2.e().m(this.register);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public boolean initService(Context context, IScreenShotService.a aVar) {
        if (context != null && aVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073cb", "0");
            if (this.register == null) {
                e eVar = new e();
                this.register = eVar;
                eVar.e(aVar.d());
                if (aVar.e() != null) {
                    this.register.f(aVar.e());
                }
                this.register.g(aVar.f());
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public boolean isStarted() {
        e eVar = this.register;
        if (eVar != null && eVar.h()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void setListener(IScreenShotService.b bVar) {
        e eVar = this.register;
        if (eVar != null) {
            eVar.e(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void setListener(IScreenShotService.c cVar) {
        e eVar = this.register;
        if (eVar != null) {
            eVar.f(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void setNeedPath(boolean z) {
        e eVar = this.register;
        if (eVar != null) {
            eVar.g(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public boolean isStartRequestPermission() {
        boolean d = ScreenshotManagerV2.e().d();
        Logger.logI("Album.ScreenHelper", " isStartRequestPermission: " + d, "0");
        return d;
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void start() {
        ScreenshotManagerV2.e().l(this.register, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void start(String str) {
        ScreenshotManagerV2.e().l(this.register, str);
    }

    @Override // com.xunmeng.pinduoduo.app_album_resource.IScreenShotService
    public void stop() {
        ScreenshotManagerV2.e().m(this.register);
    }
}
