package com.xunmeng.pinduoduo.apm.process_record;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ProcessRecord {
    private int h = -1;
    private long i = -1;
    private String j = com.pushsdk.a.d;
    private ProcessExceptionInfo k;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum ProcessExceptionType {
        PROCESS_EXCEPTION_TYPE_UNKNOWN,
        PROCESS_EXCEPTION_TYPE_JVM_CRASH,
        PROCESS_EXCEPTION_TYPE_NATIVE_CRASH,
        PROCESS_EXCEPTION_TYPE_ANR
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class ProcessExceptionInfo implements Serializable {
        private long happenTimeMillis;
        private Map<String, String> otherInfo;
        private ProcessExceptionType processExceptionType;

        public ProcessExceptionInfo(ProcessExceptionType processExceptionType, long j, Map<String, String> map) {
            this.processExceptionType = ProcessExceptionType.PROCESS_EXCEPTION_TYPE_UNKNOWN;
            this.happenTimeMillis = -1L;
            HashMap hashMap = new HashMap();
            this.otherInfo = hashMap;
            this.processExceptionType = processExceptionType;
            this.happenTimeMillis = j;
            if (map != null) {
                hashMap.putAll(map);
            }
        }

        public ProcessExceptionType getExceptionType() {
            return this.processExceptionType;
        }

        public long getHappenTimeMillis() {
            return this.happenTimeMillis;
        }

        public Map<String, String> getOtherInfo() {
            return this.otherInfo;
        }
    }

    public long b() {
        return this.i;
    }

    public String d() {
        return this.j;
    }

    public ProcessExceptionInfo f() {
        return this.k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(int i) {
        this.h = i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c(long j) {
        this.i = j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e(String str) {
        this.j = str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(ProcessExceptionInfo processExceptionInfo) {
        this.k = processExceptionInfo;
    }
}
