package com.xunmeng.pinduoduo.popup.template.h5;

import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.util.ac;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class H5ForwardDataEntity implements n {
    @SerializedName("pass_though_data")
    private LinkedTreeMap<String, ?> passThoughData = new LinkedTreeMap<>();
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    @Override // com.xunmeng.pinduoduo.interfaces.n
    public boolean checkValid() {
        return !ac.d(this.url);
    }

    public void setPassThoughData(LinkedTreeMap<String, ?> linkedTreeMap) {
        this.passThoughData = linkedTreeMap;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public LinkedTreeMap<String, ?> getPassThoughData() {
        return this.passThoughData;
    }

    public String getUrl() {
        return this.url;
    }
}
