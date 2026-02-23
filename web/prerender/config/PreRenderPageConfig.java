package com.xunmeng.pinduoduo.web.prerender.config;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PreRenderPageConfig implements Serializable {
    public String ab;
    public int id;
    public String monica;
    public String preRenderUrl;
    public RefreshConfig refreshConfig;
    public boolean refreshTemplate;
    public String[] supportUrls;
    public long version;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class RefreshConfig implements Serializable {
        public int mode;
        public int randomRegion;

        public String toString() {
            return "RefreshConfig{mode=" + this.mode + ", randomRegion=" + this.randomRegion + '}';
        }
    }

    public String toString() {
        return "PreRenderPageConfig{id=" + this.id + ", preRenderUrl='" + this.preRenderUrl + "', supportUrls=" + Arrays.toString(this.supportUrls) + ", ab='" + this.ab + "', monica='" + this.monica + "', version=" + this.version + ", refreshTemplate=" + this.refreshTemplate + ", refreshConfig=" + this.refreshConfig + '}';
    }
}
