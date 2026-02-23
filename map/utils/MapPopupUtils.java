package com.xunmeng.pinduoduo.map.utils;

import android.app.Activity;
import com.xunmeng.pinduoduo.popup.j;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MapPopupUtils {
    public static void showPopup(String str, JSONObject jSONObject, Activity activity) {
        j.w().b(str).e(jSONObject).i().A(activity);
    }
}
