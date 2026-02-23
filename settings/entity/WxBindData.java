package com.xunmeng.pinduoduo.settings.entity;

import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class WxBindData {
    @SerializedName("bindednickname")
    private String bindedWxNickname;
    @SerializedName("bind_reddot_text")
    private String bindedWxText;
    @SerializedName("is_binded")
    private boolean hasBindedWx;
    @SerializedName("is_bind_white")
    private boolean isShowBindingWx;
    @SerializedName("is_bind_reddot")
    private boolean isShowBindingWxRedDot;
    @SerializedName("page_elsn")
    private int pageElsn;

    public String getBindedWxNickname() {
        if (this.bindedWxNickname == null) {
            this.bindedWxNickname = a.d;
        }
        return this.bindedWxNickname;
    }

    public String getBindedWxText() {
        if (this.bindedWxText == null) {
            this.bindedWxText = a.d;
        }
        return this.bindedWxText;
    }

    public WxBindData(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.bindedWxNickname = jSONObject.optString("bindednickname");
        this.isShowBindingWx = jSONObject.optBoolean("is_bind_white", false);
        this.isShowBindingWxRedDot = jSONObject.optBoolean("is_bind_reddot", false);
        this.bindedWxText = jSONObject.optString("bind_reddot_text");
        this.hasBindedWx = jSONObject.optBoolean("is_binded", false);
        this.pageElsn = b.a(jSONObject.optString("page_elsn"));
    }

    public int getPageElsn() {
        return this.pageElsn;
    }

    public boolean isHasBindedWx() {
        return this.hasBindedWx;
    }

    public boolean isShowBindingWx() {
        return this.isShowBindingWx;
    }

    public boolean isShowBindingWxRedDot() {
        return this.isShowBindingWxRedDot;
    }
}
