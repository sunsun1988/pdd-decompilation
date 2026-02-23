package com.xunmeng.pinduoduo.effect.e_component.report;

import android.util.SparseArray;
import com.pushsdk.a;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.effect_core_api.foundation.d;
import com.xunmeng.pinduoduo.effect.e_component.a.b;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportGroupId;
import com.xunmeng.pinduoduo.effect.e_component.thread.THREAD_TYPE;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class BasicReportStage implements ReportStage, ReportStageOwner, Serializable {
    private static final String TAG = b.a("BasicReportStage");
    private final long groupId;
    private SparseArray<Object> mKeyedTags;
    private final boolean reportAuto;
    private final transient ReportStageOwnerSupport reportStageOwnerSupport;
    private final transient ReportStageSupport reportStageSupport;
    private final transient AtomicInteger reportTimes;

    public BasicReportStage(long j) {
        this(j, null, true);
    }

    public BasicReportStage() {
        this(-1L, null, true);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BasicReportStage(com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            r1 = -1
            r3.<init>(r1, r4, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage.<init>(com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner):void");
    }

    protected void finalize() throws Throwable {
        if (this.reportAuto) {
            reportFirstTime(true);
        }
        super.finalize();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, Float> getChildrenReportFloats() {
        return this.reportStageSupport.getChildrenReportFloats();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, String> getChildrenReportStrings() {
        return this.reportStageSupport.getChildrenReportStrings();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, String> getChildrenReportTags() {
        return this.reportStageSupport.getChildrenReportTags();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, Float> getReportFloats() {
        return this.reportStageSupport.getReportFloats();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, Float> getReportOwnerFloats() {
        return this.reportStageOwnerSupport.getReportOwnerFloats();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, String> getReportOwnerStrings() {
        return this.reportStageOwnerSupport.getReportOwnerStrings();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStageOwner
    public Map<String, String> getReportOwnerTags() {
        return this.reportStageOwnerSupport.getReportOwnerTags();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, String> getReportStrings() {
        return this.reportStageSupport.getReportStrings();
    }

    @Override // com.xunmeng.pinduoduo.effect.e_component.report.ReportStage
    public Map<String, String> getReportTags() {
        return this.reportStageSupport.getReportTags();
    }

    public Object getTag(int i) {
        SparseArray<Object> sparseArray = this.mKeyedTags;
        if (sparseArray != null) {
            return sparseArray.get(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$report$0$BasicReportStage(boolean z) {
        Map<String, String> reportTags;
        Map<String, String> reportStrings;
        Map<String, Float> reportFloats;
        String[] split;
        String[] split2;
        try {
            if (z) {
                reportTags = getReportOwnerTags();
            } else {
                reportTags = getReportTags();
            }
            Map<String, String> a2 = ReportStageOwnerSupport.a(reportTags, getChildrenReportTags());
            String configuration = Configuration.getInstance().getConfiguration("effect_reporter.report_stage_ab_" + this.groupId, a.d);
            if (configuration != null && configuration.length() > 0) {
                HashMap hashMap = new HashMap();
                for (String str : configuration.split(",")) {
                    hashMap.put(str, String.valueOf(d.a().AB().a(str, false)));
                }
                if (!hashMap.isEmpty()) {
                    hashMap.putAll(a2);
                    a2 = hashMap;
                }
            }
            String configuration2 = Configuration.getInstance().getConfiguration("effect_reporter.report_stage_exp_" + this.groupId, a.d);
            if (configuration2 != null && configuration2.length() > 0) {
                HashMap hashMap2 = new HashMap();
                for (String str2 : configuration2.split(",")) {
                    hashMap2.put(str2, String.valueOf(d.a().REMOTE_CONFIG().a(str2, a.d)));
                }
                if (!hashMap2.isEmpty()) {
                    hashMap2.putAll(a2);
                    a2 = hashMap2;
                }
            }
            if (z) {
                reportStrings = getReportOwnerStrings();
            } else {
                reportStrings = getReportStrings();
            }
            Map<String, String> a3 = ReportStageOwnerSupport.a(reportStrings, getChildrenReportStrings());
            if (z) {
                reportFloats = getReportOwnerFloats();
            } else {
                reportFloats = getReportFloats();
            }
            ITracker.PMMReport().customReport(new c.a().q(this.groupId).l(a2).n(a3).p(ReportStageOwnerSupport.a(reportFloats, getChildrenReportFloats())).v());
        } catch (Exception e) {
            String str3 = TAG;
            Logger.e(str3, e);
            com.xunmeng.pinduoduo.effect.e_component.c.a.e().f(e, str3);
        }
    }

    public final void report(final boolean z) {
        this.reportTimes.incrementAndGet();
        com.xunmeng.pinduoduo.effect.e_component.c.a.j(new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.effect.e_component.report.BasicReportStage$$Lambda$0

            /* renamed from: a  reason: collision with root package name */
            private final BasicReportStage f14408a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14408a.lambda$report$0$BasicReportStage(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14408a = this;
                this.b = z;
            }
        }, "BasicReportStage#report", THREAD_TYPE.IO);
    }

    public final void reportFirstTime(boolean z) {
        if (this.reportTimes.get() == 0) {
            report(z);
        }
    }

    public void setTag(int i, Object obj) {
        if (this.mKeyedTags == null) {
            this.mKeyedTags = new SparseArray<>(2);
        }
        this.mKeyedTags.put(i, obj);
    }

    public BasicReportStage(long j, ReportStageOwner reportStageOwner, boolean z) {
        this.reportStageSupport = new ReportStageSupport(this);
        this.reportTimes = new AtomicInteger();
        if (j < 0) {
            ReportGroupId reportGroupId = (ReportGroupId) getClass().getAnnotation(ReportGroupId.class);
            if (reportGroupId == null) {
                j = 70056;
            } else {
                j = reportGroupId.value();
            }
        }
        this.groupId = j;
        this.reportAuto = z;
        this.reportStageOwnerSupport = new ReportStageOwnerSupport(this, reportStageOwner);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String keyPrefix() {
        return null;
    }
}
