package com.xunmeng.pinduoduo.glide.diskcache;

import com.bumptech.glide.load.engine.cache.extensional.DiskCacheDirType;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends com.bumptech.glide.load.engine.cache.extensional.a {
    private static final f g = new f();

    private f() {
        super(DiskCacheDirType.PERMANENT);
    }

    public static f f() {
        return g;
    }
}
