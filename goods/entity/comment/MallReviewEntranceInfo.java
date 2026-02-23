package com.xunmeng.pinduoduo.goods.entity.comment;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallReviewEntranceInfo {
    @SerializedName("action_info")
    private a actionInfo;
    @SerializedName("enable_goods_detail_mall_label_new_style")
    private boolean enableGoodsDetailMallLabelNewStyle;
    @SerializedName("exps")
    private JsonObject exps;
    @SerializedName("label_list")
    private List<MallCommentLabelItem> labelList;
    @SerializedName("title_text")
    private String titleText;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
        private String b;
        @SerializedName("action_params")
        private JsonObject c;

        public JsonObject a() {
            return this.c;
        }
    }

    public a getActionInfo() {
        return this.actionInfo;
    }

    public JsonObject getExps() {
        return this.exps;
    }

    public List<MallCommentLabelItem> getLabelList() {
        return this.labelList;
    }

    public String getTitleText() {
        return this.titleText;
    }

    public boolean isEnableGoodsDetailMallLabelNewStyle() {
        return this.enableGoodsDetailMallLabelNewStyle;
    }
}
