package com.xunmeng.pinduoduo.sku.cache;

import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuLruCache extends LinkedHashMap<String, String> {
    private int maxElements;

    public SkuLruCache(int i) {
        super(i, 0.75f, true);
        this.maxElements = i;
    }

    @Override // java.util.LinkedHashMap
    protected boolean removeEldestEntry(Map.Entry<String, String> entry) {
        if (size() > this.maxElements) {
            return true;
        }
        return false;
    }
}
