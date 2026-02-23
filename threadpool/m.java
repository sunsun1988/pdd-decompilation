package com.xunmeng.pinduoduo.threadpool;

import android.view.Choreographer;
import com.xunmeng.pinduoduo.threadpool.ad;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m implements ad {
    private final Choreographer b = Choreographer.getInstance();
    private a c;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a implements ad.b {
        private Choreographer.FrameCallback b;

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            this.b.doFrame(j);
        }

        a(Choreographer.FrameCallback frameCallback) {
            this.b = frameCallback;
        }

        void a(Choreographer.FrameCallback frameCallback) {
            this.b = frameCallback;
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.ad
    public ad.b a(ThreadBiz threadBiz, String str, String str2, Choreographer.FrameCallback frameCallback) {
        a aVar = this.c;
        if (aVar == null) {
            this.c = new a(frameCallback);
        } else {
            aVar.a(frameCallback);
        }
        this.b.postFrameCallback(this.c);
        return this.c;
    }
}
