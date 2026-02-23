package com.xunmeng.pinduoduo.wallet.b;

import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.CompoundButton;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.fingerprint.FingerprintPayEnableActivity;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.widget.SilentCheckSwitch;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public PDDFragment f25293a;
    private boolean j;
    private View k;
    private SilentCheckSwitch l;
    private final View.OnClickListener m = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.b.b

        /* renamed from: a  reason: collision with root package name */
        private final a f25296a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25296a.h(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25296a = this;
        }
    };
    private com.xunmeng.pinduoduo.wallet.common.fingerprint.c i = new com.xunmeng.pinduoduo.wallet.common.fingerprint.c();

    public void c(int i) {
        boolean z;
        boolean z2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zZ\u0005\u0007%d", "0", Integer.valueOf(i));
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.j = z2;
        if (!z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ai", "0");
            n(false);
        } else if (!this.i.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Aj", "0");
            n(false);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ak", "0");
            n(true);
            q();
        }
    }

    private void n(boolean z) {
        int i;
        View view = this.k;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            l.T(view, i);
        }
    }

    private void o() {
        FragmentActivity activity;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Al", "0");
        PDDFragment pDDFragment = this.f25293a;
        if (pDDFragment != null && pDDFragment.isAdded() && (activity = this.f25293a.getActivity()) != null) {
            if (!this.i.c()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075An", "0");
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(activity).content(ImString.getString((int) R.string.app_wallet_finger_setting_open_title_new)).confirm(ImString.getString((int) R.string.wallet_common_err_known)).onConfirm(this.m).setOnCloseBtnClickListener(this.m).show();
                return;
            }
            this.f25293a.startActivityForResult(new Intent(activity, FingerprintPayEnableActivity.class), 2);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Am", "0");
        f(false);
    }

    private void p() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zX", "0");
        FragmentActivity activity = this.f25293a.getActivity();
        if (activity == null) {
            return;
        }
        j.w().c("wallet_disable_biometric_pop").b(r.a(com.xunmeng.pinduoduo.wallet.common.util.a.a("biometric_pop")).buildUpon().appendQueryParameter("type", "1").toString()).s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.wallet.b.a.1
            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void b(com.xunmeng.pinduoduo.popup.highlayer.a aVar, int i, String str) {
                super.b(aVar, i, str);
                Logger.logE("DDPay.FingerprintPaySettingItem", "load error." + i + str, "0");
                a.this.f25293a.showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT);
                a.this.d();
            }

            @Override // com.xunmeng.pinduoduo.popup.highlayer.e
            public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                JSONObject jSONObject;
                int i;
                super.e(aVar, popupState, popupState2);
                if (popupState2 != PopupState.DISMISSED) {
                    return;
                }
                Object completeResult = aVar.getCompleteResult();
                if (completeResult instanceof JSONObject) {
                    jSONObject = (JSONObject) completeResult;
                } else {
                    jSONObject = null;
                }
                if (jSONObject != null) {
                    i = jSONObject.optInt("close_type");
                } else {
                    i = 0;
                }
                if (i == 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075zX", "0");
                    a.this.f25293a.showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT);
                    a.this.d();
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075zY", "0");
                a.this.f(true);
            }
        }).r(c.b).A(activity);
    }

    private void q() {
        SilentCheckSwitch silentCheckSwitch = this.l;
        if (silentCheckSwitch != null) {
            boolean isChecked = silentCheckSwitch.isChecked();
            boolean z = this.j;
            if (isChecked != z) {
                this.l.setCheckedSilently(z);
            }
        }
    }

    public void d() {
        com.xunmeng.pinduoduo.wallet.common.fingerprint.d.b(new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.b.a.2
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075zW", "0");
                a.this.f(true);
                ToastUtil.showCustomToast(ImString.get(R.string.wallet_common_finger_toast_disable_failed));
                if (a.this.f25293a != null && a.this.f25293a.isAdded()) {
                    a.this.f25293a.hideLoading();
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Aq", "0");
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ar", "0");
                a.this.f(false);
                if (a.this.f25293a != null && a.this.f25293a.isAdded()) {
                    a.this.f25293a.hideLoading();
                } else {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075Aq", "0");
                }
            }
        });
    }

    public void f(boolean z) {
        this.j = z;
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ao", "0");
        f(false);
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (this.l.isChecked()) {
            o();
        } else {
            p();
        }
    }

    public a(PDDFragment pDDFragment, View view, SilentCheckSwitch silentCheckSwitch) {
        this.f25293a = pDDFragment;
        this.k = view;
        this.l = silentCheckSwitch;
        if (silentCheckSwitch != null) {
            silentCheckSwitch.setOnCheckedChangeListener(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(JSONObject jSONObject) {
    }

    public void b(boolean z) {
        n(z);
    }

    public void e() {
        q();
    }
}
