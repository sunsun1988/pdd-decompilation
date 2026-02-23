package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.lego.debug.ILegoDebugServiceCore;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    private static SharedPreferences I = com.xunmeng.pinduoduo.lego.dependency.a.g().R();
    private static Pattern J = Pattern.compile("[=\\?]");
    private static Pattern K = Pattern.compile("[.]");
    private static Pattern L = Pattern.compile("[/?=&]");
    private Map<String, bq> F;
    private boolean G;
    private Map<String, g> H;

    /* renamed from: a  reason: collision with root package name */
    public final int f7562a;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        public static void a(String str, String str2) {
            com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "writeFile %s, length %s", str, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str2)));
            long currentTimeMillis = System.currentTimeMillis();
            File e = e();
            try {
                okio.d c = okio.m.c(okio.m.h(new File(e, i.x(str) + ".preload")));
                c.az(str2);
                c.flush();
                com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "writeFile %s ok, cost %s", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                if (c != null) {
                    c.close();
                }
            } catch (Exception e2) {
                ThrowableExtension.printStackTrace(e2);
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "writeFile fail: " + str, e2);
            }
        }

        public static Pair<String, String> b(String str, String str2) {
            com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "readFile %s ", str);
            long currentTimeMillis = System.currentTimeMillis();
            File e = e();
            File file = new File(e, i.x(str) + ".preload");
            try {
                okio.e b = okio.m.b(okio.m.g(file));
                String E = b.E();
                com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "readFile %s ok, length %s, cost %s", str, Integer.valueOf(E.length()), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                Pair<String, String> pair = new Pair<>(E, file.getAbsolutePath());
                if (b != null) {
                    b.close();
                }
                return pair;
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "readFile fail: " + str, th);
                return new Pair<>(str2, null);
            }
        }

        public static void c(String str) {
            long currentTimeMillis = System.currentTimeMillis();
            File e = e();
            try {
                File file = new File(e, i.x(str) + ".preload");
                if (file.exists()) {
                    com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "deleteFile %s, result=%s", str, Boolean.valueOf(com.xunmeng.pinduoduo.lego.dependency.a.g().U(file, "com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadManager")));
                }
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "deleteFile: " + str, e2);
            }
            com.xunmeng.pinduoduo.lego.log.d.i("LegoV8LoadManager", "deleteFile %s, cost %s", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        }

        public static File e() {
            File file = new File(com.xunmeng.pinduoduo.lego.dependency.a.g().l().getCacheDir(), "lego_cs_preload_cache");
            if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadManager$a_4#getCacheDir");
            }
            return file;
        }

        public static boolean d(String str) {
            File e = e();
            try {
                return new File(e, i.x(str) + ".preload").exists();
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "fileExist: " + str, e2);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public static final i f7566a = new i();
    }

    private static String Y(File file) throws Exception {
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                byte[] bArr = new byte[fileInputStream2.available()];
                fileInputStream2.read(bArr);
                String str = new String(bArr);
                try {
                    fileInputStream2.close();
                } catch (IOException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                return str;
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException e2) {
                        ThrowableExtension.printStackTrace(e2);
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void p(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "writeFile %s, length %s", str, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.m(str2)));
        long currentTimeMillis = System.currentTimeMillis();
        File u = u();
        try {
            okio.d c2 = okio.m.c(okio.m.h(new File(u, x(str) + ".lego")));
            c2.az(str2);
            c2.flush();
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "writeFile %s ok, cost %s", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            if (c2 != null) {
                c2.close();
            }
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "writeFile fail: " + str, th);
        }
    }

    public static Pair<String, String> q(String str, String str2) {
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "readFile %s ", str);
        long currentTimeMillis = System.currentTimeMillis();
        File u = u();
        File file = new File(u, x(str) + ".lego");
        try {
            okio.e b2 = okio.m.b(okio.m.g(file));
            String E = b2.E();
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "readFile %s ok, length %s, cost %s", str, Integer.valueOf(E.length()), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            Pair<String, String> pair = new Pair<>(E, file.getAbsolutePath());
            if (b2 != null) {
                b2.close();
            }
            return pair;
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "readFile fail: " + str, th);
            return new Pair<>(str2, null);
        }
    }

    public bq e(String str, String str2) {
        return f(str, str2, true);
    }

    public g i(String str) {
        return j(str, false, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f7565a;
        String b;
        String[] c = new String[0];

        b() {
        }
    }

    private static String M(String str) {
        return J.matcher(str).replaceAll("_");
    }

    private static String N(String str) {
        return K.matcher(str).replaceAll("_");
    }

    private long O(String str, String str2) {
        if (!this.G) {
            String Q = com.xunmeng.pinduoduo.lego.dependency.a.g().Q(com.xunmeng.pinduoduo.lego.dependency.a.g().l());
            SharedPreferences sharedPreferences = I;
            if (sharedPreferences.contains(str + "_appVersion")) {
                SharedPreferences sharedPreferences2 = I;
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.xunmeng.pinduoduo.aop_defensor.l.Q(sharedPreferences2, str + "_appVersion", com.pushsdk.a.d), Q)) {
                    SharedPreferences.Editor edit = I.edit();
                    edit.remove(str + "_expire");
                    edit.remove(str + "_modify");
                    edit.apply();
                }
            }
        }
        SharedPreferences sharedPreferences3 = I;
        return sharedPreferences3.getLong(str + "_expire", 0L);
    }

    private long P(String str) {
        String str2;
        if (!this.G) {
            String Q = com.xunmeng.pinduoduo.lego.dependency.a.g().Q(com.xunmeng.pinduoduo.lego.dependency.a.g().l());
            SharedPreferences sharedPreferences = I;
            if (sharedPreferences.contains(str + "_appVersion")) {
                SharedPreferences sharedPreferences2 = I;
                str2 = com.xunmeng.pinduoduo.aop_defensor.l.Q(sharedPreferences2, str + "_appVersion", com.pushsdk.a.d);
            } else {
                str2 = null;
            }
            if (str2 != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, Q)) {
                SharedPreferences.Editor edit = I.edit();
                edit.remove(str + "_expire");
                edit.remove(str + "_modify");
                edit.apply();
            }
        }
        SharedPreferences sharedPreferences3 = I;
        return sharedPreferences3.getLong(str + "_modify", 0L);
    }

    private g Q(g gVar, g gVar2) {
        g gVar3;
        if (gVar == null) {
            if (gVar2 == null) {
                return null;
            }
            gVar2.o = com.pushsdk.a.d;
            gVar2.p = gVar2.f;
            return gVar2;
        } else if (gVar2 == null) {
            gVar.p = com.pushsdk.a.d;
            gVar.o = gVar.f;
            return gVar;
        } else {
            try {
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            if (ad(gVar2.f, gVar.f) > 0) {
                gVar3 = gVar2;
                gVar3.p = gVar2.f;
                gVar3.o = gVar.f;
                return gVar3;
            }
            gVar3 = gVar;
            gVar3.p = gVar2.f;
            gVar3.o = gVar.f;
            return gVar3;
        }
    }

    private static String ab(final File file, int i) throws Exception {
        final SynchronousQueue synchronousQueue = new SynchronousQueue();
        com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoV8LoadManager#readFileOkioTimeout2", new Runnable(file, synchronousQueue) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.m

            /* renamed from: a  reason: collision with root package name */
            private final File f7570a;
            private final BlockingQueue b;

            @Override // java.lang.Runnable
            public void run() {
                i.B(this.f7570a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7570a = file;
                this.b = synchronousQueue;
            }
        });
        String[] strArr = (String[]) synchronousQueue.poll(i, TimeUnit.MILLISECONDS);
        if (strArr != null) {
            return strArr[0];
        }
        return null;
    }

    private static String ac(final File file, int i) throws Exception {
        final SynchronousQueue synchronousQueue = new SynchronousQueue();
        com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoV8LoadManager#readFileJavaIOTimeout", new Runnable(file, synchronousQueue) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.n

            /* renamed from: a  reason: collision with root package name */
            private final File f7571a;
            private final BlockingQueue b;

            @Override // java.lang.Runnable
            public void run() {
                i.A(this.f7571a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7571a = file;
                this.b = synchronousQueue;
            }
        });
        String[] strArr = (String[]) synchronousQueue.poll(i, TimeUnit.MILLISECONDS);
        if (strArr != null) {
            return strArr[0];
        }
        return null;
    }

    private static int ad(String str, String str2) throws Exception {
        if (str != null && str2 != null) {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int min = Math.min(split.length, split2.length);
            int i = 0;
            for (int i2 = 0; i2 < min; i2++) {
                i = split[i2].length() - split2[i2].length();
                if (i != 0 || (i = split[i2].compareTo(split2[i2])) != 0) {
                    break;
                }
            }
            if (i == 0) {
                return split.length - split2.length;
            }
            return i;
        }
        throw new Exception("compareVersion error:illegal params.");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0197: MOVE  (r3 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:76:0x0197 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0198: MOVE  (r2 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:76:0x0197 */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x0199: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r12 I:??[OBJECT, ARRAY]), block:B:76:0x0197 */
    public static g o(String str, String str2, int i, int i2, String str3, boolean z, boolean z2, boolean z3, com.xunmeng.pinduoduo.lego.v8.utils.d dVar) {
        String str4;
        String str5;
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar2;
        String str6;
        String str7;
        com.xunmeng.pinduoduo.lego.v8.utils.d dVar3;
        Integer num;
        String str8;
        String str9;
        String[] strArr;
        String str10;
        String str11;
        dVar.i("lego_load_process", "start bundle parse");
        try {
            try {
            } catch (Throwable th) {
                th = th;
                str4 = str6;
                str5 = str7;
                dVar2 = dVar3;
            }
        } catch (Throwable th2) {
            th = th2;
            str4 = "lego_load_process";
            str5 = "end bundle parse";
            dVar2 = dVar;
        }
        try {
            if (com.xunmeng.pinduoduo.lego.a.e.b(str)) {
                com.xunmeng.pinduoduo.lego.a.f a2 = com.xunmeng.pinduoduo.lego.a.e.a(str);
                if (a2 != null) {
                    try {
                        g gVar = new g(a2.f16740a, com.pushsdk.a.d, null, null, a2.b, a2.c, a2.d, str2, i, i2, str, true, a2.e, a2.f, str3, z, z2, z3, dVar);
                        gVar.v = a2.h;
                        gVar.w = a2.g;
                        dVar.i("lego_load_process", "end bundle parse");
                        return gVar;
                    } catch (Throwable th3) {
                        th = th3;
                        dVar2 = dVar;
                        str4 = "lego_load_process";
                        str5 = "end bundle parse";
                    }
                } else {
                    dVar.e("LegoV8LoadManager", "m2 bundle parse failed");
                    dVar.i("lego_load_process", "end bundle parse");
                    return null;
                }
            } else {
                List<String> b2 = com.xunmeng.pinduoduo.lego.a.c.a().b(str);
                Object[] objArr = new Object[1];
                if (b2 == null) {
                    num = null;
                } else {
                    num = Integer.valueOf(b2.size());
                }
                objArr[0] = num;
                com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "stringList.size %s", objArr);
                if (b2.size() < 2) {
                    str4 = "lego_load_process";
                    str5 = "end bundle parse";
                    dVar2 = dVar;
                    return null;
                }
                String str12 = b2.get(0);
                String str13 = b2.get(1);
                if (b2.size() < 3) {
                    str8 = null;
                } else {
                    str8 = b2.get(2);
                }
                if (b2.size() < 4) {
                    str9 = null;
                } else {
                    str9 = b2.get(3);
                }
                String str14 = b2.size() > 4 ? b2.get(4) : com.pushsdk.a.d;
                if (b2.size() <= 6) {
                    strArr = null;
                } else {
                    strArr = b2.get(6).split(";");
                }
                String str15 = (strArr == null || strArr.length <= 1) ? com.pushsdk.a.d : strArr[1];
                if (strArr != null && strArr.length > 2) {
                    str10 = strArr[2];
                } else {
                    str10 = com.pushsdk.a.d;
                }
                Object[] objArr2 = new Object[1];
                objArr2[0] = str13 != null ? Integer.valueOf(str13.length()) : str13;
                com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "LegoV8LoadManager.from templateStr.length = %s", objArr2);
                if (str13 == null || str13.length() == 0) {
                    Object[] objArr3 = new Object[1];
                    if (str == null) {
                        str11 = null;
                    } else {
                        str11 = str.substring(0, Math.min(str.length(), 1000));
                    }
                    objArr3[0] = str11;
                    com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "invalid templateStr, origin content start with: %s", objArr3);
                }
                try {
                    g gVar2 = new g(str13, str12, str8, str9, str14, str15, str10, str2, i, i2, str, false, null, null, null, z, false, z3, dVar);
                    dVar.i("lego_load_process", "end bundle parse");
                    return gVar2;
                } catch (Throwable th4) {
                    th = th4;
                    dVar2 = dVar;
                    str4 = "lego_load_process";
                    str5 = "end bundle parse";
                }
            }
            ThrowableExtension.printStackTrace(th);
            if (th instanceof OutOfMemoryError) {
                dVar2.i(str4, "bundle parse fail: oom, " + com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            } else {
                dVar2.i(str4, "bundle parse fail: " + com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            }
            return null;
        } finally {
            dVar2.i(str4, str5);
        }
    }

    public static String r(File file, int i) throws Exception {
        if (file == null) {
            return null;
        }
        int i2 = i % 10;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return Z(file);
                        }
                        return ac(file, i);
                    }
                    return ab(file, i);
                }
                return aa(file, i);
            }
            return Z(file);
        }
        return Y(file);
    }

    public static void s(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        File u = u();
        try {
            File file = new File(u, x(str) + ".lego");
            if (file.exists()) {
                com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "deleteFile %s, result=%s", str, Boolean.valueOf(com.xunmeng.pinduoduo.lego.dependency.a.g().U(file, "com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadManager")));
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "deleteFile: " + str, e);
        }
        com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "deleteFile %s, cost %s", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
    }

    public static com.xunmeng.pinduoduo.lego.service.c w(String str) {
        com.xunmeng.pinduoduo.lego.v8.utils.j jVar = new com.xunmeng.pinduoduo.lego.v8.utils.j(com.xunmeng.pinduoduo.lego.v8.utils.k.h());
        if (t(str)) {
            long currentTimeMillis = System.currentTimeMillis();
            jVar.i("LegoV8LoadManager", "start read file");
            Pair<String, String> q = q(str, com.pushsdk.a.d);
            jVar.i("LegoV8LoadManager", "end read file");
            g y = y(o((String) q.first, "from_persistent_cache", 4, (int) (System.currentTimeMillis() - currentTimeMillis), str, false, false, false, jVar));
            if (y != null && !TextUtils.isEmpty(y.f)) {
                jVar.i("LegoV8LoadManager", "findLDSCache lego_ssr_api=%s, cache file=%s, version=", str, q.second, y.f);
                return y;
            }
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "findLDSCache lego_ssr_api=%s, cache not complete", str);
            return null;
        }
        jVar.i("LegoV8LoadManager", "findLDSCache lego_ssr_api=%s, cache not found", str);
        return null;
    }

    public static String x(String str) {
        return L.matcher(str).replaceAll("_");
    }

    public static g y(g gVar) {
        if (gVar != null && gVar.f7561a != null && gVar.f7561a.startsWith("(") && com.xunmeng.pinduoduo.m2.core.a.g()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000726N", "0");
            return null;
        }
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(String str) {
        if (this.F.containsKey(str)) {
            PLog.logI("LegoV8LoadManager", "preload结果超过3分钟没有使用, 清理, lego_ssr_api=" + ((bq) com.xunmeng.pinduoduo.aop_defensor.l.h(this.F, str)).s(), "0");
            this.F.remove(str);
        }
    }

    public void b(final String str, bq bqVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.F, str, bqVar);
        com.xunmeng.pinduoduo.lego.dependency.a.g().ak("LegoV8LoadManager#clearPreloadCache", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.j

            /* renamed from: a  reason: collision with root package name */
            private final i f7567a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7567a.E(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7567a = this;
                this.b = str;
            }
        }, 180000L);
    }

    public bq c(String str) {
        return this.F.remove(str);
    }

    public bq d(String str) {
        return (bq) com.xunmeng.pinduoduo.aop_defensor.l.h(this.F, str);
    }

    public void g(String str, g gVar, long j) {
        PLog.logI("LegoV8LoadManager", "registerCacheResultB: " + str, "0");
        SharedPreferences.Editor edit = I.edit();
        edit.putString(str + "_appVersion", com.xunmeng.pinduoduo.lego.dependency.a.g().Q(com.xunmeng.pinduoduo.lego.dependency.a.g().l()));
        edit.putLong(str + "_expire", j);
        edit.putLong(str + "_modify", com.xunmeng.pinduoduo.lego.dependency.a.g().s());
        edit.apply();
        V(str, gVar.n);
    }

    public void h(String str) {
        this.H.remove(str);
        SharedPreferences.Editor edit = I.edit();
        edit.remove(str + "_appVersion");
        edit.remove(str + "_expire");
        edit.remove(str + "_modify");
        edit.apply();
        W(str);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726d", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01bb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<java.lang.Long, com.xunmeng.pinduoduo.app_lego.v8.preload.g> k(final java.lang.String r22, boolean r23, int r24, com.xunmeng.pinduoduo.lego.v8.core.ao r25, boolean r26, final com.xunmeng.pinduoduo.lego.v8.utils.d r27) {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_lego.v8.preload.i.k(java.lang.String, boolean, int, com.xunmeng.pinduoduo.lego.v8.core.ao, boolean, com.xunmeng.pinduoduo.lego.v8.utils.d):android.util.Pair");
    }

    private i() {
        int i;
        this.F = new LinkedHashMap<String, bq>(16, 0.75f, false) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadManager$1
            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<String, bq> entry) {
                boolean z;
                if (size() > i.this.f7562a) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    PLog.logI("LegoV8LoadManager", com.xunmeng.pinduoduo.aop_defensor.h.h("preload cache: MAX_CACHE_COUNT=%d, count=%d, remove=%s", Integer.valueOf(i.this.f7562a), Integer.valueOf(size()), entry.getKey()), "0");
                }
                return z;
            }
        };
        this.G = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_clear_app_version_6610", false);
        this.H = new HashMap();
        try {
            i = Integer.parseInt(com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.v8_preload_cache_count", "12"));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            i = 12;
        }
        this.f7562a = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void A(File file, BlockingQueue blockingQueue) {
        String str;
        try {
            str = Y(file);
        } catch (Throwable unused) {
            str = null;
        }
        try {
            blockingQueue.offer(new String[]{str});
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void B(File file, BlockingQueue blockingQueue) {
        String str;
        try {
            str = Z(file);
        } catch (Throwable unused) {
            str = null;
        }
        try {
            blockingQueue.offer(new String[]{str});
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private com.xunmeng.pinduoduo.app_lego.v8.preload.i.b R(java.lang.String r9) {
        /*
            r8 = this;
            com.xunmeng.pinduoduo.lego.dependency.j r0 = com.xunmeng.pinduoduo.lego.dependency.a.g()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "lego_disable_boot_from_cache"
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "false"
            java.lang.String r0 = r0.v(r1, r2)
            java.lang.String r1 = "true"
            boolean r0 = com.xunmeng.pinduoduo.aop_defensor.l.R(r1, r0)
            java.lang.String r1 = "LegoV8LoadManager"
            if (r0 == 0) goto L36
            r0 = 1
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r2 = 0
            r0[r2] = r9
            java.lang.String r9 = "boot from cache is disabled by ab"
            com.xunmeng.pinduoduo.lego.log.d.g(r1, r9, r0)
            com.xunmeng.pinduoduo.app_lego.v8.preload.i$b r9 = new com.xunmeng.pinduoduo.app_lego.v8.preload.i$b
            r9.<init>()
            return r9
        L36:
            com.xunmeng.pinduoduo.lego.dependency.j r0 = com.xunmeng.pinduoduo.lego.dependency.a.g()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "lego_cache_enable."
            r2.append(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = ""
            java.lang.String r0 = r0.v(r2, r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r5 = "lego.ab.cache_boot_config = "
            r2.append(r5)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            com.xunmeng.pinduoduo.lego.log.d.f(r1, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r5 = "lego.cache_boot_config to json error"
            r6 = 0
            if (r2 != 0) goto L7a
            com.xunmeng.pinduoduo.app_lego.v8.preload.i$b r0 = r8.S(r0)     // Catch: java.lang.Exception -> L73
            goto L7b
        L73:
            r0 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r0)
            com.xunmeng.pinduoduo.lego.log.d.d(r1, r5, r0)
        L7a:
            r0 = r6
        L7b:
            if (r0 == 0) goto L86
            java.lang.String r2 = r0.f7565a
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L86
            return r0
        L86:
            com.xunmeng.pinduoduo.lego.dependency.j r2 = com.xunmeng.pinduoduo.lego.dependency.a.g()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r7.append(r9)
            java.lang.String r9 = r7.toString()
            java.lang.String r9 = r2.L(r9, r4)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "lego.volantis.cache_boot_config = "
            r2.append(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            com.xunmeng.pinduoduo.lego.log.d.f(r1, r2)
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto Lc3
            com.xunmeng.pinduoduo.app_lego.v8.preload.i$b r6 = r8.S(r9)     // Catch: java.lang.Exception -> Lbc
            goto Lc3
        Lbc:
            r9 = move-exception
            com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r9)
            com.xunmeng.pinduoduo.lego.log.d.d(r1, r5, r9)
        Lc3:
            if (r6 == 0) goto Ld4
            java.lang.String r9 = r6.f7565a
            boolean r9 = android.text.TextUtils.isEmpty(r9)
            if (r9 != 0) goto Ld4
            if (r0 == 0) goto Ld3
            java.lang.String[] r9 = r0.c
            r6.c = r9
        Ld3:
            return r6
        Ld4:
            java.lang.String r9 = "fetch lego.cache_boot_config fail, return default config"
            com.xunmeng.pinduoduo.lego.log.d.f(r1, r9)
            com.xunmeng.pinduoduo.app_lego.v8.preload.i$b r9 = new com.xunmeng.pinduoduo.app_lego.v8.preload.i$b
            r9.<init>()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_lego.v8.preload.i.R(java.lang.String):com.xunmeng.pinduoduo.app_lego.v8.preload.i$b");
    }

    private b S(String str) throws JSONException {
        JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
        b bVar = new b();
        bVar.f7565a = a2.optString("minVersion", a2.optString("minTemplateVersion", null));
        bVar.b = a2.optString("maxVersion", a2.optString("maxTemplateVersion", null));
        bVar.c = com.xunmeng.pinduoduo.lego.v8.utils.k.q(a2.optJSONArray("blackList"));
        return bVar;
    }

    private static boolean T(String str) {
        if (!TextUtils.isEmpty(str)) {
            return cc.a(com.xunmeng.pinduoduo.aop_defensor.r.a(str), "recordPerformance");
        }
        return false;
    }

    private static long U(String str) {
        String str2;
        try {
            str2 = com.xunmeng.pinduoduo.lego.dependency.a.g().N(str);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return -1L;
        }
        try {
            long lastModified = new File(str2).lastModified();
            com.xunmeng.pinduoduo.lego.log.d.h("LegoV8LoadManager", String.format("file: %s, last update time: %d", str, Long.valueOf(lastModified)));
            return lastModified;
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
            return -1L;
        }
    }

    private static void V(final String str, final String str2) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoV8LoadManager#scheduleWriteFile", new Runnable(str, str2) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.k

            /* renamed from: a  reason: collision with root package name */
            private final String f7568a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                i.p(this.f7568a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7568a = str;
                this.b = str2;
            }
        });
    }

    private static void W(final String str) {
        com.xunmeng.pinduoduo.lego.dependency.a.g().r("LegoV8LoadManager#scheduleDeleteFile", new Runnable(str) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.l

            /* renamed from: a  reason: collision with root package name */
            private final String f7569a;

            @Override // java.lang.Runnable
            public void run() {
                i.s(this.f7569a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7569a = str;
            }
        });
    }

    private static Pair<String, String> X(String str, String str2) {
        Object obj;
        int S = com.xunmeng.pinduoduo.m2.core.a.S();
        if (S > 0) {
            com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "readFile %s mode %s", str, Integer.valueOf(S));
            long currentTimeMillis = System.currentTimeMillis();
            File u = u();
            File file = new File(u, x(str) + ".lego");
            try {
                String r = r(file, S);
                Object[] objArr = new Object[3];
                objArr[0] = str;
                if (r != null) {
                    obj = Integer.valueOf(r.length());
                } else {
                    obj = "null";
                }
                objArr[1] = obj;
                objArr[2] = Long.valueOf(System.currentTimeMillis() - currentTimeMillis);
                com.xunmeng.pinduoduo.lego.log.d.g("LegoV8LoadManager", "readFile %s ok, length %s, cost %s", objArr);
                return new Pair<>(r, file.getAbsolutePath());
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
                com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "readFile fail: " + str, th);
                return new Pair<>(str2, null);
            }
        }
        return q(str, str2);
    }

    private static String Z(File file) throws Exception {
        okio.e b2 = okio.m.b(okio.m.g(file));
        try {
            String E = b2.E();
            if (b2 != null) {
                b2.close();
            }
            return E;
        } catch (Throwable th) {
            if (b2 != null) {
                try {
                    b2.close();
                } catch (Throwable th2) {
                    ThrowableExtension.addSuppressed(th, th2);
                }
            }
            throw th;
        }
    }

    private static String aa(File file, int i) throws Exception {
        okio.e b2 = okio.m.b(okio.m.g(file));
        try {
            b2.k().q(i, TimeUnit.MILLISECONDS);
            String E = b2.E();
            if (b2 != null) {
                b2.close();
            }
            return E;
        } catch (Throwable th) {
            if (b2 != null) {
                try {
                    b2.close();
                } catch (Throwable th2) {
                    ThrowableExtension.addSuppressed(th, th2);
                }
            }
            throw th;
        }
    }

    public static String n(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            if (com.xunmeng.pinduoduo.lego.v8.utils.k.j(str2)) {
                com.xunmeng.pinduoduo.lego.log.d.b("LegoV8LoadManager", "ssrPath multi encode: " + str2);
                com.xunmeng.pinduoduo.lego.v8.utils.k.k(101101, str, str2);
            }
            return Uri.decode(str2);
        }
        String replace = com.xunmeng.pinduoduo.aop_defensor.r.a(str).getPath().replace(".html", com.pushsdk.a.d);
        StringBuilder sb = new StringBuilder();
        sb.append("/api");
        if (!replace.startsWith("/")) {
            replace = "/" + replace;
        }
        sb.append(replace);
        sb.append("/ssr");
        return sb.toString();
    }

    public static boolean t(String str) {
        File u = u();
        try {
            return new File(u, x(str) + ".lego").exists();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.lego.log.d.d("LegoV8LoadManager", "fileExist: " + str, e);
            return false;
        }
    }

    public static File u() {
        File aB = com.xunmeng.pinduoduo.lego.dependency.a.g().aB();
        if (aB != null && com.xunmeng.pinduoduo.aop_defensor.l.G(aB)) {
            return aB;
        }
        File file = new File(com.xunmeng.pinduoduo.lego.dependency.a.g().l().getCacheDir(), "lego_lds_cache");
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            com.xunmeng.pinduoduo.app_storage.monitor.a.a(file, "com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadManager#getCacheDir");
        }
        return file;
    }

    public static String v(String str) {
        com.xunmeng.pinduoduo.lego.service.c w = w(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str) - 5));
        if (w != null) {
            return w.d();
        }
        return com.pushsdk.a.d;
    }

    public static String z() {
        return com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.lego_android_lds_vita_host", "comming.pddpic.com");
    }

    public bq f(String str, String str2, boolean z) {
        bq d = d(str);
        if (d != null && d.s() != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(d.s(), Uri.decode(str2))) {
            if (z) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007260\u0005\u0007%s\u0005\u0007%s", "0", str2, d.s());
                HashMap hashMap = new HashMap();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api from preload id", d.s());
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "lego_ssr_api", str2);
                com.xunmeng.pinduoduo.lego.dependency.a.g().ac(null, 101201, 100032, hashMap, "lego_ssr_api not match");
            }
            return null;
        }
        return d;
    }

    public g j(final String str, boolean z, final boolean z2) {
        g gVar;
        final com.xunmeng.pinduoduo.lego.v8.utils.j jVar = new com.xunmeng.pinduoduo.lego.v8.utils.j(com.xunmeng.pinduoduo.lego.v8.utils.k.h());
        if (t(str)) {
            gVar = y(o((String) q(str, com.pushsdk.a.d).first, "from_persistent_cache", 4, (int) (System.currentTimeMillis() - System.currentTimeMillis()), str, z, false, z2, jVar));
        } else {
            gVar = null;
        }
        if (gVar != null) {
            gVar.j = 4;
        }
        final g[] gVarArr = new g[1];
        String str2 = "https://" + z() + M(str) + ".lego";
        if (!z) {
            long currentTimeMillis = System.currentTimeMillis();
            new com.xunmeng.pinduoduo.lego.d.f(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), str2, -1).e(new f.b() { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.i.1
                @Override // com.xunmeng.pinduoduo.lego.d.f.b
                public void f(String str3, String str4, int i, int i2) {
                    gVarArr[0] = i.y(i.o(str3, str4, 5, i2, str, false, false, z2, jVar));
                }

                @Override // com.xunmeng.pinduoduo.lego.d.f.b
                public void g(String str3, int i, int i2, Exception exc) {
                }
            });
            com.xunmeng.pinduoduo.lego.log.d.f("LegoV8LoadManager", "vita read cost: " + (System.currentTimeMillis() - currentTimeMillis));
        }
        return Q(gVar, gVarArr[0]);
    }

    public static bh m(Context context, g gVar, String str, long j, long j2, long j3, String str2, com.xunmeng.pinduoduo.lego.v8.utils.d dVar, com.xunmeng.pinduoduo.lego.v8.core.ao aoVar, boolean z) throws Exception {
        JSONObject liveloadInfo;
        ILegoDebugServiceCore c2;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        aoVar.x = System.currentTimeMillis();
        dVar.i("lego_load_process", "start vm init");
        com.xunmeng.pinduoduo.lego.v8.core.c b2 = com.xunmeng.pinduoduo.lego.v8.core.c.cS(context).b();
        b2.cd();
        if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            if (b2.cf() != null && (c2 = com.xunmeng.pinduoduo.lego.v8.e.a.b().c()) != null) {
                b2.cf().c.r.b.f17249a = c2.isUseCPUProfile();
            }
            String str3 = gVar.z;
            ILegoDebugServiceCore c3 = com.xunmeng.pinduoduo.lego.v8.e.a.b().c();
            if (c3 != null && (liveloadInfo = c3.getLiveloadInfo(str3)) != null && T(liveloadInfo.optString(BaseFragment.EXTRA_KEY_PUSH_URL)) && b2.cf() != null) {
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8LoadManager", "set record profile, ssrPath:" + str3);
                b2.cf().c.r.b.f17249a = true;
            }
        }
        b2.cC(str2);
        b2.cn("routerUrl", str);
        b2.au(gVar.f, gVar.h);
        if (z) {
            b2.ad = gVar.r == 1 ? 2 : 1;
            b2.ae = gVar.s;
        }
        String str4 = null;
        try {
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            Uri parse = Uri.parse(str);
            nVar.i(parse.getBooleanQueryParameter("rp", true));
            b2.bt(nVar);
            str4 = parse.getQueryParameter("lego_ssr_api");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        b2.cf().b = gVar.v;
        b2.be(gVar.w);
        b2.cP(gVar.t ? 1 : 0);
        b2.aa = j;
        b2.ab = j2;
        b2.ac = j3;
        b2.af = aoVar;
        dVar.i("lego_load_process", "start handle libs");
        b2.bo(gVar.y);
        dVar.i("lego_load_process", "end handle libs");
        b2.bz().e(gVar.i, gVar.j, gVar.f, gVar.o);
        b2.bu(dVar);
        if (!TextUtils.isEmpty(gVar.z)) {
            b2.bv(gVar.z);
        } else if (!TextUtils.isEmpty(str4)) {
            b2.bv(str4);
        }
        dVar.i("lego_load_process", "end vm init");
        aoVar.y = System.currentTimeMillis();
        b2.U = elapsedRealtime;
        dVar.i("lego_load_process", "start template eval");
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        Parser.Node node = (Parser.Node) b2.cf().A(gVar.f7561a, aoVar);
        b2.Z = (float) (SystemClock.elapsedRealtime() - elapsedRealtime2);
        dVar.i("lego_load_process", "end template eval");
        b2.V = SystemClock.elapsedRealtime();
        aoVar.D = System.currentTimeMillis();
        dVar.i("lego_load_process", "start onResLoad");
        if (node.t == 5 && node.q != null && node.q.size() > 1) {
            b2.cf().k(node.q.get(1), new JSONObject());
        }
        b2.Y = SystemClock.elapsedRealtime();
        b2.cv(1);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726A", "0");
        dVar.i("lego_load_process", "end onResLoad");
        aoVar.E = System.currentTimeMillis();
        b2.W = SystemClock.elapsedRealtime() - b2.V;
        return new bh(b2, node, gVar);
    }

    public static i l() {
        return c.f7566a;
    }
}
