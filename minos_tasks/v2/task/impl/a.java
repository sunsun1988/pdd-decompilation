package com.xunmeng.pinduoduo.minos_tasks.v2.task.impl;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.minos.v2.task.TaskInterruptException;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.minos.v2.task.a {
    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public float c(JSONObject jSONObject) throws TaskInterruptException {
        float f;
        try {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            MinosJni.b(hashMap, hashMap2, hashMap3, new HashMap());
            Float f2 = (Float) l.h(hashMap3, "cpu_coremark_scores");
            if (f2 != null) {
                f = f2.floatValue();
            } else {
                f = -1.0f;
            }
            if (f >= 0.0f) {
                return f;
            }
            throw new TaskInterruptException("GetCPUCoreMark scores failed, unknown uarch or no coremark scores!");
        } catch (Throwable th) {
            throw new TaskInterruptException(l.r(th));
        }
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public boolean b(JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.minos.v2.task.b.b(this, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public void a(JSONObject jSONObject, com.xunmeng.pinduoduo.minos.v2.task.b.a aVar) {
        com.xunmeng.pinduoduo.minos.v2.task.b.a(this, jSONObject, aVar);
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public void d() {
        com.xunmeng.pinduoduo.minos.v2.task.b.c(this);
    }
}
