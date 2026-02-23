package com.xunmeng.pinduoduo.wallet.common.fastbind;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.wallet.common.card.n;
import com.xunmeng.pinduoduo.wallet.common.util.m;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends n {
    private String p;

    public static n.a l(String str) {
        return new n.a().f(str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.n
    protected JSONObject i() {
        String remove = this.f25497a.remove("extra_data");
        if (!TextUtils.isEmpty(remove)) {
            try {
                return k.a(remove);
            } catch (JSONException e) {
                Logger.e("DDPay.FindBindRouter", e);
                return null;
            }
        }
        return null;
    }

    public String m() {
        if (this.p == null) {
            this.p = e.c().b((String) l.L(this.f25497a, "bind_process_scene"));
        }
        return this.p;
    }

    public String n() {
        return (String) l.L(this.f25497a, "bank_code");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.n
    protected String h(HashMap<String, String> hashMap) {
        return m.c(m(), hashMap);
    }

    public a(n.a aVar) {
        super(aVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.n
    protected String f() {
        return "biz_id";
    }

    public HashMap<String, String> o() {
        return this.f25497a;
    }
}
