package com.xunmeng.pinduoduo.wallet.pay.internal.confirm;

import android.view.View;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.PayResultInfo;
import com.xunmeng.pinduoduo.wallet.common.auth.status.ChallengeFactorResp;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.DeductIncreaseParam;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import com.xunmeng.pinduoduo.wallet.pay.internal.entry.PayEntryExtraArgs;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class z {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a extends com.xunmeng.pinduoduo.wallet.common.base.d<b> {
        void A(com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, String str);

        void a();

        void b();

        void c(PayTypeData payTypeData);

        void d();

        void e();

        void f(String str);

        void g(String str, String str2);

        void h(com.xunmeng.pinduoduo.wallet.pay.internal.data.g gVar);

        void i(com.xunmeng.pinduoduo.wallet.pay.internal.data.h hVar);

        void j(String str);

        void k(boolean z);

        void l(boolean z, String str);

        void m(boolean z);

        void n(String str);

        void o(String str);

        void p(ChallengeFactorResp challengeFactorResp, String str, String str2);

        void s(String str, String str2, String str3);

        void t(String str, String str2, String str3, boolean z);

        boolean u();

        void v();

        void w(String str, String str2, boolean z);

        void x(com.xunmeng.pinduoduo.wallet.pay.internal.data.f fVar);

        void y(int i, HttpError httpError, Action action);

        void z(DeductIncreaseParam deductIncreaseParam, String str);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b extends com.xunmeng.pinduoduo.wallet.common.base.e {
        void A(ChallengeFactorResp challengeFactorResp, String str);

        void B(String str);

        void C(String str);

        void D(String str);

        void E(boolean z);

        void F(boolean z);

        void G();

        void H(boolean z);

        void I(DeductIncreaseParam deductIncreaseParam, String str);

        void K(boolean z);

        void aC();

        void aF();

        void aK(PayResultInfo payResultInfo, PayEntryExtraArgs payEntryExtraArgs);

        void aL(com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar);

        void aM();

        void aN(View.OnClickListener onClickListener);

        void aO(String str);

        void aP(String str);

        void aQ(String str, String str2);

        void aR(JSONObject jSONObject);

        void aS(String str, String str2);

        void aT(com.xunmeng.pinduoduo.wallet.pay.internal.data.e eVar, String str);

        void ar(boolean z, boolean z2);

        void as();

        void at(ErrorInfo errorInfo);

        void au();

        void aw(PayResultInfo payResultInfo);

        void s();

        void t();

        void u();

        void v();

        void w();

        void x();

        boolean z();
    }
}
