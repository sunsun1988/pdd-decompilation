package com.xunmeng.pinduoduo.push_plugin_init;

import com.xunmeng.di_framework.config.ISdkVersion;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PushSdkVersion implements ISdkVersion {
    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public List<String> getFileName() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("push_plugin.apk");
        return arrayList;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long sdkVersion() {
        return com.aimi.android.common.build.a.g;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long supportMinVersion() {
        return 68000L;
    }
}
