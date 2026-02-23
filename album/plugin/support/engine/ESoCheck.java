package com.xunmeng.pinduoduo.album.plugin.support.engine;

import com.xunmeng.effect.kirby.a.a;
import com.xunmeng.effect.kirby.a.b;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ESoCheck {
    public static boolean checkAlbumSo() {
        return a.c().e();
    }

    public static boolean checkAndLoadSo(String str) {
        return b.c().e(str);
    }

    public static boolean checkEngineSo() {
        return com.xunmeng.effect.b.b.a().checkAndLoadSo();
    }

    public static boolean loadAlbumSoSync() {
        return com.xunmeng.effect.b.b.a().checkAndLoadAlbumEngineSo();
    }

    public static void preloadAlbumSo() {
        com.xunmeng.effect.b.b.a().preloadSo();
    }
}
