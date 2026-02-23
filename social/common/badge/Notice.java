package com.xunmeng.pinduoduo.social.common.badge;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Notice extends ComHint {
    @SerializedName("broadcast_sn_list")
    private List<String> broadcastSnList;
    @SerializedName("timestamp")
    private long timestamp;

    private int hashCode(Object... objArr) {
        int q;
        if (objArr == null) {
            return 0;
        }
        int i = 1;
        for (Object obj : objArr) {
            int i2 = i * 31;
            if (obj == null) {
                q = 0;
            } else {
                q = l.q(obj);
            }
            i = i2 + q;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.user != null && this.user.equals(((Notice) obj).user);
    }

    public int hashCode() {
        return hashCode(Long.valueOf(this.timestamp), this.user);
    }

    public List<String> getBroadcastSnList() {
        List<String> list = this.broadcastSnList;
        if (list == null) {
            return new ArrayList(0);
        }
        return list;
    }

    public String toString() {
        return "Notice{, timestamp=" + this.timestamp + ", userBrief=" + this.user + '}';
    }

    public void setBroadcastSnList(List<String> list) {
        this.broadcastSnList = list;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public long getTimestamp() {
        return this.timestamp;
    }
}
