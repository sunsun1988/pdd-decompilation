package com.xunmeng.pinduoduo.fastjs.utils;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f14940a = new g();

    private g() {
    }

    @Override // java.lang.Runnable
    public void run() {
        MMKVCompat.m(MMKVModuleSource.Web, "lastH5PageUrl", true).putString("lastUrl", f.f14939a);
    }
}
