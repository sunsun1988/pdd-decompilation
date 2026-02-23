package com.xunmeng.pinduoduo.chat.chatBiz.a;

import com.xunmeng.pinduoduo.chat.chatBiz.a.q;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class q {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void c();

        void d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(a aVar, boolean z) {
        if (z) {
            aVar.c();
        } else {
            aVar.d();
        }
    }

    public static boolean a() {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("chat").c().d()) == f.a.d) {
            return true;
        }
        return false;
    }

    public static void b(final a aVar, int i) {
        if (a()) {
            aVar.c();
        } else {
            com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene("chat").readStorage().writeStorage().refuseMode(i).callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(aVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.a.r
                private final q.a c;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    q.c(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = aVar;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            }));
        }
    }
}
