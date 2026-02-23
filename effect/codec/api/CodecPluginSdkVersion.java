package com.xunmeng.pinduoduo.effect.codec.api;

import com.aimi.android.common.build.a;
import com.xunmeng.di_framework.config.ISdkVersion;
import com.xunmeng.pinduoduo.effect.e_component.utils.b;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CodecPluginSdkVersion implements ISdkVersion {
    final String codecMinPluginVersionKey = "video_album.codecMinPluginVersion";

    private long getPluginMinVersion() {
        return b.a("video_album.codecMinPluginVersion", 65600L);
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public List<String> getFileName() {
        return Collections.singletonList("effect_codec_plugin.apk");
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long sdkVersion() {
        return a.g;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long supportMinVersion() {
        return getPluginMinVersion();
    }
}
