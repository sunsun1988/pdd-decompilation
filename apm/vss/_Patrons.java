package com.xunmeng.pinduoduo.apm.vss;

import android.content.Context;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.vss.b;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class _Patrons {
    public static long b;
    private static final Pattern k = Pattern.compile("[^0-9]");

    /* renamed from: a  reason: collision with root package name */
    public static b.a f6733a = new b.a();
    public static final AtomicInteger c = new AtomicInteger(0);
    private static Runnable l = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.vss._Patrons.1
        @Override // java.lang.Runnable
        public void run() {
            long f = _Patrons.f();
            float f2 = ((float) f) / 4.2949673E9f;
            if (_Patrons.b - _Patrons.f6733a.d < _Patrons.f6733a.f) {
                com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "vss has no space to resize, stop watching. current space = " + _Patrons.b);
                _Patrons.j();
            } else if (f2 > _Patrons.f6733a.c) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "vss has over the period, current vss = " + (f / 1048576) + "mb, period = " + f2);
                long j = _Patrons.b - ((long) _Patrons.f6733a.d);
                _Patrons.b = j;
                if (!_Patrons.shrinkRegionSpace((int) j)) {
                    com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "vss resize failed, stop watching.");
                    _Patrons.j();
                    return;
                }
                long f3 = _Patrons.f();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "resize success, step = " + _Patrons.f6733a.d + "mb, current vss = " + (f3 / 1048576) + "mb");
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "enter strict mode after resize");
                _Patrons.c.set(1);
                _Patrons.i(_Patrons.f6733a.e / 2);
            } else if (_Patrons.getCurrentRegionSpaceSize() / 1048576 < _Patrons.f6733a.f) {
                com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "current heap size (" + (_Patrons.getCurrentRegionSpaceSize() / 1048576) + ") less than lower limit (" + _Patrons.f6733a.f + ") stop watching.");
                _Patrons.j();
            } else {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "[" + _Patrons.c.get() + "] every thing is OK, vss = " + (f / 1048576) + " mb, current period = " + f2 + ", heap = " + (_Patrons.getCurrentRegionSpaceSize() / 1048576) + " mb");
                _Patrons.i(_Patrons.f6733a.e);
            }
        }
    };

    private static native int __init(boolean z, boolean z2);

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006b -> B:56:0x0093). Please submit an issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static long f() {
        /*
            r0 = 0
            r1 = -1
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            r4.<init>()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            java.lang.String r5 = "/proc/"
            r4.append(r5)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            int r5 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            r4.append(r5)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            java.lang.String r5 = "/status"
            r4.append(r5)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L77 java.lang.Exception -> L7c
            java.io.BufferedReader r4 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r5.<init>(r3)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L71 java.lang.Exception -> L74
        L2c:
            java.lang.String r0 = r4.readLine()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            if (r0 == 0) goto L58
            java.lang.String r0 = r0.toLowerCase()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            java.lang.String r5 = "vmsize"
            boolean r5 = r0.contains(r5)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            if (r5 == 0) goto L2c
            java.util.regex.Pattern r5 = com.xunmeng.pinduoduo.apm.vss._Patrons.k     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            java.util.regex.Matcher r0 = r5.matcher(r0)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            java.lang.String r5 = ""
            java.lang.String r0 = r0.replaceAll(r5)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            java.lang.String r0 = r0.trim()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            int r0 = java.lang.Integer.parseInt(r0)     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            long r0 = (long) r0     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            r5 = 1024(0x400, double:5.06E-321)
            long r0 = r0 * r5
            r1 = r0
        L58:
            r3.close()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            r4.close()     // Catch: java.lang.Throwable -> L6f java.lang.Exception -> L75
            r3.close()     // Catch: java.io.IOException -> L62
            goto L66
        L62:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
        L66:
            r4.close()     // Catch: java.io.IOException -> L6a
            goto L93
        L6a:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
            goto L93
        L6f:
            r0 = move-exception
            goto L97
        L71:
            r1 = move-exception
            r4 = r0
            goto L7a
        L74:
            r4 = r0
        L75:
            r0 = r3
            goto L7d
        L77:
            r1 = move-exception
            r3 = r0
            r4 = r3
        L7a:
            r0 = r1
            goto L97
        L7c:
            r4 = r0
        L7d:
            java.lang.String r3 = "Papm.Vss"
            java.lang.String r5 = "read current status failed."
            com.xunmeng.pinduoduo.apm.common.b.i(r3, r5)     // Catch: java.lang.Throwable -> L94
            if (r0 == 0) goto L8e
            r0.close()     // Catch: java.io.IOException -> L8a
            goto L8e
        L8a:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
        L8e:
            if (r4 == 0) goto L93
            r4.close()     // Catch: java.io.IOException -> L6a
        L93:
            return r1
        L94:
            r1 = move-exception
            r3 = r0
            goto L7a
        L97:
            if (r3 == 0) goto La1
            r3.close()     // Catch: java.io.IOException -> L9d
            goto La1
        L9d:
            r1 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
        La1:
            if (r4 == 0) goto Lab
            r4.close()     // Catch: java.io.IOException -> La7
            goto Lab
        La7:
            r1 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r1)
        Lab:
            goto Lad
        Lac:
            throw r0
        Lad:
            goto Lac
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.vss._Patrons.f():long");
    }

    static native long getCurrentRegionSpaceSize();

    static native boolean shrinkRegionSpace(int i);

    /* JADX INFO: Access modifiers changed from: protected */
    public static synchronized int d(Context context, b.a aVar) {
        int e;
        synchronized (_Patrons.class) {
            if (aVar != null) {
                f6733a = aVar;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "patrons start init, config = " + f6733a.toString());
            e = e();
        }
        return e;
    }

    protected static synchronized int e() {
        synchronized (_Patrons.class) {
            int __init = __init(f6733a.f6734a, f6733a.g);
            if (__init != 0) {
                com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "patrons native init failed !");
                return __init;
            }
            long currentRegionSpaceSize = getCurrentRegionSpaceSize() / 1048576;
            b = currentRegionSpaceSize;
            if (currentRegionSpaceSize > 0 && currentRegionSpaceSize <= 1024) {
                if (currentRegionSpaceSize < f6733a.f) {
                    return 2003;
                }
                if (f6733a.b) {
                    if (f() < 0) {
                        com.xunmeng.pinduoduo.apm.common.b.i("Papm.Vss", "patrons read vss failed !");
                        return 1001;
                    }
                    h();
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Vss", "patrons init finish, vss = " + (f() / 1048576) + " mb, heap = " + b + " mb");
                return 0;
            }
            return 2002;
        }
    }

    static void g() {
        if (f6733a.b) {
            PapmThreadPool.b().h().removeCallbacks(l);
        }
    }

    static void h() {
        c.set(0);
        i(f6733a.e);
    }

    public static void i(int i) {
        if (f6733a.b) {
            PapmThreadPool.b().h().removeCallbacks(l);
            PapmThreadPool.b().h().postDelayed("_Patrons#autoChecker", l, i * 1000);
        }
    }

    public static void j() {
        g();
        f6733a.b = false;
    }

    private _Patrons() {
    }
}
