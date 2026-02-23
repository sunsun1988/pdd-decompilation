package com.xunmeng.pinduoduo.social.new_moments.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.ci;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a extends ab {

    /* renamed from: a  reason: collision with root package name */
    public Moment f22316a;
    public UniversalDetailConDef b;
    private final boolean f = ci.an();
    private final boolean g = ci.ax();

    public a c(Moment moment) {
        this.f22316a = moment;
        if (this.f) {
            i();
        }
        return this;
    }

    public boolean d(boolean z) {
        if (this.g) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753a", "0");
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000753h\u0005\u0007%s", "0", Boolean.valueOf(z));
        return z;
    }

    public a e(UniversalDetailConDef universalDetailConDef) {
        this.b = universalDetailConDef;
        return this;
    }
}
