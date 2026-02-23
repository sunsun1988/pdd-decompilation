package com.xunmeng.pinduoduo.social.common.cleaner;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.util.ci;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f21780a = ci.n();
    public static final List<Integer> b = Collections.synchronizedList(new ArrayList());
    private Config g;
    private List<Config> h = new ArrayList(0);

    public static e c() {
        return new e();
    }

    public static void f(File file) {
        if (file != null) {
            f.b.add(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public long d() {
        Config config = this.g;
        if (config != null) {
            this.h.add(config);
        }
        if (this.h.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074YP", "0");
            return 0L;
        }
        List<Integer> list = b;
        if (list.contains(Integer.valueOf(this.h.hashCode()))) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Z0", "0");
            return 0L;
        }
        list.add(Integer.valueOf(this.h.hashCode()));
        return new d().a(this.h);
    }

    public e e(List<Config> list) {
        if (list != null) {
            this.h.addAll(list);
        }
        return this;
    }

    private e() {
    }
}
