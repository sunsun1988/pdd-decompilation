package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.content.Context;
import android.os.Build;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.sensitive_api.storage.d {
    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
    public File a(Context context, SceneType sceneType) {
        File file = new File(context.getFilesDir(), sceneType.getDir());
        d(file);
        return file;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
    public File b(Context context, SceneType sceneType) {
        File file = new File(context.getCacheDir(), sceneType.getDir());
        d(file);
        return file;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.storage.d
    public File c(Context context, SceneType sceneType) {
        File file;
        if (Build.VERSION.SDK_INT >= 24) {
            file = context.getDataDir();
        } else {
            file = new File(context.getApplicationInfo().dataDir);
        }
        File file2 = new File(file, sceneType.getDir());
        d(file2);
        return file2;
    }

    private boolean d(File file) {
        if (!file.exists()) {
            return com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.sensitive_api_impl.storage.InternalStorageImpl#a");
        }
        return true;
    }
}
