package com.xunmeng.pinduoduo.minos.v2.task.a;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.minos.v2.task.TaskInterruptException;
import java.util.Random;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements com.xunmeng.pinduoduo.minos.v2.task.a {
    private final Random e = new Random();

    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public boolean b(JSONObject jSONObject) {
        return com.xunmeng.pinduoduo.minos.v2.task.b.b(this, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.task.a
    public float c(JSONObject jSONObject) throws TaskInterruptException {
        long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        for (int i = 0; i < 1000000; i++) {
            int nextInt = this.e.nextInt() / this.e.nextInt();
        }
        return (float) (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis);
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
