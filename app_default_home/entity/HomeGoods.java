package com.xunmeng.pinduoduo.app_default_home.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeGoods extends Goods {
    public static final int PRICE_STYLE_NEW_USER = 1;
    public static final int PRICE_STYLE_NEW_USER_ALREADY_SUBSIDY = 2;
    public static final int PRICE_STYLE_NEW_USER_NO_ALREADY_SUBSIDY = 3;
    public static final int PRICE_STYLE_NORMAL = 0;
    public static final int PRICE_TYPE_FOR_COUPON_PRICE = 2;
    private static final String TAG = "PddHome.HomeGoods";
    public static com.android.efix.a efixTag;
    @SerializedName("alexa_price_text")
    private d alexaPriceText;
    private int cellType = 1;
    @SerializedName("personalize_coupon_info")
    public CouponInfo couponInfo;
    @SerializedName("excellent_comment_tag")
    private c excellentCommentTag;
    @SerializedName("floor_price_guide")
    public String floorPriceGuide;
    @SerializedName("mc_icon_info")
    private b freshInfo;
    public transient boolean fromCache;
    @SerializedName("pfresh")
    public String pfresh;
    @SerializedName("price_icon")
    private IconTag priceIcon;
    @SerializedName("price_style")
    private int priceStyle;
    @SerializedName("price_words")
    public List<String> priceWords;
    @SerializedName("ranking_list_tag")
    private HomeRankingListTag rankingListTag;
    private transient String rankingListTagTrackInfo;

    public void clearCell() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 3603).f1422a) {
            return;
        }
        PLog.logI(TAG, "clearCell, goods = " + this.goods_id, "0");
        this.rankingListTag = null;
    }

    public String getRankingListTagTrackInfo() {
        HomeRankingListTag homeRankingListTag;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3595);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.rankingListTagTrackInfo == null && (homeRankingListTag = this.rankingListTag) != null) {
            this.rankingListTagTrackInfo = homeRankingListTag.getRankingListTagTrackInfo();
        }
        return this.rankingListTagTrackInfo;
    }

    public boolean hasCell() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3601);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return hasRankingList();
    }

    public boolean hasRankingInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3592);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return getRankingListTag() != null;
    }

    public boolean hasRankingList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3598);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        HomeRankingListTag homeRankingListTag = this.rankingListTag;
        return (homeRankingListTag == null || TextUtils.isEmpty(homeRankingListTag.getText())) ? false : true;
    }

    public boolean hasExcellentCommentTag() {
        if (this.excellentCommentTag != null) {
            return true;
        }
        return false;
    }

    public boolean isNewUserAlreadySubsidy() {
        if (this.priceStyle == 2) {
            return true;
        }
        return false;
    }

    public void setCellType(int i) {
        this.cellType = i;
    }

    public void setRankingListTag(HomeRankingListTag homeRankingListTag) {
        this.rankingListTag = homeRankingListTag;
    }

    public d getAlexaPriceText() {
        return this.alexaPriceText;
    }

    public int getCellType() {
        return this.cellType;
    }

    public c getExcellentCommentTag() {
        return this.excellentCommentTag;
    }

    public b getFreshInfo() {
        return this.freshInfo;
    }

    public int getPriceStyle() {
        return this.priceStyle;
    }

    public List<String> getPriceWords() {
        return this.priceWords;
    }

    public HomeRankingListTag getRankingListTag() {
        return this.rankingListTag;
    }
}
