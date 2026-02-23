package com.xunmeng.pinduoduo.app_pay.core.b;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface e {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a();

        void b(HttpError httpError);

        void c(JSONObject jSONObject);

        void d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f7673a;
        public long b;

        public String toString() {
            return "SignedPaidResult{result=" + this.f7673a + ", delay=" + this.b + '}';
        }
    }

    boolean d();

    boolean e();

    void f(JSONObject jSONObject, a aVar);

    b g(JSONObject jSONObject);
}
