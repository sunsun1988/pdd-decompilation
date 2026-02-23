package com.xunmeng.pinduoduo.timeline.work;

import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public WorkSpec f25072a;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        private Class<? extends Worker> c;
        private String d;
        private long e;

        public n b() {
            WorkSpec workSpec = new WorkSpec();
            workSpec.id = StringUtil.get32UUID();
            workSpec.input = this.d;
            workSpec.state = 1;
            workSpec.initialDelay = this.e;
            workSpec.workerName = this.c.getName();
            workSpec.scheduleRequestedAt = p.c(TimeStamp.getRealLocalTime());
            return new n(workSpec);
        }

        public a(Class<? extends Worker> cls) {
            this.c = cls;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }
    }

    public String b() {
        return this.f25072a.id;
    }

    private n(WorkSpec workSpec) {
        this.f25072a = workSpec;
    }
}
