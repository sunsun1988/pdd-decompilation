package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkuCarShop {
    @SerializedName("action_type")
    private int actionType;
    @SerializedName("send_type")
    private List<SendType> sendType;
    @SerializedName("store_title")
    private String storeTitle;
    @SerializedName("vas_template_id")
    private List<String> templateIds;
    @SerializedName("title")
    private String title;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class SendType implements Cloneable {
        @SerializedName("electronic_voucher")
        private int electronicVoucher;
        @SerializedName("show_shop")
        private int showShop;
        @SerializedName("status")
        private int status;
        @SerializedName("type")
        private String type;
        @SerializedName("type_with_price")
        private String typeWithPrice;

        /* renamed from: clone */
        public SendType m23clone() {
            try {
                return (SendType) super.clone();
            } catch (CloneNotSupportedException e) {
                Logger.logE("SkuCarShop", "clone(), e = " + e, "0");
                return null;
            }
        }

        public void setElectronicVoucher(int i) {
            this.electronicVoucher = i;
        }

        public void setShowShop(int i) {
            this.showShop = i;
        }

        public void setStatus(int i) {
            this.status = i;
        }

        public void setType(String str) {
            this.type = str;
        }

        public void setTypeWithPrice(String str) {
            this.typeWithPrice = str;
        }

        public int getElectronicVoucher() {
            return this.electronicVoucher;
        }

        public int getShowShop() {
            return this.showShop;
        }

        public int getStatus() {
            return this.status;
        }

        public String getType() {
            return this.type;
        }

        public String getTypeWithPrice() {
            return this.typeWithPrice;
        }
    }

    public void setActionType(int i) {
        this.actionType = i;
    }

    public void setSendType(List<SendType> list) {
        this.sendType = list;
    }

    public void setStoreTitle(String str) {
        this.storeTitle = str;
    }

    public void setTemplateIds(List<String> list) {
        this.templateIds = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getActionType() {
        return this.actionType;
    }

    public List<SendType> getSendType() {
        return this.sendType;
    }

    public String getStoreTitle() {
        return this.storeTitle;
    }

    public List<String> getTemplateIds() {
        return this.templateIds;
    }

    public String getTitle() {
        return this.title;
    }
}
