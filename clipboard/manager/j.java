package com.xunmeng.pinduoduo.clipboard.manager;

import android.content.ClipData;
import android.content.ClipboardManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j implements l {

    /* renamed from: a  reason: collision with root package name */
    protected List<i> f13352a = new CopyOnWriteArrayList();
    protected Map<i, com.xunmeng.pinduoduo.clipboard.d> b = new ConcurrentHashMap();
    protected List<ClipboardManager.OnPrimaryClipChangedListener> c = new CopyOnWriteArrayList();

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void B(i iVar, com.xunmeng.pinduoduo.clipboard.d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736x", "0");
        if (iVar != null && !this.f13352a.contains(iVar)) {
            this.f13352a.add(iVar);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, iVar, dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void C(i iVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736B", "0");
        if (iVar != null) {
            this.f13352a.remove(iVar);
            this.b.remove(iVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void D(ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007378", "0");
        if (onPrimaryClipChangedListener != null && !this.c.contains(onPrimaryClipChangedListener)) {
            this.c.add(onPrimaryClipChangedListener);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public com.xunmeng.pinduoduo.clipboard.c g(com.xunmeng.pinduoduo.clipboard.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735p", "0");
        return new com.xunmeng.pinduoduo.clipboard.c(null, false);
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735Z", "0");
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public boolean j(String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007360", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public boolean k(ClipData clipData) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000736w", "0");
        return false;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public com.xunmeng.pinduoduo.clipboard.c y(com.xunmeng.pinduoduo.clipboard.b bVar, com.xunmeng.pinduoduo.clipboard.d dVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735S", "0");
        return new com.xunmeng.pinduoduo.clipboard.c(null, false);
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void z(com.xunmeng.pinduoduo.clipboard.b bVar, final d dVar, com.xunmeng.pinduoduo.clipboard.d dVar2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735T", "0");
        ThreadPool.getInstance().computeTask(ThreadBiz.SA, "DummyPddCM#readCMAsyncExtension", new Runnable(dVar) { // from class: com.xunmeng.pinduoduo.clipboard.manager.k

            /* renamed from: a  reason: collision with root package name */
            private final d f13353a;

            @Override // java.lang.Runnable
            public void run() {
                this.f13353a.c(null);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13353a = dVar;
            }
        });
    }

    public List<i> d() {
        return this.f13352a;
    }

    public Map<i, com.xunmeng.pinduoduo.clipboard.d> e() {
        return this.b;
    }

    public List<ClipboardManager.OnPrimaryClipChangedListener> f() {
        return this.c;
    }
}
