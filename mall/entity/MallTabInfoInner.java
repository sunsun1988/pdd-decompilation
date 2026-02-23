package com.xunmeng.pinduoduo.mall.entity;

import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.api_router.PageUrlJoint;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.ai;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallTabInfoInner implements Serializable {
    @SerializedName("background_color")
    private String backgroundColor;
    @SerializedName("background_image")
    private String bgImage;
    @SerializedName("focus_logo")
    private String focusLogo;
    @SerializedName("hit_merge_pay_extend_gray")
    private boolean hitMergePayExtendGray;
    @SerializedName("icon_info")
    private ai.b iconInfo;
    private String image;
    @SerializedName("show_merge_pay_mode")
    private boolean isSupportCombined;
    @SerializedName("jia_gou_reduction_info")
    private MallCombinationInfo.b jiaGouReductionInfo;
    @SerializedName("logo_height")
    private int logoHeight;
    @SerializedName("logo_width")
    private int logoWidth;
    @SerializedName("only_ceiling_show")
    private boolean onlyCeilingShow;
    @SerializedName("page_el_sn")
    private String pageElSn;
    @SerializedName("page_url")
    private String pageUrl;
    @SerializedName("promotion_detail_type")
    private String promotionDetailType;
    @SerializedName("promotion_sn")
    private String promotionSn;
    @SerializedName("promotion_tips")
    private List<ai.a> promotionTips;
    @SerializedName("promotion_type")
    private String promotionType;
    @SerializedName("query_extra_params")
    public JsonObject queryExtraParams;
    @SerializedName("query_url")
    public String queryUrl;
    @SerializedName("rich_title")
    private List<ai.a> richTitle;
    @SerializedName("scene_biz_id")
    private String sceneBizId;
    @SerializedName("selection_pool_id")
    private String selectionPoolId;
    @SerializedName("show_merge_order_helper")
    private boolean showMergeOrderHelper;
    @SerializedName("sku_button_promotion_tips")
    public String skuButtonPromotionTips;
    @SerializedName("style")
    private int style;
    @SerializedName("sub_type")
    private String subType;
    @SerializedName("tab_background_color")
    private String tabBackgroundColor;
    private String title;
    @SerializedName("top_logo")
    private String topLogo;
    private String type;
    @SerializedName("unfocus_logo")
    private String unfocusLogo;
    @SerializedName("yellow_dialog_info")
    private PromotionDialogCouponInfo yellowDialogInfo;
    @SerializedName("yellow_promo_tips")
    private List<YellowPromoTip> yellowPromoTips;

    public int customHashCode() {
        return Arrays.hashCode(new Object[]{this.type, this.subType});
    }

    public boolean customEqual(MallTabInfoInner mallTabInfoInner) {
        if (j$$ExternalSynthetic0.m0(this.type, mallTabInfoInner.type) && j$$ExternalSynthetic0.m0(this.subType, mallTabInfoInner.subType) && j$$ExternalSynthetic0.m0(this.promotionSn, mallTabInfoInner.promotionSn)) {
            return true;
        }
        return false;
    }

    public String getBgImage() {
        if (TextUtils.isEmpty(this.bgImage)) {
            return com.pushsdk.a.d;
        }
        return this.bgImage;
    }

    public String getFocusLogo() {
        if (TextUtils.isEmpty(this.focusLogo)) {
            return com.pushsdk.a.d;
        }
        return this.focusLogo;
    }

    public String getPageUrl(String str) {
        String str2 = this.pageUrl;
        if (!TextUtils.isEmpty(str2) && !this.pageUrl.contains("msn")) {
            return PageUrlJoint.pageUrlWithSuffix(this.pageUrl) + "msn=" + str;
        }
        return str2;
    }

    public SpannableStringBuilder getRichTitle() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<ai.a> list = this.richTitle;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i = 0;
            while (V.hasNext()) {
                ai.a aVar = (ai.a) V.next();
                if (aVar != null) {
                    String j = aVar.j();
                    String m = aVar.m();
                    String l = aVar.l();
                    if (!TextUtils.isEmpty(j) && !TextUtils.isEmpty(m) && !TextUtils.isEmpty(l)) {
                        spannableStringBuilder.append((CharSequence) j);
                        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(com.xunmeng.pinduoduo.basekit.commonutil.b.c(m))), i, com.xunmeng.pinduoduo.aop_defensor.l.m(j) + i, 17);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.mall.c.ac.b(l)), i, com.xunmeng.pinduoduo.aop_defensor.l.m(j) + i, 33);
                        i += com.xunmeng.pinduoduo.aop_defensor.l.m(j);
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    public MallTabInfoInner(String str, String str2, String str3, String str4) {
        this.title = str;
        this.pageUrl = str2;
        this.type = str3;
        this.subType = str3;
        this.pageElSn = str4;
    }

    public boolean isHitMergePayExtendGray() {
        if (com.xunmeng.pinduoduo.mall.c.ag.d() && this.hitMergePayExtendGray) {
            return true;
        }
        return false;
    }

    public void setPromotionTips(List<ai.a> list) {
        this.promotionTips = list;
    }

    public void setYellowDialogInfo(PromotionDialogCouponInfo promotionDialogCouponInfo) {
        this.yellowDialogInfo = promotionDialogCouponInfo;
    }

    public void setYellowPromoTips(List<YellowPromoTip> list) {
        this.yellowPromoTips = list;
    }

    public String getBgColor() {
        return this.tabBackgroundColor;
    }

    public ai.b getIconInfo() {
        return this.iconInfo;
    }

    public MallCombinationInfo.b getJiaGouReductionInfo() {
        return this.jiaGouReductionInfo;
    }

    public int getLogoHeight() {
        return this.logoHeight;
    }

    public int getLogoWidth() {
        return this.logoWidth;
    }

    public String getPageElSn() {
        return this.pageElSn;
    }

    public String getPromotionDetailType() {
        return this.promotionDetailType;
    }

    public String getPromotionSn() {
        return this.promotionSn;
    }

    public List<ai.a> getPromotionTips() {
        return this.promotionTips;
    }

    public String getPromotionType() {
        return this.promotionType;
    }

    public String getSceneBizId() {
        return this.sceneBizId;
    }

    public int getStyle() {
        return this.style;
    }

    public String getSubType() {
        return this.subType;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTopLogo() {
        return this.topLogo;
    }

    public String getType() {
        return this.type;
    }

    public String getUnfocusLogo() {
        return this.unfocusLogo;
    }

    public PromotionDialogCouponInfo getYellowDialogInfo() {
        return this.yellowDialogInfo;
    }

    public List<YellowPromoTip> getYellowPromoTips() {
        return this.yellowPromoTips;
    }

    public boolean isSupportCombined() {
        return this.isSupportCombined;
    }
}
