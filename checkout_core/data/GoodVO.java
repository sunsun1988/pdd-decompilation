package com.xunmeng.pinduoduo.checkout_core.data;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.checkout_core.data.promotion.display.CanHiddenDisplayItem;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodVO {
    @SerializedName("activity_end_time")
    private long activityEndTime;
    @SerializedName("activity_id")
    private String activityId;
    @SerializedName("activity_type")
    private String activityType;
    @SerializedName("allowed_region")
    private List<String> allowedRegion;
    @SerializedName("cat_id")
    private String categoryId;
    @SerializedName("cat_id1")
    private String categoryId1;
    @SerializedName("cat_id2")
    private String categoryId2;
    @SerializedName("cat_id3")
    private String categoryId3;
    @SerializedName("cat_id4")
    private String categoryId4;
    @SerializedName("cost_province_codes")
    private String costProvinceCodes;
    @SerializedName("cost_template_id")
    private String costTemplateId;
    @SerializedName("activity_count_down_text")
    private String countDownText;
    @SerializedName("delivery_status")
    private int deliveryStatus;
    @SerializedName("event_type")
    private int eventType;
    @SerializedName("goods_amount")
    private long goodsAmount;
    @SerializedName("goods_amount_labels")
    private List<RichSpan> goodsAmountLabels;
    @SerializedName("goods_before_name_icon_height")
    private int goodsFrontIconHeight;
    @SerializedName("goods_before_name_icon")
    private String goodsFrontIconUrl;
    @SerializedName("goods_before_name_icon_width")
    private int goodsFrontIconWidth;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("goods_name")
    private String goodsName;
    @SerializedName("goods_number")
    private long goodsNumber;
    @SerializedName("goods_tip_vo")
    private d goodsTipsVO;
    @SerializedName("goods_type")
    private int goodsType;
    @SerializedName("goods_unit_labels")
    private RichSpan goodsUnitLabels;
    @SerializedName("has_promotion")
    private boolean hasPromotion;
    @SerializedName("huabei_status")
    private int huabeiStatus;
    @SerializedName("invoice_status")
    private int invoiceStatus;
    @SerializedName("is_customs")
    private boolean isCustoms;
    @SerializedName("is_on_sale")
    private boolean isOnSale;
    @SerializedName("is_spike")
    private boolean isSpike;
    @SerializedName("labels")
    private List<Object> labels;
    @SerializedName("limit_message")
    private String limitMsg;
    @SerializedName("limit_number")
    private int limitNum;
    @SerializedName("limit_status")
    private int limitStatus;
    @SerializedName("mall_id")
    private String mallId;
    @SerializedName("multi_choose_vo")
    private g multiChooseVo;
    @SerializedName("oversea_type")
    private String overseaType;
    @SerializedName("preview_share_url")
    private String previewShareUrl;
    @SerializedName("real_name_auth")
    private boolean realNameAuth;
    @SerializedName("show_count_down")
    private boolean showCountDown;
    @SerializedName("side_car_labels")
    private List<CanHiddenDisplayItem> sideCarLabels;
    @SerializedName("stock_background")
    private String stockBgUrl;
    @SerializedName("stock_content")
    private String stockContent;
    @SerializedName("stock_color")
    private String stockContentColor;
    @SerializedName("unit_price")
    private long unitPrice;
    @SerializedName("warehouse_id")
    private String warehouseId;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class RichSpan implements com.xunmeng.pinduoduo.sku_service.entity.i {
        @SerializedName("css_vo")
        private CssVO css;
        @SerializedName("display_type")
        private int displayType;
        @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
        private String iconUrl;
        private int marginTop = 0;
        @SerializedName("title")
        private String title;
        @SerializedName("type")
        private int type;

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconHeight() {
            CssVO cssVO = this.css;
            if (cssVO == null) {
                return 0;
            }
            return cssVO.getIconHeight();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getIconWidth() {
            CssVO cssVO = this.css;
            if (cssVO == null) {
                return 0;
            }
            return cssVO.getIconWidth();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public List<Integer> getMargins() {
            if (this.displayType == 1 && !TextUtils.isEmpty(this.iconUrl)) {
                return Arrays.asList(0, 0, 3, -2);
            }
            int i = this.displayType;
            if (i != 5 && i != 101) {
                return Arrays.asList(0, 0, 0, Integer.valueOf(-this.marginTop));
            }
            return Arrays.asList(0, 0, 3, Integer.valueOf(-this.marginTop));
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichColor() {
            CssVO cssVO = this.css;
            if (cssVO == null) {
                return null;
            }
            return cssVO.getFontColor();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichTxtSize() {
            CssVO cssVO = this.css;
            if (cssVO == null) {
                return 0;
            }
            return cssVO.getFontSize();
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getBold() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.g(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public Boolean getImgRound() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.h(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichBgColor() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.c(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichStyle() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.b(this);
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichVerticalOffset() {
            return com.xunmeng.pinduoduo.sku_service.entity.j.j(this);
        }

        public void setMarginTop(int i) {
            this.marginTop = i;
        }

        public CssVO getCss() {
            return this.css;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getIconString() {
            return this.iconUrl;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public String getRichTxt() {
            return this.title;
        }

        @Override // com.xunmeng.pinduoduo.sku_service.entity.i
        public int getRichType() {
            return this.displayType;
        }

        public String getTitle() {
            return this.title;
        }

        public int getType() {
            return this.type;
        }
    }

    public void setGoodsAmount(long j) {
        this.goodsAmount = j;
    }

    public void setGoodsAmountLabels(List<RichSpan> list) {
        this.goodsAmountLabels = list;
    }

    public void setGoodsNumber(long j) {
        this.goodsNumber = j;
    }

    public void setGoodsUnitLabels(RichSpan richSpan) {
        this.goodsUnitLabels = richSpan;
    }

    public void setIsOnSale(boolean z) {
        this.isOnSale = z;
    }

    public void setPreviewShareUrl(String str) {
        this.previewShareUrl = str;
    }

    public void setStockBgUrl(String str) {
        this.stockBgUrl = str;
    }

    public void setStockContent(String str) {
        this.stockContent = str;
    }

    public void setUnitPrice(long j) {
        this.unitPrice = j;
    }

    public long getActivityEndTime() {
        return this.activityEndTime;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getActivityType() {
        return this.activityType;
    }

    public List<String> getAllowedRegion() {
        return this.allowedRegion;
    }

    public String getCategoryId() {
        return this.categoryId;
    }

    public String getCategoryId1() {
        return this.categoryId1;
    }

    public String getCategoryId2() {
        return this.categoryId2;
    }

    public String getCategoryId3() {
        return this.categoryId3;
    }

    public String getCategoryId4() {
        return this.categoryId4;
    }

    public String getCostProvinceCodes() {
        return this.costProvinceCodes;
    }

    public String getCostTemplateId() {
        return this.costTemplateId;
    }

    public String getCountDownText() {
        return this.countDownText;
    }

    public int getDeliveryStatus() {
        return this.deliveryStatus;
    }

    public int getEventType() {
        return this.eventType;
    }

    public long getGoodsAmount() {
        return this.goodsAmount;
    }

    public List<RichSpan> getGoodsAmountLabels() {
        return this.goodsAmountLabels;
    }

    public int getGoodsFrontIconHeight() {
        return this.goodsFrontIconHeight;
    }

    public String getGoodsFrontIconUrl() {
        return this.goodsFrontIconUrl;
    }

    public int getGoodsFrontIconWidth() {
        return this.goodsFrontIconWidth;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public String getGoodsName() {
        return this.goodsName;
    }

    public long getGoodsNumber() {
        return this.goodsNumber;
    }

    public d getGoodsTipsVO() {
        return this.goodsTipsVO;
    }

    public int getGoodsType() {
        return this.goodsType;
    }

    public RichSpan getGoodsUnitLabels() {
        return this.goodsUnitLabels;
    }

    public int getHuabeiStatus() {
        return this.huabeiStatus;
    }

    public int getInvoiceStatus() {
        return this.invoiceStatus;
    }

    public boolean getIsOnSale() {
        return this.isOnSale;
    }

    public List<Object> getLabels() {
        return this.labels;
    }

    public String getLimitMsg() {
        return this.limitMsg;
    }

    public int getLimitNum() {
        return this.limitNum;
    }

    public int getLimitStatus() {
        return this.limitStatus;
    }

    public String getMallId() {
        return this.mallId;
    }

    public g getMultiChooseVo() {
        return this.multiChooseVo;
    }

    public String getOverseaType() {
        return this.overseaType;
    }

    public String getPreviewShareUrl() {
        return this.previewShareUrl;
    }

    public List<CanHiddenDisplayItem> getSideCarLabels() {
        return this.sideCarLabels;
    }

    public String getStockBgUrl() {
        return this.stockBgUrl;
    }

    public String getStockContent() {
        return this.stockContent;
    }

    public String getStockContentColor() {
        return this.stockContentColor;
    }

    public long getUnitPrice() {
        return this.unitPrice;
    }

    public String getWarehouseId() {
        return this.warehouseId;
    }

    public boolean isCustoms() {
        return this.isCustoms;
    }

    public boolean isHasPromotion() {
        return this.hasPromotion;
    }

    public boolean isRealNameAuth() {
        return this.realNameAuth;
    }

    public boolean isShowCountDown() {
        return this.showCountDown;
    }

    public boolean isSpike() {
        return this.isSpike;
    }
}
