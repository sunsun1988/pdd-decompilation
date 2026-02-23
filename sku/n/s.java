package com.xunmeng.pinduoduo.sku.n;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.adapter_sdk.BotConfiguration;
import com.xunmeng.pinduoduo.adapter_sdk.BotMMKV;
import com.xunmeng.pinduoduo.adapter_sdk.interfaces.IBotMMKV;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotNumberUtils;
import com.xunmeng.pinduoduo.adapter_sdk.utils.PDDUser;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    public static String f20977a = "SKU_TALK_BACK_";
    private static volatile IBotMMKV l;

    public static IBotMMKV b() {
        if (l == null) {
            synchronized (s.class) {
                if (l == null) {
                    l = new BotMMKV.Builder(BotMMKV.BotMMKVModuleSource.Checkout, "pdd_sku").build();
                }
            }
        }
        return l;
    }

    public static long c() {
        return BotNumberUtils.parseLong(BotConfiguration.getConfiguration("checkout.address_tip_limit_time_60210", GalerieService.APPID_C), 3L);
    }

    public static boolean d(String str) {
        IBotMMKV b = b();
        return b.getBoolean(str + "_" + PDDUser.getUserUid() + "_PROTOCOL", false);
    }

    public static void e(String str) {
        IBotMMKV b = b();
        b.putBoolean(str + "_" + PDDUser.getUserUid() + "_PROTOCOL", true);
    }

    public static int f() {
        IBotMMKV b = b();
        return b.getInt("tip_checkout_quick_pay_limit_" + PDDUser.getUserUid(), 0);
    }

    public static void g(int i) {
        IBotMMKV b = b();
        b.putInt("tip_checkout_quick_pay_limit_" + PDDUser.getUserUid(), i);
    }

    public static long h() {
        IBotMMKV b = b();
        return b.getLong("CHECKOUT_DETAIN_CLOSE_LAST_EXPOSE_TIMESTAMP_" + PDDUser.getUserUid(), 0L);
    }

    public static void i() {
        IBotMMKV b = b();
        b.putLong("CHECKOUT_DETAIN_CLOSE_LAST_EXPOSE_TIMESTAMP_" + PDDUser.getUserUid(), TimeStamp.getRealLocalTimeV2());
    }

    public static boolean j() {
        long h = h();
        if (TimeStamp.getRealLocalTimeV2() - h >= com.xunmeng.pinduoduo.sku.a.c.f()) {
            i();
            return true;
        }
        return false;
    }

    public static String k(String str, int i) {
        com.xunmeng.pinduoduo.sku.c.c cVar;
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        String string = b().getString(str, com.pushsdk.a.d);
        if (TextUtils.isEmpty(string) || (cVar = (com.xunmeng.pinduoduo.sku.c.c) JSONFormatUtils.fromJson(string, com.xunmeng.pinduoduo.sku.c.c.class)) == null) {
            return com.pushsdk.a.d;
        }
        if (i == 1) {
            if (TextUtils.isEmpty(cVar.b)) {
                return com.pushsdk.a.d;
            }
            return cVar.f20910a;
        }
        return cVar.b;
    }
}
