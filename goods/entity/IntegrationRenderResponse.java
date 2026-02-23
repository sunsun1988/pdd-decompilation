package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.comment.GoodsCommentResponseWrapper;
import com.xunmeng.pinduoduo.goods.entity.mall.GoodsMallResponseWrapper;
import com.xunmeng.pinduoduo.goods.entity.section.sub.SubSection;
import com.xunmeng.pinduoduo.popup.template.app.activity.ActivityPopupDataEntity;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class IntegrationRenderResponse {
    public static com.android.efix.a efixTag;
    @SerializedName("activity_collection")
    private ActivityIntegrationResDto activityIntegrationResDto;
    @SerializedName("bottom_section_list")
    private List<com.xunmeng.pinduoduo.goods.entity.section.a.b> bottomSectionList;
    @SerializedName("control")
    private GoodsControl control;
    @SerializedName("destination_type")
    private int destinationType;
    @SerializedName("destination_url")
    private String destinationUrl;
    @SerializedName("goods")
    private GoodsResponse goods;
    @SerializedName("mall_entrance")
    private GoodsMallResponseWrapper mall;
    @SerializedName("message")
    private List<GoodsMessageDto> message;
    @SerializedName("neighbor_group")
    private NeighborGroup neighborGroup;
    private transient List<GoodsEntity.ServicePromise> parsePromiseServiceData;
    private transient GoodsEntity.a parseVipPromiseServiceData;
    @SerializedName(ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP)
    private List<GoodsPopupDto> popup;
    @SerializedName("pre_render_url")
    private String preRenderUrl;
    @SerializedName("price")
    private PriceIntegrationResDto priceIntegrationResDto;
    @SerializedName("redirect_url")
    private String redirectUrl;
    @SerializedName("review")
    private GoodsCommentResponseWrapper review;
    @SerializedName("secondary_api")
    private g secondaryApi;
    @SerializedName("section_list")
    private List<GoodsDynamicSection> sectionList;
    @SerializedName("server_time")
    private Long serverTime;
    @SerializedName("service_promise_expand")
    private JsonElement servicePromiseExpand;
    @SerializedName("service_promise")
    private JsonElement servicePromiseList;
    @SerializedName("sku_cross")
    private com.xunmeng.pinduoduo.sku_service.entity.c skuCrossEntity;
    @SerializedName("sku")
    private List<SkuEntity> skuList;
    @SerializedName("sub_sections")
    private SubSection subSection;
    @SerializedName("transmission")
    private GoodsTransmission transmission;
    @SerializedName("ui")
    private GoodsUIResponse uiResponse;
    @SerializedName("vip_service_promise")
    private JsonElement vipServicePromise;

    public List<GoodsEntity.ServicePromise> getServicePromiseList() {
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7365);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.parsePromiseServiceData == null && (jsonElement = this.servicePromiseList) != null) {
            this.parsePromiseServiceData = com.xunmeng.pinduoduo.goods.util.c.b(jsonElement, GoodsEntity.ServicePromise.class);
        }
        return this.parsePromiseServiceData;
    }

    public long getUnSelectSavePrice() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7386);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        PriceIntegrationResDto priceIntegrationResDto = this.priceIntegrationResDto;
        if (priceIntegrationResDto != null) {
            return priceIntegrationResDto.getUnSelectNormalSavePrice();
        }
        return 0L;
    }

    public GoodsEntity.a getVipServicePromise() {
        JsonElement jsonElement;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7372);
        if (c.f1422a) {
            return (GoodsEntity.a) c.b;
        }
        if (this.parseVipPromiseServiceData == null && (jsonElement = this.vipServicePromise) != null) {
            this.parseVipPromiseServiceData = (GoodsEntity.a) JSONFormatUtils.fromJson(jsonElement, GoodsEntity.a.class);
        }
        return this.parseVipPromiseServiceData;
    }

    public void onParse() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7375).f1422a) {
            return;
        }
        GoodsResponse goods = getGoods();
        if (goods != null) {
            goods.setRenderResponse(this);
        }
        GoodsUIResponse uiResponse = getUiResponse();
        if (uiResponse != null) {
            uiResponse.parseEntity();
        }
        getReview();
        List<GoodsMessageDto> list = this.message;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                GoodsMessageDto goodsMessageDto = (GoodsMessageDto) V.next();
                if (goodsMessageDto != null) {
                    goodsMessageDto.onParse();
                }
            }
        }
        List<GoodsPopupDto> list2 = this.popup;
        if (list2 != null) {
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
            while (V2.hasNext()) {
                GoodsPopupDto goodsPopupDto = (GoodsPopupDto) V2.next();
                if (goodsPopupDto != null) {
                    goodsPopupDto.onParse();
                }
            }
        }
    }

    public void setActivityIntegrationResDto(ActivityIntegrationResDto activityIntegrationResDto) {
        this.activityIntegrationResDto = activityIntegrationResDto;
    }

    public void setControl(GoodsControl goodsControl) {
        this.control = goodsControl;
    }

    public void setDestinationType(int i) {
        this.destinationType = i;
    }

    public void setDestinationUrl(String str) {
        this.destinationUrl = str;
    }

    public void setGoods(GoodsResponse goodsResponse) {
        this.goods = goodsResponse;
    }

    public void setMall(GoodsMallResponseWrapper goodsMallResponseWrapper) {
        this.mall = goodsMallResponseWrapper;
    }

    public void setMessage(List<GoodsMessageDto> list) {
        this.message = list;
    }

    public void setNeighborGroup(NeighborGroup neighborGroup) {
        this.neighborGroup = neighborGroup;
    }

    public void setPopup(List<GoodsPopupDto> list) {
        this.popup = list;
    }

    public void setPreRenderUrl(String str) {
        this.preRenderUrl = str;
    }

    public void setPriceIntegrationResDto(PriceIntegrationResDto priceIntegrationResDto) {
        this.priceIntegrationResDto = priceIntegrationResDto;
    }

    public void setRedirectUrl(String str) {
        this.redirectUrl = str;
    }

    public void setReview(GoodsCommentResponseWrapper goodsCommentResponseWrapper) {
        this.review = goodsCommentResponseWrapper;
    }

    public void setSectionList(List<GoodsDynamicSection> list) {
        this.sectionList = list;
    }

    public void setServerTime(Long l) {
        this.serverTime = l;
    }

    public void setSkuList(List<SkuEntity> list) {
        this.skuList = list;
    }

    public void setTransmission(GoodsTransmission goodsTransmission) {
        this.transmission = goodsTransmission;
    }

    public void setUiResponse(GoodsUIResponse goodsUIResponse) {
        this.uiResponse = goodsUIResponse;
    }

    public ActivityIntegrationResDto getActivityIntegrationResDto() {
        return this.activityIntegrationResDto;
    }

    public List<com.xunmeng.pinduoduo.goods.entity.section.a.b> getBottomSectionList() {
        return this.bottomSectionList;
    }

    public GoodsControl getControl() {
        return this.control;
    }

    public int getDestinationType() {
        return this.destinationType;
    }

    public String getDestinationUrl() {
        return this.destinationUrl;
    }

    public GoodsResponse getGoods() {
        return this.goods;
    }

    public GoodsMallResponseWrapper getMall() {
        return this.mall;
    }

    public List<GoodsMessageDto> getMessage() {
        return this.message;
    }

    public NeighborGroup getNeighborGroup() {
        return this.neighborGroup;
    }

    public JsonElement getOriginServiceData() {
        return this.servicePromiseList;
    }

    public JsonElement getOriginVipServiceData() {
        return this.vipServicePromise;
    }

    public List<GoodsPopupDto> getPopup() {
        return this.popup;
    }

    public String getPreRenderUrl() {
        return this.preRenderUrl;
    }

    public PriceIntegrationResDto getPriceIntegrationResDto() {
        return this.priceIntegrationResDto;
    }

    public String getRedirectUrl() {
        return this.redirectUrl;
    }

    public GoodsCommentResponseWrapper getReview() {
        return this.review;
    }

    public g getSecondaryApi() {
        return this.secondaryApi;
    }

    public List<GoodsDynamicSection> getSectionList() {
        return this.sectionList;
    }

    public Long getServerTime() {
        return this.serverTime;
    }

    public JsonElement getServicePromiseExpand() {
        return this.servicePromiseExpand;
    }

    public com.xunmeng.pinduoduo.sku_service.entity.c getSkuCrossEntity() {
        return this.skuCrossEntity;
    }

    public List<SkuEntity> getSkuList() {
        return this.skuList;
    }

    public SubSection getSubSection() {
        return this.subSection;
    }

    public GoodsTransmission getTransmission() {
        return this.transmission;
    }

    public GoodsUIResponse getUiResponse() {
        return this.uiResponse;
    }
}
