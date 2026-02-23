package com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.lego.bean;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatOrderItem {
    @SerializedName("after_sales_id")
    private String afterSalesId;
    private String goods_id;
    private String goods_name;
    private int goods_number;
    private long goods_price;
    private int group_fail_type;
    private String mall_id;
    private String mobile;
    @SerializedName("order_brief_prompt")
    public String orderBriefPrompt;
    @SerializedName("order_status_prompt")
    private String orderStatusPrompt;
    private long order_amount;
    private String order_sn;
    private int order_status;
    private long order_time;
    private int pay_status;
    private int rate_status;
    private int shipping_status;
    private String spec;
    private int status;
    private String thumb_url;
    private int after_sales_status = -1;
    private int lucky_status = -1;
    private int event_type = -1;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatOrderItem)) {
            return false;
        }
        String str = this.order_sn;
        String str2 = ((ChatOrderItem) obj).order_sn;
        if (str != null) {
            return l.R(str, str2);
        }
        return str2 == null;
    }

    public static String getNoOrderHint(String str) {
        if (l.R("refund_permit", str)) {
            return "当前暂无可退款订单";
        }
        if (l.R("buyback_permit", str)) {
            return "当前暂无可退货订单";
        }
        if (l.R("unshipping", str)) {
            return "当前暂无待发货订单";
        }
        return "当前暂无订单";
    }

    public int hashCode() {
        String str = this.order_sn;
        if (str != null) {
            return l.i(str);
        }
        return 0;
    }

    public void setAfterSalesId(String str) {
        this.afterSalesId = str;
    }

    public void setAfter_sales_status(int i) {
        this.after_sales_status = i;
    }

    public void setEvent_type(int i) {
        this.event_type = i;
    }

    public void setGoods_name(String str) {
        this.goods_name = str;
    }

    public void setGoods_number(int i) {
        this.goods_number = i;
    }

    public void setGoods_price(long j) {
        this.goods_price = j;
    }

    public void setMall_id(String str) {
        this.mall_id = str;
    }

    public void setMobile(String str) {
        this.mobile = str;
    }

    public void setOrderStatusPrompt(String str) {
        this.orderStatusPrompt = str;
    }

    public void setOrder_amount(long j) {
        this.order_amount = j;
    }

    public void setOrder_sn(String str) {
        this.order_sn = str;
    }

    public void setRate_status(int i) {
        this.rate_status = i;
    }

    public void setSpec(String str) {
        this.spec = str;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setThumb_url(String str) {
        this.thumb_url = str;
    }

    public String getAfterSalesId() {
        return this.afterSalesId;
    }

    public int getAfter_sales_status() {
        return this.after_sales_status;
    }

    public int getEvent_type() {
        return this.event_type;
    }

    public String getGoods_id() {
        return this.goods_id;
    }

    public String getGoods_name() {
        return this.goods_name;
    }

    public int getGoods_number() {
        return this.goods_number;
    }

    public long getGoods_price() {
        return this.goods_price;
    }

    public String getMall_id() {
        return this.mall_id;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getOrderStatusPrompt() {
        return this.orderStatusPrompt;
    }

    public long getOrder_amount() {
        return this.order_amount;
    }

    public String getOrder_sn() {
        return this.order_sn;
    }

    public long getOrder_time() {
        return this.order_time;
    }

    public int getRate_status() {
        return this.rate_status;
    }

    public String getSpec() {
        return this.spec;
    }

    public int getStatus() {
        return this.status;
    }

    public String getThumb_url() {
        return this.thumb_url;
    }
}
