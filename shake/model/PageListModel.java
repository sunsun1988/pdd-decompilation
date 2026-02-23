package com.xunmeng.pinduoduo.shake.model;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PageListModel {
    @SerializedName("page_sn")
    private List<String> pageSns = new ArrayList();
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private List<String> urls = new ArrayList();

    public void setPageSns(List<String> list) {
        this.pageSns = list;
    }

    public void setUrls(List<String> list) {
        this.urls = list;
    }

    public List<String> getPageSns() {
        return this.pageSns;
    }

    public List<String> getUrls() {
        return this.urls;
    }
}
