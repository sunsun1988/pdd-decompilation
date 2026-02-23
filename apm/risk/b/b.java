package com.xunmeng.pinduoduo.apm.risk.b;

import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.c;
import com.xunmeng.pinduoduo.apm.risk.protocol.IOIssue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class b {
    private static ConcurrentHashMap<String, Pair<String, Long>> g = new ConcurrentHashMap<>();

    public static String a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr == null) {
            return com.pushsdk.a.d;
        }
        ArrayList arrayList = new ArrayList(stackTraceElementArr.length);
        for (int i = 0; i < stackTraceElementArr.length; i++) {
            String className = stackTraceElementArr[i].getClassName();
            if (!className.contains("libcore.io") && !className.contains("com.xunmeng.pinduoduo.apm.risk") && !className.contains("java.io") && !className.contains("dalvik.system") && !className.contains("android.os")) {
                arrayList.add(stackTraceElementArr[i]);
            }
        }
        String packageName = c.h().n().getPackageName();
        if (l.v(arrayList) > 150 && packageName != null) {
            ListIterator listIterator = arrayList.listIterator(l.v(arrayList));
            while (listIterator.hasPrevious()) {
                if (!((StackTraceElement) listIterator.previous()).getClassName().contains(packageName)) {
                    listIterator.remove();
                }
                if (l.v(arrayList) <= 150) {
                    break;
                }
            }
        }
        StringBuffer stringBuffer = new StringBuffer(l.v(arrayList));
        Iterator W = l.W(arrayList);
        while (W.hasNext()) {
            stringBuffer.append((StackTraceElement) W.next());
            stringBuffer.append('\n');
        }
        return stringBuffer.toString();
    }

    public static String b(Throwable th) {
        if (th == null) {
            return com.pushsdk.a.d;
        }
        return a(th.getStackTrace());
    }

    public static com.xunmeng.pinduoduo.apm.risk.protocol.a c(IOIssue iOIssue) {
        String str;
        if (iOIssue == null) {
            return null;
        }
        com.xunmeng.pinduoduo.apm.risk.protocol.a aVar = new com.xunmeng.pinduoduo.apm.risk.protocol.a(iOIssue.type);
        aVar.e(iOIssue.stack);
        aVar.a(iOIssue.threadName);
        aVar.c(iOIssue.threadId);
        JSONObject jSONObject = new JSONObject();
        try {
            if (iOIssue.opType == 1) {
                str = "read";
            } else {
                str = "write";
            }
            jSONObject.put("filePath", iOIssue.path);
            jSONObject.put("fileSize", iOIssue.fileSize);
            jSONObject.put("fileOpTimes", iOIssue.opCnt);
            jSONObject.put("fileBufferSize", iOIssue.bufferSize);
            jSONObject.put("fileCostTime", iOIssue.opCostTime);
            jSONObject.put("fileReadWriteType", str);
            jSONObject.put("fileRepeatCount", iOIssue.repeatReadCnt);
            jSONObject.put("issueType", aVar.i());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        aVar.l(jSONObject);
        return aVar;
    }

    public static void d(String str, Pair<String, Long> pair) {
        l.J(g, str, pair);
    }

    public static void e(String str) {
        g.remove(str);
    }

    public static Pair<String, Long> f(String str) {
        return (Pair) l.g(g, str);
    }
}
