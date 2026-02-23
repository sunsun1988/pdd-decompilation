package com.xunmeng.pinduoduo.effect.e_component.utils;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.effect_core_api.foundation.o;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static final String d = com.xunmeng.pinduoduo.effect.e_component.a.b.a("Render_engine_FileUtils");
    private static boolean e = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_close_strict_file_check_5540", false);

    public static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (e) {
            return true;
        }
        return l.G(file) && file.length() > 0;
    }

    public static boolean c(File file, File file2) {
        if (file != null && file2 != null && l.G(file)) {
            try {
                boolean z = true;
                if (file2.exists()) {
                    o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
                    String str = d;
                    LOG.e(str, "renameFolder,dst exist:" + file2.getAbsolutePath());
                    File b = com.xunmeng.effect_core_api.foundation.d.a().STORAGE().b();
                    File file3 = new File(b, "renameFolder_" + UUID.randomUUID() + "_" + System.currentTimeMillis());
                    File parentFile = file3.getParentFile();
                    if (parentFile == null) {
                        com.xunmeng.effect_core_api.foundation.d.a().STORAGE().d(file3, str);
                        return false;
                    }
                    if ((!parentFile.exists() && !com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.effect.e_component.utils.FileUtils#renameFolder")) || !StorageApi.b(file2, file3, "com.xunmeng.pinduoduo.effect.e_component.utils.FileUtils") || !StorageApi.b(file, file2, "com.xunmeng.pinduoduo.effect.e_component.utils.FileUtils")) {
                        z = false;
                    }
                    com.xunmeng.effect_core_api.foundation.d.a().STORAGE().d(file3, str);
                    return z;
                }
                File parentFile2 = file2.getParentFile();
                if (parentFile2 == null) {
                    return false;
                }
                return (parentFile2.exists() || com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile2, "com.xunmeng.pinduoduo.effect.e_component.utils.FileUtils#renameFolder")) && StorageApi.b(file, file2, "com.xunmeng.pinduoduo.effect.e_component.utils.FileUtils");
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(e2);
            }
        }
        return false;
    }

    public static boolean a(String str) {
        if (e) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            o LOG = com.xunmeng.effect_core_api.foundation.d.a().LOG();
            String str2 = d;
            LOG.e(str2, "isFileLegal() called with: filePath = [" + str + "]");
            return false;
        }
        try {
            return b(new File(str));
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
            return false;
        }
    }
}
