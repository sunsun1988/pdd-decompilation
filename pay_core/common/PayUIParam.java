package com.xunmeng.pinduoduo.pay_core.common;

import com.xunmeng.pinduoduo.pay_core.entity.InstallmentInfo;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PayUIParam extends PayParam {
    private long amount;
    private InstallmentInfo installmentInfo;
    private com.xunmeng.pinduoduo.pay_core.common.b.a mTrackListener;
    private Map<String, String> payChannelsReqParams;
    private PayMethodInfo payMethodInfo;
    private String payReqEnv;

    public void setPayMethods(List<Integer> list) {
        if (this.payMethodInfo == null) {
            this.payMethodInfo = a.b(list);
        }
    }

    public void setPayReqInfo(String str, int i) {
        this.payReqEnv = str;
        this.amount = i;
    }

    public void setAmount(long j) {
        this.amount = j;
    }

    public void setInstallmentInfo(InstallmentInfo installmentInfo) {
        this.installmentInfo = installmentInfo;
    }

    public void setPayChannelsReqParams(Map<String, String> map) {
        this.payChannelsReqParams = map;
    }

    public void setPayMethodInfo(PayMethodInfo payMethodInfo) {
        this.payMethodInfo = payMethodInfo;
    }

    public void setTrackListener(com.xunmeng.pinduoduo.pay_core.common.b.a aVar) {
        this.mTrackListener = aVar;
    }

    public long getAmount() {
        return this.amount;
    }

    public InstallmentInfo getInstallmentInfo() {
        return this.installmentInfo;
    }

    public Map<String, String> getPayChannelsReqParams() {
        return this.payChannelsReqParams;
    }

    public PayMethodInfo getPayMethodInfo() {
        return this.payMethodInfo;
    }

    public String getPayReqEnv() {
        return this.payReqEnv;
    }

    public com.xunmeng.pinduoduo.pay_core.common.b.a getTrackListener() {
        return this.mTrackListener;
    }
}
