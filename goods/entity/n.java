package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n {
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)

    /* renamed from: a  reason: collision with root package name */
    public String f15823a;
    @SerializedName("jump_text")
    public String b;
    @SerializedName("jump_url")
    public String c;
    @SerializedName("click_track")
    public h d;
    @SerializedName("title")
    private List<l> g;
    @SerializedName("imp_tracks")
    private List<h> h;

    public List<l> e() {
        return this.g;
    }

    public List<h> f() {
        return this.h;
    }
}
