package com.xunmeng.pinduoduo.lego.v8.core;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class af {
    private Map<Integer, Object> e = new HashMap();
    private AtomicInteger f = new AtomicInteger(0);
    private c g;

    public int a(Object obj) {
        int incrementAndGet = this.f.incrementAndGet();
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.e, Integer.valueOf(incrementAndGet), obj);
        c cVar = this.g;
        if (cVar != null) {
            cVar.bw().c("KeyboardModule", 160002, com.pushsdk.a.d);
        }
        return incrementAndGet;
    }

    public void b(int i) {
        this.e.remove(Integer.valueOf(i));
        c cVar = this.g;
        if (cVar != null) {
            cVar.bw().c("KeyboardModule", 160003, com.pushsdk.a.d);
        }
    }

    public void c() {
        this.e.clear();
        c cVar = this.g;
        if (cVar != null) {
            cVar.bw().c("KeyboardModule", 160004, com.pushsdk.a.d);
        }
    }

    public void d(int i, int i2) {
        c cVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", i);
            c cVar2 = this.g;
            double z = com.xunmeng.pinduoduo.lego.v8.utils.b.z(cVar2, i2, cVar2.dc());
            jSONObject.put("height", z);
            c cVar3 = this.g;
            if (cVar3 != null) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = cVar3.bw();
                bw.c("KeyboardModule", 160001, "keyboard height:" + z);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        for (Map.Entry<Integer, Object> entry : this.e.entrySet()) {
            Object value = entry.getValue();
            if (value != null && (cVar = this.g) != null) {
                try {
                    if (value instanceof Parser.Node) {
                        cVar.cf().k((Parser.Node) value, jSONObject);
                    } else if (value instanceof com.xunmeng.pinduoduo.m2.core.ah) {
                        cVar.cf().n((com.xunmeng.pinduoduo.m2.core.ah) value, jSONObject);
                    }
                } catch (Exception e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
        }
    }

    public af(c cVar) {
        this.g = cVar;
    }
}
