package com.xunmeng.pinduoduo.review.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PgcGoods {
    @SerializedName("type")

    /* renamed from: a  reason: collision with root package name */
    public int f19771a = 3;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    public GoodsData b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class PgcGoodsData {
        @SerializedName("goods_id")
        private String goodsId;
        @SerializedName("goods_name")
        private String goodsName;
        @SerializedName("hd_url")
        private String hdUrl;
        @SerializedName("jump_url")
        private String jumpUrl;
        @SerializedName("price")
        private String price;
        @SerializedName("sales_tip")
        private String salesTip;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PgcGoodsData)) {
                return false;
            }
            PgcGoodsData pgcGoodsData = (PgcGoodsData) obj;
            return TextUtils.equals(pgcGoodsData.getGoodsId(), this.goodsId) && TextUtils.equals(pgcGoodsData.getGoodsName(), getGoodsName());
        }

        public int hashCode() {
            int i;
            String str = this.goodsId;
            int i2 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.goodsName;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            }
            return i3 + i2;
        }

        public String getGoodsId() {
            return this.goodsId;
        }

        public String getGoodsName() {
            return this.goodsName;
        }

        public String getHdUrl() {
            return this.hdUrl;
        }

        public String getJumpUrl() {
            return this.jumpUrl;
        }

        public String getPrice() {
            return this.price;
        }

        public String getSalesTip() {
            return this.salesTip;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class GoodsData {
        @SerializedName("goods_list")
        private List<PgcGoodsData> goodsList;

        public List<PgcGoodsData> getGoodsList() {
            return this.goodsList;
        }
    }
}
