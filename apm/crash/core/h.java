package com.xunmeng.pinduoduo.apm.crash.core;

import android.app.Application;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.apm.common.utils.j;
import com.xunmeng.pinduoduo.apm.crash.data.ExceptionBean;
import com.xunmeng.pinduoduo.apm.crash.data.NativeWrongBean;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h {
    private static void g(ExceptionBean exceptionBean, Set<com.xunmeng.pinduoduo.apm.b.h> set) {
        synchronized (set) {
            Iterator V = l.V(new ArrayList(set));
            while (V.hasNext()) {
                ((com.xunmeng.pinduoduo.apm.b.h) V.next()).c(exceptionBean);
            }
        }
    }

    public static void b(Throwable th, Thread thread, final String str, Set<com.xunmeng.pinduoduo.apm.b.h> set, Map<String, String> map) {
        Map<String, String> A;
        if (!a.l().o()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadCaughtException: CrashPlugin not init, return!");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        Map<String, String> f = c.f(th, set);
        if (map != null && !map.isEmpty()) {
            f.putAll(map);
        }
        Map<String, String> l = com.xunmeng.pinduoduo.apm.common.c.h().l();
        if (l != null && !l.isEmpty()) {
            f.putAll(l);
        }
        Map<String, String> r = o.r();
        if (r != null && !r.isEmpty()) {
            f.putAll(r);
        }
        if (a.l().o() && (A = a.l().p().A(3)) != null && !A.isEmpty()) {
            f.putAll(A);
        }
        Map<String, String> j = b.j();
        if (j != null && !j.isEmpty()) {
            f.putAll(j);
        }
        ExceptionBean i = c.i(th, thread, com.xunmeng.pinduoduo.apm.common.protocol.a.a().e(), com.xunmeng.pinduoduo.apm.common.utils.b.h(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.e(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.f(n), (float) com.xunmeng.pinduoduo.apm.common.utils.c.d(), (float) com.xunmeng.pinduoduo.apm.common.utils.c.h(), f, com.xunmeng.pinduoduo.apm.common.utils.b.b(Process.myPid()), j.b(n), null);
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadCaughtException: " + i.toString());
        final String e = com.xunmeng.pinduoduo.apm.common.utils.b.e(i.getCrashStacks());
        if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(3, a.R(), e)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadCaughtException !canUploadFrequent");
            return;
        }
        if (a.l().p().j() && a.l().p().i(l.r(th))) {
            l.I(f, "fdList", com.xunmeng.pinduoduo.apm.common.utils.b.r());
        }
        l.I(f, "stackMd5", e);
        JSONObject k = c.k(str, i);
        if (k == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadCaughtException java Crash is null, return.");
            return;
        }
        g(i, set);
        final String c = c(k, a.R());
        com.xunmeng.pinduoduo.apm.common.d.b.b(k, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.crash.core.h.2
            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void f() {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload caught exception success" + str);
                com.xunmeng.pinduoduo.apm.crash.a.a.d(3, a.R(), e);
                new File(c).delete();
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void g(int i2, String str2) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload caught exception failed" + str + str2);
            }
        }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
    }

    public static void a(String str, NativeWrongBean nativeWrongBean, Map<String, String> map) {
        if (!a.l().o()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadNativeWrong: CrashPlugin not init, return!");
            return;
        }
        ExceptionBean e = e(nativeWrongBean, map);
        if (e == null) {
            return;
        }
        final String e2 = com.xunmeng.pinduoduo.apm.common.utils.b.e(e.getCrashStacks());
        if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(3, a.R(), e2)) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "uploadNativeWrong !canUploadFrequent.");
            return;
        }
        Map<String, String> extraInfo = e.getExtraInfo();
        if (extraInfo != null) {
            l.I(extraInfo, "stackMd5", e2);
            l.I(extraInfo, "eventType", "ERROR");
        }
        JSONObject m = c.m(str, e, true);
        if (m == null) {
            return;
        }
        final String c = c(m, a.R());
        com.xunmeng.pinduoduo.apm.common.d.b.b(m, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.crash.core.h.1
            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void f() {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload native wrong success");
                com.xunmeng.pinduoduo.apm.crash.a.a.d(3, a.R(), e2);
                new File(c).delete();
            }

            @Override // com.xunmeng.pinduoduo.apm.common.b.e
            public void g(int i, String str2) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload native wrong failed" + str2);
            }
        }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
    }

    public static String c(JSONObject jSONObject, long j) {
        File m = com.xunmeng.pinduoduo.apm.crash.a.c.m(j);
        com.xunmeng.pinduoduo.apm.common.utils.d.a(jSONObject.toString().getBytes(), m);
        return l.H(m);
    }

    public static void d() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        if (com.xunmeng.pinduoduo.apm.common.utils.b.j(com.xunmeng.pinduoduo.apm.common.c.h().n())) {
            File[] listFiles = com.xunmeng.pinduoduo.apm.crash.a.c.k().listFiles(new FileFilter() { // from class: com.xunmeng.pinduoduo.apm.crash.core.h.3
                @Override // java.io.FileFilter
                public boolean accept(File file) {
                    if (file != null && file.isFile()) {
                        String name = file.getName();
                        if (TextUtils.isEmpty(name)) {
                            return false;
                        }
                        return name.endsWith(".pddwrong");
                    }
                    return false;
                }
            });
            if (listFiles != null && listFiles.length != 0) {
                int i = 0;
                for (final File file : listFiles) {
                    if (file != null) {
                        String name = file.getName();
                        final long a2 = com.xunmeng.pinduoduo.apm.common.c.b.a(i.b(name, 0, name.indexOf(".")));
                        if (a.R() - a2 > 1209600000) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedWrongFiles too old file, return. wrongTime: " + a2 + " currentTime: " + a.R());
                            file.delete();
                        } else if (i > 5) {
                            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedWrongFiles upload > 20 one time, return.");
                            return;
                        } else {
                            final JSONObject o = c.o(file);
                            if (o == null) {
                                file.delete();
                            } else {
                                try {
                                    final JSONObject optJSONObject = o.optJSONObject(LiveChatRichSpan.CONTENT_TYPE_CONTENT);
                                    final String str = null;
                                    if (optJSONObject != null) {
                                        jSONObject = optJSONObject.optJSONObject("appBase");
                                    } else {
                                        jSONObject = null;
                                    }
                                    if (jSONObject != null) {
                                        jSONObject2 = jSONObject.optJSONObject("otherData");
                                    } else {
                                        jSONObject2 = null;
                                    }
                                    if (jSONObject2 != null) {
                                        str = jSONObject2.optString("stackMd5");
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    if (!com.xunmeng.pinduoduo.apm.crash.a.a.b(3, a2, str)) {
                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedCrashFiles can not upload frequent, return. crashTime: " + a2 + " currentTime: " + a.R());
                                        file.delete();
                                    } else {
                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedWrongFiles upload file: " + file.getName());
                                        com.xunmeng.pinduoduo.apm.common.d.b.b(o, new com.xunmeng.pinduoduo.apm.common.b.e() { // from class: com.xunmeng.pinduoduo.apm.crash.core.h.4
                                            @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                            public void f() {
                                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload saved files success: " + file.getName());
                                                file.delete();
                                                com.xunmeng.pinduoduo.apm.crash.a.a.d(3, a2, str);
                                            }

                                            @Override // com.xunmeng.pinduoduo.apm.common.b.e
                                            public void g(int i2, String str2) {
                                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "upload saved files failed： " + file.getName());
                                                if (i2 == 413) {
                                                    try {
                                                        JSONObject optJSONObject2 = optJSONObject.optJSONObject("crashInfoBase");
                                                        if (optJSONObject2 != null) {
                                                            optJSONObject2.put("logcat", com.pushsdk.a.d);
                                                            optJSONObject2.put("pageLog", com.pushsdk.a.d);
                                                        }
                                                        file.delete();
                                                        h.c(o, a2);
                                                    } catch (Throwable th) {
                                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", Log.getStackTraceString(th));
                                                    }
                                                }
                                            }
                                        }, com.xunmeng.pinduoduo.apm.common.c.h().o().g());
                                        i++;
                                    }
                                } catch (Throwable th) {
                                    com.xunmeng.pinduoduo.apm.common.b.g("Papm.Crash.WrongProcessor", "checkCachedWrongFiles : " + Log.getStackTraceString(th));
                                }
                            }
                        }
                    }
                }
                return;
            }
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedWrongFiles errorFiles is empty, return.");
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "checkCachedWrongFiles not main process, return.");
    }

    private static ExceptionBean e(NativeWrongBean nativeWrongBean, Map<String, String> map) {
        String str;
        Map<String, String> A;
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        if (o == null) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Crash.WrongProcessor", "callback is null, return");
            return null;
        }
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        Map<String, String> l = com.xunmeng.pinduoduo.apm.common.c.h().l();
        if (l != null && !l.isEmpty()) {
            hashMap.putAll(l);
        }
        Map<String, String> r = o.r();
        if (r != null && !r.isEmpty()) {
            hashMap.putAll(r);
        }
        if (a.l().o() && (A = a.l().p().A(3)) != null && !A.isEmpty()) {
            hashMap.putAll(A);
        }
        Map<String, String> j = b.j();
        if (j != null && !j.isEmpty()) {
            hashMap.putAll(j);
        }
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        JSONArray jSONArray = new JSONArray();
        String f = f(nativeWrongBean);
        String javaStack = nativeWrongBean.getJavaStack();
        if (TextUtils.isEmpty(javaStack)) {
            str = f;
        } else {
            str = f + "******* Java stack for JNI crash *******\n" + javaStack;
        }
        c.n(nativeWrongBean.getThreadName(), String.valueOf(nativeWrongBean.getThreadId()), f, javaStack, jSONArray, true, b.l());
        ExceptionBean exceptionBean = new ExceptionBean();
        exceptionBean.setId(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d));
        exceptionBean.setCrashType(0);
        exceptionBean.setExceptionName(nativeWrongBean.getExceptionName());
        exceptionBean.setExceptionInfo(nativeWrongBean.getDescription());
        exceptionBean.setCrashStacks(str);
        exceptionBean.setCrashProcessName(com.xunmeng.pinduoduo.apm.common.c.h().p());
        exceptionBean.setCrashThreadName(nativeWrongBean.getThreadName());
        exceptionBean.setCrashThreadId(nativeWrongBean.getThreadId());
        exceptionBean.setCrashTime(System.currentTimeMillis());
        exceptionBean.setLiveTime(com.xunmeng.pinduoduo.apm.common.c.h().z());
        exceptionBean.setAppStartByUser(o.w());
        exceptionBean.setChannel(o.e());
        exceptionBean.setSubType(o.f());
        exceptionBean.setUserId(o.k());
        exceptionBean.setAppVersion(o.b());
        exceptionBean.setDetailVersionCode(o.c());
        exceptionBean.setInternalNo(com.xunmeng.pinduoduo.apm.common.protocol.a.a().e());
        exceptionBean.setAppForeground(com.xunmeng.pinduoduo.apm.common.utils.b.h(n));
        exceptionBean.setAvailMemory((float) com.xunmeng.pinduoduo.apm.common.utils.c.e(n));
        exceptionBean.setTotalMemory((float) com.xunmeng.pinduoduo.apm.common.utils.c.f(n));
        exceptionBean.setAvailableInternalStorageSize((float) com.xunmeng.pinduoduo.apm.common.utils.c.d());
        exceptionBean.setSdCardFreeSize((float) com.xunmeng.pinduoduo.apm.common.utils.c.h());
        exceptionBean.setLogcat(com.xunmeng.pinduoduo.apm.common.utils.b.b(Process.myPid()));
        exceptionBean.setProcessMemoryInfo(j.b(n));
        exceptionBean.setPageLog(o.s());
        exceptionBean.setAllThreadNameAndPriority(null);
        exceptionBean.setThreadBases(jSONArray);
        exceptionBean.setExtraInfo(map);
        return exceptionBean;
    }

    private static String f(NativeWrongBean nativeWrongBean) {
        String valueOf;
        Pair<Long, String>[] backtrace = nativeWrongBean.getBacktrace();
        if (backtrace != null && backtrace.length != 0) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < backtrace.length; i++) {
                long c = p.c((Long) backtrace[i].first);
                String str = (String) backtrace[i].second;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("#");
                if (i < 10) {
                    valueOf = "0" + i;
                } else {
                    valueOf = String.valueOf(i);
                }
                sb2.append(valueOf);
                sb2.append(" pc %016x %s");
                sb.append(com.xunmeng.pinduoduo.aop_defensor.h.h(sb2.toString(), Long.valueOf(c), str) + "\n");
            }
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }
}
