package com.xunmeng.pinduoduo.msg_floating.a;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    public static final String f18185a;
    public static final String b;
    public static final String c;
    public static final String d;
    private static final Map<Integer, String> g;

    static {
        String valueOf = String.valueOf(2);
        f18185a = valueOf;
        String valueOf2 = String.valueOf(9);
        b = valueOf2;
        String valueOf3 = String.valueOf(8);
        c = valueOf3;
        String valueOf4 = String.valueOf(0);
        d = valueOf4;
        HashMap hashMap = new HashMap();
        g = hashMap;
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 3, String.valueOf(3));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 2, valueOf);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 4, String.valueOf(4));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 5, String.valueOf(5));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 0, valueOf4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 1, String.valueOf(1));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 6, String.valueOf(6));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 7, String.valueOf(7));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 8, valueOf3);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 9, valueOf2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, 101, String.valueOf(101));
    }

    public static String f() {
        String uuid = DeviceUtil.getUUID(PddActivityThread.getApplication());
        if (TextUtils.isEmpty(uuid)) {
            uuid = UUID.randomUUID().toString();
        }
        long currentTimeMillis = System.currentTimeMillis();
        return uuid + "ipr" + currentTimeMillis + "_ares";
    }

    public static Map<Integer, String> e() {
        return g;
    }
}
