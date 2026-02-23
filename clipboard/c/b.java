package com.xunmeng.pinduoduo.clipboard.c;

import android.content.ClipboardManager;
import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.clipboard.manager.Android10PddClipboardManager;
import com.xunmeng.pinduoduo.clipboard.manager.i;
import com.xunmeng.pinduoduo.clipboard.manager.j;
import com.xunmeng.pinduoduo.clipboard.manager.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public l f13333a;
    public List<com.xunmeng.pinduoduo.clipboard.c.a> b;
    private MessageReceiver j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.clipboard.c.b$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements MessageReceiver {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            Map<i, com.xunmeng.pinduoduo.clipboard.d> map;
            List<ClipboardManager.OnPrimaryClipChangedListener> list;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("privacy_dialog_finish", message0.name)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000735f", "0");
                MessageCenter.getInstance().unregister(this);
                List<i> list2 = null;
                if (b.this.f13333a instanceof j) {
                    list2 = ((j) b.this.f13333a).d();
                    map = ((j) b.this.f13333a).e();
                    list = ((j) b.this.f13333a).f();
                } else {
                    map = null;
                    list = null;
                }
                b.this.d();
                if (list2 != null) {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V.hasNext()) {
                        i iVar = (i) V.next();
                        com.xunmeng.pinduoduo.clipboard.d dVar = (com.xunmeng.pinduoduo.clipboard.d) com.xunmeng.pinduoduo.aop_defensor.l.h(map, iVar);
                        if (dVar == null) {
                            dVar = new com.xunmeng.pinduoduo.clipboard.d();
                        }
                        b.this.f13333a.B(iVar, dVar);
                    }
                }
                if (list != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                    while (V2.hasNext()) {
                        b.this.f13333a.D((ClipboardManager.OnPrimaryClipChangedListener) V2.next());
                    }
                }
                Iterator V3 = com.xunmeng.pinduoduo.aop_defensor.l.V(b.this.b);
                while (V3.hasNext()) {
                    final com.xunmeng.pinduoduo.clipboard.c.a aVar = (com.xunmeng.pinduoduo.clipboard.c.a) V3.next();
                    ThreadPool.getInstance().computeTask(ThreadBiz.SA, "dispatch_state_callback", new Runnable(aVar) { // from class: com.xunmeng.pinduoduo.clipboard.c.d

                        /* renamed from: a  reason: collision with root package name */
                        private final a f13337a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f13337a.a(true);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f13337a = aVar;
                        }
                    });
                }
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f13335a = new b(null);
    }

    public void d() {
        com.xunmeng.pinduoduo.clipboard.d.a aVar = new com.xunmeng.pinduoduo.clipboard.d.a();
        if (Build.VERSION.SDK_INT < 29) {
            this.f13333a = new com.xunmeng.pinduoduo.clipboard.manager.e(aVar);
        } else {
            this.f13333a = new Android10PddClipboardManager(aVar);
        }
    }

    public void f(com.xunmeng.pinduoduo.clipboard.c.a aVar) {
        if (aVar != null) {
            this.b.add(aVar);
        }
    }

    public void g(com.xunmeng.pinduoduo.clipboard.c.a aVar) {
        if (aVar != null) {
            this.b.remove(aVar);
        }
    }

    private b() {
        this.j = new AnonymousClass1();
        Logger.logI("Pdd.CMInitialization", "init", "0");
        if (com.xunmeng.pinduoduo.clipboard.e.a.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735s", "0");
            com.xunmeng.pinduoduo.clipboard.b.b.a().b();
        }
        this.b = new CopyOnWriteArrayList();
        if (!e()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735t", "0");
            this.f13333a = new j();
            MessageCenter.getInstance().register(this.j, "privacy_dialog_finish");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000735P", "0");
            d();
        }
        this.f13333a.B(c.f13336a, new e());
    }

    public boolean e() {
        return com.xunmeng.pinduoduo.sensitive_api.e.b.d();
    }

    public static b c() {
        return a.f13335a;
    }

    public l h() {
        return this.f13333a;
    }

    /* synthetic */ b(AnonymousClass1 anonymousClass1) {
        this();
    }
}
