package com.xunmeng.pinduoduo.timeline.entity;

import android.content.Context;
import com.xunmeng.pinduoduo.app_dynamic_view.d.a;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqDynamicViewTrackableV8 extends a {
    private int moduleType;

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public PxqDynamicViewTrackableV8(Context context, DynamicViewEntity dynamicViewEntity, List<JSONObject> list, Map<String, ?> map, int i, String str) {
        super(context, dynamicViewEntity, list, map, i, str);
    }
}
