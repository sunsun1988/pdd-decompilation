package com.xunmeng.pinduoduo.app_storage_base;

import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.util.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.File;
import java.io.FileOutputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    public static String a(Context context, String str) {
        return b(context, str, new StringBuilder(), new StringBuilder(), new StringBuilder(), new StringBuilder(), new StringBuilder(), new StringBuilder());
    }

    public static synchronized String b(Context context, String str, StringBuilder sb, StringBuilder sb2, StringBuilder sb3, StringBuilder sb4, StringBuilder sb5, StringBuilder sb6) {
        String sb7;
        synchronized (d.class) {
            c(context, "files", "storage_permission_check_" + str, sb, sb6);
            c(context, "cache", "storage_permission_check_" + str, sb2, sb6);
            c(context, "databases", "storage_permission_check_" + str, sb3, sb6);
            c(context, "shared_prefs", "storage_permission_check_" + str, sb4, sb6);
            c(context, "app_webview", "storage_permission_check_" + str, sb5, sb6);
            StringBuilder sb8 = new StringBuilder();
            if (sb.length() + sb2.length() + sb3.length() + sb4.length() + sb5.length() == 0) {
                sb8.append("permission check success;");
            } else {
                sb8.append((CharSequence) sb);
                sb8.append((CharSequence) sb2);
                sb8.append((CharSequence) sb3);
                sb8.append((CharSequence) sb4);
                sb8.append((CharSequence) sb5);
            }
            if (sb6.length() == 0) {
                sb8.append("no space check success;");
            } else {
                sb8.append("no space check failed;");
            }
            Logger.logI("Pdd.StoragePermissionUtil", sb8.toString(), "0");
            sb7 = sb8.toString();
        }
        return sb7;
    }

    private static void c(Context context, String str, String str2, StringBuilder sb, StringBuilder sb2) {
        Logger.logI("Pdd.StoragePermissionUtil", "checkPermissions " + str, "0");
        File file = new File(context.getApplicationInfo().dataDir, str);
        if (!l.G(file) && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.app_storage_base.StoragePermissionUtil#a")) {
            sb.append(str);
            sb.append(":");
            sb.append("mkdirs failed;");
            sb.append("userId: ");
            sb.append(Process.myUid());
            sb.append(";");
            sb.append("uptimeMillis: ");
            sb.append(SystemClock.elapsedRealtime());
            sb.append(";");
            d(context, "root", str2, sb, sb2);
            return;
        }
        d(context, str, str2, sb, sb2);
    }

    private static void d(Context context, String str, String str2, StringBuilder sb, StringBuilder sb2) {
        File file;
        if (l.R("root", str)) {
            File file2 = new File(context.getApplicationInfo().dataDir);
            if (!l.G(file2)) {
                boolean a2 = com.xunmeng.pinduoduo.app_storage.monitor.a.a(file2, "com.xunmeng.pinduoduo.app_storage_base.StoragePermissionUtil#b");
                sb.append("root dir not exist, mkdirs: ");
                sb.append(a2);
                sb.append(";");
            } else {
                sb.append("root dir exist");
                sb.append(";");
            }
            sb.append("root canRead: ");
            sb.append(file2.canRead());
            sb.append(";");
            sb.append("root canWrite: ");
            sb.append(file2.canWrite());
            sb.append(";");
            sb.append("root canExec: ");
            sb.append(file2.canExecute());
            sb.append(";");
            sb.append("root lastModify: ");
            sb.append(file2.lastModified());
            sb.append(";");
            file = new File(context.getApplicationInfo().dataDir, str2);
        } else {
            file = new File(new File(context.getApplicationInfo().dataDir, str), str2);
        }
        String absolutePath = file.getAbsolutePath();
        String F = l.F(context);
        byte[] bytes = F.getBytes();
        FileOutputStream fileOutputStream = null;
        try {
            if (!TextUtils.isEmpty(absolutePath)) {
                FileOutputStream fileOutputStream2 = new FileOutputStream(absolutePath);
                try {
                    fileOutputStream2.write(bytes);
                    fileOutputStream2.flush();
                    fileOutputStream = fileOutputStream2;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        Logger.e("Pdd.StoragePermissionUtil", "throwable when write " + str, th);
                        String r = l.r(th);
                        if (r != null && r.contains("No space left on device")) {
                            sb2.append(str);
                            sb2.append(":");
                            sb2.append("no space left;");
                            return;
                        }
                        sb.append(str);
                        sb.append(":");
                        sb.append("write failed;");
                        sb.append(r);
                        sb.append(";");
                        sb.append("canRead: ");
                        sb.append(file.canRead());
                        sb.append(";");
                        sb.append("canWrite: ");
                        sb.append(file.canWrite());
                        sb.append(";");
                        sb.append("canExec: ");
                        sb.append(file.canExecute());
                        sb.append(";");
                        sb.append("lastModify: ");
                        sb.append(file.lastModified());
                        sb.append(";");
                        return;
                    } finally {
                        g.d(fileOutputStream);
                    }
                }
            }
            g.d(fileOutputStream);
            if (!TextUtils.equals(F, g.f(file))) {
                sb.append(str);
                sb.append(":");
                sb.append("content doesn't match;");
                return;
            }
            try {
                if (com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, "com.xunmeng.pinduoduo.app_storage.monitor.InternalStoragePerChecker")) {
                    return;
                }
                sb.append(str);
                sb.append(":");
                sb.append("delete failed");
            } catch (Throwable th2) {
                Logger.e("Pdd.StoragePermissionUtil", "throwable when delete " + str, th2);
                sb.append(str);
                sb.append(":");
                sb.append("delete exception;");
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
