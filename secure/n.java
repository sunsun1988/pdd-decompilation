package com.xunmeng.pinduoduo.secure;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n {
    public static Map<String, String> a(int i) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, BaseFragment.EXTRA_KEY_SCENE, com.pushsdk.a.d + i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, GroupMemberFTSPO.UID, com.aimi.android.common.auth.b.g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pddid", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "app_name", "pdd");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "app_size_info", com.xunmeng.pinduoduo.secure.d.d.b("app_size_info", com.pushsdk.a.d));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "install_token", DeviceUtil.getUUID(NewBaseApplication.getContext()));
        return hashMap;
    }

    public static Map<String, String> b(String str) {
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, GroupMemberFTSPO.UID, com.aimi.android.common.auth.b.g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pddid", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "data_type", "4");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "keys", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "app_name", "pdd");
        return hashMap;
    }

    public static Map<String, String> c(String str, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (map != null) {
            hashMap.putAll(map);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, GroupMemberFTSPO.UID, com.aimi.android.common.auth.b.g());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pddid", com.xunmeng.pinduoduo.basekit.a.b.b().e());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "data_type", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "app_name", "pdd");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "platform", "android");
        return hashMap;
    }
}
