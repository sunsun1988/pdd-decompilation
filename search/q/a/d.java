package com.xunmeng.pinduoduo.search.q.a;

import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends com.xunmeng.pinduoduo.app_search_common.entity.a<JsonElement> {
    private transient Object k;

    private Object l() {
        int i;
        JsonElement jsonElement = (JsonElement) super.c();
        if (jsonElement != null && this.k == null) {
            try {
                this.k = null;
                i = this.f7785a;
            } catch (Exception e) {
                PLog.logI("SuggestionItemEntity", l.s(e), "0");
            }
            if (i != 0 && i != 1) {
                if (i != 2) {
                    if (i != 7) {
                        if (i != 8 && i != 9) {
                            if (i == 11) {
                                this.k = JSONFormatUtils.fromJson(jsonElement, c.class);
                            }
                        } else {
                            this.k = JSONFormatUtils.fromJson(jsonElement, com.xunmeng.pinduoduo.search.entity.header.a.class);
                        }
                    }
                } else {
                    this.k = JSONFormatUtils.fromJson(jsonElement, b.class);
                }
                return this.k;
            }
            this.k = JSONFormatUtils.fromJson(jsonElement, e.class);
            return this.k;
        }
        return this.k;
    }

    public String d() {
        Object l = l();
        if (l instanceof e) {
            return ((e) l).a();
        }
        return null;
    }

    public List<String> e() {
        Object l = l();
        if (l instanceof e) {
            return ((e) l).c();
        }
        return null;
    }

    public List<String> f() {
        Object l = l();
        if (l instanceof e) {
            return ((e) l).d();
        }
        return null;
    }

    public com.xunmeng.pinduoduo.search.common_mall.c g() {
        Object l = l();
        if (l instanceof e) {
            return ((e) l).b();
        }
        return null;
    }

    public b h() {
        Object l = l();
        if (l instanceof b) {
            return (b) l;
        }
        return null;
    }

    public com.xunmeng.pinduoduo.search.entity.header.a i() {
        Object l = l();
        if (l instanceof com.xunmeng.pinduoduo.search.entity.header.a) {
            return (com.xunmeng.pinduoduo.search.entity.header.a) l;
        }
        return null;
    }

    public c j() {
        Object l = l();
        if (l instanceof c) {
            return (c) l;
        }
        return null;
    }
}
