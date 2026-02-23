package com.xunmeng.pinduoduo.web.meepo.extension;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* loaded from: classes.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f26032a = new s();

    private s() {
    }

    @Override // java.lang.Runnable
    public void run() {
        MMKVCompat.m(MMKVModuleSource.Web, "lastH5PageUrl", true).putString("lastVisibleH5PageUrl", WebViewVisibleSubscriber.lastVisibleH5PageUrl);
    }
}
