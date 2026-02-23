package com.xunmeng.pinduoduo.basekit.message.d;

import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.message.thread.ThreadMode;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final ThreadMode f8796a = ThreadMode.MAIN_ORDERED;
    private static final com.xunmeng.pinduoduo.basekit.message.b.a<a> q = new com.xunmeng.pinduoduo.basekit.message.b.a<a>() { // from class: com.xunmeng.pinduoduo.basekit.message.d.a.1
        @Override // com.xunmeng.pinduoduo.basekit.message.b.a
        /* renamed from: f */
        public void d(a aVar) {
            aVar.n = null;
            aVar.o = null;
            aVar.p = a.f8796a;
            aVar.m = true;
        }

        @Override // com.xunmeng.pinduoduo.basekit.message.b.a
        /* renamed from: e */
        public a c() {
            return new a();
        }
    };
    public String b;
    private MessageReceiver n;
    private WeakReference<MessageReceiver> o;
    private boolean m = true;
    private ThreadMode p = f8796a;

    public static a g() {
        return q.a();
    }

    public void c(MessageReceiver messageReceiver, boolean z, ThreadMode threadMode) {
        this.m = z;
        if (z) {
            this.o = new WeakReference<>(messageReceiver);
        } else {
            this.n = messageReceiver;
        }
        this.p = threadMode;
    }

    public MessageReceiver d() {
        if (this.m) {
            WeakReference<MessageReceiver> weakReference = this.o;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.n;
    }

    public void h() {
        q.b(this);
    }

    a() {
    }

    public ThreadMode e() {
        return this.p;
    }

    public boolean f() {
        return this.m;
    }
}
