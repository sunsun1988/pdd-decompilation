package com.xunmeng.pinduoduo.apm.common.utils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class LibcMemUtil {

    /* renamed from: a  reason: collision with root package name */
    private boolean f6557a = false;
    private boolean b = false;
    private a c = new a() { // from class: com.xunmeng.pinduoduo.apm.common.utils.LibcMemUtil.1
    };

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class LibcMemEntry {
        public int fordblks;
        public int hblkhd;
        public int uordblks;
        public int usmblks;
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public interface a {
    }

    private native LibcMemEntry getLibcMem();

    private LibcMemUtil() {
    }
}
