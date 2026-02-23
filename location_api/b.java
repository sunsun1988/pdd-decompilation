package com.xunmeng.pinduoduo.location_api;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends c {
    private JSONObject C;
    private com.xunmeng.pinduoduo.location_api.a D;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends i {

        /* renamed from: a  reason: collision with root package name */
        public JSONObject f16987a;
        public com.xunmeng.pinduoduo.location_api.a b;

        public static a c() {
            return new a();
        }

        public b f() {
            return new b(this);
        }

        public a d(JSONObject jSONObject) {
            this.f16987a = jSONObject;
            return this;
        }

        public a e(com.xunmeng.pinduoduo.location_api.a aVar) {
            this.b = aVar;
            return this;
        }
    }

    public b(a aVar) {
        super(aVar.F, aVar.I, aVar.G, aVar.H, aVar.J, aVar.K, aVar.L, aVar.M, aVar.N, aVar.O, aVar.P, aVar.Q, aVar.R, aVar.S, aVar.T, aVar.U, aVar.V, aVar.W, aVar.X, aVar.Y, aVar.Z);
        this.C = aVar.f16987a;
        this.D = aVar.b;
    }

    public com.xunmeng.pinduoduo.location_api.a b() {
        if (this.D == null) {
            this.D = new com.xunmeng.pinduoduo.location_api.a() { // from class: com.xunmeng.pinduoduo.location_api.b.1
                @Override // com.xunmeng.pinduoduo.location_api.a
                public void c(HttpError httpError, AreaData areaData) {
                    super.c(httpError, areaData);
                }
            };
        }
        return this.D;
    }

    public JSONObject a() {
        return this.C;
    }
}
