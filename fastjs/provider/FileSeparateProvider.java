package com.xunmeng.pinduoduo.fastjs.provider;

import android.content.Context;
import android.os.Build;
import android.system.Os;
import android.text.TextUtils;
import com.aimi.android.common.util.ToastUtil;
import com.android.meco.base.b.d;
import com.android.meco.base.b.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.IFetcherListener;
import com.xunmeng.pinduoduo.arch.vita.d;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.fastjs.c.b;
import com.xunmeng.pinduoduo.fastjs.debug.MecoUpdateStatus;
import com.xunmeng.pinduoduo.fastjs.main.m;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ac;
import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FileSeparateProvider {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f14935a;
    public static volatile FileSeparateProvider k;
    public b b;
    public volatile CountDownLatch d;
    public com.xunmeng.pinduoduo.mmkv.a e;
    public volatile UpdateStatus g;
    public volatile boolean h;
    public volatile boolean i;
    private volatile boolean r;
    public volatile boolean c = false;
    public volatile String f = null;
    public final com.xunmeng.pinduoduo.aa.b j = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider.1
        @Override // com.xunmeng.pinduoduo.aa.b
        public void m_() {
            if (FileSeparateProvider.this.i) {
                FileSeparateProvider.this.m();
                FileSeparateProvider.this.i = false;
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum UpdateStatus {
        START(GestureAction.ACTION_START),
        LOCK_FAIL_UPDATING("lock fail: updating"),
        LOCK_FAIL_NULL_PATH("lock fail: null path"),
        READ_FAIL("get input fail"),
        DOWNLOAD_FAIL("download fail"),
        SUCCESS("update success"),
        NOT_AVAILABLE("not available");
        
        private String name;

        UpdateStatus(String str) {
            this.name = str;
        }
    }

    public void l(b bVar) {
        this.b = bVar;
        this.r = true;
        com.xunmeng.pinduoduo.aa.a.a().f(this.j);
        m();
        this.e = new MMKVCompat.a(MMKVModuleSource.Web, "FileSeparateProvider").e().a(MMKVCompat.ProcessMode.onlyMainProcess).f();
    }

    public void m() {
        if (m.f14929a && !this.r) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qR", "0");
        } else if (com.xunmeng.pinduoduo.arch.config.m.j().x("ab_disable_fetch_component", false)) {
        } else {
            long d = h.d(com.xunmeng.pinduoduo.apollo.a.l().y("web.delay_to_check_meco_vita", "15000"));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073qS\u0005\u0007%d", "0", Long.valueOf(d));
            n(d);
        }
    }

    public com.android.meco.base.b.h o() {
        return new com.android.meco.base.b.h() { // from class: com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider.3
            private volatile String g;

            @Override // com.android.meco.base.b.h
            public synchronized boolean a() {
                if (!TextUtils.isEmpty(this.g)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00073rm", "0");
                    FileSeparateProvider.this.g = UpdateStatus.LOCK_FAIL_UPDATING;
                    return false;
                }
                k.a().h(FileSeparateProvider.this.b.d());
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073rn\u0005\u0007%s", "0", FileSeparateProvider.this.b.d());
                String str = FileSeparateProvider.this.f;
                if (ac.d(str)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ro\u0005\u0007%s", "0", FileSeparateProvider.this.b.d());
                    k.a().i(FileSeparateProvider.this.b.d());
                    FileSeparateProvider.this.g = UpdateStatus.LOCK_FAIL_NULL_PATH;
                    return false;
                }
                this.g = new File(str, FileSeparateProvider.this.b.e()).getAbsolutePath();
                com.xunmeng.pinduoduo.fastjs.debug.a.d(MecoUpdateStatus.START_UPDATE);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073rp\u0005\u0007%s", "0", this.g);
                return true;
            }

            @Override // com.android.meco.base.b.h
            public synchronized long b() {
                if (!TextUtils.isEmpty(this.g)) {
                    return new File(this.g).lastModified();
                }
                return 0L;
            }

            @Override // com.android.meco.base.b.h
            public synchronized g c() throws IOException {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073rq\u0005\u0007%s", "0", this.g);
                if (ac.d(this.g)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073rr", "0");
                    FileSeparateProvider.this.g = UpdateStatus.READ_FAIL;
                    return null;
                }
                HashMap hashMap = new HashMap();
                l.I(hashMap, "compId", FileSeparateProvider.this.b.d());
                l.I(hashMap, "vitaVersion", k.a().C(FileSeparateProvider.this.b.d()));
                return new d(new File(this.g), hashMap);
            }

            @Override // com.android.meco.base.b.h
            public void d(g gVar, String str, boolean z) {
                try {
                    if (FileSeparateProvider.this.e != null && !TextUtils.isEmpty(str)) {
                        FileSeparateProvider.this.e.putString("comp_id", FileSeparateProvider.this.b.d());
                        FileSeparateProvider.this.e.putString("comp_path", str);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rz", "0");
                    }
                    FileSeparateProvider.this.c = z;
                    if (z) {
                        FileSeparateProvider.this.g = UpdateStatus.SUCCESS;
                        com.xunmeng.pinduoduo.fastjs.debug.a.d(MecoUpdateStatus.UPDATE_SUCCESS);
                    } else if (FileSeparateProvider.this.g == UpdateStatus.START) {
                        FileSeparateProvider.this.g = UpdateStatus.NOT_AVAILABLE;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073rA\u0005\u0007%b\u0005\u0007%s", "0", Boolean.valueOf(FileSeparateProvider.this.c), str);
                    if (p.g(com.xunmeng.pinduoduo.bridge.a.x("web_container.tools_enable")) && this.g != null && this.g.contains("vita_debugger_folder")) {
                        ToastUtil.showCustomToast("meco更新完成，重启pdd");
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073s8", "0");
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073s9\u0005\u0007%s", "0", this.g);
                    if (gVar != null) {
                        gVar.c();
                    }
                    k.a().i(FileSeparateProvider.this.b.d());
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073sg\u0005\u0007%s", "0", FileSeparateProvider.this.b.d());
                    this.g = null;
                    if (FileSeparateProvider.f14935a) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sO", "0");
                        FileSeparateProvider.this.f = null;
                    }
                    if (FileSeparateProvider.this.h) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sP", "0");
                        FileSeparateProvider.this.h = false;
                        FileSeparateProvider.this.m();
                    }
                } finally {
                    if (FileSeparateProvider.this.d != null) {
                        FileSeparateProvider.this.d.countDown();
                    }
                }
            }

            @Override // com.android.meco.base.b.h
            public void e(Map<String, String> map) {
                if (map != null && l.M(map) != 0) {
                    String str = (String) l.h(map, "compId");
                    String str2 = (String) l.h(map, "vitaVersion");
                    String C = k.a().C(str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073sQ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, C);
                    if (TextUtils.equals(str2, C)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sR", "0");
                        k.a().A(str);
                    }
                }
            }
        };
    }

    public void p(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "errorMsg", str);
        ITracker.PMMReport().customReport(new c.a().q(90236L).l(hashMap).v());
    }

    public com.xunmeng.pinduoduo.arch.vita.d q() {
        return new com.xunmeng.pinduoduo.arch.vita.d() { // from class: com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider.4
            private String e;

            private boolean f(String str, String str2) {
                try {
                    String str3 = str2 + File.separator + FileSeparateProvider.this.b.e();
                    File file = new File(str3);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073rl\u0005\u0007%s\u0005\u0007%s", "0", str, str3);
                    if (!file.exists()) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            Files.createSymbolicLink(FileSystems.getDefault().getPath(str3, new String[0]), FileSystems.getDefault().getPath(str, new String[0]), new FileAttribute[0]);
                        } else if (Build.VERSION.SDK_INT >= 21) {
                            Os.symlink(str, str3);
                        }
                    }
                    if (com.android.meco.base.utils.d.m(file)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073rB\u0005\u0007%s", "0", file.getCanonicalPath());
                        return true;
                    }
                } catch (Exception e) {
                    Logger.e("Uno.FileSeparateProvider", "createSymbolicLink: ", e);
                }
                return false;
            }

            private String g(String str, String str2) {
                try {
                    File file = new File(str, str2);
                    com.android.meco.base.utils.d.i(file);
                    return file.getAbsolutePath();
                } catch (IOException e) {
                    Logger.e("Uno.FileSeparateProvider", "createDir: create failed", e);
                    return null;
                }
            }

            private String h(Context context) {
                return com.xunmeng.pinduoduo.sensitive_api.storage.l.a(context, SceneType.WEB).getAbsolutePath();
            }

            private void i() {
                if (TextUtils.isEmpty(this.e)) {
                    return;
                }
                try {
                    StorageApi.h(new File(this.e + File.separator + FileSeparateProvider.this.b.e()), "com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073s7", "0");
                } catch (Exception e) {
                    Logger.i("Uno.FileSeparateProvider", "deleteSymbolicFile: ", e);
                }
            }

            private void j(d.b bVar, boolean z, UpdateStatus updateStatus, IFetcherListener.UpdateResult updateResult) {
                if (bVar == null) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073u2\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), updateStatus.name, updateResult.name());
                bVar.a(z, updateStatus.name);
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.d
            public String b(String str, String str2) {
                if (FileSeparateProvider.this.e == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073sh", "0");
                    FileSeparateProvider.this.p("MMKv is null");
                    return null;
                } else if (TextUtils.equals(str, FileSeparateProvider.this.e.b("comp_id"))) {
                    String b = FileSeparateProvider.this.e.b("comp_id");
                    String b2 = FileSeparateProvider.this.e.b("comp_path");
                    if (TextUtils.isEmpty(b2)) {
                        b2 = mecox.c.a.l(NewBaseApplication.getContext());
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073si", "0");
                        FileSeparateProvider.this.p("MMKv path is null");
                    }
                    if (!l.G(new File(b2))) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sj", "0");
                        FileSeparateProvider.this.p("file not exists");
                        return null;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073sk\u0005\u0007%s\u0005\u0007%s", "0", b, b2);
                    String g = g(h(NewBaseApplication.getContext()), "link");
                    this.e = g;
                    if (TextUtils.isEmpty(g)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sM", "0");
                        FileSeparateProvider.this.p("create symbolic dir fail");
                        return null;
                    } else if (!f(b2, this.e)) {
                        FileSeparateProvider.this.p("create symbolic link fail");
                        return null;
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073sN\u0005\u0007%s", "0", this.e);
                        return this.e;
                    }
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073sZ\u0005\u0007%s\u0005\u0007%s", "0", str, FileSeparateProvider.this.e.b("comp_id"));
                    FileSeparateProvider.this.p("compId can not match");
                    return null;
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.d
            public void c(d.a aVar) {
                if (aVar == null) {
                    return;
                }
                i();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073tt\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", aVar.f8454a, aVar.e.name(), aVar.f, aVar.b, aVar.c);
                com.xunmeng.pinduoduo.fastjs.g.a.b(aVar.e.name(), aVar.f, aVar.b);
                FileSeparateProvider.this.i = false;
                FileSeparateProvider.this.g = UpdateStatus.START;
                try {
                    if (aVar.e == IFetcherListener.UpdateResult.FAIL) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073tF\u0005\u0007%s", "0", aVar.f);
                        if (com.xunmeng.pinduoduo.aa.a.a().d()) {
                            FileSeparateProvider.this.n(15000L);
                        } else {
                            FileSeparateProvider.this.i = true;
                        }
                        FileSeparateProvider.this.g = UpdateStatus.DOWNLOAD_FAIL;
                        FileSeparateProvider.this.c = false;
                    } else if (aVar.e == IFetcherListener.UpdateResult.SUCCESS) {
                        FileSeparateProvider.this.f = aVar.c;
                        FileSeparateProvider.this.d = new CountDownLatch(1);
                        mecox.c.a.g();
                        com.xunmeng.pinduoduo.fastjs.g.a.c();
                        try {
                            FileSeparateProvider.this.d.await();
                        } catch (InterruptedException e) {
                            Logger.e("Uno.FileSeparateProvider", "onCompUpdated: InterruptedException ", e);
                        }
                    } else {
                        FileSeparateProvider.this.g = UpdateStatus.SUCCESS;
                        FileSeparateProvider.this.c = true;
                        com.xunmeng.pinduoduo.aa.a.a().g(FileSeparateProvider.this.j);
                    }
                } finally {
                    j(aVar.d, FileSeparateProvider.this.c, FileSeparateProvider.this.g, aVar.e);
                }
            }

            @Override // com.xunmeng.pinduoduo.arch.vita.d
            public boolean a(String str) {
                if (TextUtils.isEmpty(str) || !str.startsWith("com.xunmeng.pinduoduo.meco")) {
                    return false;
                }
                return true;
            }
        };
    }

    static {
        String str;
        com.xunmeng.pinduoduo.arch.config.m j = com.xunmeng.pinduoduo.arch.config.m.j();
        if (com.xunmeng.pinduoduo.operation.a.a.f18618a) {
            str = "true";
        } else {
            str = "false";
        }
        f14935a = h.g(j.y("mc_meco_copy_once_on_update", str));
        k = new FileSeparateProvider();
    }

    private FileSeparateProvider() {
    }

    public void n(long j) {
        ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Uno).postDelayed("FileSeparateProvider#fetchMecoComp", new Runnable() { // from class: com.xunmeng.pinduoduo.fastjs.provider.FileSeparateProvider.2
            @Override // java.lang.Runnable
            public void run() {
                Set<String> j2 = k.a().j();
                if (j2 != null && j2.contains(FileSeparateProvider.this.b.d())) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073rs", "0");
                    FileSeparateProvider.this.h = true;
                } else if (!p.g(com.xunmeng.pinduoduo.bridge.a.x("web_container.tools_enable")) && !com.xunmeng.pinduoduo.aa.a.a().d()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073rt", "0");
                    FileSeparateProvider.this.i = true;
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073ru", "0");
                    com.xunmeng.pinduoduo.fastjs.g.a.a();
                    com.xunmeng.pinduoduo.fastjs.debug.a.d(MecoUpdateStatus.WAIT_UPDATE);
                    k.a().l(Collections.singletonList(FileSeparateProvider.this.b.d()), null);
                }
            }
        }, j);
    }
}
