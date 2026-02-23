package com.xunmeng.pinduoduo.image_search.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchResponse implements b {
    @SerializedName("b_boxes")
    private List<ImageSearchBox> boxes;
    @SerializedName("b_boxes_v2")
    private List<ImageSearchBox> boxesV2;
    @SerializedName(Consts.ERRPR_CODE)
    private int errorCode;
    @SerializedName(Consts.ERROR_MSG)
    private String errorMsg;
    @SerializedName("ext")
    private JsonElement ext;
    private String flip;
    @SerializedName("code_response")
    private h forwardResponse;
    @SerializedName("goods_type")
    private int goodsType;
    @SerializedName("cate_info")
    private ImageCategoryInfo imageCategoryInfo;
    private List<ImageSearchResultEntity> items;
    @SerializedName("landing_page")
    private String landingPage;
    @SerializedName("exclude_min_price_enable")
    private int minPriceAb;
    @SerializedName("more_sort")
    private MoreSortEntity moreSort;
    @SerializedName("p_search")
    private JsonElement pSearch;
    private transient JSONObject preloadReqParams;
    @SerializedName("promotion_list")
    private List<g> promotionList;
    @SerializedName("promotion_text")
    private String promotionText;
    @SerializedName("query_goods_info")
    private Goods queryGoodsInfo;
    private int size;
    @SerializedName("style")
    private int style;

    public void changePromotionSelectedState(g gVar) {
        List<g> list = this.promotionList;
        if (list != null && l.u(list) != 0) {
            Iterator V = l.V(this.promotionList);
            while (V.hasNext()) {
                g gVar2 = (g) V.next();
                if (gVar2 != null && TextUtils.equals(gVar2.f(), gVar.f())) {
                    gVar2.d(gVar.isSelected());
                    return;
                }
            }
        }
    }

    public boolean enablePriceChange() {
        if (this.goodsType == 1) {
            return true;
        }
        return false;
    }

    public List<ImageSearchBox> getBoxes() {
        List<ImageSearchBox> list = this.boxesV2;
        if (list != null && !list.isEmpty()) {
            return this.boxesV2;
        }
        if (this.boxes == null) {
            this.boxes = new ArrayList();
        }
        return this.boxes;
    }

    public String getExt() {
        JsonElement jsonElement = this.ext;
        if (jsonElement == null) {
            return com.pushsdk.a.d;
        }
        return jsonElement.toString();
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public List<ImageSearchResultEntity> getItems() {
        if (this.items == null) {
            this.items = new ArrayList();
        }
        return this.items;
    }

    public JSONObject getPreloadReqParams() {
        if (this.preloadReqParams == null) {
            this.preloadReqParams = new JSONObject();
        }
        return this.preloadReqParams;
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public List<g> getPromotionList() {
        if (this.promotionList == null) {
            this.promotionList = new ArrayList();
        }
        return this.promotionList;
    }

    public boolean hideMoreSort() {
        MoreSortEntity moreSortEntity = this.moreSort;
        if (moreSortEntity != null && !TextUtils.isEmpty(moreSortEntity.getText()) && !TextUtils.isEmpty(this.moreSort.getType())) {
            return false;
        }
        return true;
    }

    public boolean isSuccessful() {
        if (this.errorCode != 0 && TextUtils.isEmpty(this.flip)) {
            return false;
        }
        return true;
    }

    public String toString() {
        return "ImageSearchResponse{errorMsg='" + this.errorMsg + "', errorCode=" + this.errorCode + ", flip='" + this.flip + "', size=" + this.size + ", items=" + this.items + ", boxes=" + this.boxes + ", pSearch=" + this.pSearch + ", imageCategoryInfo=" + this.imageCategoryInfo + ", landingPage='" + this.landingPage + "', promotionList=" + this.promotionList + '}';
    }

    public void setPreloadReqParams(JSONObject jSONObject) {
        this.preloadReqParams = jSONObject;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public String getFlip() {
        return this.flip;
    }

    public h getForwardResponse() {
        return this.forwardResponse;
    }

    public ImageCategoryInfo getImageCategoryInfo() {
        return this.imageCategoryInfo;
    }

    public String getLandingPage() {
        return this.landingPage;
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public int getMinPriceAb() {
        return this.minPriceAb;
    }

    public MoreSortEntity getMoreSortEntity() {
        return this.moreSort;
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public String getPromotionText() {
        return this.promotionText;
    }

    public Goods getQueryGoodsInfo() {
        return this.queryGoodsInfo;
    }

    public int getSize() {
        return this.size;
    }

    @Override // com.xunmeng.pinduoduo.image_search.entity.b
    public int getStyle() {
        return this.style;
    }

    public JsonElement getpSearch() {
        return this.pSearch;
    }
}
