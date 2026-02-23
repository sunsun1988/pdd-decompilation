package com.xunmeng.pinduoduo.share;

import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelbiz.SubscribeMessage;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ay {
    @SerializedName(BaseFragment.EXTRA_KEY_SCENE)

    /* renamed from: a  reason: collision with root package name */
    public int f20721a;
    @SerializedName("openid")
    public String b;
    @SerializedName("template_id")
    public String c;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
    public String d;
    @SerializedName("reserved")
    public String e;

    public ay(SubscribeMessage.Resp resp) {
        this.f20721a = resp.scene;
        this.b = resp.openId;
        this.c = resp.templateID;
        this.d = resp.action;
        this.e = resp.reserved;
    }
}
