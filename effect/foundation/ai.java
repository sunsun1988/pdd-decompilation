package com.xunmeng.pinduoduo.effect.foundation;

import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ai implements com.xunmeng.effect_core_api.foundation.t {
    private static final String f = com.xunmeng.effect_core_api.c.a("C_IStorage");

    @Override // com.xunmeng.effect_core_api.foundation.t
    public synchronized void e(File file) {
        File[] listFiles;
        if (file == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26 && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                try {
                    if ((System.currentTimeMillis() - Files.readAttributes(Paths.get(file2.getAbsolutePath(), new String[0]), BasicFileAttributes.class, new LinkOption[0]).lastAccessTime().toMillis()) / 86400000 > 6 && c(file2, "remove_unsed_zip")) {
                        Logger.logD(f, "无用资源自动清理 delete() [" + file2.getAbsolutePath() + "]", "0");
                    }
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    @Override // com.xunmeng.effect_core_api.foundation.t
    public File a() {
        return com.xunmeng.pinduoduo.sensitive_api.storage.l.a(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a(), SceneType.EFFECT);
    }

    @Override // com.xunmeng.effect_core_api.foundation.t
    public File b() {
        return com.xunmeng.pinduoduo.sensitive_api.storage.l.b(com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a(), SceneType.EFFECT);
    }

    @Override // com.xunmeng.effect_core_api.foundation.t
    public boolean c(File file, String str) {
        return com.xunmeng.pinduoduo.sensitive_api.storage.l.d(file, str);
    }

    @Override // com.xunmeng.effect_core_api.foundation.t
    public void d(File file, String str) {
        com.xunmeng.pinduoduo.sensitive_api.storage.l.e(file, str);
    }
}
