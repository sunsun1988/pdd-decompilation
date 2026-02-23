package com.xunmeng.pinduoduo.minos_tasks.v2.task;

import com.aimi.android.common.util.k;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.minos_tasks.v2.task.impl.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final Map<String, Class<? extends com.xunmeng.pinduoduo.minos.v2.task.a>> b;

    static {
        HashMap hashMap = new HashMap();
        b = hashMap;
        try {
            k.n(NewBaseApplication.getContext(), "minosTask");
            hashMap.put("PNNModel", b.class);
            hashMap.put("CPUCoreMark", com.xunmeng.pinduoduo.minos_tasks.v2.task.impl.a.class);
        } catch (Throwable th) {
            Logger.e("Minos.TaskReg", "error when load MinosTask so", th);
        }
    }

    public static Map<String, Class<? extends com.xunmeng.pinduoduo.minos.v2.task.a>> a() {
        return b;
    }
}
