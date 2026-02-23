package com.xunmeng.pinduoduo.arch.vita.model;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ScanCompInfo implements Serializable {
    @SerializedName("comp_install_time")
    private long compInstallTime;
    @SerializedName("cpnt_id")
    public String componentId;
    @SerializedName("dir_name")
    public String dirName;
    @SerializedName("full_url")
    public String fullUrl;
    @SerializedName("dir_schemas")
    public List<String> schemas;
    @SerializedName("version")
    public String version;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScanCompInfo)) {
            return false;
        }
        ScanCompInfo scanCompInfo = (ScanCompInfo) obj;
        return q.a(this.componentId, scanCompInfo.componentId) && q.a(this.fullUrl, scanCompInfo.fullUrl) && q.a(this.dirName, scanCompInfo.dirName) && q.a(this.schemas, scanCompInfo.schemas) && q.a(this.version, scanCompInfo.version);
    }

    public String getVersion() {
        String str = this.version;
        if (str == null) {
            return "999.999.999";
        }
        return str;
    }

    public int hashCode() {
        String str = this.componentId;
        if (str != null) {
            return l.i(str);
        }
        return super.hashCode();
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.componentId) && !TextUtils.isEmpty(this.fullUrl) && !TextUtils.isEmpty(this.dirName)) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "ScanCompInfo{component_id='" + this.componentId + "'full_url='" + this.fullUrl + "'dir_name='" + this.dirName + "'dir_schemas='" + this.schemas + "'version='" + this.version + "'comp_install_time='" + this.compInstallTime + "'}";
    }

    public void setCompInstallTime(long j) {
        this.compInstallTime = j;
    }

    public long getCompInstallTime() {
        return this.compInstallTime;
    }
}
