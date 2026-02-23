package com.xunmeng.pinduoduo.mall.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i {
    @SerializedName("mall_board_id")
    private String c;
    @SerializedName("mall_board_name")
    private String d;
    @SerializedName("link")
    private String e;
    @SerializedName("mall_list")
    private List<Object> f;
    private int g;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !(obj instanceof i)) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R(((i) obj).c, this.c);
    }

    public int hashCode() {
        String str = this.c;
        if (str != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        }
        return 0;
    }

    public void b(int i) {
        this.g = i;
    }

    public int a() {
        return this.g;
    }
}
