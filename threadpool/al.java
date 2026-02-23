package com.xunmeng.pinduoduo.threadpool;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class al {
    public static void a(ThreadPoolExecutor threadPoolExecutor, int i) {
        for (int i2 = 0; i2 < i && threadPoolExecutor.prestartCoreThread(); i2++) {
        }
    }
}
