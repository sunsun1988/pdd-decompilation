package com.xunmeng.pinduoduo.pdddiinterface.network.a.b;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.pinduoduo.pdddiinterface.network.c {
    private final com.xunmeng.pinduoduo.pdddiinterface.network.c b;
    private long c;
    private long d;

    @Override // com.xunmeng.pinduoduo.pdddiinterface.network.c
    public void g(long j, long j2) {
        this.c = j;
        this.d = j2;
        com.xunmeng.pinduoduo.pdddiinterface.network.c cVar = this.b;
        if (cVar != null) {
            cVar.g(j, j2);
        }
    }

    public e(com.xunmeng.pinduoduo.pdddiinterface.network.c cVar) {
        this.b = cVar;
    }

    public long a() {
        return this.c;
    }
}
