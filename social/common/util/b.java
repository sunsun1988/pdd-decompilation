package com.xunmeng.pinduoduo.social.common.util;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.ut.util.UTConsts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static void b(boolean z) {
        String b = new MMKVCompat.a(MMKVModuleSource.CS, "permission").a(MMKVCompat.ProcessMode.multiProcess).f().b("is_ct_enabled");
        String updateContactPermission = PermissionManager.updateContactPermission(true, z);
        PLog.logI("Pdd.ContactPermissionUploadUtils", "trackContactPermission, originCtPermission: " + b + " contactPermission: " + updateContactPermission, "0");
        if (!TextUtils.isEmpty(updateContactPermission) && !TextUtils.equals(updateContactPermission, b)) {
            com.xunmeng.pinduoduo.ut.track.a.c(true, UTConsts.ACTION.PERM_CHANGE_CT);
        }
    }

    public static boolean c(Context context) {
        if (!(context instanceof Activity)) {
            return false;
        }
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        boolean z = f.getBoolean("upload_contact_new_key" + com.aimi.android.common.auth.b.g(), false);
        boolean c = o.c() ^ true;
        if (!z || !c) {
            return false;
        }
        return true;
    }

    public static void a(boolean z) {
        b(z);
        com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.PXQ, "app_social_common").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
        f.putBoolean("upload_contact_new_key" + com.aimi.android.common.auth.b.g(), z);
        PLog.logI("Pdd.ContactPermissionUploadUtils", "uploadContactPermission permission: " + z, "0");
    }
}
