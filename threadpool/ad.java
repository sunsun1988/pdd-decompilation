package com.xunmeng.pinduoduo.threadpool;

import android.view.Choreographer;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface ad {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static Class<? extends ad> f22806a;

        private static void b() {
            f22806a = af.class;
        }

        static {
            b();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface b extends Choreographer.FrameCallback {
    }

    b a(ThreadBiz threadBiz, String str, String str2, Choreographer.FrameCallback frameCallback);
}
