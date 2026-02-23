package com.xunmeng.pinduoduo.sensitive_api_impl.k;

import android.os.Parcelable;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements f {
    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String a(String str, a<String> aVar, String str2) {
        String e = aVar.e();
        if (e == null) {
            return str2;
        }
        return e;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public <T extends Parcelable> List<T> d(String str, a<List<T>> aVar) {
        return aVar.e();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String b(String str, String str2) {
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public void c() {
    }
}
