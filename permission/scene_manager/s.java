package com.xunmeng.pinduoduo.permission.scene_manager;

import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.mmkv.a f19072a = new MMKVCompat.a(MMKVModuleSource.HX, "scene_permission").e().a(MMKVCompat.ProcessMode.multiProcess).f();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(String str, String str2) {
        return "scene_permission_" + str + "_" + str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(String str) {
        return "scene_permission_" + str;
    }
}
