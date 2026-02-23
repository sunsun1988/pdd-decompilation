package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(int i, HttpError httpError, String str);

        void c(int i, JSONObject jSONObject);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void a(String str, String str2, String str3, String str4, String str5, boolean z, a aVar);

        void b(String str, String str2, String str3, a aVar);

        void c(String str, String str2, String str3, String str4, a aVar);

        void d(String str, int i, int i2, String str2, String str3, a aVar);

        void e(String str, a aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    interface c extends com.xunmeng.pinduoduo.wallet.common.base.e {
        void A(JSONObject jSONObject);

        void B();

        void C(String str);

        void D(int i);

        void E(String str);

        void F();

        void G(boolean z, String str, int i);

        void H();

        void hideLoading();

        void p();

        void x();

        boolean y();

        void z();
    }
}
