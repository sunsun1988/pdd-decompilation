package com.xunmeng.pinduoduo.arch.config.internal.abexp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ABExpTrackModel implements Serializable {
    @SerializedName("op")
    private String op;
    @SerializedName("page_el_sn")
    private String pageElSn;
    @SerializedName("page_sn")
    private String pageSn;
    @SerializedName("sub_op")
    private String subOp;

    public String toString() {
        return "ABExpTrackModel{pageSn='" + this.pageSn + "', pageElSn='" + this.pageElSn + "', op='" + this.op + "', subOp='" + this.subOp + "'}";
    }

    public String getOp() {
        return this.op;
    }

    public String getPageElSn() {
        return this.pageElSn;
    }

    public String getPageSn() {
        return this.pageSn;
    }

    public String getSubOp() {
        return this.subOp;
    }

    public void setOp(String str) {
        this.op = str;
    }

    public void setPageElSn(String str) {
        this.pageElSn = str;
    }

    public void setPageSn(String str) {
        this.pageSn = str;
    }

    public void setSubOp(String str) {
        this.subOp = str;
    }
}
