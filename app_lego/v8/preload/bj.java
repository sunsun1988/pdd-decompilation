package com.xunmeng.pinduoduo.app_lego.v8.preload;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class bj extends q {
    protected final String B;

    protected void C(String str) {
        this.d.i = true;
        this.d.d = str;
        k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(Object obj) {
        C(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(this.B)) {
            this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_FAIL, true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public boolean E(final JSONObject jSONObject) {
        n(this.B, false).k(new com.xunmeng.pinduoduo.lego.v8.utils.promise.r(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bk

            /* renamed from: a  reason: collision with root package name */
            private final bj f7547a;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.r
            public Object c(Object obj) {
                return this.f7547a.H(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7547a = this;
            }
        }).m(new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this, jSONObject) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bl
            private final bj b;
            private final JSONObject c;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                this.b.G(this.c, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = jSONObject;
            }
        }, new com.xunmeng.pinduoduo.lego.v8.utils.promise.t(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bm
            private final bj b;

            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.t
            public void a(Object obj) {
                this.b.D(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(JSONObject jSONObject, Object obj) {
        g gVar = (g) obj;
        C(gVar.f);
        this.e.a(LegoV8LoadFSM.LoadEvent.BUNDLE_READY_EVENT, new LegoV8LoadFSM.b(gVar, jSONObject, new LegoV8LoadFSM.c(this) { // from class: com.xunmeng.pinduoduo.app_lego.v8.preload.bn
            private final bj b;

            @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.LegoV8LoadFSM.c
            public bh a(g gVar2) {
                return this.b.v(gVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }));
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.q
    protected void r(String str) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            str = "unknown reason";
        }
        sb.append(str);
        sb.append(" legoUrl=");
        sb.append(this.B);
        String sb2 = sb.toString();
        this.g.e("LegoV8UrlHolder", sb2);
        o().f(null, p(), 101003, sb2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public bj(String str, String str2, String str3) {
        super(str2, str3);
        this.B = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Object H(Object obj) {
        m();
        return t((o) obj);
    }

    @Override // com.xunmeng.pinduoduo.app_lego.v8.preload.bq
    public int F() {
        return 2;
    }
}
