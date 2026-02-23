package com.xunmeng.pinduoduo.arch.config.internal;

import android.app.PddActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.util.Pair;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    private static volatile f l;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.arch.config.internal.util.g f8213a;
    private File j;
    private File k;
    private final Set<String> m = new HashSet();
    private final ReentrantReadWriteLock n;
    private final ReentrantReadWriteLock.ReadLock o;
    private final ReentrantReadWriteLock.WriteLock p;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.config.internal.f$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PddActivityThread.currentPackageName() + ".mmkv_error_update");
            com.xunmeng.pinduoduo.arch.config.e.b.a(new BroadcastReceiver() { // from class: com.xunmeng.pinduoduo.arch.config.internal.g_0$1$1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (TextUtils.equals(j.f(intent, "send_broadcast_process_name"), PddActivityThread.currentProcessName())) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00072ok", "0");
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072ol", "0");
                    f.this.c();
                }
            }, intentFilter);
        }
    }

    public static f b() {
        if (l == null) {
            synchronized (f.class) {
                if (l == null) {
                    l = new f();
                }
            }
        }
        return l;
    }

    private void s() throws IOException {
        String str = new String(com.xunmeng.pinduoduo.arch.config.e.a.f(this.j));
        Logger.logI("PinRC.MMKVFileErrorHelper", "readErrorInfo errorInfoStr: " + str, "0");
        List list = (List) com.xunmeng.pinduoduo.arch.config.internal.util.a.b(str, new TypeToken<List<String>>() { // from class: com.xunmeng.pinduoduo.arch.config.internal.g_0$2
        }.getType());
        if (list != null) {
            synchronized (this.m) {
                this.m.clear();
                this.m.addAll(list);
            }
        }
    }

    private void u() {
        Intent intent = new Intent();
        intent.putExtra("send_broadcast_process_name", PddActivityThread.currentProcessName());
        com.xunmeng.pinduoduo.arch.config.e.b.b(intent.setAction(PddActivityThread.currentPackageName() + ".mmkv_error_update").setPackage(PddActivityThread.currentPackageName()));
    }

    private void w() {
        try {
            this.o.unlock();
        } catch (Exception e) {
            Logger.e("PinRC.MMKVFileErrorHelper", "unReadLock exception: ", e);
        }
    }

    private void x() {
        try {
            this.o.lock();
        } catch (Exception e) {
            Logger.e("PinRC.MMKVFileErrorHelper", "readLock exception: ", e);
        }
    }

    public void d(String str) {
        if (!this.m.contains(str)) {
            return;
        }
        synchronized (this.m) {
            if (this.m.contains(str)) {
                Logger.logI("PinRC.MMKVFileErrorHelper", "removeErrorInfo: " + str, "0");
                this.m.remove(str);
                t(str);
            }
        }
    }

    public void e(String str, int i) {
        if (this.m.contains(str)) {
            return;
        }
        Logger.logI("PinRC.MMKVFileErrorHelper", "updateErrorInfo moduleId: " + str + " errorType: " + i, "0");
        synchronized (this.m) {
            if (this.m.contains(str)) {
                return;
            }
            this.m.add(str);
            t(str);
        }
    }

    public void f() {
        try {
            this.p.unlock();
        } catch (Exception e) {
            Logger.e("PinRC.MMKVFileErrorHelper", "unWriteLock exception: ", e);
        }
    }

    public void g() {
        try {
            this.p.lock();
        } catch (Exception e) {
            Logger.e("PinRC.MMKVFileErrorHelper", "writeLock exception: ", e);
        }
    }

    public void h(String str, Pair<FileChannel, FileLock> pair) throws IOException {
        String a2 = com.xunmeng.pinduoduo.arch.config.internal.util.a.a(this.m);
        Logger.logI("PinRC.MMKVFileErrorHelper", "writeErrorInfo errorModuleInfoStr: " + a2, "0");
        if (a2 == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072of", "0");
            this.f8213a.c();
        } else if (this.k == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072og", "0");
            this.f8213a.c();
        } else {
            com.xunmeng.pinduoduo.arch.config.e.a.g(a2.getBytes(), this.k.getAbsolutePath(), this.j.getName());
            Logger.logI("PinRC.MMKVFileErrorHelper", "sendBroadcast update error info, moduleId: " + str, "0");
            u();
        }
    }

    public boolean i(String str) {
        return this.m.contains(str);
    }

    private f() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.n = reentrantReadWriteLock;
        this.o = reentrantReadWriteLock.readLock();
        this.p = reentrantReadWriteLock.writeLock();
        this.f8213a = new com.xunmeng.pinduoduo.arch.config.internal.util.g("write_error_info");
        this.k = PddActivityThread.getApplication().getFilesDir();
        this.j = new File(this.k, "error_mmkv_file_info.json");
        c();
        q();
    }

    private void q() {
        ThreadPool.getInstance().computeTask(ThreadBiz.BS, "RemoteConfig#asyncRegisterBroadcast", new AnonymousClass1());
    }

    private void r() {
        try {
            try {
                x();
            } catch (IOException e) {
                Logger.e("PinRC.MMKVFileErrorHelper", "readErrorInfo exception: ", e);
            }
            if (!l.G(this.j)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072nP", "0");
            } else {
                s();
            }
        } finally {
            w();
        }
    }

    private void v(final String str) {
        ThreadPool.getInstance().ioTask(ThreadBiz.BS, "RemoteConfig#updateErrorInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.config.internal.f.2
            @Override // java.lang.Runnable
            public void run() {
                f.this.g();
                f.this.f8213a.a();
                try {
                    try {
                        f.this.h(str, null);
                    } catch (IOException e) {
                        Logger.e("PinRC.MMKVFileErrorHelper", "writeErrorInfo exception: ", e);
                    }
                } finally {
                    f.this.f8213a.c();
                    f.this.f();
                }
            }
        });
    }

    public void c() {
        r();
    }

    private void t(String str) {
        v(str);
    }
}
