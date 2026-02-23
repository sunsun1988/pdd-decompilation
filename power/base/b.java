package com.xunmeng.pinduoduo.power.base;

import android.os.Debug;
import android.os.Process;
import com.xunmeng.pinduoduo.process_stats.a;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends a.AbstractBinderC0795a {
    @Override // com.xunmeng.pinduoduo.process_stats.a
    public String a(int i) {
        if (i != 1) {
            return null;
        }
        return Long.toString(com.xunmeng.pinduoduo.power.base.a.a.a(Process.myPid()));
    }

    @Override // com.xunmeng.pinduoduo.process_stats.a
    public Debug.MemoryInfo b() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        return memoryInfo;
    }
}
