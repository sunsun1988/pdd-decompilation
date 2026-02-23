package com.xunmeng.pinduoduo.web_auto_recovery;

import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ANRBean implements Serializable {
    public List<ANRInfo> infoList;
    public boolean preRenderDowngrade;
    public long preRenderDowngradeTime;
    public int preRenderDowngradeVersion;
    public boolean x5Downgrade;
    public long x5DowngradeTime;
    public int x5DowngradeVersion;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class ANRInfo implements Serializable {
        public String anrStack;
        public long anrTime;
        public int versionCode;

        public String toString() {
            return "ANRInfo{anrStack='" + this.anrStack + "', anrTime=" + this.anrTime + ", versionCode=" + this.versionCode + '}';
        }
    }

    public String toString() {
        return "ANRBean{infoList=" + this.infoList + ", x5Downgrade=" + this.x5Downgrade + ", x5DowngradeTime=" + this.x5DowngradeTime + ", x5DowngradeVersion=" + this.x5DowngradeVersion + ", preRenderDowngrade=" + this.preRenderDowngrade + ", preRenderDowngradeVersion=" + this.preRenderDowngradeVersion + ", preRenderDowngradeTime=" + this.preRenderDowngradeTime + '}';
    }
}
