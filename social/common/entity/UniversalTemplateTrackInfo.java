package com.xunmeng.pinduoduo.social.common.entity;

import com.google.gson.JsonObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UniversalTemplateTrackInfo {
    int pageElSn;
    JsonObject params;
    int type;

    public boolean clickTrackRequired() {
        if (2 != getType() && 3 != getType()) {
            return false;
        }
        return true;
    }

    public boolean implTrackRequired() {
        if (1 == getType() || 3 == getType()) {
            return true;
        }
        return false;
    }

    public void setPageElSn(int i) {
        this.pageElSn = i;
    }

    public void setParams(JsonObject jsonObject) {
        this.params = jsonObject;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getPageElSn() {
        return this.pageElSn;
    }

    public JsonObject getParams() {
        return this.params;
    }

    public int getType() {
        return this.type;
    }
}
