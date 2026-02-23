package com.xunmeng.pinduoduo.pisces.config;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MultiSelectConfig {
    public List<MediaEntity> autoAddEntities;
    public List<String> defaultSelectedPath;
    @SerializedName("less_min_count_tip")
    public String lessMinCountTipString;
    @SerializedName("max_count")
    public int maxCount = 8;
    @SerializedName("min_count")
    public int minCount = 1;
    @SerializedName("over_max_count_tip")
    public String overMaxCountTipString;
    public List<MediaEntity> selectMediaEntities;
    public List<String> selectedTag;

    public static MultiSelectConfig getInstance() {
        return new MultiSelectConfig();
    }

    public String getLessMinCountTipString() {
        if (TextUtils.isEmpty(this.lessMinCountTipString)) {
            return ImString.getString(R.string.app_pisces_min_select_title, Integer.valueOf(this.minCount));
        }
        return this.lessMinCountTipString;
    }

    public String getOverMaxCountTipString() {
        if (TextUtils.isEmpty(this.overMaxCountTipString)) {
            return ImString.getString(R.string.app_pisces_max_select_title, Integer.valueOf(this.maxCount));
        }
        return this.overMaxCountTipString;
    }

    public MultiSelectConfig setSelectMediaEntities(String str) {
        this.selectMediaEntities = JSONFormatUtils.fromJson2List(str, MediaEntity.class);
        return this;
    }

    public String toString() {
        return "MultiSelectStrategy{maxCount=" + this.maxCount + ", minCount=" + this.minCount + ", overMaxCountTipString='" + this.overMaxCountTipString + "', lessMinCountTipString='" + this.lessMinCountTipString + "'}";
    }

    public MultiSelectConfig autoAddEntities(List<MediaEntity> list) {
        this.autoAddEntities = list;
        return this;
    }

    public MultiSelectConfig setDefaultSelectedPath(List<String> list) {
        this.defaultSelectedPath = list;
        return this;
    }

    public MultiSelectConfig setLessMinCountTipString(String str) {
        this.lessMinCountTipString = str;
        return this;
    }

    public MultiSelectConfig setMaxCount(int i) {
        this.maxCount = i;
        return this;
    }

    public MultiSelectConfig setMinCount(int i) {
        this.minCount = i;
        return this;
    }

    public MultiSelectConfig setOverMaxCountTipString(String str) {
        this.overMaxCountTipString = str;
        return this;
    }

    public MultiSelectConfig setSelectMediaEntities(List<MediaEntity> list) {
        this.selectMediaEntities = list;
        return this;
    }

    public MultiSelectConfig setSelectedTag(List<String> list) {
        this.selectedTag = list;
        return this;
    }

    public List<String> getDefaultSelectedPath() {
        return this.defaultSelectedPath;
    }

    public int getMaxCount() {
        return this.maxCount;
    }

    public int getMinCount() {
        return this.minCount;
    }

    public List<MediaEntity> getSelectMediaEntities() {
        return this.selectMediaEntities;
    }
}
