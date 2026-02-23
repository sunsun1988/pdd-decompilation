package com.xunmeng.pinduoduo.image_search.api.a;

import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    public static boolean c() {
        return g("scan", "android.permission.CAMERA");
    }

    public static void d(com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        h("scan", cVar, "android.permission.CAMERA");
    }

    public static boolean e(String str) {
        return g(str, "android.permission.READ_CONTACTS");
    }

    public static void f(String str, com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        h(str, cVar, "android.permission.READ_CONTACTS");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(com.xunmeng.pinduoduo.permission.scene_manager.c cVar, boolean z) {
        if (cVar != null) {
            cVar.a(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(com.xunmeng.pinduoduo.permission.scene_manager.c cVar, boolean z) {
        if (cVar != null) {
            cVar.a(z);
        }
    }

    public static boolean a() {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("scan").c().d()) == f.a.d) {
            return true;
        }
        return false;
    }

    public static void b(final com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        j.c(PermissionRequestBuilder.build().scene("scan").readStorage().writeStorage().callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(cVar) { // from class: com.xunmeng.pinduoduo.image_search.api.a.f
            private final com.xunmeng.pinduoduo.permission.scene_manager.c c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                e.j(this.c, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = cVar;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        }));
    }

    public static boolean g(String str, String... strArr) {
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(str).b(strArr)) == f.a.d) {
            return true;
        }
        return false;
    }

    public static void h(String str, final com.xunmeng.pinduoduo.permission.scene_manager.c cVar, String... strArr) {
        j.c(PermissionRequestBuilder.build().scene(str).permissions(strArr).callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(cVar) { // from class: com.xunmeng.pinduoduo.image_search.api.a.g
            private final com.xunmeng.pinduoduo.permission.scene_manager.c c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                e.i(this.c, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = cVar;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        }));
    }
}
