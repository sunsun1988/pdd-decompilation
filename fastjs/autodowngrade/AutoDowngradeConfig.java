package com.xunmeng.pinduoduo.fastjs.autodowngrade;

import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AutoDowngradeConfig {
    public int crashCount;
    public int expireDay;
    public String extend;
    public int initFailCount;
    public int intervalTimeInSeconds;
    public int liveTimeInSeconds;
    public int maxStackLength;
    public String[] processNames;
    public String[] stacks;
    public boolean timeRefresh;
    public boolean versionRefresh;

    public String toString() {
        return "AutoDowngradeConfig{crashCount=" + this.crashCount + ", expireDay=" + this.expireDay + ", initFailCount=" + this.initFailCount + ", timeRefresh=" + this.timeRefresh + ", versionRefresh=" + this.versionRefresh + ", stacks=" + Arrays.toString(this.stacks) + ", extend='" + this.extend + "', maxStackLength=" + this.maxStackLength + '}';
    }
}
