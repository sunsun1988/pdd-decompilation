package com.xunmeng.pinduoduo.album.plugin.support;

import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.di_framework.config.ISdkVersion;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AlbumPluginSdkVersion implements ISdkVersion {
    public static a efixTag;
    final String albumMinVersionKey = "video_album.albumMinPluginVersion";

    private long getMinVersion() {
        e c = d.c(new Object[0], this, efixTag, false, 20079);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        long j = 70100;
        String a2 = com.xunmeng.effect_core_api.foundation.d.a().CONFIGURATION().a("video_album.albumMinPluginVersion", null);
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f("effect.plugin.support.AlbumPluginSdkVersion", "configuration: %s", a2);
        if (a2 != null) {
            try {
                long parseLong = Long.parseLong(l.l(a2));
                j = com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_check_default_version_65700", true) ? Math.max(70100L, parseLong) : parseLong;
            } catch (NumberFormatException e) {
                com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(e);
            }
        }
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f("effect.plugin.support.AlbumPluginSdkVersion", "getMinVersion %s", Long.valueOf(j));
        return j;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public List<String> getFileName() {
        e c = d.c(new Object[0], this, efixTag, false, 20076);
        if (c.f1422a) {
            return (List) c.b;
        }
        return Collections.singletonList("effect_album_plugin.apk");
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long sdkVersion() {
        e c = d.c(new Object[0], this, efixTag, false, 20062);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        com.xunmeng.effect_core_api.foundation.d.a().LOG().f("effect.plugin.support.AlbumPluginSdkVersion", "AppBuildInfo: %s", Integer.valueOf(com.aimi.android.common.build.a.g));
        return com.aimi.android.common.build.a.g;
    }

    @Override // com.xunmeng.di_framework.config.ISdkVersion
    public long supportMinVersion() {
        e c = d.c(new Object[0], this, efixTag, false, 20075);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return getMinVersion();
    }
}
