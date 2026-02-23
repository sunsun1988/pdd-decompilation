package com.xunmeng.pinduoduo.wallet.common.sms;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.sms.d;
import com.xunmeng.pinduoduo.wallet.common.sms.g;
import com.xunmeng.pinduoduo.wallet.common.sms.k;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final int f25651a;
    public g b;
    public final a c;
    public String d;
    public String e;
    private d m;
    private final Context n;
    private String o;
    private CardInfo p;
    private String q;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.sms.k$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: b */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            k.this.c.g();
            if (jSONObject != null) {
                k.this.e = jSONObject.optString("sign_seq");
                k.this.h();
                return;
            }
            k.this.c.d(0, null, null);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: c */
        public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
            int i2;
            k.this.c.g();
            if (httpError != null) {
                i2 = httpError.getError_code();
            } else {
                i2 = -1;
            }
            if (i2 == 2000056) {
                String error_msg = httpError.getError_msg();
                if (TextUtils.isEmpty(error_msg)) {
                    error_msg = ImString.get(R.string.wallet_common_tel_dialog_error);
                }
                k.this.j(error_msg, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.l

                    /* renamed from: a  reason: collision with root package name */
                    private final k.AnonymousClass2 f25655a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25655a.d(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25655a = this;
                    }
                }, null);
                return;
            }
            k.this.c.d(i, httpError, action);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(View view) {
            k.this.l();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.sms.k$4  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass4 extends com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.common.card.entity.e> {
        AnonymousClass4() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: b */
        public void onResponseSuccess(int i, com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
            k.this.c.g();
            if (eVar == null) {
                k.this.c.d(0, null, null);
                return;
            }
            k.this.c.c(eVar.payToken);
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: c */
        public void onResponseErrorWithAction(int i, HttpError httpError, com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, Action action) {
            int i2;
            String str;
            k.this.c.g();
            if (httpError != null) {
                i2 = httpError.getError_code();
            } else {
                i2 = 0;
            }
            if (httpError != null) {
                str = httpError.getError_msg();
            } else {
                str = com.pushsdk.a.d;
            }
            if (TextUtils.isEmpty(str)) {
                str = ImString.getString((int) R.string.wallet_common_err_network);
            }
            if (i2 == 2000061) {
                k.this.j(str, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.m

                    /* renamed from: a  reason: collision with root package name */
                    private final k.AnonymousClass4 f25656a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25656a.g(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25656a = this;
                    }
                }, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.n

                    /* renamed from: a  reason: collision with root package name */
                    private final k.AnonymousClass4 f25657a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25657a.f(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25657a = this;
                    }
                });
            } else if (i2 == 2000060) {
                k.this.j(str, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.o

                    /* renamed from: a  reason: collision with root package name */
                    private final k.AnonymousClass4 f25658a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25658a.e(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25658a = this;
                    }
                }, null);
            } else {
                k.this.j(str, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.p

                    /* renamed from: a  reason: collision with root package name */
                    private final k.AnonymousClass4 f25659a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f25659a.d(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25659a = this;
                    }
                }, null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(View view) {
            if (k.this.b != null && !k.this.b.isShowing()) {
                k.this.b.h();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(View view) {
            k.this.l();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(View view) {
            k.this.l();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(View view) {
            if (k.this.b != null) {
                k.this.k();
                k.this.b.i();
                k.this.g();
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void c(String str);

        void d(int i, HttpError httpError, Action action);

        void e();

        void f();

        void g();

        void h();
    }

    public void f(CardInfo cardInfo, String str, String str2) {
        this.p = cardInfo;
        this.o = str;
        this.q = str2;
        this.d = com.pushsdk.a.d;
        this.e = com.pushsdk.a.d;
        if (this.m == null) {
            d dVar = new d(this.n, this.f25651a, new d.a() { // from class: com.xunmeng.pinduoduo.wallet.common.sms.k.1
                @Override // com.xunmeng.pinduoduo.wallet.common.sms.d.a
                public void a() {
                    k.this.c.e();
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.d.a
                public void b(String str3) {
                    k.this.d = str3;
                    k.this.g();
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.sms.TelAuthDialog");
            this.m = dVar;
        }
        this.m.a(cardInfo);
        l();
    }

    public void g() {
        int i;
        String str = this.p.bindId;
        if (str == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075If", "0");
            this.c.d(0, null, null);
            return;
        }
        int i2 = this.f25651a;
        if (i2 == 1) {
            i = 1005;
        } else if (i2 == 2) {
            i = 1006;
        } else {
            i = BotMessageConstants.LOGIN_CODE_COUPON;
        }
        this.c.f();
        j.a(this.d, str, this.o, i, this.q, new AnonymousClass2());
    }

    public void h() {
        if (this.b == null) {
            g gVar = new g(this.n, com.pushsdk.a.d);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.sms.a_0");
            this.b = gVar;
            gVar.b = this.n.getResources().getColor(R.color.pdd_res_0x7f0603a8);
            this.b.d = new g.b() { // from class: com.xunmeng.pinduoduo.wallet.common.sms.k.3
                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void c(String str) {
                    if (k.this.b != null) {
                        k.this.b.dismiss();
                        k.this.i(str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void d() {
                    if (k.this.b != null) {
                        k.this.b.i();
                        k.this.g();
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void e() {
                    if (k.this.f25651a == 3) {
                        k.this.c.h();
                    } else {
                        k.this.l();
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void f() {
                    h.a(this);
                }
            };
        }
        this.b.e(this.d);
        this.b.f25649a = this.d;
        if (!this.b.isShowing()) {
            this.b.j();
            k();
        }
    }

    public void i(String str) {
        this.c.f();
        j.b(this.e, str, new AnonymousClass4());
    }

    public void j(String str, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        AlertDialogHelper.Builder onConfirm = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(this.n).content(str).confirm().onConfirm(onClickListener);
        if (onClickListener2 != null) {
            onClickListener = onClickListener2;
        }
        onConfirm.setOnCloseBtnClickListener(onClickListener).create().show();
    }

    public void k() {
        g gVar = this.b;
        if (gVar != null) {
            gVar.show();
        }
    }

    public void l() {
        d dVar = this.m;
        if (dVar != null) {
            dVar.show();
        }
    }

    public k(Context context, int i, a aVar) {
        this.f25651a = i;
        this.n = context;
        this.c = aVar;
    }
}
