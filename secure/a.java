package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.location.Location;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static a f;

    public synchronized JSONObject b(Context context, Map<String, String> map) {
        return com.xunmeng.pinduoduo.secure.c.b.a().b(context, map);
    }

    public synchronized JSONArray c(Context context) {
        return com.xunmeng.pinduoduo.secure.c.b.a().d(context);
    }

    public synchronized JSONArray d() {
        return com.xunmeng.pinduoduo.secure.c.b.a().e();
    }

    public synchronized Location e() {
        return com.xunmeng.pinduoduo.secure.c.b.a().f();
    }

    public static a a() {
        if (f == null) {
            f = new a();
        }
        return f;
    }
}
