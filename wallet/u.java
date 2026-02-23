package com.xunmeng.pinduoduo.wallet;

import android.text.TextUtils;
import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class u {
    private TagFactory p;

    public void g(String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        q(str, str2, null, str3, str4, iVar);
    }

    public void h(String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        q(str, null, str2, str3, str4, iVar);
    }

    private void q(String str, String str2, String str3, String str4, String str5, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100025).c("withdraw_id", str).c("withdraw_amt", str4).c("bind_id", str5);
        if (TextUtils.isEmpty(str3)) {
            c.f("pay_pass_word", str2);
        } else {
            c.c("pay_token", str3).c("verify_type", 2);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), c, iVar);
    }

    public void a(Object obj, String str, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100003);
        if (!TextUtils.isEmpty(str)) {
            c.c("wormhole_ext_map", str);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(obj, c, iVar);
    }

    public void b(String str, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100022);
        if (!TextUtils.isEmpty(str)) {
            c.c("bind_id", str);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), c, iVar);
    }

    public void c(String str, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100021);
        if (!TextUtils.isEmpty(str)) {
            c.c("bind_id", str);
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), c, iVar);
    }

    public void d(String str, String str2, String str3, int i, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100023).c("bind_id", str).c("biz_type", str2).c("amount", str3);
        if (i != -1) {
            c.c(Consts.PAGE_SOURCE, Integer.valueOf(i));
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), c, iVar);
    }

    public void e(String str, String str2, String str3, String str4, int i, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100024).c("charge_id", str).f("pay_pass_word", str2).c("charge_amt", str3).c("verify_type", Integer.valueOf(i)).c("bind_id", str4), iVar);
    }

    public void f(boolean z, String str, String str2, String str3, String str4, String str5, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        int i;
        String str6;
        String str7;
        com.xunmeng.pinduoduo.wallet.common.network.g gVar = new com.xunmeng.pinduoduo.wallet.common.network.g();
        if (z) {
            i = 100024;
        } else {
            i = 100025;
        }
        com.xunmeng.pinduoduo.wallet.common.network.g c = gVar.c("service_code", Integer.valueOf(i)).c("verify_type", 5);
        if (z) {
            str6 = "charge_id";
        } else {
            str6 = "withdraw_id";
        }
        com.xunmeng.pinduoduo.wallet.common.network.g c2 = c.c(str6, str);
        if (z) {
            str7 = "charge_amt";
        } else {
            str7 = "withdraw_amt";
        }
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), c2.c(str7, str3).c("pay_token", str2).c("bind_id", str4).c("verify_ticket", str5), iVar);
    }

    public void i(String str, String str2, String str3, String str4, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100030).c("charge_id", str).c("pay_token", str2).c("charge_amt", str3).c("bind_id", str4), iVar);
    }

    public void j(String str, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100057).c("biz_id", str), iVar);
    }

    public void k(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100085).c("req_id", str).c("gesture_pwd", str2).c("pay_token", str3), iVar);
    }

    public void l(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100086).c("req_id", str).c("gesture_pwd", str2).c("pay_token", str3), iVar);
    }

    public void m(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100087).c("req_id", str).c("old_gesture_pwd", str2).c("new_gesture_pwd", str3), iVar);
    }

    public void n(String str, int i, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100089).c("req_id", str).c("failed_time", Integer.valueOf(i)), iVar);
    }

    public void o(String str, String str2, com.xunmeng.pinduoduo.wallet.common.network.i iVar) {
        com.xunmeng.pinduoduo.wallet.common.util.n.h(this.p.requestTag(), new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100088).c("req_id", str).c("pay_token", str2), iVar);
    }

    public u() {
        this.p = (TagFactory) com.xunmeng.pinduoduo.wallet.common.util.e.a(TagFactory.class);
    }

    public u(TagFactory tagFactory) {
        this.p = (TagFactory) com.xunmeng.pinduoduo.wallet.common.util.e.a(TagFactory.class);
        this.p = tagFactory;
    }
}
