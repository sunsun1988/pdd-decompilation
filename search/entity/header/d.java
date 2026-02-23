package com.xunmeng.pinduoduo.search.entity.header;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends SearchDirectMallEntity {
    @SerializedName("room_id")

    /* renamed from: a  reason: collision with root package name */
    private String f20128a;
    @SerializedName("anchor_id")
    private String b;
    @SerializedName("live_status")
    private int c;

    @Override // com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity, com.xunmeng.pinduoduo.search.common_mall.a
    public String getAnchorId() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity, com.xunmeng.pinduoduo.search.common_mall.a
    public int getLiveStatus() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.search.entity.header.SearchDirectMallEntity, com.xunmeng.pinduoduo.search.common_mall.a
    public String getRoomId() {
        return this.f20128a;
    }
}
