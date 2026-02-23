package com.xunmeng.pinduoduo.glide.diskcache;

import com.bumptech.glide.load.engine.cache.extensional.DiskCacheDirType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.bumptech.glide.load.engine.cache.extensional.a {
    private static final d g = new d("empty");

    public d(String str) {
        super(DiskCacheDirType.CHAT);
        this.b = str;
    }

    public static d f() {
        return g;
    }
}
