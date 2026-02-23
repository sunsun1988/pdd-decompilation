package com.xunmeng.pinduoduo.sku.a;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static int f20848a = 30015;
    public static int b = 100;

    public static void c(int i, String str, String str2) {
        HashMap hashMap = new HashMap(2);
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "msg_details", str2);
        }
        d(i, str, hashMap);
    }

    public static void e(com.xunmeng.pinduoduo.interfaces.c cVar, String str, Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        if (cVar != null && !TextUtils.isEmpty(cVar.getGroupOrderId())) {
            l.I(map, "group_order_id", cVar.getGroupOrderId());
        }
        if (TextUtils.isEmpty(str)) {
            str = EBizType.UNKNOWN_BIZCODE;
        }
        l.I(map, "goods_error_message", str);
        ITracker.error().e(f20848a).b(true).d(10022).g(map).l();
    }

    public static void d(int i, String str, Map<String, String> map) {
        com.xunmeng.core.track.api.b b2 = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30015")).d(i).c(NewBaseApplication.getContext()).f(str).b(true);
        if (map != null && !map.isEmpty()) {
            b2.g(map);
        }
        b2.l();
    }
}
