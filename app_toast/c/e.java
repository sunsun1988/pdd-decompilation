package com.xunmeng.pinduoduo.app_toast.c;

import android.app.Activity;
import android.os.Message;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.SoftReference;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e implements PddHandler.b {
    private SoftReference<com.xunmeng.pinduoduo.app_toast.c.a.a> f;
    private com.xunmeng.pinduoduo.app_toast.c.a.c<?> g;
    private Activity h;
    private PddHandler i = ThreadPool.getInstance().newMainHandler(ThreadBiz.PddUI, this);

    public void e() {
        this.h = null;
    }

    public com.xunmeng.pinduoduo.app_toast.c.a.a b(Activity activity) {
        c cVar = new c(activity);
        cVar.d(this.g.a(activity));
        cVar.h(this.g.b(), this.g.c(), this.g.d());
        cVar.l(this.g.e(), this.g.f());
        return cVar;
    }

    public void c(CharSequence charSequence) {
        this.i.removeMessages(1);
        Message obtain = Message.obtain();
        obtain.what = 1;
        obtain.obj = charSequence;
        this.i.sendMessageDelayed("ToastStrategy#showToast", obtain, 200L);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
    public void handleMessage(Message message) {
        if (this.h == null) {
            return;
        }
        com.xunmeng.pinduoduo.app_toast.c.a.a aVar = null;
        SoftReference<com.xunmeng.pinduoduo.app_toast.c.a.a> softReference = this.f;
        if (softReference != null) {
            aVar = softReference.get();
        }
        int i = message.what;
        if (i != 1) {
            if (i == 2 && aVar != null) {
                aVar.b();
            }
        } else if (message.obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) message.obj;
            if (aVar != null) {
                aVar.b();
            }
            com.xunmeng.pinduoduo.app_toast.c.a.a b = b(this.h);
            this.f = new SoftReference<>(b);
            b.f(d(charSequence));
            b.c(charSequence);
            b.a();
        }
    }

    public e(Activity activity) {
        this.h = activity;
    }

    protected int d(CharSequence charSequence) {
        if (l.t(charSequence) > 20) {
            return 1;
        }
        return 0;
    }

    public void a(com.xunmeng.pinduoduo.app_toast.c.a.c<?> cVar) {
        this.g = cVar;
    }
}
