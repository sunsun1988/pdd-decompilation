package com.xunmeng.pinduoduo.fastjs.provider;

import com.xunmeng.pinduoduo.arch.vita.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements d {
    public d d;

    private void e() {
        if (this.d == null) {
            this.d = FileSeparateProvider.k.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.d
    public boolean a(String str) {
        e();
        d dVar = this.d;
        if (dVar != null) {
            return dVar.a(str);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.d
    public String b(String str, String str2) {
        e();
        d dVar = this.d;
        if (dVar != null) {
            return dVar.b(str, str2);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.d
    public void c(d.a aVar) {
        e();
        d dVar = this.d;
        if (dVar != null) {
            dVar.c(aVar);
        }
    }
}
