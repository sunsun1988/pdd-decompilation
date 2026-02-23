package com.xunmeng.pinduoduo.pay_core.common;

import java.io.Serializable;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ErrorInfo implements Serializable {
    private int code;
    private String msg;
    private boolean signedPayFailed;
    private JSONObject signedPayResponse;

    public void setCode(int i) {
        this.code = i;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setSignedPayFailed(boolean z) {
        this.signedPayFailed = z;
    }

    public void setSignedPayResponse(JSONObject jSONObject) {
        this.signedPayResponse = jSONObject;
    }

    public int getCode() {
        return this.code;
    }

    public String getMsg() {
        return this.msg;
    }

    public JSONObject getSignedPayResponse() {
        return this.signedPayResponse;
    }

    public boolean isSignedPayFailed() {
        return this.signedPayFailed;
    }
}
