package com.xunmeng.pinduoduo.i;

import com.xunmeng.pinduoduo.stat.interfaces.IInfoStat;
import com.xunmeng.router.Router;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.i.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0680a {
        void a(String str, boolean z);

        void b(int i, String str);
    }

    public static String a() {
        return ((IInfoStat) Router.build("com.xunmeng.pinduoduo.stat.interfaces.IInfoStat").getModuleService(IInfoStat.class)).getContactsMd5();
    }

    public static boolean b() {
        return ((IInfoStat) Router.build("com.xunmeng.pinduoduo.stat.interfaces.IInfoStat").getModuleService(IInfoStat.class)).isSupportStatContacts();
    }

    public static void c(InterfaceC0680a interfaceC0680a, String str, String str2, String str3) {
        ((IInfoStat) Router.build("com.xunmeng.pinduoduo.stat.interfaces.IInfoStat").getModuleService(IInfoStat.class)).statContacts(new b(interfaceC0680a), str, str2, str3);
    }

    public static void d(int i, JSONObject jSONObject) {
        ((IInfoStat) Router.build("com.xunmeng.pinduoduo.stat.interfaces.IInfoStat").getModuleService(IInfoStat.class)).statInfo(i, jSONObject);
    }

    public static Map<String, List<String>> e(List<String> list) {
        return ((IInfoStat) Router.build("com.xunmeng.pinduoduo.stat.interfaces.IInfoStat").getModuleService(IInfoStat.class)).getNameMaps(list);
    }
}
