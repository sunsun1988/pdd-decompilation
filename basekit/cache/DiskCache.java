package com.xunmeng.pinduoduo.basekit.cache;

import android.content.Context;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.basekit.cache.a;
import java.io.File;
import java.io.IOException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class DiskCache {
    private static volatile DiskCache f;
    private a d;
    private Context e;

    public synchronized String get(String str) {
        a aVar = this.d;
        if (aVar == null || aVar.p()) {
            return null;
        }
        try {
            a.b n = this.d.n(str);
            if (n != null) {
                return n.d(0);
            }
        } catch (IOException e) {
            Log.e("DiskCache", "read cache error: " + e.toString());
        }
        return null;
    }

    public synchronized String get(String str, long j) {
        File b;
        a aVar = this.d;
        if (aVar == null || aVar.p()) {
            return null;
        }
        try {
            try {
                a.b n = this.d.n(str);
                if (n != null && (b = n.b(0)) != null && j > 0 && System.currentTimeMillis() - j < b.lastModified()) {
                    return n.d(0);
                }
            } catch (IOException e) {
                Log.e("DiskCache", "read cache error: " + e.toString());
            }
        } catch (SecurityException e2) {
            Log.e("DiskCache", "read cache error: " + e2.toString());
        }
        return null;
    }

    public synchronized void put(String str, String str2) {
        a.C0485a r;
        a aVar = this.d;
        if (aVar != null && !aVar.p()) {
            a.C0485a c0485a = null;
            try {
                try {
                    r = this.d.r(str);
                } catch (IOException e) {
                    if (0 != 0) {
                        try {
                            c0485a.f();
                        } catch (IOException unused) {
                            Log.e("DiskCache", "write cache error: " + e.toString());
                        }
                    }
                }
            } catch (NullPointerException e2) {
                Log.e("DiskCache", "write cache error: " + e2.toString());
            }
            if (r == null) {
                return;
            }
            r.d(0, str2);
            r.e();
            this.d.x();
        }
    }

    public synchronized void remove(String str) {
        a aVar = this.d;
        if (aVar != null && !aVar.p()) {
            try {
                this.d.w(str);
            } catch (IOException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private File a() {
        File file = new File(this.e.getCacheDir(), "pdd_cache");
        if (!file.exists()) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.basekit.cache.DiskCache#a");
        }
        return file;
    }

    public static DiskCache getInstance(Context context, int i) {
        if (f == null) {
            synchronized (DiskCache.class) {
                if (f == null) {
                    f = new DiskCache(context, i);
                }
            }
        }
        return f;
    }

    public void close() {
        a aVar = this.d;
        if (aVar != null) {
            try {
                aVar.close();
            } catch (IOException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    private DiskCache(Context context, int i) {
        this.e = context;
        try {
            this.d = a.j(a(), i, 1, 104857600L);
        } catch (IOException e) {
            Log.e("DiskCache", "can't open DiskLruCache: " + e.toString());
            a aVar = this.d;
            if (aVar != null && !aVar.p()) {
                try {
                    this.d.close();
                } catch (IOException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        }
    }
}
