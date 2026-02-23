package com.xunmeng.pinduoduo.social.common.cleaner;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static final String b = Configuration.getInstance().getConfiguration("timeline.social_clean_config_list", "{\n    \"register_class_name\":[\n        \"com.xunmeng.pinduoduo.social.ugc.constant.MagicConfigRegister\",\n        \"com.xunmeng.pinduoduo.social.ugc.constant.MoodConfigRegister\"\n    ],\n    \"clean_configs\":[\n        {\n            \"relative_file_list\":[\n                \"photo_feeds\",\"video_feeds\",\"video_feeds_cache\"\n            ],\n            \"clean_scene\":0\n        }\n    ]\n}");

    public static List<Config> a() {
        ArrayList arrayList = new ArrayList();
        CleanRemoteRegister cleanRemoteRegister = (CleanRemoteRegister) JSONFormatUtils.fromJson(b, CleanRemoteRegister.class);
        if (cleanRemoteRegister == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074XY", "0");
            return arrayList;
        }
        PLog.logI("ConfigRepository", "init cleanConfig is " + cleanRemoteRegister, "0");
        List<Config> a2 = c.a(cleanRemoteRegister.getRegisterClassName());
        if (!a2.isEmpty()) {
            PLog.logI("ConfigRepository", "classConfigs is " + a2, "0");
            arrayList.addAll(a2);
        }
        if (cleanRemoteRegister.getConfigs() != null) {
            arrayList.addAll(cleanRemoteRegister.getConfigs());
        }
        return arrayList;
    }
}
