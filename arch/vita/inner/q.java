package com.xunmeng.pinduoduo.arch.vita.inner;

import android.app.PddActivityThread;
import android.text.TextUtils;
import android.widget.Toast;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.vita.VitaManagerImpl;
import com.xunmeng.pinduoduo.arch.vita.g;
import com.xunmeng.pinduoduo.arch.vita.model.ScanCompInfo;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.ZipInputStream;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class q implements com.xunmeng.pinduoduo.arch.vita.g {
    private volatile boolean y;
    private com.xunmeng.pinduoduo.arch.vita.p.a z;
    private final File w = new File(PddActivityThread.currentApplication().getFilesDir(), "vita_debugger_folder");
    public final List<ScanCompInfo> l = new CopyOnWriteArrayList();
    private final List<g.d> x = new CopyOnWriteArrayList();

    public void n(okhttp3.ah ahVar, ScanCompInfo scanCompInfo, g.c cVar) {
        ZipInputStream zipInputStream = null;
        try {
            try {
                ZipInputStream zipInputStream2 = new ZipInputStream(new ByteArrayInputStream(ahVar.x().j()));
                try {
                    xmg.mobilebase.sevenfaith.a.b(zipInputStream2, q(scanCompInfo).getAbsolutePath());
                    D(scanCompInfo);
                    if (cVar != null) {
                        C(cVar);
                    }
                    ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).W(scanCompInfo.componentId);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072zF\u0005\u0007%s", "0", scanCompInfo);
                    p("组件包扫码成功. " + scanCompInfo.componentId);
                    com.xunmeng.pinduoduo.arch.vita.utils.z.k(zipInputStream2);
                } catch (Exception e) {
                    e = e;
                    zipInputStream = zipInputStream2;
                    p("组件包扫码失败." + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
                    com.xunmeng.pinduoduo.arch.vita.utils.z.k(zipInputStream);
                } catch (Throwable th) {
                    th = th;
                    zipInputStream = zipInputStream2;
                    com.xunmeng.pinduoduo.arch.vita.utils.z.k(zipInputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private com.xunmeng.pinduoduo.arch.vita.p.a A() {
        if (this.z == null) {
            this.z = com.xunmeng.pinduoduo.arch.vita.b.a.b().b("vita-debugger", true, null);
        }
        return this.z;
    }

    private ScanCompInfo F(ScanCompInfo scanCompInfo) {
        return G(scanCompInfo.componentId);
    }

    private ScanCompInfo G(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.l);
        while (V.hasNext()) {
            ScanCompInfo scanCompInfo = (ScanCompInfo) V.next();
            if (scanCompInfo != null && scanCompInfo.componentId != null && com.xunmeng.pinduoduo.aop_defensor.l.R(scanCompInfo.componentId, str)) {
                return scanCompInfo;
            }
        }
        return null;
    }

    private void H(final g.a aVar) {
        List<ScanCompInfo> list = this.l;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDebugger#clearAllComp", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.q.3
                @Override // java.lang.Runnable
                public void run() {
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(q.this.l);
                    while (V.hasNext()) {
                        ScanCompInfo scanCompInfo = (ScanCompInfo) V.next();
                        if (scanCompInfo != null) {
                            com.xunmeng.pinduoduo.arch.vita.utils.z.d(q.this.q(scanCompInfo));
                        }
                    }
                    q.this.l.clear();
                    g.a aVar2 = aVar;
                    if (aVar2 != null) {
                        q.this.o(true, aVar2);
                        q.this.p("清理成功");
                    }
                    q.this.r();
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public void a(boolean z) {
        this.y = z;
        if (this.y) {
            E();
        } else {
            this.l.clear();
        }
        r();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public void c(String str, final g.c cVar, final g.b bVar) {
        if (!this.y) {
            p("请打开Vita调试开关");
        } else if (!J()) {
        } else {
            final ScanCompInfo scanCompInfo = (ScanCompInfo) com.xunmeng.pinduoduo.arch.vita.utils.o.d(str, ScanCompInfo.class);
            if (scanCompInfo != null && scanCompInfo.isValid()) {
                scanCompInfo.setCompInstallTime(System.currentTimeMillis());
                final ScanCompInfo F = F(scanCompInfo);
                if (F == null) {
                    m(scanCompInfo, cVar, bVar);
                    return;
                } else if (F.equals(scanCompInfo)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072z4", "0");
                    if (cVar != null) {
                        C(cVar);
                        return;
                    }
                    return;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072z5\u0005\u0007%s", "0", F);
                    I(F, new g.a() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.q.1
                        @Override // com.xunmeng.pinduoduo.arch.vita.g.a
                        public void a(boolean z) {
                            if (z) {
                                q.this.l.remove(F);
                                q.this.m(scanCompInfo, cVar, bVar);
                                q.this.r();
                                return;
                            }
                            q.this.p("清理旧组件包失败");
                        }
                    });
                    return;
                }
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072yN\u0005\u0007%s", "0", str);
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public void d(String str, g.a aVar) {
        if (!this.y) {
            return;
        }
        if (str == null) {
            p("开始清理所有扫码组件包");
            A().remove("KEY_INTERCEPT_COMPONENTS").commit();
            H(aVar);
            return;
        }
        p("开始清理组件包." + str);
        ScanCompInfo G = G(str);
        if (G == null) {
            p("清理成功." + str);
            o(true, aVar);
            return;
        }
        this.l.remove(G);
        A().putString("KEY_INTERCEPT_COMPONENTS", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.l)).commit();
        I(G, aVar);
        r();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public String e(String str, String str2) {
        ScanCompInfo G;
        if (!this.y || (G = G(str)) == null) {
            return null;
        }
        File file = new File(q(G), str2);
        if (!file.isFile()) {
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ah\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.H(file));
        return file.getAbsolutePath();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public String f(String str) {
        ScanCompInfo G;
        if (!this.y || (G = G(str)) == null) {
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ai\u0005\u0007%s", "0", str);
        return q(G).getAbsolutePath();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public long g(String str) {
        ScanCompInfo G;
        if (!this.y || (G = G(str)) == null) {
            return 0L;
        }
        return G.getCompInstallTime();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public String h(String str) {
        ScanCompInfo G;
        if (!this.y || (G = G(str)) == null) {
            return "0.0.0";
        }
        return G.getVersion();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public List<ScanCompInfo> i() {
        if (this.y) {
            return this.l;
        }
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public void j(g.d dVar) {
        this.x.add(dVar);
    }

    public void m(final ScanCompInfo scanCompInfo, final g.c cVar, g.b bVar) {
        p("开始下载扫码组件包. " + scanCompInfo.componentId);
        B(bVar);
        HashSet hashSet = new HashSet();
        hashSet.add(scanCompInfo.componentId);
        ((VitaManagerImpl) com.xunmeng.pinduoduo.arch.vita.b.a.m()).Y(hashSet);
        if (scanCompInfo.fullUrl == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072zg", "0");
        } else {
            QuickCall.o(scanCompInfo.fullUrl).L().w(new QuickCall.b<okhttp3.ah>() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.q.2
                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onFailure(IOException iOException) {
                    q qVar = q.this;
                    qVar.p("Network Error: " + iOException.getMessage());
                }

                @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
                public void onResponse(com.xunmeng.pinduoduo.arch.quickcall.f<okhttp3.ah> fVar) {
                    if (!fVar.c()) {
                        q qVar = q.this;
                        qVar.p("Network Error: " + fVar.i());
                        return;
                    }
                    q.this.n(fVar.a(), scanCompInfo, cVar);
                }
            });
        }
    }

    public void o(final boolean z, final g.a aVar) {
        if (aVar == null) {
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.BS, "VitaDebugger#invokeOnCleared", new Runnable(aVar, z) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.t

            /* renamed from: a  reason: collision with root package name */
            private final g.a f8543a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f8543a.a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8543a = aVar;
                this.b = z;
            }
        });
    }

    public File q(ScanCompInfo scanCompInfo) {
        return new File(this.w, scanCompInfo.dirName);
    }

    public void r() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.x);
        while (V.hasNext()) {
            g.d dVar = (g.d) V.next();
            if (dVar != null) {
                dVar.a();
            }
        }
    }

    private void B(final g.b bVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDebugger#invokeOnDownloading", new Runnable(bVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.r

            /* renamed from: a  reason: collision with root package name */
            private final g.b f8541a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8541a.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8541a = bVar;
            }
        });
    }

    private void C(final g.c cVar) {
        ThreadPool.getInstance().uiTask(ThreadBiz.BS, "VitaDebugger#invokeOnPrepared", new Runnable(cVar) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.s

            /* renamed from: a  reason: collision with root package name */
            private final g.c f8542a;

            @Override // java.lang.Runnable
            public void run() {
                this.f8542a.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8542a = cVar;
            }
        });
    }

    private void D(ScanCompInfo scanCompInfo) {
        ScanCompInfo F = F(scanCompInfo);
        if (F != null) {
            this.l.remove(F);
        }
        this.l.add(scanCompInfo);
        A().putString("KEY_INTERCEPT_COMPONENTS", com.xunmeng.pinduoduo.arch.vita.utils.o.b(this.l)).commit();
        r();
    }

    private void E() {
        String string = A().getString("KEY_INTERCEPT_COMPONENTS", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                this.l.clear();
                this.l.addAll(JSONFormatUtils.fromJson2List(string, ScanCompInfo.class));
            } catch (Exception e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072zS\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            }
        }
    }

    private void I(final ScanCompInfo scanCompInfo, final g.a aVar) {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "VitaDebugger#clearCompFiles", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.vita.inner.q.4
            /* JADX WARN: Removed duplicated region for block: B:25:0x00c3  */
            /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
            /* JADX WARN: Removed duplicated region for block: B:29:0x00fc  */
            /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 258
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.arch.vita.inner.q.AnonymousClass4.run():void");
            }
        });
    }

    private static boolean J() {
        return com.xunmeng.pinduoduo.arch.vita.utils.t.a();
    }

    public void p(final String str) {
        ThreadPool.getInstance().uiTask(ThreadBiz.BS, "VitaDebugger#toast", new Runnable(str) { // from class: com.xunmeng.pinduoduo.arch.vita.inner.u

            /* renamed from: a  reason: collision with root package name */
            private final String f8544a;

            @Override // java.lang.Runnable
            public void run() {
                Toast.makeText(PddActivityThread.currentApplication().getApplicationContext(), this.f8544a, 0).show();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8544a = str;
            }
        });
        Logger.logE("Vita.VitaDebugger", str, "0");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public boolean b() {
        return this.y;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.g
    public File k() {
        return this.w;
    }
}
