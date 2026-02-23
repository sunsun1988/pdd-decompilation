package com.xunmeng.pinduoduo.threadpool;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public final String f22843a;
    @Deprecated
    public final AtomicLong b = new AtomicLong(0);
    @Deprecated
    public final AtomicLong c = new AtomicLong(0);
    @Deprecated
    final AtomicLong d = new AtomicLong(0);
    @Deprecated
    final AtomicLong e = new AtomicLong(0);
    public final AtomicLong f = new AtomicLong(0);
    @Deprecated
    public final AtomicLong g = new AtomicLong(0);
    @Deprecated
    public final AtomicLong h = new AtomicLong(0);
    @Deprecated
    public final AtomicLong i = new AtomicLong(0);
    @Deprecated
    final AtomicLong[] j = new AtomicLong[ThreadBiz.Reserved.ordinal()];
    @Deprecated
    final AtomicLong[] k = new AtomicLong[ThreadBiz.Reserved.ordinal()];
    @Deprecated
    public final AtomicLong[] l = new AtomicLong[ThreadBiz.Reserved.ordinal()];
    @Deprecated
    public final AtomicLong[] m = new AtomicLong[ThreadBiz.Reserved.ordinal()];

    public r(String str) {
        this.f22843a = str;
        int i = 0;
        while (true) {
            AtomicLong[] atomicLongArr = this.j;
            if (i < atomicLongArr.length) {
                atomicLongArr[i] = new AtomicLong(0L);
                this.k[i] = new AtomicLong(0L);
                this.m[i] = new AtomicLong(0L);
                this.l[i] = new AtomicLong(0L);
                i++;
            } else {
                return;
            }
        }
    }
}
