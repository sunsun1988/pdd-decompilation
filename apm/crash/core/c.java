package com.xunmeng.pinduoduo.apm.crash.core;

import android.app.Application;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.protocol.AndroidJavaCrashInfo;
import com.xunmeng.pinduoduo.apm.common.protocol.AppBase;
import com.xunmeng.pinduoduo.apm.common.protocol.CrashInfoBase;
import com.xunmeng.pinduoduo.apm.common.protocol.DeviceBase;
import com.xunmeng.pinduoduo.apm.common.protocol.StackBase;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.common.utils.d;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.core.f;
import com.xunmeng.pinduoduo.apm.crash.data.CrashIntent;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.apm.crash.service.CrashReportIntentService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pcrash.TombstoneParser;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Pattern w = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
    private static Pattern x = Pattern.compile("#\\d+\\s+pc\\s+([0-9a-zA-Z]+)\\s+((|.*/)([^/]+\\.so).*)");
    private static String y = com.xunmeng.pinduoduo.apm.crash.a.c.b();

    private static ExceptionBean J(File file) {
        if (file != null && l.G(file) && file.canRead()) {
            String d = com.xunmeng.pinduoduo.apm.common.utils.d.d(l.H(file));
            if (TextUtils.isEmpty(d)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "transformCrashRecord content is empty, return.");
                return null;
            }
            return (ExceptionBean) com.xunmeng.pinduoduo.apm.common.utils.g.d(d, ExceptionBean.class);
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "transformCrashRecord file not exist or can not read.");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, String> e(Set<? extends com.xunmeng.pinduoduo.apm.common.b.c> set) {
        if (set == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        synchronized (set) {
            Iterator V = l.V(new ArrayList(set));
            while (V.hasNext()) {
                Map<String, String> b = ((com.xunmeng.pinduoduo.apm.common.b.c) V.next()).b();
                if (b != null && !b.isEmpty()) {
                    hashMap.putAll(b);
                }
            }
        }
        return hashMap;
    }

    public static JSONArray g(String str, long j, String str2) {
        return h(str, j, str2, null);
    }

    static ExceptionBean j(Throwable th, Thread thread, long j, String str, boolean z, float f, float f2, float f3, float f4, Map<String, String> map, String str2, String str3, JSONArray jSONArray, Map<Thread, StackTraceElement[]> map2) {
        ExceptionBean exceptionBean = new ExceptionBean();
        String l = l(th);
        String name = thread.getName();
        if (l == null) {
            return exceptionBean;
        }
        long id = thread.getId();
        exceptionBean.setId(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d));
        exceptionBean.setCrashType(1);
        exceptionBean.setExceptionName(th.getClass().getName());
        exceptionBean.setExceptionInfo(l.r(th));
        exceptionBean.setCrashStacks(l);
        exceptionBean.setCrashProcessName(com.xunmeng.pinduoduo.apm.common.c.h().p());
        exceptionBean.setCrashThreadName(name);
        exceptionBean.setCrashThreadId(id);
        if (j == 0) {
            exceptionBean.setCrashTime(com.xunmeng.pinduoduo.apm.common.c.h().o().Y());
        } else {
            exceptionBean.setCrashTime(j);
        }
        exceptionBean.setLiveTime(com.xunmeng.pinduoduo.apm.common.c.h().z());
        exceptionBean.setAppStartByUser(com.xunmeng.pinduoduo.apm.common.c.h().o().w());
        exceptionBean.setUserActionSign(com.xunmeng.pinduoduo.apm.common.c.h().A());
        exceptionBean.setAppVersion(com.xunmeng.pinduoduo.apm.common.c.h().o().b());
        exceptionBean.setDetailVersionCode(com.xunmeng.pinduoduo.apm.common.c.h().o().c());
        exceptionBean.setInternalNo(str);
        exceptionBean.setAppForeground(z);
        exceptionBean.setAvailMemory(f);
        exceptionBean.setTotalMemory(f2);
        exceptionBean.setAvailableInternalStorageSize(f3);
        exceptionBean.setSdCardFreeSize(f4);
        exceptionBean.setExtraInfo(map);
        exceptionBean.setLogcat(str2);
        exceptionBean.setProcessMemoryInfo(str3);
        exceptionBean.setPageLog(com.xunmeng.pinduoduo.apm.common.c.h().o().s());
        exceptionBean.setAllThreadNameAndPriority(jSONArray);
        exceptionBean.setChannel(com.xunmeng.pinduoduo.apm.common.c.h().o().e());
        exceptionBean.setSubType(com.xunmeng.pinduoduo.apm.common.c.h().o().f());
        exceptionBean.setUserId(com.xunmeng.pinduoduo.apm.common.c.h().o().k());
        exceptionBean.setThreadBases(h(l, id, name, map2));
        exceptionBean.setPid(Process.myPid());
        return exceptionBean;
    }

    public static JSONObject k(String str, ExceptionBean exceptionBean) {
        return m(str, exceptionBean, false);
    }

    private static ExceptionBean A(Thread thread, Throwable th, Set<com.xunmeng.pinduoduo.apm.b.c> set, long j, boolean z) {
        Map<Thread, StackTraceElement[]> map;
        boolean z2;
        if (z) {
            try {
                map = z(1000L);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.apm.common.b.j("Papm.Crash.Processor", "buildJavaCrashExceptionBean error!", e);
                return null;
            }
        } else {
            map = null;
        }
        Map<String, String> f = f(th, set);
        Map<String, String> r = com.xunmeng.pinduoduo.apm.common.c.h().o().r();
        Map<String, String> l = com.xunmeng.pinduoduo.apm.common.c.h().l();
        if (l != null && !l.isEmpty()) {
            r.putAll(l);
        }
        Map<String, String> j2 = b.j();
        if (j2 != null && !j2.isEmpty()) {
            r.putAll(j2);
        }
        Map<String, String> A = a.l().p().A(1);
        if (A != null && !A.isEmpty()) {
            r.putAll(A);
        }
        if (a.l().p().k()) {
            final String packageName = com.xunmeng.pinduoduo.apm.common.c.h().n().getPackageName();
            d.a aVar = new d.a(new d.b() { // from class: com.xunmeng.pinduoduo.apm.crash.core.c.2
                @Override // com.xunmeng.pinduoduo.apm.common.utils.d.b
                public boolean a(String str) {
                    if (str != null && str.contains(packageName)) {
                        return str.contains(".apk") || str.contains(".odex") || str.contains(".vdex");
                    }
                    return false;
                }
            }, new f.b());
            com.xunmeng.pinduoduo.apm.common.utils.d.l("/proc/self/maps", aVar);
            r.put("Maps", aVar.b().c());
        }
        if (r != null && !r.isEmpty()) {
            f.putAll(r);
            z2 = "1".equals(l.h(r, "foreground"));
        } else {
            z2 = false;
        }
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        ExceptionBean j3 = j(th, thread, j, com.xunmeng.pinduoduo.apm.common.protocol.a.a().e(), z2, (float) com.xunmeng.pinduoduo.apm.common.utils.c.e(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.f(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.d(), (float) com.xunmeng.pinduoduo.apm.common.utils.c.h(), f, com.xunmeng.pinduoduo.apm.common.utils.b.b(Process.myPid()), j.b(n), com.xunmeng.pinduoduo.apm.common.utils.b.q(), map);
        if (a.l().p().j() && a.l().p().i(j3.getExceptionInfo())) {
            f.put("fdList", com.xunmeng.pinduoduo.apm.common.utils.b.r());
        }
        String e2 = com.xunmeng.pinduoduo.apm.common.utils.b.e(j3.getCrashStacks());
        if (!TextUtils.isEmpty(e2)) {
            f.put("crashStackMd5", e2);
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onJvmCrashHappened: " + j3);
        if (a.l().p().e(j3)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onJvmCrashHappened filter exceptionBean, return null.");
            return null;
        }
        return j3;
    }

    private static long B(Map<String, String> map) {
        long f = com.xunmeng.pinduoduo.apm.common.utils.b.f((String) l.h(map, "Crash time"));
        if (f <= 0) {
            return a.R();
        }
        return f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(65:2|3|4|(1:6)(1:158)|7|(1:9)(3:153|(1:155)(1:157)|156)|10|(1:12)|(1:14)|(1:16)|17|(1:19)|(4:21|(1:25)|26|(1:30))|31|(1:33)|34|(1:36)(6:142|(1:144)|145|(1:147)|148|(1:152))|37|38|(1:40)(1:141)|41|(1:43)(1:140)|(2:45|(39:47|48|(1:50)(1:137)|(1:136)(1:58)|59|(1:135)|63|(1:134)(1:67)|68|69|70|71|72|(1:74)|75|(1:77)|78|(1:80)|81|(1:83)|84|(3:86|(1:88)(1:90)|89)|91|(1:93)(1:129)|94|95|96|(1:98)(2:125|126)|99|100|(1:102)(1:123)|(1:104)(1:122)|(1:106)(1:121)|(1:108)(1:120)|(1:110)(1:119)|111|(1:113)(1:118)|114|115))(1:139)|138|48|(0)(0)|(1:52)|136|59|(1:61)|135|63|(1:65)|134|68|69|70|71|72|(0)|75|(0)|78|(0)|81|(0)|84|(0)|91|(0)(0)|94|95|96|(0)(0)|99|100|(0)(0)|(0)(0)|(0)(0)|(0)(0)|(0)(0)|111|(0)(0)|114|115) */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0416, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0417, code lost:
        com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "parseTombstone2ExceptionBean fail.", r0);
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0318, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x031a, code lost:
        com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "parseTombstone2ExceptionBean fail.", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0385 A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ef A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0409 A[Catch: JSONException -> 0x0416, Exception -> 0x0524, TryCatch #0 {JSONException -> 0x0416, blocks: (B:124:0x0403, B:126:0x0409, B:127:0x040f), top: B:157:0x0403, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x040f A[Catch: JSONException -> 0x0416, Exception -> 0x0524, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0416, blocks: (B:124:0x0403, B:126:0x0409, B:127:0x040f), top: B:157:0x0403, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x042b A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0434 A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x043d A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0448 A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0451 A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x045e A[Catch: Exception -> 0x0524, TryCatch #2 {Exception -> 0x0524, blocks: (B:3:0x000a, B:8:0x0082, B:10:0x008a, B:16:0x009e, B:18:0x00e3, B:20:0x00e8, B:22:0x00ed, B:23:0x00f0, B:25:0x00f6, B:27:0x00fd, B:29:0x010b, B:31:0x0111, B:32:0x0114, B:34:0x0122, B:36:0x0130, B:37:0x0133, B:39:0x0149, B:40:0x014e, B:42:0x0170, B:55:0x01c1, B:57:0x01cf, B:59:0x01e0, B:64:0x01f9, B:69:0x020f, B:74:0x022e, B:76:0x023c, B:78:0x024a, B:80:0x0250, B:82:0x025e, B:84:0x02a4, B:87:0x02ae, B:89:0x02d4, B:93:0x02dd, B:95:0x0314, B:100:0x031d, B:103:0x032e, B:106:0x0335, B:109:0x033b, B:112:0x0353, B:114:0x0385, B:116:0x03a6, B:118:0x03b3, B:117:0x03ae, B:119:0x03df, B:123:0x03f3, B:124:0x0403, B:126:0x0409, B:131:0x041b, B:147:0x0455, B:151:0x0477, B:150:0x045e, B:146:0x0451, B:143:0x0448, B:140:0x043d, B:137:0x0434, B:134:0x042b, B:127:0x040f, B:130:0x0417, B:122:0x03ef, B:99:0x031a, B:86:0x02aa, B:62:0x01f3, B:58:0x01dc, B:44:0x0176, B:46:0x018c, B:47:0x0198, B:49:0x019e, B:50:0x01a6, B:52:0x01ac, B:54:0x01b4, B:11:0x008f, B:15:0x009c, B:14:0x0098, B:7:0x007e), top: B:161:0x000a, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean C(java.lang.String r54, java.util.Map<java.lang.String, java.lang.String> r55, boolean r56, long r57) {
        /*
            Method dump skipped, instructions count: 1324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.apm.crash.core.c.C(java.lang.String, java.util.Map, boolean, long):com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean");
    }

    private static void D(ExceptionBean exceptionBean, Set<com.xunmeng.pinduoduo.apm.b.c> set) {
        if (set == null) {
            return;
        }
        synchronized (set) {
            Iterator V = l.V(new ArrayList(set));
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.apm.b.c cVar = (com.xunmeng.pinduoduo.apm.b.c) V.next();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "crashCallback start for " + cVar.getClass().getName());
                long currentTimeMillis = System.currentTimeMillis();
                cVar.a(exceptionBean);
                long currentTimeMillis2 = System.currentTimeMillis();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "crashCallback end. cost " + (currentTimeMillis2 - currentTimeMillis) + " ms.");
            }
        }
    }

    private static JSONObject E(Map<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (map == null) {
            return jSONObject;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        return jSONObject;
    }

    private static boolean F(String str) {
        return str.contains("__FD_SET_chk");
    }

    private static String I(String str) {
        File file = new File(com.xunmeng.pinduoduo.apm.crash.a.c.a(str) + "last_crash_info");
        if (l.G(file) && file.canRead()) {
            String d = com.xunmeng.pinduoduo.apm.common.utils.d.d(l.H(file));
            if (TextUtils.isEmpty(d)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "getLastCrashJsonArrayStr content is empty, return.");
                return null;
            }
            return d;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "getLastCrashJsonArrayStr file not exist or can not read.");
        return null;
    }

    private static void N(ExceptionBean exceptionBean, String str) {
        try {
            long crashTime = exceptionBean.getCrashTime();
            String c = com.xunmeng.pinduoduo.apm.crash.a.c.c();
            File file = new File(c, crashTime + "_crash_record");
            File file2 = new File(c, crashTime + "_crash_record_temp");
            com.xunmeng.pinduoduo.apm.common.utils.d.a(str.getBytes(), file2);
            if (file.exists()) {
                file.delete();
            }
            file2.renameTo(file);
            com.xunmeng.pinduoduo.apm.crash.a.c.j();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", Log.getStackTraceString(e));
        }
    }

    static File[] a() {
        File file = new File(y);
        if (l.G(file) && file.canRead()) {
            return file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.apm.crash.core.c.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    if (TextUtils.isEmpty(str) || !str.startsWith("tombstone") || !str.endsWith(".native.xcrash")) {
                        return false;
                    }
                    return true;
                }
            });
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "getCachedNativeCrashTombstonePathList dir not exist or unread, return.");
        return null;
    }

    public static void d(String str, String str2, Set<com.xunmeng.pinduoduo.apm.b.c> set, boolean z, boolean z2) {
        File file;
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened logPath is: " + str + " isCache: " + z);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return;
        }
        Map<String, String> map = null;
        if (TextUtils.isEmpty(str)) {
            file = null;
        } else {
            file = new File(str);
        }
        try {
            map = TombstoneParser.c(str, str2);
        } catch (Throwable unused) {
        }
        if (map != null && !map.isEmpty()) {
            long B = B(map);
            com.xunmeng.pinduoduo.apm.crash.a.b.d("native", B);
            if (TextUtils.isEmpty((String) l.h(map, "backtrace"))) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened backTrace is null, return.");
                com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                return;
            }
            if (file != null) {
                str2 = com.xunmeng.pinduoduo.apm.common.protocol.a.a().h() + "_" + str;
            }
            String e = com.xunmeng.pinduoduo.apm.common.utils.b.e(str2);
            ExceptionBean C = C(e, map, z, B);
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened: " + C);
            if (C == null) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened exceptionBean is null, return.");
                com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                return;
            } else if (a.l().o() && a.l().p().e(C)) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened, exceptionBean filtered.");
                com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                return;
            } else {
                JSONObject k = k("native", C);
                if (k == null) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened nativeCrash is null, return.");
                    com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                    return;
                }
                String q = q(k, "native", B);
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened saveCrashInfo2File: " + q);
                M(C, z);
                if (file != null) {
                    if (a.l().o() && a.l().p().l()) {
                        File file2 = new File(y, e + "_" + System.currentTimeMillis() + "_1.tombstone");
                        boolean renameTo = file.renameTo(file2);
                        StringBuilder sb = new StringBuilder();
                        sb.append("onNativeCrashHappened rename tombstone file: ");
                        sb.append(file2);
                        sb.append(" res: ");
                        sb.append(renameTo);
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", sb.toString());
                        if (!renameTo) {
                            com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                        }
                    } else {
                        com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
                    }
                }
                try {
                    com.xunmeng.pinduoduo.apm.b.g q2 = a.l().q();
                    if (q2 != null) {
                        q2.b(C, z);
                    }
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Processor", "observer onCrashHappenBeforeUpload error before native crash upload!", e2);
                }
                if (z2) {
                    u(C, k, q, "native");
                }
                if (!z) {
                    D(C, set);
                    return;
                }
                return;
            }
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onNativeCrashHappened map is null, return.");
        com.xunmeng.pinduoduo.apm.common.utils.d.j(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Map<String, String> f(Throwable th, Set<? extends com.xunmeng.pinduoduo.apm.common.b.c> set) {
        HashMap hashMap = new HashMap();
        if (set == null) {
            return hashMap;
        }
        synchronized (set) {
            Iterator V = l.V(new ArrayList(set));
            while (V.hasNext()) {
                Map<String, String> d = ((com.xunmeng.pinduoduo.apm.common.b.c) V.next()).d(th);
                if (d != null && !d.isEmpty()) {
                    hashMap.putAll(d);
                }
            }
        }
        return hashMap;
    }

    static JSONArray h(String str, long j, String str2, Map<Thread, StackTraceElement[]> map) {
        JSONObject b;
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        int i = 0;
        for (String str3 : l.k(str, "\n")) {
            JSONObject buildStackBase = StackBase.buildStackBase(str3, com.pushsdk.a.d, i);
            i++;
            jSONArray2.put(buildStackBase);
        }
        try {
            jSONArray.put(0, com.xunmeng.pinduoduo.apm.common.protocol.c.a(j, jSONArray2.length(), str2, true, jSONArray2));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (map != null) {
            try {
                if (!map.isEmpty() && a.l().p().r()) {
                    for (Map.Entry<Thread, StackTraceElement[]> entry : map.entrySet()) {
                        if (entry != null && entry.getKey() != null && entry.getKey().getId() != j && (b = com.xunmeng.pinduoduo.apm.common.protocol.c.b(entry.getKey(), entry.getValue(), false)) != null) {
                            jSONArray.put(b);
                        }
                    }
                }
            } catch (Exception e2) {
                com.xunmeng.pinduoduo.apm.common.b.j("Papm.Crash.Processor", "add other thread stack error!", e2);
            }
        }
        return jSONArray;
    }

    public static String l(Throwable th) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ThrowableExtension.printStackTrace(th, new PrintStream(byteArrayOutputStream));
        String byteArrayOutputStream2 = byteArrayOutputStream.toString();
        if (TextUtils.isEmpty(byteArrayOutputStream2)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "buildDetailExceptionBean throwableStackTrace is empty.");
            return null;
        }
        StringBuilder sb = new StringBuilder();
        String[] k = l.k(byteArrayOutputStream2, "\n");
        if (k == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "buildDetailExceptionBean stackTraceElements is null.");
            return null;
        }
        List arrayList = new ArrayList(Arrays.asList(k));
        if (l.u(arrayList) > 500) {
            arrayList = com.xunmeng.pinduoduo.apm.common.utils.l.a(arrayList);
        }
        if (l.u(arrayList) > 500) {
            arrayList.subList(0, 500);
        }
        int u = l.u(arrayList);
        for (int i = 0; i < u; i++) {
            String l = l.l((String) l.y(arrayList, i));
            if (!TextUtils.isEmpty(l)) {
                if (l.startsWith("at ")) {
                    l = i.a(l, 3);
                }
                sb.append(l);
                if (i != u - 1) {
                    sb.append("\n");
                }
            }
        }
        while (th.getCause() != null) {
            th = th.getCause();
        }
        return sb.toString();
    }

    public static JSONObject m(String str, ExceptionBean exceptionBean, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        JSONObject buildAndroidJavaCrashInfo;
        JSONObject jSONObject;
        String str2;
        if (!l.R("native", str) && !l.R("ano_thread", str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            z3 = true;
        } else {
            z3 = z2;
        }
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        String crashProcessName = exceptionBean.getCrashProcessName();
        JSONObject jSONObject2 = null;
        try {
            String packageName = n.getPackageName();
            String appVersion = exceptionBean.getAppVersion();
            String detailVersionCode = exceptionBean.getDetailVersionCode();
            String channel = exceptionBean.getChannel();
            String internalNo = exceptionBean.getInternalNo();
            String subType = exceptionBean.getSubType();
            String userId = exceptionBean.getUserId();
            String a2 = o.a();
            if (!exceptionBean.isAppStartByUser()) {
                z4 = true;
            } else {
                z4 = false;
            }
            buildAndroidJavaCrashInfo = AndroidJavaCrashInfo.buildAndroidJavaCrashInfo(exceptionBean.getId(), AppBase.buildAppBase(packageName, "ANDROID", appVersion, detailVersionCode, channel, internalNo, subType, userId, a2, z4, exceptionBean.getUserActionSign(), E(exceptionBean.getExtraInfo())), DeviceBase.buildDeviceBase(com.xunmeng.pinduoduo.apm.common.protocol.a.a().h(), com.xunmeng.pinduoduo.apm.common.protocol.a.a().d(), com.xunmeng.pinduoduo.apm.common.utils.b.p(), o.n(), Build.DISPLAY, Build.CPU_ABI, Build.VERSION.RELEASE, com.xunmeng.pinduoduo.apm.common.protocol.a.a().i(), n.getResources().getConfiguration().locale.getCountry(), Float.valueOf(exceptionBean.getSdCardFreeSize())), CrashInfoBase.buildCrashInfoBase(crashProcessName, exceptionBean.getCrashTime() / 1000, a.R() / 1000, Float.valueOf(exceptionBean.getAvailMemory()), Float.valueOf(exceptionBean.getTotalMemory()), Float.valueOf(exceptionBean.getAvailableInternalStorageSize()), Boolean.valueOf(exceptionBean.isAppForeground()), exceptionBean.getLogcat(), exceptionBean.getLiveTime() + com.pushsdk.a.d, crashProcessName + "###" + exceptionBean.getCrashThreadName(), exceptionBean.getProcessMemoryInfo(), str, exceptionBean.getExceptionName(), z3, exceptionBean.getExceptionInfo(), "com.xunmeng", Build.MANUFACTURER, exceptionBean.getPageLog(), com.pushsdk.a.d, com.pushsdk.a.d), exceptionBean.getThreadBases(), exceptionBean.getAllThreadNameAndPriority());
            jSONObject = new JSONObject();
            if (z3) {
                str2 = "NATIVE_CRASH";
            } else {
                str2 = "JAVA_CRASH";
            }
        } catch (JSONException e) {
            e = e;
        }
        try {
            jSONObject.put("type", str2);
            jSONObject.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, buildAndroidJavaCrashInfo);
            return jSONObject;
        } catch (JSONException e2) {
            e = e2;
            jSONObject2 = jSONObject;
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "buildCrashInfo2Upload fail.", e);
            return jSONObject2;
        }
    }

    public static JSONArray n(String str, String str2, String str3, String str4, JSONArray jSONArray, boolean z, Map<String, String> map) {
        List<String> arrayList;
        JSONArray jSONArray2 = new JSONArray();
        if (TextUtils.isEmpty(str3)) {
            str3 = "Empty Stack";
        }
        List arrayList2 = new ArrayList(Arrays.asList(l.k(str3, "\n")));
        int i = 0;
        if (TextUtils.isEmpty(str4)) {
            arrayList = new ArrayList<>(0);
        } else {
            arrayList = new ArrayList<>(Arrays.asList(l.k(str4, "\n")));
        }
        int u = l.u(arrayList2) + l.u(arrayList);
        if (z && u > 500) {
            arrayList2 = com.xunmeng.pinduoduo.apm.common.utils.l.a(arrayList2);
            arrayList = com.xunmeng.pinduoduo.apm.common.utils.l.a(arrayList);
        }
        Iterator V = l.V(arrayList2);
        while (V.hasNext()) {
            JSONObject G = G((String) V.next(), i, map);
            if (G != null) {
                i++;
                jSONArray2.put(G);
            }
        }
        if (!arrayList.isEmpty()) {
            jSONArray2.put(StackBase.buildStackBase("******* Java stack for JNI crash *******", com.pushsdk.a.d, i));
            i++;
            Iterator V2 = l.V(arrayList);
            while (V2.hasNext()) {
                String str5 = (String) V2.next();
                if (!TextUtils.isEmpty(str5) && str5.startsWith("at ")) {
                    str5 = i.a(str5, 3);
                }
                JSONObject buildStackBase = StackBase.buildStackBase(str5, com.pushsdk.a.d, i);
                i++;
                jSONArray2.put(buildStackBase);
            }
        }
        jSONArray.put(com.xunmeng.pinduoduo.apm.common.protocol.c.a(com.xunmeng.pinduoduo.apm.common.c.b.a(str2), i, str, z, jSONArray2));
        return jSONArray;
    }

    public static JSONObject o(File file) {
        JSONObject jSONObject = null;
        try {
            byte[] c = com.xunmeng.pinduoduo.apm.common.utils.d.c(file);
            if (c == null) {
                return null;
            }
            JSONObject jSONObject2 = new JSONObject(new String(c, Charset.forName("UTF-8")));
            try {
                JSONObject jSONObject3 = jSONObject2.getJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                JSONObject jSONObject4 = jSONObject3.getJSONObject("crashInfoBase");
                jSONObject4.put("reportTime", a.R() / 1000);
                jSONObject3.put("crashInfoBase", jSONObject4);
                jSONObject2.put(LiveChatRichSpan.CONTENT_TYPE_CONTENT, jSONObject3);
                return jSONObject2;
            } catch (Throwable th) {
                th = th;
                jSONObject = jSONObject2;
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", com.pushsdk.a.d, th);
                return jSONObject;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static List<ExceptionBean> r(String str, int i) {
        List<ExceptionBean> s;
        File[] g;
        int min = Math.min(i, 10);
        ArrayList arrayList = new ArrayList(min);
        if (a.l().p() != null && a.l().p().p() && (g = com.xunmeng.pinduoduo.apm.crash.a.c.g(str)) != null) {
            int min2 = Math.min(g.length, min);
            for (int i2 = 0; i2 < min2; i2++) {
                ExceptionBean J = J(g[i2]);
                if (J != null) {
                    arrayList.add(J);
                }
            }
        }
        if (l.u(arrayList) < min && (s = s(str, min - l.u(arrayList))) != null && l.u(s) > 0) {
            arrayList.addAll(s);
        }
        return arrayList;
    }

    public static boolean u(ExceptionBean exceptionBean, JSONObject jSONObject, String str, String str2) {
        CrashIntent crashIntent;
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startReportService.");
        if (exceptionBean.getCrashType() == 1 && l.R("android.os.DeadSystemException", exceptionBean.getExceptionName())) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startReportService DeadSystemException not start service.");
            return false;
        }
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        ComponentName componentName = null;
        try {
            crashIntent = CrashIntent.m(str, str2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "buildCrashIntent fail.", th);
            crashIntent = null;
        }
        if (crashIntent == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startReportService crashIntent is null, return");
            return false;
        }
        Intent intent = new Intent(n, CrashReportIntentService.class);
        intent.setAction("papm.crash.service.action.crashReport");
        intent.putExtra("hasCrashInfo", false);
        try {
            intent.putExtra("crashIntent", crashIntent);
            File file = new File(str);
            if (!l.G(file) || !file.canRead()) {
                try {
                    jSONObject.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("appBase").optJSONObject("otherData").put("lastPageUrlWithParams", com.pushsdk.a.d);
                    JSONObject optJSONObject = jSONObject.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("crashInfoBase");
                    optJSONObject.put("logcat", com.pushsdk.a.d);
                    optJSONObject.put("pageLog", com.pushsdk.a.d);
                    optJSONObject.put("registerData", com.pushsdk.a.d);
                    JSONObject optJSONObject2 = jSONObject.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONArray("threadBases").optJSONObject(0);
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(optJSONObject2);
                    jSONObject.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).put("threadBases", jSONArray);
                    intent.putExtra("hasCrashInfo", true);
                    intent.putExtra("crashInfo", jSONObject.toString());
                } catch (Throwable th2) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "rebuild crash json info fail.", th2);
                }
            }
            try {
                componentName = com.xunmeng.pinduoduo.sa.aop.c.a(n, intent, "com.xunmeng.pinduoduo.apm.crash.core.CrashProcessor#startReportService");
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startService result: " + componentName);
            } catch (Throwable th3) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", com.pushsdk.a.d, th3);
            }
            String name = CrashReportIntentService.class.getName();
            if (componentName == null || !l.R(name, componentName.getClassName())) {
                if (Build.VERSION.SDK_INT >= 33) {
                    NotificationManager notificationManager = (NotificationManager) n.getSystemService("notification");
                    if (notificationManager == null) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startReportService SDK_INT >= 33 && NotificationManager == NULL");
                        return false;
                    } else if (!notificationManager.areNotificationsEnabled()) {
                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "startReportService SDK_INT >= 33 && areNotificationsEnabled = false");
                        return false;
                    }
                }
                intent.putExtra("isStartForeground", true);
                a.l().p().O(n, intent);
            }
            return true;
        } catch (Throwable th4) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "startReportService putExtra fail.", th4);
            return false;
        }
    }

    private static Map<Thread, StackTraceElement[]> z(long j) {
        FutureTask futureTask = new FutureTask(d.f6590a);
        PapmThreadPool.b().c(futureTask);
        try {
            return (Map) futureTask.get(j, TimeUnit.MILLISECONDS);
        } catch (TimeoutException unused) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Crash.Processor", "getAllStackTraces time out!");
            return null;
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Processor", "getAllStackTraces run error!", th);
            return null;
        }
    }

    private static JSONObject G(String str, int i, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = x.matcher(str);
        boolean find = matcher.find();
        com.xunmeng.pinduoduo.apm.common.protocol.g gVar = new com.xunmeng.pinduoduo.apm.common.protocol.g();
        gVar.e = i;
        gVar.f6550a = str;
        if (find) {
            try {
                gVar.c = com.xunmeng.pinduoduo.apm.common.c.b.b(matcher.group(1), 16);
                String str2 = (String) l.h(map, matcher.group(4));
                if (str2 == null) {
                    str2 = com.pushsdk.a.d;
                }
                gVar.d = str2;
            } catch (Throwable unused) {
            }
        }
        return com.xunmeng.pinduoduo.apm.anr.d.e(gVar);
    }

    private static void H(String str, JSONArray jSONArray, Map<String, String> map) throws JSONException {
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = new StringBuilder();
            String[] k = l.k(l.l(str), "\n");
            String str2 = com.pushsdk.a.d;
            String str3 = com.pushsdk.a.d;
            boolean z = false;
            for (String str4 : k) {
                if (l.R("--- --- --- --- --- --- --- --- --- --- --- --- --- --- --- ---", str4)) {
                    sb = new StringBuilder();
                }
                String l = l.l(str4);
                if (l.startsWith("pid")) {
                    Matcher matcher = w.matcher(l);
                    if (matcher.find() && matcher.groupCount() == 4) {
                        str2 = matcher.group(3);
                        str3 = matcher.group(2);
                    }
                    sb.append(l);
                    sb.append("\n");
                }
                if (l.startsWith("backtrace")) {
                    z = true;
                }
                if (z) {
                    if (TextUtils.isEmpty(l)) {
                        n(str2, str3, sb.toString(), com.pushsdk.a.d, jSONArray, false, map);
                        z = false;
                    } else {
                        sb.append(l);
                        sb.append("\n");
                    }
                }
            }
        }
    }

    private static JSONArray K() {
        String I = I(com.xunmeng.pinduoduo.apm.common.c.h().q());
        if (TextUtils.isEmpty(I)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "getLastCrashJsonArray content is empty, return null.");
            return null;
        }
        try {
            return k.c(I);
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", Log.getStackTraceString(e));
            return null;
        }
    }

    private static ExceptionBean L() {
        JSONArray K = K();
        if (K != null && K.length() != 0) {
            ExceptionBean exceptionBean = (ExceptionBean) com.xunmeng.pinduoduo.apm.common.utils.g.c(K.optJSONObject(K.length() - 1), ExceptionBean.class);
            ExceptionBean P = P();
            if (P != null && (exceptionBean == null || exceptionBean.getCrashTime() <= P.getCrashTime())) {
                exceptionBean = P;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "getLatestCrashInfo is: " + exceptionBean);
            return exceptionBean;
        }
        return null;
    }

    private static void M(ExceptionBean exceptionBean, boolean z) {
        if (!l.R(com.xunmeng.pinduoduo.apm.common.c.h().p(), exceptionBean.getCrashProcessName())) {
            return;
        }
        b.d(exceptionBean.getCrashTime(), z);
        String f = com.xunmeng.pinduoduo.apm.common.utils.g.f(exceptionBean);
        if (TextUtils.isEmpty(f)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "recordLatestCrashInfo crashInfo str is empty.");
            return;
        }
        if (a.l().p().p()) {
            N(exceptionBean, f);
        } else {
            O(f);
        }
        try {
            String crashThreadName = exceptionBean.getCrashThreadName();
            if (!TextUtils.isEmpty(crashThreadName) && crashThreadName.contains("Jit thread pool")) {
                com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("jit_crash_time", System.currentTimeMillis()).commit();
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "record jit crash time.");
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", Log.getStackTraceString(th));
        }
    }

    private static void O(String str) {
        try {
            JSONArray K = K();
            if (K == null) {
                K = new JSONArray();
            }
            if (K.length() == 10) {
                JSONArray jSONArray = new JSONArray();
                int length = K.length();
                for (int i = 1; i < length; i++) {
                    jSONArray.put(K.getJSONObject(i));
                }
                K = jSONArray;
            }
            K.put(new JSONObject(str));
            File file = new File(com.xunmeng.pinduoduo.apm.crash.a.c.b() + "last_crash_info");
            File file2 = new File(file.getPath() + "_" + SystemClock.elapsedRealtime());
            com.xunmeng.pinduoduo.apm.common.utils.d.a(K.toString().getBytes(), file2);
            if (file.exists()) {
                file.delete();
            }
            file2.renameTo(file);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", Log.getStackTraceString(e));
        }
    }

    private static ExceptionBean P() {
        Map<String, String> map;
        String l;
        long j;
        int a2;
        File[] a3 = a();
        if (a3 != null && a3.length != 0) {
            Arrays.sort(a3);
            File file = a3[a3.length - 1];
            if (file == null) {
                return null;
            }
            try {
                map = TombstoneParser.a(file);
            } catch (Throwable unused) {
                map = null;
            }
            if (map != null && !map.isEmpty()) {
                String str = (String) l.h(map, "backtrace");
                String str2 = (String) l.h(map, "java stacktrace");
                if (TextUtils.isEmpty(str)) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "parseLatestTombstone2ExceptionBean backTrace is null, return.");
                    return null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    str = str + "******* Java stack for JNI crash *******\n" + str2;
                }
                String str3 = (String) l.h(map, "tname");
                String str4 = (String) l.h(map, "tid");
                String str5 = (String) l.h(map, "signal");
                String str6 = (String) l.h(map, "Crash time");
                String str7 = (String) l.h(map, "Start time");
                String str8 = (String) l.h(map, "liveTime");
                if (str8 == null) {
                    l = com.pushsdk.a.d;
                } else {
                    l = l.l(str8);
                }
                long f = com.xunmeng.pinduoduo.apm.common.utils.b.f(str6);
                if (f <= 0) {
                    f = a.R();
                }
                if (!TextUtils.isEmpty(l)) {
                    j = com.xunmeng.pinduoduo.apm.common.c.b.a(l);
                } else {
                    long f2 = com.xunmeng.pinduoduo.apm.common.utils.b.f(str7);
                    if (f2 <= 0) {
                        f2 = a.R();
                    }
                    j = f - f2;
                }
                HashMap hashMap = new HashMap();
                Map map2 = (Map) com.xunmeng.pinduoduo.apm.common.utils.g.i((String) l.h(map, "extraData"), TypeToken.get(Map.class));
                Map map3 = (Map) com.xunmeng.pinduoduo.apm.common.utils.g.i((String) l.h(map, "businessData"), TypeToken.get(Map.class));
                if (map2 != null) {
                    hashMap.putAll(map2);
                }
                if (map3 != null) {
                    hashMap.putAll(map3);
                }
                if (TextUtils.isEmpty(str4)) {
                    a2 = 0;
                } else {
                    a2 = com.xunmeng.pinduoduo.apm.common.c.a.a(str4);
                }
                ExceptionBean exceptionBean = new ExceptionBean();
                exceptionBean.setCrashThreadName(str3);
                exceptionBean.setLiveTime(j / 1000);
                exceptionBean.setExtraInfo(hashMap);
                exceptionBean.setCrashTime(f);
                exceptionBean.setCrashThreadId(a2);
                exceptionBean.setCrashStacks(str);
                exceptionBean.setCrashType(0);
                exceptionBean.setId(String.valueOf(f));
                exceptionBean.setExceptionName("signal " + str5);
                return exceptionBean;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "parseLatestTombstone2ExceptionBean map is null, return.");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b() {
        File[] a2 = a();
        if (a2 != null && a2.length != 0) {
            Arrays.sort(a2);
            for (File file : a2) {
                try {
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", Log.getStackTraceString(e));
                }
                if (a.R() - com.xunmeng.pinduoduo.apm.common.c.b.a(file.getName().split("_")[1]) >= 1209600000) {
                    com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedAnrTombstone too old. delete: " + file.getPath());
                    file.delete();
                }
                d(l.H(file), null, null, true, false);
            }
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedNativeCrashTombstone tombstone file path list is empty, return.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(Thread thread, Throwable th, Set<com.xunmeng.pinduoduo.apm.b.c> set, boolean z, boolean z2) {
        boolean r;
        String str;
        long Y = com.xunmeng.pinduoduo.apm.common.c.h().o().Y();
        com.xunmeng.pinduoduo.apm.crash.a.b.d("java", Y);
        if (z) {
            r = false;
        } else {
            r = a.l().p().r();
        }
        ExceptionBean A = A(thread, th, set, Y, r);
        if (A == null) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Crash.Processor", "onJvmCrashHappened exceptionBean is null!");
            return com.pushsdk.a.d;
        }
        if (!z) {
            str = "java";
        } else {
            str = "java_oom";
        }
        JSONObject k = k(str, A);
        if (k == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onJvmCrashHappened javaCrash is null, return.");
            return com.pushsdk.a.d;
        }
        String q = q(k, "java", Y);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "onJvmCrashHappened saveCrashInfo2File: " + q);
        try {
            com.xunmeng.pinduoduo.apm.b.g q2 = a.l().q();
            if (q2 != null) {
                q2.b(A, false);
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Processor", "observer onCrashHappenBeforeUpload error before jvm crash upload!", e);
        }
        M(A, false);
        if (z2) {
            u(A, k, q, "java");
        }
        D(A, set);
        return q;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ExceptionBean i(Throwable th, Thread thread, String str, boolean z, float f, float f2, float f3, float f4, Map<String, String> map, String str2, String str3, JSONArray jSONArray) {
        return j(th, thread, 0L, str, z, f, f2, f3, f4, map, str2, str3, jSONArray, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void p() {
        if (com.xunmeng.pinduoduo.apm.common.utils.b.j(com.xunmeng.pinduoduo.apm.common.c.h().n())) {
            File[] listFiles = com.xunmeng.pinduoduo.apm.crash.a.c.k().listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.apm.crash.core.c.4
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file != null && file.isFile()) {
                        String name = file.getName();
                        if (TextUtils.isEmpty(name)) {
                            return false;
                        }
                        return name.endsWith(".pddcrash");
                    }
                    return false;
                }
            });
            if (listFiles != null && listFiles.length != 0) {
                Arrays.sort(listFiles, new Comparator<File>() { // from class: com.xunmeng.pinduoduo.apm.crash.core.c.5
                    @Override // java.util.Comparator
                    /* renamed from: a */
                    public int compare(File file, File file2) {
                        String name = file.getName();
                        String b = i.b(name, name.indexOf("_") + 1, name.indexOf("."));
                        String name2 = file2.getName();
                        return b.compareTo(i.b(name2, name2.indexOf("_") + 1, name2.indexOf(".")));
                    }
                });
                int i = 0;
                for (final File file : listFiles) {
                    if (file != null) {
                        String name = file.getName();
                        final String a2 = com.xunmeng.pinduoduo.apm.crash.a.b.a(file.getAbsolutePath());
                        final long a3 = com.xunmeng.pinduoduo.apm.common.c.b.a(i.b(name, name.indexOf("_") + 1, name.indexOf(".")));
                        if (a.R() - a3 > 1209600000) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles too old file, return. crashTime: " + a3 + " currentTime: " + a.R());
                            file.delete();
                            com.xunmeng.pinduoduo.apm.crash.a.b.g(a2, "CRASH_FULL", true, "too old");
                        } else if (i > 5) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles upload > 20 one time, return.");
                            return;
                        } else {
                            final JSONObject o = o(file);
                            if (o == null) {
                                file.delete();
                                com.xunmeng.pinduoduo.apm.crash.a.b.g(a2, "CRASH_FULL", true, "no match");
                            } else {
                                try {
                                    final String optString = o.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT).optJSONObject("appBase").optJSONObject("otherData").optString("crashStackMd5");
                                    if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(1, a3, optString)) {
                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles can not upload frequent, return. crashTime: " + a3 + " currentTime: " + a.R());
                                        file.delete();
                                    } else {
                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles upload file: " + file.getName());
                                        com.xunmeng.pinduoduo.apm.common.d.b.b(o, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.crash.core.c.6
                                            @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                            public void f() {
                                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "upload saved files success: " + file.getName());
                                                file.delete();
                                                com.xunmeng.pinduoduo.apm.crash.a.b.f(a2, "CRASH_FULL", true);
                                                com.xunmeng.pinduoduo.apm.crash.a.a.d(1, a3, optString);
                                            }

                                            @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                            public void g(int i2, String str) {
                                                String str2 = "java";
                                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "upload saved files failed： " + file.getName());
                                                if (i2 == 413) {
                                                    try {
                                                        JSONObject optJSONObject = o.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                                                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("crashInfoBase");
                                                        optJSONObject2.put("logcat", com.pushsdk.a.d);
                                                        optJSONObject2.put("pageLog", com.pushsdk.a.d);
                                                        JSONObject optJSONObject3 = optJSONObject.optJSONObject("appBase").optJSONObject("otherData");
                                                        if (optJSONObject3.has("fdList")) {
                                                            optJSONObject3.put("fdList", com.pushsdk.a.d);
                                                        }
                                                        file.delete();
                                                        if (!file.getName().startsWith("java")) {
                                                            str2 = "native";
                                                        }
                                                        c.q(o, str2, a3);
                                                    } catch (Throwable th) {
                                                        com.xunmeng.pinduoduo.apm.common.b.e("Papm.Crash.Processor", "HTTP_ENTITY_TOO_LARGE rewrite fail", th);
                                                    }
                                                }
                                            }
                                        }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
                                        i++;
                                    }
                                } catch (Throwable th) {
                                    com.xunmeng.pinduoduo.apm.common.b.g("Papm.Crash.Processor", "checkCachedCrashFiles : " + Log.getStackTraceString(th));
                                }
                            }
                        }
                    }
                }
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles crashFiles is empty, return.");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.Processor", "checkCachedCrashFiles not main process, return.");
    }

    public static String q(JSONObject jSONObject, String str, long j) {
        File l = com.xunmeng.pinduoduo.apm.crash.a.c.l(str, j);
        File file = new File(l.H(l) + "_" + SystemClock.elapsedRealtime());
        com.xunmeng.pinduoduo.apm.common.utils.d.a(jSONObject.toString().getBytes(), file);
        if (l.G(l)) {
            l.delete();
        }
        file.renameTo(l);
        return l.H(l);
    }

    static List<ExceptionBean> s(String str, int i) {
        List g;
        String I = I(str);
        if (TextUtils.isEmpty(I) || (g = com.xunmeng.pinduoduo.apm.common.utils.g.g(I, ExceptionBean.class)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int u = l.u(g);
        for (int i2 = u - 1; i2 >= Math.max(0, u - i); i2--) {
            arrayList.add((ExceptionBean) l.y(g, i2));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ExceptionBean t() {
        ExceptionBean J;
        if (a.l().p() != null && a.l().p().p() && (J = J(com.xunmeng.pinduoduo.apm.crash.a.c.h())) != null) {
            return J;
        }
        return L();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Map v() throws Exception {
        try {
            return Thread.getAllStackTraces();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.Crash.Processor", "getAllStackTraces error!", th);
            return null;
        }
    }
}
