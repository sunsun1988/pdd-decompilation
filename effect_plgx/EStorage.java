package com.xunmeng.pinduoduo.effect_plgx;

import com.xunmeng.effect_core_api.foundation.d;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EStorage {
    public boolean delete(File file, String str) {
        return d.a().STORAGE().c(file, str);
    }

    public File getCacheDir() {
        return d.a().STORAGE().b();
    }

    public File getFilesDir() {
        return d.a().STORAGE().a();
    }
}
