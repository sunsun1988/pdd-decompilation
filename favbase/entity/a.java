package com.xunmeng.pinduoduo.favbase.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("link")
    private String d;
    @SerializedName("display_items")
    private List<BaseTextItemBean> e;

    public boolean a() {
        List<BaseTextItemBean> list = this.e;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            return false;
        }
        return true;
    }

    public String b() {
        return StringUtil.getNonNullString(this.d);
    }

    public List<BaseTextItemBean> c() {
        List<BaseTextItemBean> list = this.e;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }
}
