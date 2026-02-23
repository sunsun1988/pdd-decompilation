package com.xunmeng.pinduoduo.chat.mallsdk.entity;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MiscMessageItem {
    private ChatGoodsCardTag cardTag;
    private String customerNumber;
    private String defaultGoodsPrice;
    private String goodsHdThumbUrl;
    private String goodsID;
    private String goodsName;
    private int goodsNumber;
    public String goodsPageFrom;
    private String goodsPrice;
    public GoodsServiceTag goodsServiceTag;
    private String goodsThumbUrl;
    private String goodsType;
    private String link_url;
    private String mallId;
    private String mallName;
    private int miscType;
    private long orderAmount;
    @SerializedName("order_brief_prompt")
    private String orderBriefPrompt;
    private String orderSequenceNo;
    private long order_time;
    private JsonObject param;
    private List<GoodsServiceEntity> serviceList;
    private int showSku;
    private String sideSalesTip;
    private String spec;
    private String status_desc = "未知";
    private String storeId;
    private String tagHint;
    private int tagHintType;
    private long ts;

    public List<GoodsServiceEntity> getServiceList() {
        if (this.serviceList == null) {
            this.serviceList = new ArrayList();
        }
        return this.serviceList;
    }

    public void setCardTag(ChatGoodsCardTag chatGoodsCardTag) {
        this.cardTag = chatGoodsCardTag;
    }

    public void setCustomerNumber(String str) {
        this.customerNumber = str;
    }

    public void setDefaultGoodsPrice(String str) {
        this.defaultGoodsPrice = str;
    }

    public void setGoodsHdThumbUrl(String str) {
        this.goodsHdThumbUrl = str;
    }

    public void setGoodsID(String str) {
        this.goodsID = str;
    }

    public void setGoodsName(String str) {
        this.goodsName = str;
    }

    public void setGoodsNumber(int i) {
        this.goodsNumber = i;
    }

    public void setGoodsPrice(String str) {
        this.goodsPrice = str;
    }

    public void setGoodsThumbUrl(String str) {
        this.goodsThumbUrl = str;
    }

    public void setGoodsType(String str) {
        this.goodsType = str;
    }

    public void setLink_url(String str) {
        this.link_url = str;
    }

    public void setMallId(String str) {
        this.mallId = str;
    }

    public void setMallName(String str) {
        this.mallName = str;
    }

    public void setMiscType(int i) {
        this.miscType = i;
    }

    public void setOrderAmount(long j) {
        this.orderAmount = j;
    }

    public void setOrderBriefPrompt(String str) {
        this.orderBriefPrompt = str;
    }

    public void setOrderSequenceNo(String str) {
        this.orderSequenceNo = str;
    }

    public void setOrder_time(long j) {
        this.order_time = j;
    }

    public void setParam(JsonObject jsonObject) {
        this.param = jsonObject;
    }

    public void setServiceList(List<GoodsServiceEntity> list) {
        this.serviceList = list;
    }

    public void setShowSku(int i) {
        this.showSku = i;
    }

    public void setSideSalesTip(String str) {
        this.sideSalesTip = str;
    }

    public void setSpec(String str) {
        this.spec = str;
    }

    public void setStatus_desc(String str) {
        this.status_desc = str;
    }

    public void setStoreId(String str) {
        this.storeId = str;
    }

    public void setTagHint(String str) {
        this.tagHint = str;
    }

    public void setTagHintType(int i) {
        this.tagHintType = i;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public ChatGoodsCardTag getCardTag() {
        return this.cardTag;
    }

    public String getCustomerNumber() {
        return this.customerNumber;
    }

    public String getDefaultGoodsPrice() {
        return this.defaultGoodsPrice;
    }

    public String getGoodsHdThumbUrl() {
        return this.goodsHdThumbUrl;
    }

    public String getGoodsID() {
        return this.goodsID;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public int getGoodsNumber() {
        return this.goodsNumber;
    }

    public String getGoodsPrice() {
        return this.goodsPrice;
    }

    public String getGoodsThumbUrl() {
        return this.goodsThumbUrl;
    }

    public String getGoodsType() {
        return this.goodsType;
    }

    public String getLink_url() {
        return this.link_url;
    }

    public String getMallId() {
        return this.mallId;
    }

    public String getMallName() {
        return this.mallName;
    }

    public int getMiscType() {
        return this.miscType;
    }

    public long getOrderAmount() {
        return this.orderAmount;
    }

    public String getOrderBriefPrompt() {
        return this.orderBriefPrompt;
    }

    public String getOrderSequenceNo() {
        return this.orderSequenceNo;
    }

    public long getOrder_time() {
        return this.order_time;
    }

    public JsonObject getParam() {
        return this.param;
    }

    public int getShowSku() {
        return this.showSku;
    }

    public String getSideSalesTip() {
        return this.sideSalesTip;
    }

    public String getSpec() {
        return this.spec;
    }

    public String getStatus_desc() {
        return this.status_desc;
    }

    public String getStoreId() {
        return this.storeId;
    }

    public String getTagHint() {
        return this.tagHint;
    }

    public int getTagHintType() {
        return this.tagHintType;
    }

    public long getTs() {
        return this.ts;
    }
}
