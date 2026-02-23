package com.xunmeng.pinduoduo.arch.foundation;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface Environment {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum Type {
        PROD,
        TEST;

        public static Type of(int i) {
            if (i != 0) {
                if (i != 1) {
                    return null;
                }
                return TEST;
            }
            return PROD;
        }

        public boolean isProd() {
            if (this == PROD) {
                return true;
            }
            return false;
        }
    }

    Environment a(Type type);

    Type b();

    boolean c();
}
