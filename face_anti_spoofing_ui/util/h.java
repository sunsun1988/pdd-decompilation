package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static long a() {
        return MMKVCompat.o(MMKVModuleSource.FAS, "face_anti_spoofing").getLong("face_detect_time", 0L);
    }

    public static void b() {
        MMKVCompat.o(MMKVModuleSource.FAS, "face_anti_spoofing").putLong("face_detect_time", System.currentTimeMillis()).apply();
    }

    public static void d(boolean z) {
        if (z) {
            com.aimi.android.common.e.d.a().l().putString("jsCommonKey_personalIdentificationFaceRecognitionDialog", "1").apply();
        }
    }

    public static boolean c() {
        return l.R("1", com.aimi.android.common.e.d.a().j("jsCommonKey_personalIdentificationFaceRecognitionDialog"));
    }
}
