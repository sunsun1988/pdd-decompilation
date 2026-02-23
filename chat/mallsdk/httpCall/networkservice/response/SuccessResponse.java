package com.xunmeng.pinduoduo.chat.mallsdk.httpCall.networkservice.response;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SuccessResponse extends HttpError {
    private boolean success;

    @Override // com.xunmeng.pinduoduo.basekit.http.entity.HttpError
    public String toString() {
        return "SuccessResponse{success=" + this.success + '}';
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public boolean isSuccess() {
        return this.success;
    }
}
