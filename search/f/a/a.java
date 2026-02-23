package com.xunmeng.pinduoduo.search.f.a;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.s.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.entity.a<JsonElement> {
    private static final Object j = new Object();
    private static final Object k = new Object();
    @SerializedName("item_pos")
    private int l;
    @SerializedName("ad_idx_type")
    private int m;
    private transient boolean n;
    private transient Object o;

    public boolean f() {
        int i = this.f7785a;
        if (i != 14 && i != 8) {
            return false;
        }
        return true;
    }

    public boolean i() {
        if (this.m == 0) {
            return true;
        }
        return false;
    }

    public Object h() {
        boolean z;
        if (z.i()) {
            return null;
        }
        JsonElement jsonElement = (JsonElement) super.c();
        if (jsonElement != null && this.o == null) {
            try {
                this.o = k;
                if (f()) {
                    SearchDynamicViewEntity searchDynamicViewEntity = (SearchDynamicViewEntity) JSONFormatUtils.fromJson(jsonElement, SearchDynamicViewEntity.class);
                    if (searchDynamicViewEntity != null) {
                        boolean z2 = true;
                        if (this.f7785a == 8) {
                            z = true;
                        } else {
                            z = false;
                        }
                        searchDynamicViewEntity.setDominoLego(z);
                        if (searchDynamicViewEntity.getItemSpan() != 2) {
                            z2 = false;
                        }
                        this.n = z2;
                    }
                    this.o = searchDynamicViewEntity;
                }
            } catch (Exception e) {
                PLog.logI("Search.ExpansionItemEntity", l.s(e), "0");
                this.o = j;
            }
            return this.o;
        }
        return this.o;
    }

    public void e(int i) {
        this.l = i;
    }

    public int d() {
        return this.l;
    }

    public boolean g() {
        return this.n;
    }
}
