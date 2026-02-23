package com.xunmeng.pinduoduo.app_album_resource.entity;

import java.io.Serializable;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SerializableMap<k, v> implements Serializable {
    private Map<k, v> map;

    public void setMap(Map<k, v> map) {
        this.map = map;
    }

    public Map<k, v> getMap() {
        return this.map;
    }
}
