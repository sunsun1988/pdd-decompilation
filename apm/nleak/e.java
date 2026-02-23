package com.xunmeng.pinduoduo.apm.nleak;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.protocol.ExtraInfo;
import com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool;
import com.xunmeng.pinduoduo.apm.common.utils.g;
import com.xunmeng.pinduoduo.apm.nleak.protocol.FrameInfo;
import com.xunmeng.pinduoduo.apm.nleak.protocol.FrameLeakRecord;
import com.xunmeng.pinduoduo.apm.nleak.protocol.SoLeakRecord;
import com.xunmeng.pinduoduo.apm.nleak.protocol.a;
import com.xunmeng.pinduoduo.apm.nleak.protocol.b;
import com.xunmeng.pinduoduo.apm.nleak.protocol.d;
import com.xunmeng.pinduoduo.apm.nleak.protocol.f;
import com.xunmeng.pinduoduo.apm.nleak.protocol.g;
import com.xunmeng.pinduoduo.apm.nleak.protocol.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    public static String c(com.xunmeng.pinduoduo.apm.nleak.protocol.e eVar) {
        return g.f(new com.xunmeng.pinduoduo.apm.nleak.protocol.g[]{g.a.b().c("SOMEMORY").d("null").f(com.xunmeng.pinduoduo.apm.common.utils.g.f(new f(h(eVar), d.a.a().b(6).c("SOMEMORY").d("so_memory_bot").f(0L).e(com.xunmeng.pinduoduo.apm.common.c.h().o().Y() / 1000).g(eVar.f6701a).h(3L).i()))).e(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d)).g()});
    }

    private static JSONObject g(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.NLeakHelper", com.pushsdk.a.d, e);
                }
            }
        }
        return jSONObject;
    }

    private static List<h> i(com.xunmeng.pinduoduo.apm.nleak.protocol.e eVar) {
        SoLeakRecord[] soLeakRecordArr;
        ArrayList arrayList = new ArrayList();
        for (SoLeakRecord soLeakRecord : eVar.b) {
            if (soLeakRecord != null) {
                arrayList.add(new h(0L, soLeakRecord.soName, Long.valueOf(soLeakRecord.totalLeak)));
            }
        }
        return arrayList;
    }

    public static String a(List<FrameLeakRecord> list, HashMap<String, String> hashMap) {
        Map<String, String> t;
        ExtraInfo h = ExtraInfo.a.a().b(3).c("LEAK").d("native_leak").f(0L).e(com.xunmeng.pinduoduo.apm.common.c.h().o().Y() / 1000).h();
        e(list);
        com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
        if (o != null && (t = o.t()) != null && !t.isEmpty()) {
            l.K(hashMap, "otherData", g(t).toString());
        }
        Map<String, String> l = com.xunmeng.pinduoduo.apm.common.c.h().l();
        if (l != null && !l.isEmpty()) {
            hashMap.putAll(l);
        }
        return com.xunmeng.pinduoduo.apm.common.utils.g.f(b.a.b().e(com.xunmeng.pinduoduo.apm.common.utils.g.f(a.C0371a.b().d(list).e(h).c(new String[0]).f(hashMap).g())).d("native_leak").c("null").f(UUID.randomUUID().toString().replace("-", com.pushsdk.a.d)).g());
    }

    public static void b(final String str) {
        PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.nleak.e.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.xunmeng.pinduoduo.apm.common.d.b.d(str);
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.apm.common.b.i("Papm.NLeakHelper", Log.getStackTraceString(th));
                }
            }
        });
    }

    public static void d(final String str) {
        PapmThreadPool.b().c(new Runnable() { // from class: com.xunmeng.pinduoduo.apm.nleak.e.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    com.xunmeng.pinduoduo.apm.common.d.b.f(str);
                } catch (Throwable th) {
                    com.xunmeng.pinduoduo.apm.common.b.i("Papm.NLeakHelper", Log.getStackTraceString(th));
                }
            }
        });
    }

    private static void e(List<FrameLeakRecord> list) {
        FrameInfo[] frameInfoArr;
        Map<String, String> l = com.xunmeng.pinduoduo.apm.crash.core.b.l();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            FrameLeakRecord frameLeakRecord = (FrameLeakRecord) V.next();
            frameLeakRecord.internalNo = com.xunmeng.pinduoduo.apm.common.c.h().o().d();
            for (FrameInfo frameInfo : frameLeakRecord.stacks) {
                String str = (String) l.h(l, f(frameInfo.objectName));
                if (str == null) {
                    str = com.pushsdk.a.d;
                }
                frameInfo.imageUuid = str;
            }
        }
    }

    private static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int o = l.o(str, ".so");
        int o2 = l.o(str, "/lib");
        if (o == -1 || o2 == -1 || o2 > o) {
            return null;
        }
        return i.b(str, o2 + 1, o + 3);
    }

    private static com.xunmeng.pinduoduo.apm.nleak.protocol.c h(com.xunmeng.pinduoduo.apm.nleak.protocol.e eVar) {
        return new com.xunmeng.pinduoduo.apm.nleak.protocol.c((h[]) i(eVar).toArray(new h[0]));
    }
}
