package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.os.Build;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.social.common.util.bp;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bp {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a();
    }

    public static void c(Map<String, String> map, com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000750J", "0");
        com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene("pinxiaoquan").writeStorage().refuseMode(j.a.f19061a).pageContext(map).callback(cVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(Activity activity, final a aVar) {
        Map<String, String> map;
        if (activity instanceof BaseActivity) {
            map = ((BaseActivity) activity).getPageContext();
        } else {
            map = null;
        }
        c(map, new com.xunmeng.pinduoduo.permission.scene_manager.c(aVar) { // from class: com.xunmeng.pinduoduo.social.common.util.br
            private final bp.a c;

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void a(boolean z) {
                bp.e(this.c, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.c = aVar;
            }

            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(a aVar, boolean z) {
        if (z) {
            aVar.a();
        }
    }

    public static void a(final String str, final Activity activity, final a aVar) {
        if (ci.aq()) {
            if (b()) {
                aVar.a();
                return;
            } else {
                com.xunmeng.pinduoduo.social.common.h.a.a(new Runnable(activity, aVar) { // from class: com.xunmeng.pinduoduo.social.common.util.bq

                    /* renamed from: a  reason: collision with root package name */
                    private final Activity f22137a;
                    private final bp.a b;

                    @Override // java.lang.Runnable
                    public void run() {
                        bp.d(this.f22137a, this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22137a = activity;
                        this.b = aVar;
                    }
                }, "PermissionAdapter#requestWriteStoragePermission");
                return;
            }
        }
        PermissionManager.CallBack callBack = new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.social.common.util.bp.1
            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onFailedCallBack() {
                PLog.logI(str, "\u0005\u00071Zc", "0");
            }

            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
            public void onSuccessCallBack() {
                PLog.logI(str, "\u0005\u00071Zb", "0");
                aVar.a();
            }
        };
        if (ci.ai()) {
            if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT >= 30) {
                if (ci.aj()) {
                    if (activity != null && PermissionManager.hasReadStoragePermission(activity, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
                        aVar.a();
                        return;
                    } else {
                        PermissionManager.requestReadStoragePermissionWithScene(callBack, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO", null);
                        return;
                    }
                }
                aVar.a();
            } else if (activity != null && PermissionManager.hasWriteStoragePermission(activity)) {
                aVar.a();
            } else {
                PermissionManager.requestReadStoragePermissionWithScene(callBack, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO", null);
            }
        } else if (PmmCheckPermission.needRequestPermissionPmm(activity, "com.xunmeng.pinduoduo.social.common.util.p_0", "a", "android.permission.WRITE_EXTERNAL_STORAGE")) {
            PmmRequestPermission.requestPermissionsWithScenePmm(callBack, 5, activity, null, "com.xunmeng.pinduoduo.social.common.util.p_0", "a", "android.permission.WRITE_EXTERNAL_STORAGE");
        } else {
            aVar.a();
        }
    }

    public static boolean b() {
        int a2 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("pinxiaoquan").d());
        PLog.logI("PermissionAdapter", "hasWriteStoragePermission result is " + a2, "0");
        if (a2 == f.a.d) {
            return true;
        }
        return false;
    }
}
