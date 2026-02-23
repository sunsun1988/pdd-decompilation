package com.xunmeng.pinduoduo.mall.entity;

import android.text.SpannableStringBuilder;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.ai;
import java.io.Serializable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallTabInfo extends MallTabInfoInner implements Serializable {
    public transient boolean arrayHasImpr;
    @SerializedName("fold_tab_list")
    public List<MallTabInfoInner> foldTabList;
    protected transient int multiPosition;

    public List<String> getAllSubType() {
        return com.xunmeng.pinduoduo.mall.p.a.a(this.foldTabList).b(d.f17596a).f();
    }

    public MallTabInfoInner getCurrentTab() {
        return (MallTabInfoInner) com.xunmeng.pinduoduo.mall.c.r.a(this.foldTabList, this.multiPosition);
    }

    public boolean isMultiTab() {
        List<MallTabInfoInner> list = this.foldTabList;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public MallTabInfo(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.arrayHasImpr = false;
        this.multiPosition = 0;
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public int customHashCode() {
        if (isMultiTab()) {
            return getCurrentTab().customHashCode();
        }
        return super.customHashCode();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getFocusLogo() {
        if (isMultiTab()) {
            return getCurrentTab().getFocusLogo();
        }
        return super.getFocusLogo();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public ai.b getIconInfo() {
        if (isMultiTab()) {
            return getCurrentTab().getIconInfo();
        }
        return super.getIconInfo();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public MallCombinationInfo.b getJiaGouReductionInfo() {
        if (isMultiTab()) {
            return getCurrentTab().getJiaGouReductionInfo();
        }
        return super.getJiaGouReductionInfo();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public int getLogoHeight() {
        if (isMultiTab()) {
            return getCurrentTab().getLogoHeight();
        }
        return super.getLogoHeight();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public int getLogoWidth() {
        if (isMultiTab()) {
            return getCurrentTab().getLogoWidth();
        }
        return super.getLogoWidth();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getPageUrl(String str) {
        if (isMultiTab()) {
            return getCurrentTab().getPageUrl(str);
        }
        return super.getPageUrl(str);
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getPromotionDetailType() {
        if (isMultiTab()) {
            return getCurrentTab().getPromotionDetailType();
        }
        return super.getPromotionDetailType();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getPromotionSn() {
        if (isMultiTab()) {
            return getCurrentTab().getPromotionSn();
        }
        return super.getPromotionSn();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getPromotionType() {
        if (isMultiTab()) {
            return getCurrentTab().getPromotionType();
        }
        return super.getPromotionType();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public SpannableStringBuilder getRichTitle() {
        if (isMultiTab()) {
            return getCurrentTab().getRichTitle();
        }
        return super.getRichTitle();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getSceneBizId() {
        if (isMultiTab()) {
            return getCurrentTab().getSceneBizId();
        }
        return super.getSceneBizId();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public int getStyle() {
        if (isMultiTab()) {
            return getCurrentTab().getStyle();
        }
        return super.getStyle();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getSubType() {
        if (isMultiTab()) {
            return getCurrentTab().getSubType();
        }
        return super.getSubType();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getTitle() {
        if (isMultiTab()) {
            return getCurrentTab().getTitle();
        }
        return super.getTitle();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public String getType() {
        if (isMultiTab()) {
            return getCurrentTab().getType();
        }
        return super.getType();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public PromotionDialogCouponInfo getYellowDialogInfo() {
        if (isMultiTab()) {
            return getCurrentTab().getYellowDialogInfo();
        }
        return super.getYellowDialogInfo();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public List<YellowPromoTip> getYellowPromoTips() {
        if (isMultiTab()) {
            return getCurrentTab().getYellowPromoTips();
        }
        return super.getYellowPromoTips();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public boolean isHitMergePayExtendGray() {
        if (isMultiTab()) {
            return getCurrentTab().isHitMergePayExtendGray();
        }
        return super.isHitMergePayExtendGray();
    }

    @Override // com.xunmeng.pinduoduo.mall.entity.MallTabInfoInner
    public boolean isSupportCombined() {
        if (isMultiTab()) {
            return getCurrentTab().isSupportCombined();
        }
        return super.isSupportCombined();
    }

    public void updateTabInfo(MallTabInfo mallTabInfo) {
        if (isMultiTab()) {
            if (mallTabInfo.isMultiTab() && this.foldTabList != null && mallTabInfo.foldTabList != null) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.foldTabList); i++) {
                    MallTabInfoInner mallTabInfoInner = (MallTabInfoInner) com.xunmeng.pinduoduo.aop_defensor.l.y(this.foldTabList, i);
                    MallTabInfoInner mallTabInfoInner2 = (MallTabInfoInner) com.xunmeng.pinduoduo.mall.c.r.a(mallTabInfo.foldTabList, i);
                    if (mallTabInfoInner2 != null && mallTabInfoInner.customEqual(mallTabInfoInner2)) {
                        mallTabInfoInner.setYellowDialogInfo(mallTabInfoInner2.getYellowDialogInfo());
                        mallTabInfoInner.setPromotionTips(mallTabInfoInner2.getPromotionTips());
                        mallTabInfoInner.setYellowPromoTips(mallTabInfoInner2.getYellowPromoTips());
                    }
                }
                return;
            }
            return;
        }
        super.setYellowDialogInfo(mallTabInfo.getYellowDialogInfo());
        super.setPromotionTips(mallTabInfo.getPromotionTips());
        super.setYellowPromoTips(mallTabInfo.getYellowPromoTips());
    }

    public void changeMultiPosition(int i) {
        this.multiPosition = i;
    }

    public int getCurrentMultiPosition() {
        return this.multiPosition;
    }
}
