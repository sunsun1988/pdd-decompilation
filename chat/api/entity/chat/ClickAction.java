package com.xunmeng.pinduoduo.chat.api.entity.chat;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ClickAction {
    @SerializedName("action_id")
    private int actionId = -1;
    @SerializedName("button_id")
    private String buttonId;
    @SerializedName("form_params")
    private JsonObject formParams;
    private String name;
    private JsonObject params;
    @SerializedName("trace_context")
    private JsonElement traceContext;
    @SerializedName("trace_id")
    private String traceId;

    public JsonObject getFormParams() {
        if (this.formParams == null) {
            this.formParams = new JsonObject();
        }
        return this.formParams;
    }

    public int getIntValue(String str) {
        JsonElement jsonElement;
        if (str != null && (jsonElement = getParams().get(str)) != null) {
            try {
                return jsonElement.getAsInt();
            } catch (Exception e) {
                PLog.logE("ClickAction", "getIntValue " + l.s(e), "0");
                return 0;
            }
        }
        return 0;
    }

    public long getLongValue(String str) {
        JsonElement jsonElement;
        if (str != null && (jsonElement = getParams().get(str)) != null) {
            try {
                return jsonElement.getAsLong();
            } catch (Exception e) {
                PLog.logE("ClickAction", "getLongValue " + l.s(e), "0");
                return 0L;
            }
        }
        return 0L;
    }

    public JsonObject getParams() {
        if (this.params == null) {
            this.params = new JsonObject();
        }
        return this.params;
    }

    public String getValue(String str) {
        JsonElement jsonElement;
        if (str != null && (jsonElement = getParams().get(str)) != null) {
            try {
                return jsonElement.getAsString();
            } catch (Exception e) {
                PLog.logE("ClickAction", "getValue " + l.s(e), "0");
                return a.d;
            }
        }
        return a.d;
    }

    public String toString() {
        return "ClickAction{name='" + this.name + "', params=" + this.params + ", formParams=" + this.formParams + '}';
    }

    public void setActionId(int i) {
        this.actionId = i;
    }

    public void setButtonId(String str) {
        this.buttonId = str;
    }

    public void setFormParams(JsonObject jsonObject) {
        this.formParams = jsonObject;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setParams(JsonObject jsonObject) {
        this.params = jsonObject;
    }

    public int getActionId() {
        return this.actionId;
    }

    public String getButtonId() {
        return this.buttonId;
    }

    public String getName() {
        return this.name;
    }

    public JsonElement getTraceContext() {
        return this.traceContext;
    }

    public String getTraceId() {
        return this.traceId;
    }
}
