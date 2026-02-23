package com.xunmeng.pinduoduo.upload_base.a;

import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.android.efix.d;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b extends c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25148a;
    private com.xunmeng.pinduoduo.upload_base.interfaces.c m;
    private PddHandler n;

    private void o() {
        if (d.c(new Object[0], this, f25148a, false, 17960).f1422a || this.n != null) {
            return;
        }
        synchronized (b.class) {
            if (this.n == null) {
                this.n = ThreadPool.getInstance().newMainHandler(ThreadBiz.Album, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.upload_base.a.b.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f25149a;

                    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
                    public void handleMessage(Message message) {
                        if (d.c(new Object[]{message}, this, f25149a, false, 17955).f1422a) {
                            return;
                        }
                        b.this.c(message);
                    }
                });
            }
        }
    }

    public void c(Message message) {
        if (d.c(new Object[]{message}, this, f25148a, false, 17961).f1422a) {
            return;
        }
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    l();
                    return;
                }
                return;
            }
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            f(data.getLong("numBytes"), data.getLong("totalBytes"), data.getFloat("percent"), data.getFloat("speed"));
            return;
        }
        Bundle data2 = message.getData();
        if (data2 == null) {
            return;
        }
        k(data2.getLong("totalBytes"));
    }

    @Override // com.xunmeng.pinduoduo.upload_base.a.c
    public void d(long j, long j2, float f, float f2) {
        if (d.c(new Object[]{new Long(j), new Long(j2), new Float(f), new Float(f2)}, this, f25148a, false, 17963).f1422a) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            f(j, j2, f, f2);
            return;
        }
        o();
        PddHandler pddHandler = this.n;
        if (pddHandler == null) {
            return;
        }
        Message obtainMessage = pddHandler.obtainMessage("UploadProgressUIListener#onProgressChanged");
        obtainMessage.what = 1;
        Bundle bundle = new Bundle();
        bundle.putLong("numBytes", j);
        bundle.putLong("totalBytes", j2);
        bundle.putFloat("percent", f);
        bundle.putFloat("speed", f2);
        obtainMessage.setData(bundle);
        this.n.sendMessage("UploadProgressUIListener#onProgressChanged", obtainMessage);
    }

    public void f(long j, long j2, float f, float f2) {
        com.xunmeng.pinduoduo.upload_base.interfaces.c cVar;
        if (!d.c(new Object[]{new Long(j), new Long(j2), new Float(f), new Float(f2)}, this, f25148a, false, 17964).f1422a && (cVar = this.m) != null) {
            cVar.b(j, j2, f);
        }
    }

    public void e(com.xunmeng.pinduoduo.upload_base.interfaces.c cVar) {
        this.m = cVar;
    }
}
