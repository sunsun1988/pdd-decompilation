package com.xunmeng.pinduoduo.chat.foundation.baseComponent;

import android.os.Bundle;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseProps implements Serializable {
    private Map<String, Object> map = new HashMap();

    public void parseBundle(Bundle bundle) {
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                l.I(this.map, str, bundle.get(str));
            }
        }
    }

    public void setMap(Map<String, Object> map) {
        if (map != null) {
            this.map = map;
        }
    }

    public Map<String, Object> getMap() {
        return this.map;
    }
}
