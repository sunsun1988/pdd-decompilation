package com.xunmeng.pinduoduo.rocket.biz;

import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public long f19982a;
    public long b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    private final Map<a, Long> n = new HashMap();

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f19983a;
        public boolean b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.b != aVar.b) {
                return false;
            }
            String str = this.f19983a;
            String str2 = aVar.f19983a;
            if (str != null) {
                return str.equals(str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int i;
            String str = this.f19983a;
            if (str != null) {
                i = str.hashCode();
            } else {
                i = 0;
            }
            return (i * 31) + (this.b ? 1 : 0);
        }

        public String toString() {
            return "TaskRecordKey{name='" + this.f19983a + "', isEnd=" + this.b + '}';
        }

        public a(String str, boolean z) {
            this.f19983a = str;
            this.b = z;
        }
    }

    public void k(String str, boolean z, long j) {
        synchronized (this.n) {
            this.n.put(new a(str, z), Long.valueOf(j));
        }
    }

    public Map<a, Long> l() {
        HashMap hashMap;
        synchronized (this.n) {
            hashMap = new HashMap(this.n);
        }
        return hashMap;
    }

    public boolean m() {
        long j = this.f19982a;
        if (j > 0) {
            long j2 = this.b;
            if (j2 > 0) {
                long j3 = this.c;
                if (j3 > 0) {
                    long j4 = this.d;
                    if (j4 > 0) {
                        long j5 = this.e;
                        if (j5 > 0) {
                            long j6 = this.f;
                            if (j6 > 0) {
                                long j7 = this.g;
                                if (j7 > 0 && j <= j2 && j2 <= j3 && j3 <= j4 && j5 <= j6 && j6 <= j7) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }
}
