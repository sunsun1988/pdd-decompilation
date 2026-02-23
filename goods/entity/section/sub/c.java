package com.xunmeng.pinduoduo.goods.entity.section.sub;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.goods.entity.h;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

    /* renamed from: a  reason: collision with root package name */
    public String f15842a;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    public JsonObject b;
    @SerializedName("track_list")
    private List<h> d;

    public List<h> c() {
        return this.d;
    }
}
