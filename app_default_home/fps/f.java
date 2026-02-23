package com.xunmeng.pinduoduo.app_default_home.fps;

import android.view.Choreographer;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f implements Choreographer.FrameCallback {
    private a b;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        a aVar = this.b;
        if (aVar != null) {
            aVar.a();
        }
        if (b.a().d() != null) {
            b.a().d().postFrameCallback(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(a aVar) {
        this.b = aVar;
    }
}
