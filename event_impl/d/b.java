package com.xunmeng.pinduoduo.event_impl.d;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private boolean d;
    private boolean e;
    private List<String> f;
    private boolean g;
    private List<String> h;

    private boolean i(String str) {
        List<String> list = this.f;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.f);
            while (V.hasNext()) {
                if (str.contains((String) V.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean b(String str) {
        if (this.e && i(str)) {
            return true;
        }
        return false;
    }

    public boolean c(String str) {
        List<String> list;
        if (this.g && (list = this.h) != null && !list.isEmpty()) {
            Iterator V = l.V(this.h);
            while (V.hasNext()) {
                if (str.contains((String) V.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public b() {
        boolean z;
        if (Build.VERSION.SDK_INT >= 19) {
            z = true;
        } else {
            z = false;
        }
        this.d = z;
        this.e = AbTest.instance().isFlowControl("ab_stat_encrypt_5420", false);
        String configuration = Configuration.getInstance().getConfiguration("event_tracker.encrypt_urls", null);
        if (!TextUtils.isEmpty(configuration)) {
            this.f = JSONFormatUtils.fromJson2List(configuration, String.class);
        }
        this.g = AbTest.instance().isFlowControl("ana_encrypt_6200", false);
        String configuration2 = Configuration.getInstance().getConfiguration("event_tracker.encrypt_urls_http", null);
        if (!TextUtils.isEmpty(configuration2)) {
            this.h = JSONFormatUtils.fromJson2List(configuration2, String.class);
        }
    }

    public boolean a() {
        return this.d;
    }
}
