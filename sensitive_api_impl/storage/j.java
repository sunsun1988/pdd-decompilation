package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.util.x;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
        void d();

        void e();

        void f();
    }

    public void a(final a aVar) {
        if (!x.a(com.xunmeng.pinduoduo.util.a.f().g())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074ON", "0");
            aVar.d();
        } else if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().d().a("sa_storage")) == f.a.d) {
            aVar.e();
        } else {
            com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().writeStorage().scene("sa_storage").callback(new com.xunmeng.pinduoduo.permission.scene_manager.c() { // from class: com.xunmeng.pinduoduo.sensitive_api_impl.storage.j.1
                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    if (z) {
                        aVar.e();
                    } else {
                        aVar.f();
                    }
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            }));
        }
    }
}
