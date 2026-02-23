package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    public static JSONObject b(Thread thread, StackTraceElement[] stackTraceElementArr, boolean z) {
        if (thread != null && stackTraceElementArr != null) {
            try {
                if (stackTraceElementArr.length != 0) {
                    JSONArray jSONArray = new JSONArray();
                    int i = 0;
                    for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                        if (stackTraceElement != null) {
                            JSONObject buildStackBase = StackBase.buildStackBase(stackTraceElement.toString(), com.pushsdk.a.d, i);
                            i++;
                            jSONArray.put(buildStackBase);
                        }
                    }
                    return a(thread.getId(), jSONArray.length(), thread.getName(), z, jSONArray);
                }
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.h("Papm.CrashThreadBase", "buildJvmThreadBase error!", th);
            }
        }
        return null;
    }

    public static JSONObject a(long j, int i, String str, boolean z, JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("threadNo", j);
            jSONObject.put("stackCount", i);
            jSONObject.put("threadName", str);
            jSONObject.put("crashed", z);
            jSONObject.put("stacks", jSONArray);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }
}
