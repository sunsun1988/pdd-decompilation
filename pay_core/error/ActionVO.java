package com.xunmeng.pinduoduo.pay_core.error;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ActionVO {
    public static final int TYPE_BACK = 2;
    public static final int TYPE_FORWARD = 1;
    public static final int TYPE_GO_ADDRESS_SEL = 5;
    public static final int TYPE_GO_HOME = 3;
    public static final int TYPE_NOTHING = 0;
    public static final int TYPE_REFRESH = 7;
    public static final int TYPE_RELOAD = 4;
    public static final int TYPE_SHOW_ID_CARD = 6;
    public static final int TYPE_SOLD_OUT = 8;
    @SerializedName("param")
    private JsonElement param;
    @SerializedName("type")
    private int type;

    public String toString() {
        return "ActionVO{type=" + this.type + ", param=" + this.param + '}';
    }

    public JsonElement getParam() {
        return this.param;
    }

    public int getType() {
        return this.type;
    }
}
