package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity;
import com.xunmeng.pinduoduo.wallet.common.card.aa;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class n {
    public final WeakReference<PasswdFragment> b;
    public aa c;
    private final o.c j = com.xunmeng.pinduoduo.wallet.common.d.a.a();

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.popup.highlayer.a.b f25441a = null;

    private boolean k(PasswdFragment passwdFragment) {
        FragmentActivity activity;
        if (this.f25441a == null || (activity = passwdFragment.getActivity()) == null || this.f25441a.s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.n.1
            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
                FragmentActivity activity2;
                PasswdFragment passwdFragment2 = n.this.b.get();
                if (passwdFragment2 != null && (activity2 = passwdFragment2.getActivity()) != null) {
                    n.this.f25441a = null;
                    activity2.onBackPressed();
                }
            }

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                if (popupState2 == PopupState.IMPRN) {
                    com.xunmeng.pinduoduo.wallet.common.e.a.b("2");
                } else if (popupState2 == PopupState.DISMISSED) {
                    n.this.f25441a = null;
                }
            }
        }).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.o
            private final n b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject) {
                this.b.h(jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).A(activity) == null) {
            return false;
        }
        return true;
    }

    private View.OnClickListener m() {
        return new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.q

            /* renamed from: a  reason: collision with root package name */
            private final n f25445a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25445a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25445a = this;
            }
        };
    }

    public boolean d() {
        PasswdFragment passwdFragment = this.b.get();
        if (passwdFragment == null) {
            return false;
        }
        if (passwdFragment.getActivity() instanceof BankCardActivity) {
            return k(passwdFragment);
        }
        return l(passwdFragment);
    }

    public void e(Object obj) {
        String str;
        o.c cVar = this.j;
        aa aaVar = this.c;
        if (aaVar != null) {
            str = aaVar.z();
        } else {
            str = com.pushsdk.a.d;
        }
        cVar.i(obj, "2", str, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.n.2
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logE("DDPay.PasswordRetainPopupManager", "[requestRetainPopupInfo] error with code: " + i, "0");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00075Cx", "0");
                } else if (n.this.f25441a == null) {
                    n.this.f25441a = com.xunmeng.pinduoduo.wallet.common.e.b.a(jSONObject);
                } else {
                    n.this.f25441a.e(jSONObject);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        PasswdFragment passwdFragment = this.b.get();
        if (passwdFragment != null) {
            passwdFragment.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        FragmentActivity activity;
        PasswdFragment passwdFragment = this.b.get();
        if (passwdFragment != null && (activity = passwdFragment.getActivity()) != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(JSONObject jSONObject) {
        CompleteModel completeModel = (CompleteModel) JSONFormatUtils.fromJson(jSONObject, CompleteModel.class);
        if (completeModel != null && completeModel.type == 2) {
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.PasswordRetainPopupManager#dismissWithHost", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.r

                /* renamed from: a  reason: collision with root package name */
                private final n f25446a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25446a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25446a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        FragmentActivity activity;
        PasswdFragment passwdFragment = this.b.get();
        if (passwdFragment != null && (activity = passwdFragment.getActivity()) != null) {
            this.f25441a = null;
            activity.onBackPressed();
        }
    }

    public n(PasswdFragment passwdFragment) {
        this.b = new WeakReference<>(passwdFragment);
    }

    private boolean l(PasswdFragment passwdFragment) {
        Context context;
        if (passwdFragment.e() != 2 || (context = passwdFragment.getContext()) == null) {
            return false;
        }
        com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.get(R.string.wallet_common_retain_reset_passwd)).cancel(ImString.get(R.string.wallet_common_retain_reset_password_left)).confirm(ImString.get(R.string.wallet_common_retain_reset_password_right)).onConfirm(m()).setOnCloseBtnClickListener(m()).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.p

            /* renamed from: a  reason: collision with root package name */
            private final n f25444a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25444a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25444a = this;
            }
        }).show();
        return true;
    }
}
