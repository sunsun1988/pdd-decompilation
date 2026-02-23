package com.xunmeng.pinduoduo.wallet.common.auth.passwd.b;

import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements b {
    private final com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> f;
    private final com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> g;

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void a(JSONObject jSONObject) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar = this.g;
        if (bVar != null) {
            bVar.a(jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void c() {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar = this.g;
        if (bVar != null) {
            bVar.a(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void d(String str) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar = this.f;
        if (bVar != null) {
            bVar.a(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void e(String str) {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar = this.f;
        if (bVar != null) {
            bVar.a(str);
        }
    }

    public a(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar, com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar2) {
        this.f = bVar;
        this.g = bVar2;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b
    public void b(int i) {
    }
}
