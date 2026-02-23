package com.xunmeng.pinduoduo.comment.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    @SerializedName("has_more")
    private boolean c;
    @SerializedName("datas")
    private List<com.xunmeng.pinduoduo.comment_base.d.b.b> d;

    public List<com.xunmeng.pinduoduo.comment_base.d.b.b> b() {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        return this.d;
    }

    public boolean a() {
        return this.c;
    }
}
