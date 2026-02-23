package com.xunmeng.pinduoduo.threadpool;

import android.os.SystemClock;
import android.view.Choreographer;
import com.xunmeng.pinduoduo.threadpool.ad;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ag implements ad.b {

    /* renamed from: a  reason: collision with root package name */
    public String f22807a;
    public String b;
    private Choreographer.FrameCallback d;
    private at e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(ThreadBiz threadBiz, String str, String str2, Choreographer.FrameCallback frameCallback, ThreadType threadType) {
        this.d = frameCallback;
        this.f22807a = str;
        this.b = str2;
        if (au.a(threadType)) {
            at atVar = new at(threadBiz, str, threadType);
            this.e = atVar;
            atVar.c = str2;
            this.e.f = SystemClock.uptimeMillis();
            this.e.o = aw.k();
            this.e.r = true;
        }
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        at atVar = this.e;
        if (atVar != null) {
            atVar.s();
        }
        bb.f22824a.c(this.f22807a, this.b);
        this.d.doFrame(j);
        at atVar2 = this.e;
        if (atVar2 != null) {
            atVar2.t();
            au.b().f(this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ag(ThreadBiz threadBiz, String str, String str2, Choreographer.FrameCallback frameCallback, ThreadType threadType) {
        c(threadBiz, str, str2, frameCallback, threadType);
    }
}
