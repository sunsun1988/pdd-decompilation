package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallDecorationResponse implements Serializable {
    private static final long serialVersionUID = -6087933067470647744L;
    private List<GoodsCategoryEntity> category_list;
    private DecorationInfo decoration;
    private FavoriteInfo favorite;
    private boolean isPicSortType;

    public List<GoodsCategoryEntity> getCategory_list() {
        if (this.category_list == null) {
            this.category_list = new ArrayList(0);
        }
        return this.category_list;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class FavoriteInfo implements Serializable {
        private static final long serialVersionUID = -1643357596784900247L;
        @SerializedName("fav_count")
        private String favCount;
        @SerializedName("is_blur")
        private boolean isBlur;
        @SerializedName("user_number")
        private long userNumber;

        public void setBlur(boolean z) {
            this.isBlur = z;
        }

        public void setFavCount(String str) {
            this.favCount = str;
        }

        public void setUserNumber(long j) {
            this.userNumber = j;
        }

        public String getFavCount() {
            return this.favCount;
        }

        public long getUserNumber() {
            return this.userNumber;
        }

        public boolean isBlur() {
            return this.isBlur;
        }
    }

    public void setCategory_list(List<GoodsCategoryEntity> list) {
        this.category_list = list;
    }

    public void setDecoration(DecorationInfo decorationInfo) {
        this.decoration = decorationInfo;
    }

    public void setFavorite(FavoriteInfo favoriteInfo) {
        this.favorite = favoriteInfo;
    }

    public void setPicSortType(boolean z) {
        this.isPicSortType = z;
    }

    public DecorationInfo getDecoration() {
        return this.decoration;
    }

    public FavoriteInfo getFavorite() {
        return this.favorite;
    }

    public boolean isPicSortType() {
        return this.isPicSortType;
    }
}
