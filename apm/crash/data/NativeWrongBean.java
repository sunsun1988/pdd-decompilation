package com.xunmeng.pinduoduo.apm.crash.data;

import android.util.Pair;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class NativeWrongBean {
    private Pair<Long, String>[] backtrace;
    private String description;
    private String exceptionName;
    private String javaStack;
    private int threadId;
    private String threadName;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        private NativeWrongBean i = new NativeWrongBean();

        public static a a() {
            return new a();
        }

        public a b(String str) {
            this.i.exceptionName = str;
            return this;
        }

        public a c(String str) {
            this.i.description = str;
            return this;
        }

        public a d(String str) {
            this.i.threadName = str;
            return this;
        }

        public a e(int i) {
            this.i.threadId = i;
            return this;
        }

        public a f(Pair<Long, String>[] pairArr) {
            this.i.backtrace = pairArr;
            return this;
        }

        public a g(String str) {
            this.i.javaStack = str;
            return this;
        }

        private a() {
        }

        public NativeWrongBean h() {
            return this.i;
        }
    }

    public Pair<Long, String>[] getBacktrace() {
        return this.backtrace;
    }

    public String getDescription() {
        return this.description;
    }

    public String getExceptionName() {
        return this.exceptionName;
    }

    public String getJavaStack() {
        return this.javaStack;
    }

    public int getThreadId() {
        return this.threadId;
    }

    public String getThreadName() {
        return this.threadName;
    }
}
