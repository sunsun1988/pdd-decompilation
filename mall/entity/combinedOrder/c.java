package com.xunmeng.pinduoduo.mall.entity.combinedOrder;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.mall.combiner_order.z;
import com.xunmeng.pinduoduo.mall.entity.MallGoods;
import com.xunmeng.pinduoduo.mall.entity.combinedOrder.e;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends MallGoods {
    @SerializedName("is_on_sale")
    private int g;
    private transient boolean h;
    private transient List<z> i = new ArrayList();
    @SerializedName("selected_skus")
    private List<e.d> j;

    public void d(List<z> list) {
        this.i = new ArrayList(list);
    }

    public List<e.d> e() {
        List<e.d> list = this.j;
        if (list == null) {
            return Collections.EMPTY_LIST;
        }
        return list;
    }

    public boolean f() {
        if (this.g == 1) {
            return true;
        }
        return false;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public boolean a() {
        return this.h;
    }

    public List<z> c() {
        return this.i;
    }
}
