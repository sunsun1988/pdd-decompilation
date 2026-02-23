package com.xunmeng.pinduoduo.permission.scene_manager;

import android.os.Build;
import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private String j;
    private String[] k = new String[0];
    private boolean l;
    private boolean m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String[] i(boolean z, boolean z2) {
        if (z && z2) {
            if (com.aimi.android.common.build.a.v < 30) {
                return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            }
            if (com.aimi.android.common.build.a.v >= 33) {
                return Build.VERSION.SDK_INT < 30 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"} : Build.VERSION.SDK_INT < 33 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
            } else if (Build.VERSION.SDK_INT < 30) {
                return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            } else {
                if (Build.VERSION.SDK_INT >= 33 && AbTest.isTrue("ab_permission_adapter_system_album_downgrade_target_version_6830", true)) {
                    return new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
                }
                return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
            }
        } else if (z) {
            return com.aimi.android.common.build.a.v < 33 ? (com.aimi.android.common.build.a.v < 30 || Build.VERSION.SDK_INT < 33 || !AbTest.isTrue("ab_permission_adapter_system_album_downgrade_target_version_6830", true)) ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"} : Build.VERSION.SDK_INT < 33 ? new String[]{"android.permission.READ_EXTERNAL_STORAGE"} : new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        } else if (z2) {
            if (com.aimi.android.common.build.a.v >= 30 && Build.VERSION.SDK_INT >= 30) {
                return new String[0];
            }
            return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
        } else {
            return new String[0];
        }
    }

    public a c() {
        this.l = true;
        return this;
    }

    public a d() {
        this.m = true;
        return this;
    }

    public static a f() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String[] h() {
        boolean z = this.l;
        if (!z && !this.m) {
            return this.k;
        }
        return i(z, this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean e() {
        return this.m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String g() {
        return this.j;
    }

    public a a(String str) {
        this.j = str;
        return this;
    }

    public a b(String... strArr) {
        this.k = strArr;
        return this;
    }
}
