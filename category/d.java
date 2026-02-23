package com.xunmeng.pinduoduo.category;

import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public int b;
    public String c;
    public Integer f;
    public Integer g;
    public boolean h;
    private boolean m = false;

    /* renamed from: a  reason: collision with root package name */
    public long f8934a = 0;
    public long d = 0;
    public int e = 0;

    public void i(boolean z) {
        this.m = z;
        long currentTimeMillis = System.currentTimeMillis();
        this.f8934a = currentTimeMillis;
        PLog.logI("OperationProductsStateManager_j2v8", String.valueOf(currentTimeMillis), "0");
    }

    public Integer k() {
        if (this.f == null) {
            com.xunmeng.pinduoduo.category.e.c.c("category_req_action_type_is_null", "reqActionType is null");
            this.f = 6;
        }
        return this.f;
    }

    public boolean j() {
        return this.m;
    }

    public boolean l() {
        return this.h;
    }
}
