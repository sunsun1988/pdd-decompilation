package com.xunmeng.pinduoduo.goods.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.entity.GoodsDetailTransition;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDetailTransitionExt extends GoodsDetailTransition {
    public static com.android.efix.a efixTag;
    private Map<String, String> skuPassMap;
    private Map<String, String> transitionMap;

    public void append(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 7329).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (this.transitionMap == null) {
                this.transitionMap = new HashMap(4);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.transitionMap, str, str2);
        }
    }

    public void appendAllTransitionMap(Map<String, String> map) {
        if (!com.android.efix.d.c(new Object[]{map}, this, efixTag, false, 7331).f1422a && map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    append(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.entity.GoodsDetailTransition
    public String getSourceChannel() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7351);
        if (c.f1422a) {
            return (String) c.b;
        }
        Map<String, String> map = this.skuPassMap;
        if (map != null) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "source_channel");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return super.getSourceChannel();
    }

    public void putAllPassMap(Map<String, String> map) {
        if (!com.android.efix.d.c(new Object[]{map}, this, efixTag, false, 7341).f1422a && map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry != null) {
                    putPassMap(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public void putPassMap(String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, efixTag, false, 7334).f1422a && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (this.skuPassMap == null) {
                this.skuPassMap = new HashMap(8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.skuPassMap, str, str2);
        }
    }

    public void setSkuPassMap(Map<String, String> map) {
        this.skuPassMap = map;
    }

    public void setTransitionMap(Map<String, String> map) {
        this.transitionMap = map;
    }

    public GoodsDetailTransitionExt() {
    }

    public Map<String, String> getSkuPassMap() {
        return this.skuPassMap;
    }

    public Map<String, String> getTransitionMap() {
        return this.transitionMap;
    }

    public GoodsDetailTransitionExt(boolean z, boolean z2) {
        super(z, z2);
    }
}
