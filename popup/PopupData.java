package com.xunmeng.pinduoduo.popup;

import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PopupData {
    private boolean closeWhenError = true;
    private String data;
    private String ext;
    @SerializedName("stat_data")
    private String statData;
    private String url;

    public String getData() {
        return this.data;
    }

    public String getExt() {
        return this.ext;
    }

    public String getStatData() {
        return this.statData;
    }

    public String getUrl() {
        return this.url;
    }

    public boolean isCloseWhenError() {
        return this.closeWhenError;
    }

    public void setCloseWhenError(boolean z) {
        this.closeWhenError = z;
    }

    public void setData(String str) {
        this.data = str;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setStatData(String str) {
        this.statData = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }
}
