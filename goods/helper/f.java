package com.xunmeng.pinduoduo.goods.helper;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f {
    private static CopyOnWriteArraySet<String> h;

    public static Set<String> a() {
        if (h == null) {
            h = new CopyOnWriteArraySet<>(c.e().getStringSet("saved_lego_hash_list_key", null));
        }
        return h;
    }

    public static void g(int i, String str, String str2) {
        ErrorReportParams.a p = new ErrorReportParams.a().i(NewBaseApplication.getContext()).q(30015).o(i).p(str);
        if (!TextUtils.isEmpty(str2)) {
            HashMap hashMap = new HashMap(2);
            l.I(hashMap, "additional", str2);
            p.A(hashMap);
        }
        ITracker.PMMReport().errorReport(p.F());
    }

    public static void b(final String str, final String str2, final String str3) {
        ThreadPool.getInstance().ioTask(ThreadBiz.Goods, "LegoTemplateMMKVCache#saveLegoTemplate", new Runnable() { // from class: com.xunmeng.pinduoduo.goods.helper.f.1
            @Override // java.lang.Runnable
            public void run() {
                if (com.xunmeng.pinduoduo.goods.a.c.h() && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    b bVar = new b();
                    bVar.b = str3;
                    bVar.c = str2;
                    bVar.f15883a = str;
                    String json = JSONFormatUtils.toJson(bVar);
                    c e = c.e();
                    e.putString("saved_lego_id_" + str, json);
                    f.e(str2);
                }
            }
        });
    }

    public static String c(String str, String str2) {
        String str3;
        String str4;
        c e = c.e();
        String string = e.getString("saved_lego_id_" + str, com.pushsdk.a.d);
        if (TextUtils.isEmpty(string)) {
            f(str2);
            return com.pushsdk.a.d;
        }
        b bVar = (b) JSONFormatUtils.fromJson(string, b.class);
        if (bVar == null) {
            str3 = com.pushsdk.a.d;
        } else {
            str3 = bVar.b;
        }
        if (bVar == null) {
            str4 = com.pushsdk.a.d;
        } else {
            str4 = bVar.c;
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3) && TextUtils.equals(str4, str2)) {
            return str3;
        }
        d(str, "GoodsDetail.LegoTemplateMMKVCache");
        if (!TextUtils.equals(str4, str2)) {
            f(str2);
        }
        return com.pushsdk.a.d;
    }

    public static void d(String str, String str2) {
        if (com.xunmeng.pinduoduo.goods.a.c.h() && !TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073Bv", "0");
            g(53800, "clear mmkv templateContent", "templateId: " + str + ", from: " + str2);
            c e = c.e();
            StringBuilder sb = new StringBuilder();
            sb.append("saved_lego_id_");
            sb.append(str);
            String string = e.getString(sb.toString(), com.pushsdk.a.d);
            c e2 = c.e();
            e2.remove("saved_lego_id_" + str);
            b bVar = (b) JSONFormatUtils.fromJson(string, b.class);
            if (bVar == null) {
                return;
            }
            String str3 = bVar.c;
            if (!TextUtils.isEmpty(str3)) {
                f(str3);
            }
        }
    }

    public static void e(String str) {
        if (com.xunmeng.pinduoduo.goods.a.c.h() && !TextUtils.isEmpty(str)) {
            c.e().putStringSet("saved_lego_hash_list_key", h);
            if (h == null) {
                h = new CopyOnWriteArraySet<>(c.e().getStringSet("saved_lego_hash_list_key", null));
            }
            h.add(str);
        }
    }

    public static void f(String str) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet;
        if (com.xunmeng.pinduoduo.goods.a.c.h() && (copyOnWriteArraySet = h) != null && copyOnWriteArraySet.contains(str)) {
            h.remove(str);
            c.e().putStringSet("saved_lego_hash_list_key", h);
        }
    }
}
