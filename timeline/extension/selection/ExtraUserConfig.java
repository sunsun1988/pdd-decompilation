package com.xunmeng.pinduoduo.timeline.extension.selection;

import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ExtraUserConfig implements Serializable {
    private String scid;
    private boolean unable;
    private String unableReason;

    public int hashCode() {
        return q.c(this.scid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraUserConfig)) {
            return false;
        }
        return q.a(this.scid, ((ExtraUserConfig) obj).scid);
    }

    public ExtraUserConfig(String str) {
        this.scid = str;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setUnable(boolean z) {
        this.unable = z;
    }

    public void setUnableReason(String str) {
        this.unableReason = str;
    }

    public String getScid() {
        return this.scid;
    }

    public String getUnableReason() {
        return this.unableReason;
    }

    public boolean isUnable() {
        return this.unable;
    }
}
