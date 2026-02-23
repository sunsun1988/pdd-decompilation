package com.xunmeng.pinduoduo.album.plugin.support.opengl;

import com.xunmeng.effect.render_engine_sdk.egl.a;
import com.xunmeng.effect.render_engine_sdk.egl.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EGlManager {

    /* renamed from: a  reason: collision with root package name */
    a f6241a;

    public void removeGlManager() {
        this.f6241a = null;
    }

    public void cancelEvent(EGLRunnable eGLRunnable) {
        a aVar = this.f6241a;
        if (aVar == null) {
            return;
        }
        aVar.d(eGLRunnable);
    }

    public void destroy() {
        a aVar = this.f6241a;
        if (aVar == null) {
            return;
        }
        aVar.b();
    }

    public boolean hasGlManager() {
        if (this.f6241a != null) {
            return true;
        }
        return false;
    }

    public void init() {
        a aVar = this.f6241a;
        if (aVar == null) {
            return;
        }
        aVar.a(new b() { // from class: com.xunmeng.pinduoduo.album.plugin.support.opengl.EGlManager.1
            @Override // com.xunmeng.effect.render_engine_sdk.egl.b
            public void onGLThreadCreated() {
            }

            @Override // com.xunmeng.effect.render_engine_sdk.egl.b
            public void onGLThreadStop() {
            }
        });
    }

    public void queueEvent(EGLRunnable eGLRunnable) {
        a aVar = this.f6241a;
        if (aVar == null) {
            return;
        }
        aVar.c(eGLRunnable);
    }

    public void createGlManager() {
        this.f6241a = com.xunmeng.effect.b.b.a().createGLManager();
    }
}
