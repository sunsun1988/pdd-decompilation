package com.xunmeng.pinduoduo.face_anti_spoofing_ui.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.faceantispoofing.b.b;
import com.xunmeng.pinduoduo.secure_interface.d;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Encrypt implements Serializable {
    @SerializedName("biz_content")
    public String bizContent;
    @SerializedName("envlp")
    public String envlp;
    @SerializedName("random")
    public String random;
    @SerializedName("sign")
    private String sign;
    @SerializedName("timestamp")
    public long timestamp;

    public void setSign() {
        this.sign = b.h(this.random + this.timestamp + this.envlp + this.bizContent, d.a().y(4));
    }
}
