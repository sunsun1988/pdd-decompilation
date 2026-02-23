package com.xunmeng.pinduoduo.apm.leak;

import java.io.File;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class f {
    private final File e;
    private final Map<String, String> f;
    private int g = -1;

    public f(File file, Map<String, String> map) {
        this.e = file;
        this.f = map;
    }

    public int a() {
        return this.g;
    }

    public File c() {
        return this.e;
    }

    public Map<String, String> d() {
        return this.f;
    }

    public void b(int i) {
        this.g = i;
    }
}
