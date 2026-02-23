package com.xunmeng.pinduoduo.pmm.utils;

import android.os.Build;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static final a c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("device_config")

        /* renamed from: a  reason: collision with root package name */
        Map<String, String> f19363a;
        @SerializedName("osV_config")
        Map<String, String> b;
    }

    public static String a() {
        a aVar;
        String upperCase = Build.BRAND.toUpperCase();
        if (!TextUtils.isEmpty(upperCase) && (aVar = c) != null && !ac.c(aVar.f19363a)) {
            if (aVar.f19363a.containsKey(upperCase)) {
                return (String) l.h(aVar.f19363a, upperCase);
            }
            Logger.logW("PddReport.SystemTagsUtil", "getDeviceCode but not found, brand:" + upperCase, "0");
        }
        return "-1";
    }

    public static String b() {
        try {
            a aVar = c;
            if (aVar != null) {
                String str = Build.VERSION.RELEASE.split("\\.")[0];
                Map<String, String> map = aVar.b;
                if (map != null && map.containsKey(str)) {
                    return (String) l.h(map, str);
                }
                return "47";
            }
            return "47";
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return "47";
        }
    }

    static {
        String configuration = Configuration.getInstance().getConfiguration("pmm.system_tags_config", "{\n    \"device_config\": {\n        \"360\": \"31\",\n        \"OPPO\": \"2\",\n        \"HUAWEI\": \"3\",\n        \"VIVO\": \"1\",\n        \"HONOR\": \"35\",\n        \"REDMI\": \"36\",\n        \"XIAOMI\": \"5\",\n        \"SAMSUNG\": \"6\",\n        \"REALME\": \"37\",\n        \"ONEPLUS\": \"13\",\n        \"MEIZU\": \"8\",\n        \"LENOVO\": \"14\",\n        \"SMARTISAN\": \"12\",\n        \"MEITU\": \"34\",\n        \"NUBIA\": \"21\",\n        \"GIONEE\": \"7\",\n        \"HISENSE\": \"28\",\n        \"ZTE\": \"18\",\n        \"NOKIA\": \"32\",\n        \"DOOV\": \"24\"\n    },\n    \"osV_config\": {\n        \"4\": \"1\",\n        \"5\": \"4\",\n        \"6\": \"2\",\n        \"7\": \"6\",\n        \"8\": \"5\",\n        \"9\": \"54\",\n        \"10\": \"57\",\n        \"11\": \"58\",\n        \"12\": \"59\",\n        \"13\": \"66\"\n    }\n}");
        Logger.logI("PddReport.SystemTagsUtil", "parseSystemTagsConfig, systemTagsConfigStr:" + configuration, "0");
        c = (a) JSONFormatUtils.fromJson(configuration, a.class);
    }
}
