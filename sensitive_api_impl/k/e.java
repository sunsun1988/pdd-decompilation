package com.xunmeng.pinduoduo.sensitive_api_impl.k;

import android.os.Parcelable;
import com.xunmeng.core.log.Logger;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements f {
    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String a(String str, a<String> aVar, String str2) {
        Logger.logE("Pdd.PhoneInfo", "Forbidden call " + str, "0");
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String b(String str, String str2) {
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public <T extends Parcelable> List<T> d(String str, a<List<T>> aVar) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public void c() {
    }
}
