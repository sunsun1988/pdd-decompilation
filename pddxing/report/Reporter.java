package com.xunmeng.pinduoduo.pddxing.report;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class Reporter {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface Builder {
        Reporter build(int i);
    }

    public abstract void addFloat(String str, float f);

    public abstract void addLong(String str, long j);

    public abstract void addString(String str, String str2);

    public abstract void clear();

    protected abstract void uploadAll();

    public void upload() {
        if (AnalysisReport.isEnabled()) {
            uploadAll();
        }
    }
}
