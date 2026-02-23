package com.xunmeng.pinduoduo.arch.config.debugger;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.e.f;
import com.xunmeng.pinduoduo.arch.config.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected String f8137a;
    protected volatile boolean b;
    protected j c = new f();

    protected abstract void e();

    public abstract void f(String str, String str2, b bVar);

    protected abstract void i(List<String> list);

    public abstract String k();

    public void d(boolean z) {
        Logger.logI("PinRC.IDebugger", this.f8137a + " Debugger enable: " + z, "0");
        this.b = z;
        e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(Map<String, String> map, b bVar) {
        if (map != null && l.M(map) > 0) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    this.c.e(entry.getKey(), entry.getValue());
                    arrayList.add(entry.getKey());
                }
            }
            if (bVar != null) {
                bVar.a();
            }
            i(arrayList);
        }
    }

    public void g(String str) {
        if (!com.xunmeng.pinduoduo.arch.config.e.a.v()) {
            return;
        }
        Logger.logI("PinRC.IDebugger", this.f8137a + " remove key: " + str, "0");
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            if (this.c.f(str, null) != null) {
                this.c.u(str);
                arrayList.add(str);
            }
        } else {
            String[] w = this.c.w();
            if (w != null && w.length > 0) {
                this.c.v();
                arrayList.addAll(Arrays.asList(w));
            }
        }
        i(arrayList);
    }

    public boolean j(String str) {
        return this.b;
    }
}
