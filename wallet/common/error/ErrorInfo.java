package com.xunmeng.pinduoduo.wallet.common.error;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.io.Serializable;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ErrorInfo implements Serializable {
    public Action action;
    public int errorCode;
    public String errorMsg;
    public JSONObject result;

    public static ErrorInfo create(HttpError httpError, JSONObject jSONObject, Action action, int i) {
        String str;
        ErrorInfo errorInfo = new ErrorInfo();
        if (httpError != null) {
            i = httpError.getError_code();
        }
        errorInfo.errorCode = i;
        if (httpError != null) {
            str = httpError.getError_msg();
        } else {
            str = com.pushsdk.a.d;
        }
        errorInfo.errorMsg = str;
        errorInfo.result = jSONObject;
        errorInfo.action = action;
        return errorInfo;
    }

    public String toString() {
        return "ErrorInfo{errorCode=" + this.errorCode + ", errorMsg='" + this.errorMsg + "', result=" + this.result + ", action=" + this.action + '}';
    }
}
