package com.xunmeng.pinduoduo.event_impl.k;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static volatile int e = -1;

    public static boolean d(JSONArray jSONArray, int i) {
        if (jSONArray == null || jSONArray.length() == 0) {
            return true;
        }
        int length = jSONArray.length();
        if (length == 1) {
            return i == jSONArray.optInt(0);
        } else if (length == 2) {
            return i >= jSONArray.optInt(0) && i <= jSONArray.optInt(1);
        } else {
            return false;
        }
    }

    public static int a() {
        int i = e;
        if (i == -1) {
            String uuid = DeviceUtil.getUUID(NewBaseApplication.c());
            if (!TextUtils.isEmpty(uuid)) {
                int i2 = ((l.i(MD5Utils.digest(uuid).toLowerCase()) % 100) + 100) % 100;
                e = i2;
                return i2;
            }
            return i;
        }
        return i;
    }

    public static int b(int i, String str) {
        String uuid = DeviceUtil.getUUID(NewBaseApplication.c());
        if (!TextUtils.isEmpty(uuid) && str != null) {
            str = uuid + str;
        } else if (str == null) {
            return 0;
        }
        return ((l.i(MD5Utils.digest(str).toLowerCase()) % i) + i) % i;
    }

    public static boolean c(JSONArray jSONArray) {
        return d(jSONArray, a());
    }
}
