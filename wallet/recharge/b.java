package com.xunmeng.pinduoduo.wallet.recharge;

import com.xunmeng.pinduoduo.wallet.common.network.g;
import com.xunmeng.pinduoduo.wallet.common.network.i;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public String f25907a;
    public String b;
    public String c;

    public void d(boolean z, i<JSONObject> iVar) {
        int i;
        g c = new g().c("service_code", 100038);
        if (z) {
            i = 2;
        } else {
            i = 3;
        }
        n.h(null, c.c("pay_biz_type", Integer.valueOf(i)).c("biz_id", this.b).c("phone_no", this.f25907a).c("pay_token", this.c), iVar);
    }

    public void e(boolean z, Object obj, String str, String str2, String str3, i iVar) {
        int i;
        String str4;
        String str5;
        g gVar = new g();
        if (z) {
            i = 100024;
        } else {
            i = 100025;
        }
        g c = gVar.c("service_code", Integer.valueOf(i)).c("verify_type", 4);
        if (z) {
            str4 = "charge_id";
        } else {
            str4 = "withdraw_id";
        }
        g c2 = c.c(str4, this.b);
        if (z) {
            str5 = "charge_amt";
        } else {
            str5 = "withdraw_amt";
        }
        n.h(obj, c2.c(str5, str2).c("pay_token", this.c).c("sms_code", str3).c("bind_id", str), iVar);
    }
}
