package com.xunmeng.pinduoduo.popup.local;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.r;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PopupData {
    @SerializedName("block_loading")
    private int blockLoading;
    private ICommonCallBack completeCallback;
    private String data;
    @SerializedName("delay_loading_ui_time")
    private int delayLoadingUiTime;
    @SerializedName("loading_timeout")
    private int loadingTimeout;
    private String name;
    @SerializedName("priority")
    private int priority;
    @SerializedName("stat_data")
    private String statData;
    private String url = com.pushsdk.a.d;
    private int occasion = 1;
    @SerializedName("display_type")
    private int displayType = 1;

    public String getName() {
        if (TextUtils.isEmpty(this.name)) {
            if (TextUtils.isEmpty(this.url)) {
                return com.pushsdk.a.d;
            }
            String lastPathSegment = r.a(this.url).getLastPathSegment();
            if (TextUtils.isEmpty(lastPathSegment)) {
                return com.pushsdk.a.d;
            }
            if (lastPathSegment.endsWith(".html")) {
                return lastPathSegment.replace(".html", com.pushsdk.a.d);
            }
            return lastPathSegment;
        }
        return this.name;
    }

    public int getBlockLoading() {
        return this.blockLoading;
    }

    public ICommonCallBack getCompleteCallback() {
        return this.completeCallback;
    }

    public String getData() {
        return this.data;
    }

    public int getDelayLoadingUiTime() {
        return this.delayLoadingUiTime;
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public int getLoadingTimeout() {
        return this.loadingTimeout;
    }

    public int getOccasion() {
        return this.occasion;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getStatData() {
        return this.statData;
    }

    public String getUrl() {
        return this.url;
    }

    public void setBlockLoading(int i) {
        this.blockLoading = i;
    }

    public void setCompleteCallback(ICommonCallBack iCommonCallBack) {
        this.completeCallback = iCommonCallBack;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setDelayLoadingUiTime(int i) {
        this.delayLoadingUiTime = i;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }

    public void setLoadingTimeout(int i) {
        this.loadingTimeout = i;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOccasion(int i) {
        this.occasion = i;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public void setStatData(String str) {
        this.statData = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
