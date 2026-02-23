package com.xunmeng.pinduoduo.goods.sku;

import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c implements com.xunmeng.pinduoduo.interfaces.c {
    private long defaultGoodsNumber = 1;
    private String defaultSkuId;
    private String groupOrderId;
    private Map<String, String> ocMap;

    public c(String str, Map<String, String> map) {
        this.groupOrderId = str;
        this.ocMap = map;
    }

    public c setDefaultGoodsNumber(long j) {
        this.defaultGoodsNumber = j;
        return this;
    }

    public c setDefaultSkuId(String str) {
        this.defaultSkuId = str;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public long getGoodsNumber() {
        return this.defaultGoodsNumber;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public String getGroupOrderId() {
        return this.groupOrderId;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public int getGroupRole() {
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public Map<String, String> getOcMap() {
        return this.ocMap;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public String getSkuId() {
        return this.defaultSkuId;
    }

    @Override // com.xunmeng.pinduoduo.interfaces.c
    public int getStatus() {
        return -1;
    }
}
