package com.xunmeng.pinduoduo.basiccomponent.pquic.task;

import com.xunmeng.pinduoduo.basiccomponent.pquic.PQUIC;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public HttpRequest f8843a;
    public PQUIC.a b;
    public boolean c;
    public b d = null;
    public com.xunmeng.pinduoduo.basiccomponent.pquic.report.c e;
    private long f;

    public c(long j, HttpRequest httpRequest, PQUIC.a aVar, com.xunmeng.pinduoduo.basiccomponent.pquic.report.c cVar) {
        this.c = false;
        this.f = j;
        this.f8843a = httpRequest;
        this.b = aVar;
        this.c = aVar instanceof PQUIC.b;
        this.e = cVar;
    }
}
