package com.xunmeng.pinduoduo.comment.n;

import com.xunmeng.pinduoduo.comment.n.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private final String c;
    private final String d;
    private final int e;
    private final int f;
    private final a.InterfaceC0588a g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        a.a(this.c, this.d, this.e, this.f, this.g);
    }

    public c(String str, String str2, int i, int i2, a.InterfaceC0588a interfaceC0588a) {
        this.c = str;
        this.d = str2;
        this.e = i;
        this.f = i2;
        this.g = interfaceC0588a;
    }

    public void a() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Comment, "WorkThreadForVideoClip#start", new Runnable(this) { // from class: com.xunmeng.pinduoduo.comment.n.d

            /* renamed from: a  reason: collision with root package name */
            private final c f13673a;

            @Override // java.lang.Runnable
            public void run() {
                this.f13673a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13673a = this;
            }
        });
    }
}
