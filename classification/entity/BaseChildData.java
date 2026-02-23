package com.xunmeng.pinduoduo.classification.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseChildData extends TitleHeaderEntity {
    private static final long serialVersionUID = 2492949924965037000L;
    private transient String oprCate1Id;
    private transient String oprCate1Idx;
    private transient String oprCate2Id;
    private transient String oprCate2Idx;
    private transient String oprCate3Id;
    private transient String oprCate3Idx;

    public String toString() {
        return "BaseChildData{oprCate1Id='" + this.oprCate1Id + "', oprCate1Idx='" + this.oprCate1Idx + "', oprCate2Id='" + this.oprCate2Id + "', oprCate2Idx='" + this.oprCate2Idx + "', oprCate3Id='" + this.oprCate3Id + "', oprCate3Idx='" + this.oprCate3Idx + "'}";
    }

    public void setOprCate1Id(String str) {
        this.oprCate1Id = str;
    }

    public void setOprCate1Idx(String str) {
        this.oprCate1Idx = str;
    }

    public void setOprCate2Id(String str) {
        this.oprCate2Id = str;
    }

    public void setOprCate2Idx(String str) {
        this.oprCate2Idx = str;
    }

    public void setOprCate3Id(String str) {
        this.oprCate3Id = str;
    }

    public void setOprCate3Idx(String str) {
        this.oprCate3Idx = str;
    }

    public String getOprCate1Id() {
        return this.oprCate1Id;
    }

    public String getOprCate1Idx() {
        return this.oprCate1Idx;
    }

    public String getOprCate2Id() {
        return this.oprCate2Id;
    }

    public String getOprCate2Idx() {
        return this.oprCate2Idx;
    }

    public String getOprCate3Id() {
        return this.oprCate3Id;
    }

    public String getOprCate3Idx() {
        return this.oprCate3Idx;
    }
}
