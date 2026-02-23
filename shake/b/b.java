package com.xunmeng.pinduoduo.shake.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.shake.model.ActivityModel;
import com.xunmeng.pinduoduo.shake.model.ShakeConfigModel;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static boolean d;
    private static ShakeConfigModel e = new ShakeConfigModel();

    public static ShakeConfigModel b() {
        if (d) {
            return e;
        }
        com.xunmeng.pinduoduo.apollo.a.l().w("operation.shake_config", c.f20677a);
        ShakeConfigModel f = f();
        e = f;
        d = true;
        return f;
    }

    public static List<ActivityModel> a() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("operation.shake_activity", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            return new ArrayList();
        }
        return JSONFormatUtils.fromJson2List(y, ActivityModel.class);
    }

    private static ShakeConfigModel f() {
        ShakeConfigModel shakeConfigModel = (ShakeConfigModel) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("operation.shake_config", com.pushsdk.a.d), ShakeConfigModel.class);
        if (shakeConfigModel == null) {
            return new ShakeConfigModel();
        }
        return shakeConfigModel;
    }
}
