package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Since;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsResponse extends GoodsEntity {
    @SerializedName("abnormal_search_url")
    private String abnormalSearchUrl;
    private ActivityIntegrationResDto activityIntegrationResponse;
    @SerializedName("bottom_rec_app_name")
    private String bottomRecAppName;
    @SerializedName("brand_icon")
    private d brandIcon;
    @SerializedName("decoration")
    private List<GoodsDecoration> decoration;
    private transient List<com.xunmeng.pinduoduo.goods.share.r> decorationBrowserList;
    @SerializedName("goods_property")
    private JsonElement goodsProperty;
    @SerializedName("hide_mall")
    private int hideMall;
    private transient List<PropertyItem> parseGoodsPropertyData;
    private transient List<SkuProperty> parseSkuPropertyData;
    private PriceIntegrationResDto priceResponse;
    @SerializedName("prompt_explain")
    private String promptExplain;
    private IntegrationRenderResponse renderResponse;
    @SerializedName("show_rec")
    private int showRec;
    @SerializedName("show_rec_title")
    private int showRecTitle;
    @SerializedName("sku_property")
    private JsonElement skuProperty;
    @SerializedName("status")
    @Since(5.0d)
    private int status;
    @SerializedName("status_explain")
    @Since(5.0d)
    private String statusExplain;
    @SerializedName("status_icon")
    @Since(5.0d)
    private Integer statusIcon;
    @SerializedName("bottom_notice")
    private BottomNotice userNoticeDynamic;
    @SerializedName("call_waist_rec_extra_params")
    private JsonElement waistRecExtraParams;

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getBeforeRemindSeconds() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto == null) {
            return super.getBeforeRemindSeconds();
        }
        SpikeDynamic spikeDynamic = activityIntegrationResDto.getSpikeDynamic();
        if (spikeDynamic == null) {
            return super.getBeforeRemindSeconds();
        }
        return spikeDynamic.getBeforeRemindSeconds();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getBrowserPricePrefix() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getBrowserPricePrefix();
        }
        return super.getBrowserPricePrefix();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public int getBrowserPriceStyle() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getBrowserPriceStyle();
        }
        return super.getBrowserPriceStyle();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getBrowserPriceSuffix() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getBrowserPriceSuffix();
        }
        return super.getBrowserPriceSuffix();
    }

    public List<GoodsNameIconTag> getChannelIcon() {
        GoodsUIResponse uiResponse;
        TitleSection titleSection;
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse == null || (uiResponse = integrationRenderResponse.getUiResponse()) == null || (titleSection = uiResponse.getTitleSection()) == null) {
            return null;
        }
        return CollectionUtils.removeDuplicate(titleSection.getChannelIconBef());
    }

    public List<com.xunmeng.pinduoduo.goods.share.r> getDecorationBrowserList() {
        if (this.decorationBrowserList == null) {
            this.decorationBrowserList = Collections.emptyList();
        }
        return this.decorationBrowserList;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getDetailToOrderUrl() {
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse != null) {
            return integrationRenderResponse.getDestinationUrl();
        }
        return super.getDetailToOrderUrl();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public GoodsEntity.GoodsActivity getGoodsActivity() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto == null) {
            return null;
        }
        return activityIntegrationResDto.getActivity();
    }

    public List<PropertyItem> getGoodsProperty() {
        JsonElement jsonElement = this.goodsProperty;
        if (jsonElement != null && this.parseGoodsPropertyData == null) {
            this.parseGoodsPropertyData = com.xunmeng.pinduoduo.goods.util.c.b(jsonElement, PropertyItem.class);
        }
        return this.parseGoodsPropertyData;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getLinePrice() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getLinePrice();
        }
        return super.getLinePrice();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getLucky_end_time() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto != null) {
            return activityIntegrationResDto.getLuckyEndTime();
        }
        return super.getLucky_end_time();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getLucky_id() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto != null) {
            return activityIntegrationResDto.getLuckyId();
        }
        return super.getLucky_id();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getLucky_start_time() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto != null) {
            return activityIntegrationResDto.getLuckyStartTime();
        }
        return super.getLucky_start_time();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public int getLucky_status() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto != null) {
            return activityIntegrationResDto.getLuckyStatus();
        }
        return super.getLucky_status();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMarket_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMarketPrice();
        }
        return super.getMarket_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMax_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMaxGroupPrice();
        }
        return super.getMax_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMax_normal_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMaxNormalPrice();
        }
        return super.getMax_normal_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMax_on_sale_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMaxOnSaleGroupPrice();
        }
        return super.getMax_on_sale_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMax_on_sale_normal_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMaxOnSaleNormalPrice();
        }
        return super.getMax_on_sale_normal_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMin_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMinGroupPrice();
        }
        return super.getMin_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMin_normal_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMinNormalPrice();
        }
        return super.getMin_normal_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMin_on_sale_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMinOnSaleGroupPrice();
        }
        return super.getMin_on_sale_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getMin_on_sale_normal_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getMinOnSaleNormalPrice();
        }
        return super.getMin_on_sale_normal_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public GoodsEntity.MTBZ getMtbz() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto != null) {
            return activityIntegrationResDto.getMtbz();
        }
        return super.getMtbz();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getOld_max_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getOldMaxGroupPrice();
        }
        return super.getOld_max_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getOld_max_on_sale_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getOldMaxOnSaleGroupPrice();
        }
        return super.getOld_max_on_sale_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getOld_min_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getOldMinGroupPrice();
        }
        return super.getOld_min_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getOld_min_on_sale_group_price() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getOldMinOnSaleGroupPrice();
        }
        return super.getOld_min_on_sale_group_price();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getPricePrefix() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            String pricePrefix = priceIntegrationResDto.getPricePrefix();
            if (pricePrefix == null) {
                return com.pushsdk.a.d;
            }
            return pricePrefix;
        }
        return super.getPricePrefix();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public int getPriceStyle() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getPriceStyle();
        }
        return super.getPriceStyle();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String getPriceSuffix() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            String priceSuffix = priceIntegrationResDto.getPriceSuffix();
            if (priceSuffix == null) {
                return com.pushsdk.a.d;
            }
            return priceSuffix;
        }
        return super.getPriceSuffix();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getServer_time() {
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse != null) {
            Long serverTime = integrationRenderResponse.getServerTime();
            if (serverTime != null) {
                return com.xunmeng.pinduoduo.aop_defensor.p.c(serverTime);
            }
            return com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public List<GoodsEntity.ServicePromise> getService_promise() {
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse == null) {
            return Collections.emptyList();
        }
        return integrationRenderResponse.getServicePromiseList();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public List<SkuEntity> getSku() {
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse == null) {
            return null;
        }
        return integrationRenderResponse.getSkuList();
    }

    public List<SkuProperty> getSkuProperty() {
        JsonElement jsonElement;
        if (this.parseSkuPropertyData == null && (jsonElement = this.skuProperty) != null) {
            this.parseSkuPropertyData = com.xunmeng.pinduoduo.goods.util.c.b(jsonElement, SkuProperty.class);
        }
        return this.parseSkuPropertyData;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public int getSpikeNotify() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto == null) {
            return super.getSpikeNotify();
        }
        SpikeDynamic spikeDynamic = activityIntegrationResDto.getSpikeDynamic();
        if (spikeDynamic == null) {
            return super.getSpikeNotify();
        }
        return spikeDynamic.getSpikeNotify();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public GoodsEntity.SpikeGroupEntity getSpike_group() {
        ActivityIntegrationResDto activityIntegrationResDto = this.activityIntegrationResponse;
        if (activityIntegrationResDto == null) {
            return super.getSpike_group();
        }
        SpikeDynamic spikeDynamic = activityIntegrationResDto.getSpikeDynamic();
        if (spikeDynamic == null) {
            return super.getSpike_group();
        }
        return spikeDynamic.getSpike_group();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getUnSelectSavePrice() {
        IntegrationRenderResponse integrationRenderResponse = this.renderResponse;
        if (integrationRenderResponse != null) {
            return integrationRenderResponse.getUnSelectSavePrice();
        }
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getUnselectMaxGroupPrice() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getUnselectMaxGroupPrice();
        }
        return super.getUnselectMaxGroupPrice();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getUnselectMaxNormalPrice() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getUnselectMaxNormalPrice();
        }
        return super.getUnselectMaxNormalPrice();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getUnselectMinGroupPrice() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getUnselectMinGroupPrice();
        }
        return super.getUnselectMinGroupPrice();
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public long getUnselectMinNormalPrice() {
        PriceIntegrationResDto priceIntegrationResDto = this.priceResponse;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getUnselectMinNormalPrice();
        }
        return super.getUnselectMinNormalPrice();
    }

    public void setRenderResponse(IntegrationRenderResponse integrationRenderResponse) {
        this.renderResponse = integrationRenderResponse;
        if (integrationRenderResponse != null) {
            this.priceResponse = integrationRenderResponse.getPriceIntegrationResDto();
            this.activityIntegrationResponse = integrationRenderResponse.getActivityIntegrationResDto();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public String toString() {
        return "GoodsResponse{goods_id=" + getGoods_id() + ",goods_name=" + getGoods_name() + '}';
    }

    public GoodsNameIconTag getFirstChannelIcon() {
        List<GoodsNameIconTag> channelIcon = getChannelIcon();
        if (channelIcon != null && !channelIcon.isEmpty()) {
            return (GoodsNameIconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(channelIcon, 0);
        }
        return null;
    }

    public void setAbnormalSearchUrl(String str) {
        this.abnormalSearchUrl = str;
    }

    public void setDecoration(List<GoodsDecoration> list) {
        this.decoration = list;
    }

    public void setDecorationBrowserList(List<com.xunmeng.pinduoduo.goods.share.r> list) {
        this.decorationBrowserList = list;
    }

    public void setHideMall(int i) {
        this.hideMall = i;
    }

    public void setPromptExplain(String str) {
        this.promptExplain = str;
    }

    public void setShowRec(int i) {
        this.showRec = i;
    }

    public void setShowRecTitle(int i) {
        this.showRecTitle = i;
    }

    public void setStatus(int i) {
        this.status = i;
    }

    public void setStatusExplain(String str) {
        this.statusExplain = str;
    }

    public void setStatusIcon(Integer num) {
        this.statusIcon = num;
    }

    public String getAbnormalSearchUrl() {
        return this.abnormalSearchUrl;
    }

    public String getBottomRecAppName() {
        return this.bottomRecAppName;
    }

    public d getBrandIcon() {
        return this.brandIcon;
    }

    public List<GoodsDecoration> getDecoration() {
        return this.decoration;
    }

    public JsonElement getGoodsPropertyOriginData() {
        return this.goodsProperty;
    }

    public int getHideMall() {
        return this.hideMall;
    }

    public String getPromptExplain() {
        return this.promptExplain;
    }

    public IntegrationRenderResponse getRenderResponse() {
        return this.renderResponse;
    }

    public int getShowRec() {
        return this.showRec;
    }

    public int getShowRecTitle() {
        return this.showRecTitle;
    }

    public JsonElement getSkuPropertyOriginData() {
        return this.skuProperty;
    }

    public int getStatus() {
        return this.status;
    }

    public String getStatusExplain() {
        return this.statusExplain;
    }

    public Integer getStatusIcon() {
        return this.statusIcon;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity
    public BottomNotice getUserNoticeDynamic() {
        return this.userNoticeDynamic;
    }

    public JsonElement getWaistRecExtraParams() {
        return this.waistRecExtraParams;
    }
}
