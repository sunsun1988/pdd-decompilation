package com.xunmeng.pinduoduo.comment_base.c;

import android.app.Activity;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f13762a = AbTest.instance().isFlowControl("ab_comment_new_per_65400", true);
    public static boolean b = AbTest.instance().isFlowControl("ab_comment_new_per_65500", true);
    private static String f = "Pdd.PubCommentPermissionUtil";

    public static boolean c(Activity activity, int i) {
        if (!f13762a) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (!PermissionManager.hasReadStoragePermission(activity, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO") || !PermissionManager.hasWriteStoragePermission(activity)) {
                            return false;
                        }
                        return true;
                    }
                } else {
                    return PermissionManager.hasWriteStoragePermission(activity);
                }
            } else {
                return PermissionManager.hasReadStoragePermission(activity, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
            }
        }
        if (!b) {
            if (i != 4) {
                if (i == 5) {
                    return !PmmCheckPermission.needRequestPermissionPmm(activity, "com.xunmeng.pinduoduo.comment_base.c.b_1", "a", "android.permission.RECORD_AUDIO");
                }
            } else {
                return !PmmCheckPermission.needRequestPermissionPmm(activity, "com.xunmeng.pinduoduo.comment_base.c.b_1", "a", "android.permission.CAMERA");
            }
        }
        com.xunmeng.pinduoduo.permission.scene_manager.a a2 = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("commodity_evaluation");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            a2.b("android.permission.RECORD_AUDIO");
                        }
                    } else {
                        a2.b("android.permission.CAMERA");
                    }
                } else {
                    a2.d().c();
                }
            } else {
                a2.d();
            }
        } else {
            a2.c();
        }
        if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(a2) != f.a.d) {
            return false;
        }
        return true;
    }

    public static void d(com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        j.c(PermissionRequestBuilder.build().scene("commodity_evaluation").readStorage().refuseMode(j.a.c).callback(cVar));
    }

    public static void e(int i, com.xunmeng.pinduoduo.permission.scene_manager.c cVar) {
        PermissionRequestBuilder callback = PermissionRequestBuilder.build().scene("commodity_evaluation").refuseMode(j.a.c).callback(cVar);
        if (i != 4) {
            if (i == 5) {
                callback.permissions("android.permission.RECORD_AUDIO");
            }
        } else {
            callback.permissions("android.permission.CAMERA");
        }
        j.c(callback);
    }
}
