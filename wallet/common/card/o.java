package com.xunmeng.pinduoduo.wallet.common.card;

import android.content.Intent;
import android.os.Bundle;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar);

        void c(int i, HttpError httpError, Action action);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar);

        void d(int i, HttpError httpError, Action action);

        void f();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        void a(aa aaVar);

        void b(Object obj, CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar, int i, String str, String str2, String str3, String str4, a aVar);

        void c(Object obj, JSONObject jSONObject, a aVar);

        void d(Object obj, String str, CardEntity cardEntity, String str2, String str3, String str4, int i, String str5, String str6, String str7, a aVar);

        void e(Object obj, String str, String str2, String str3, String str4, b bVar);

        void f(Object obj, String str, String str2, Integer num, int i, Integer num2, String str3, String str4, String str5, String str6, com.xunmeng.pinduoduo.wallet.common.network.a<CardEntity> aVar);

        void g(Object obj, String str, b bVar);

        void h(Object obj, String str, String str2, int i, String str3, com.xunmeng.pinduoduo.wallet.common.network.a<CardBindInfo> aVar);

        void i(Object obj, String str, String str2, com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface d extends com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a, com.xunmeng.pinduoduo.wallet.common.base.d<e> {
        @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a
        aa a();

        void b(Intent intent, Bundle bundle);

        void c(Object obj);

        void d(Object obj, String str, String str2);

        void e(List<Object> list);

        void f(JSONObject jSONObject);

        void g(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface e extends com.xunmeng.pinduoduo.wallet.common.base.e {
        Object A();

        void B();

        void C(String str);

        void D(String str, Runnable runnable);

        void aC();

        void aF();

        void aR();

        void aS(String str);

        void q(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar, CardEntity cardEntity);

        void t(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar);

        void u(CardBiz.c cVar);

        void v(Bundle bundle, Bundle bundle2, com.xunmeng.pinduoduo.wallet.common.fastbind.d dVar);

        void w(int i, HttpError httpError, Action action, int i2);

        void x(String str, Object obj);

        void y();

        void z(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar);
    }
}
