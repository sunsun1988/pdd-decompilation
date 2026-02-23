package com.xunmeng.pinduoduo.favbase.chat.combinePay2.network;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SuccessResponse extends HttpError {
    private boolean success;

    @Override // com.xunmeng.pinduoduo.basekit.http.entity.HttpError
    public String toString() {
        return "SuccessResponse{success=" + this.success + '}';
    }

    public boolean isSuccess() {
        return this.success;
    }
}
