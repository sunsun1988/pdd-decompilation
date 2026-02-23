package com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel;

import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.a.h;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO;
import com.xunmeng.pinduoduo.wallet.common.card.entity.b;
import com.xunmeng.pinduoduo.wallet.common.card.entity.e;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.card.p;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class BaseForgetPwdViewModel extends BaseAccountBizViewModel<h> {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BaseForgetPwdViewModel$3  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass3 implements o.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f25407a;

        @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
        public void d(int i, HttpError httpError, Action action) {
            String str;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075C5\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
            BaseForgetPwdViewModel.this.k();
            ErrorInfo errorInfo = new ErrorInfo();
            if (httpError != null) {
                i = httpError.getError_code();
            }
            errorInfo.errorCode = i;
            if (httpError != null) {
                str = httpError.getError_msg();
            } else {
                str = ImString.get(R.string.wallet_common_err_network);
            }
            errorInfo.errorMsg = str;
            errorInfo.action = action;
            BaseForgetPwdViewModel.this.n(errorInfo);
        }

        AnonymousClass3(String str) {
            this.f25407a = str;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
        public void c(e eVar) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075C3", "0");
            if (eVar == null) {
                d(0, null, null);
                return;
            }
            BaseForgetPwdViewModel.this.k();
            BaseForgetPwdViewModel.this.e().d(eVar);
            BaseForgetPwdViewModel.this.f().getChannel("event_show_reset_pwd_page", e.class).postValue(eVar);
            AMNotification.get().broadcast("onWalletBankCardBindSuccess", com.pushsdk.a.d);
            MessageCenter.getInstance().send(new Message0("onWalletBankCardBindSuccess"));
            if (l.R("1", this.f25407a)) {
                q.b("DDPay.BaseForgetPwdViewModel#signBankCard", com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.a.f25416a, 500L);
            }
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.card.o.b
        public void f() {
            p.a(this);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f25408a;
        public String b;
        public String c;
        public int d;
        public NoSecretNewStyleVO e;

        public String toString() {
            return "VerifySMSViewData{phoneNo='" + this.f25408a + "', cardId='" + this.b + "', bankName='" + this.c + "', verifyCodeLength=" + this.d + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void q() {
        x(null);
    }

    public void t(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bz\u0005\u0007%s", "0", jSONObject);
        e().e(jSONObject);
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        o(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BaseForgetPwdViewModel.2
            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str, boolean z) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075C8\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
                BaseForgetPwdViewModel.this.f().getChannel("bind_card_sms_countdown_stop").setValue(Boolean.TRUE);
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str) {
                if (i != 0) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Bv\u0005\u0007%d", "0", Integer.valueOf(i));
                } else if (TextUtils.isEmpty(str)) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075C0", "0");
                } else {
                    BaseForgetPwdViewModel.this.h(ImString.getString((int) R.string.wallet_common_face_identify_confirm_success_toast));
                    BaseForgetPwdViewModel.this.x(str);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BaseAccountBizViewModel
    /* renamed from: p */
    public h d() {
        return new h();
    }

    public void r(String str, String str2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075By", "0");
        i();
        e().p(str, str2, new AnonymousClass3(str2));
    }

    public a u() {
        a aVar = new a();
        aVar.b = e().h.cardId;
        aVar.c = e().h.bankName;
        aVar.f25408a = e().g.d;
        aVar.d = e().k;
        aVar.e = e().l;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075BT\u0005\u0007%s", "0", aVar);
        return aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(String str) {
        j();
        e().o(str, new o.a() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.viewmodel.BaseForgetPwdViewModel.1
            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.a
            public void c(int i, HttpError httpError, Action action) {
                String string;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075BU\u0005\u0007%s", "0", Integer.valueOf(i));
                BaseForgetPwdViewModel.this.k();
                if (httpError != null && httpError.getError_code() == 2000367) {
                    BaseForgetPwdViewModel.this.y();
                    return;
                }
                ErrorInfo errorInfo = new ErrorInfo();
                if (httpError != null) {
                    i = httpError.getError_code();
                }
                errorInfo.errorCode = i;
                if (httpError != null) {
                    string = httpError.getError_msg();
                } else {
                    string = ImString.getString((int) R.string.wallet_common_error_unknown);
                }
                errorInfo.errorMsg = string;
                errorInfo.action = action;
                BaseForgetPwdViewModel.this.n(errorInfo);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.card.o.a
            public void b(b bVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Bx", "0");
                BaseForgetPwdViewModel.this.k();
                if (bVar == null) {
                    c(0, null, null);
                    return;
                }
                String str2 = bVar.f25486a;
                BaseForgetPwdViewModel.this.e().j = str2;
                BaseForgetPwdViewModel.this.e().k = bVar.b;
                BaseForgetPwdViewModel.this.e().l = bVar.f;
                if (!TextUtils.isEmpty(str2)) {
                    BaseForgetPwdViewModel.this.f().getChannel("event_show_auth_sms_page").postValue(BaseForgetPwdViewModel.this.u());
                } else {
                    BaseForgetPwdViewModel.this.m(ImString.getString((int) R.string.wallet_common_error_unknown));
                }
            }
        });
    }

    public void s() {
        q();
    }
}
