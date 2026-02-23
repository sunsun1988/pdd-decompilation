package com.xunmeng.pinduoduo.pay_core.common;

import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PayResult extends PayResultInfo {
    public boolean actualPayCheckFailed;
    public int code;
    public int errorAction;
    public ErrorInfo errorInfo;
    public ErrorPayload errorPayload;
    public HttpError httpError;
    public boolean orderPaid;
    public boolean payActivityInPageStack;
    public JsonElement paySuccessExtra;
    public int period;

    public PayResult(PayResultInfo payResultInfo) {
        super(payResultInfo);
    }

    public PayResult() {
    }
}
