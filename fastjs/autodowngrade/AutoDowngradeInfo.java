package com.xunmeng.pinduoduo.fastjs.autodowngrade;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AutoDowngradeInfo {
    public String crashStack;
    public long crashTime;
    public boolean downgrade;
    public long downgradeTime;
    public int downgradeVersion;
    public int initFailCount;

    public String toString() {
        return "AutoDowngradeInfo{downgradeVersion=" + this.downgradeVersion + ", initFailCount=" + this.initFailCount + ", crashTime=" + this.crashTime + ", downgradeTime=" + this.downgradeTime + ", downgrade=" + this.downgrade + ", crashStack='" + this.crashStack + "'}";
    }
}
