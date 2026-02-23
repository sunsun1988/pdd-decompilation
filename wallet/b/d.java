package com.xunmeng.pinduoduo.wallet.b;

import android.content.Context;
import android.content.Intent;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.patternlock.PatternLockHelper;
import com.xunmeng.pinduoduo.wallet.u;
import com.xunmeng.pinduoduo.wallet.widget.SilentCheckSwitch;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final PDDFragment f25297a;
    public SilentCheckSwitch b;
    public View c;
    public TextView d;
    public a e;
    private final View n;
    private final int o = 1001;
    private final int p = 1002;
    private final int q = 1003;
    private final int r = 1004;
    public final View.OnClickListener f = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.b.e

        /* renamed from: a  reason: collision with root package name */
        private final d f25299a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25299a.l(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25299a = this;
        }
    };
    public final View.OnClickListener g = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.b.f

        /* renamed from: a  reason: collision with root package name */
        private final d f25300a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25300a.k(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25300a = this;
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(int i);
    }

    private void s() {
        FragmentActivity activity = this.f25297a.getActivity();
        if (activity != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", 1);
                jSONObject.put("biz_type", 1016);
            } catch (JSONException e) {
                Logger.w("DDPay.PatternLockSettingItem", e);
            }
            RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity, "wallet_passwd.html").s(jSONObject).x(1004, this.f25297a));
        }
    }

    private void t(String str) {
        Context context = this.f25297a.getContext();
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("state", 1);
            jSONObject.put("check_password", false);
            jSONObject.put("source_page", 2);
            jSONObject.put("pay_token", str);
        } catch (JSONException e) {
            Logger.w("DDPay.PatternLockSettingItem", e);
        }
        RouterService.getInstance().builder(context, "transac_wallet_pattern_lock.html").s(jSONObject).x(1001, this.f25297a).r();
    }

    private void u() {
        FragmentActivity activity = this.f25297a.getActivity();
        if (activity != null) {
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(activity).title(ImString.getStringForAop(this.f25297a, R.string.app_wallet_setting_item_pattern_lock_dialog_title)).content(ImString.getStringForAop(this.f25297a, R.string.app_wallet_setting_item_pattern_lock_dialog_content)).cancel(ImString.getStringForAop(this.f25297a, R.string.app_wallet_setting_item_pattern_lock_dialog_cancel)).confirm(ImString.getStringForAop(this.f25297a, R.string.app_wallet_setting_item_pattern_lock_dialog_confirm)).onConfirm(this.g).onCancel(this.f).setOnCloseBtnClickListener(this.f).show();
        }
    }

    private void v() {
        Context context = this.f25297a.getContext();
        if (context == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            int freezeMinute = PatternLockHelper.getFreezeMinute();
            if (freezeMinute > 0) {
                jSONObject.put("state", 1114116);
            } else {
                jSONObject.put("state", 65540);
            }
            jSONObject.put("freeze_minute", freezeMinute);
            jSONObject.put("check_password", false);
            jSONObject.put("source_page", 2);
        } catch (JSONException e) {
            Logger.w("DDPay.PatternLockSettingItem", e);
        }
        RouterService.getInstance().builder(context, "transac_wallet_pattern_lock.html").s(jSONObject).x(1003, this.f25297a).r();
    }

    private void x() {
        FragmentActivity activity = this.f25297a.getActivity();
        if (activity == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 1);
            jSONObject.put("biz_type", 1018);
        } catch (JSONException e) {
            Logger.w("DDPay.PatternLockSettingItem", e);
        }
        RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(activity, "wallet_passwd.html").s(jSONObject).x(1002, this.f25297a));
    }

    public void h(boolean z) {
        int i;
        View view = this.n;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            l.T(view, i);
            if (z) {
                EventTrackSafetyUtils.trackEvent(this.f25297a, EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(4615339));
            }
        }
    }

    public void i(boolean z) {
        int i;
        int i2;
        SilentCheckSwitch silentCheckSwitch = this.b;
        if (silentCheckSwitch != null) {
            silentCheckSwitch.setCheckedSilently(z);
            View view = this.c;
            if (view != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                l.T(view, i2);
                if (z) {
                    EventTrackSafetyUtils.trackEvent(this.f25297a, EventWrapper.wrap(EventStat.Op.IMPR), NewEventTrackerUtils.getPageMap(4617000));
                }
            }
            TextView textView = this.d;
            if (textView != null) {
                if (z) {
                    i = R.string.app_wallet_setting_item_pattern_lock_sub_tip_on;
                } else {
                    i = R.string.app_wallet_setting_item_pattern_lock_sub_tip_off;
                }
                textView.setText(i);
            }
        }
    }

    public void j(int i, Intent intent) {
        String f;
        String f2;
        Context context;
        boolean z = false;
        if (i == 1001) {
            if (intent != null && j.b(intent, "pattern_status", 1000) == 1002) {
                l.T(this.c, 0);
                this.d.setText(R.string.app_wallet_setting_item_pattern_lock_sub_tip_on);
                a aVar = this.e;
                if (aVar != null) {
                    aVar.a(1);
                    return;
                }
                return;
            }
            this.b.setCheckedSilently(false);
        } else if (i == 1002) {
            if (intent != null && (f2 = j.f(intent, "pay_token")) != null && (context = this.f25297a.getContext()) != null) {
                PDDFragment pDDFragment = this.f25297a;
                pDDFragment.showLoading(ImString.getStringForAop(pDDFragment, R.string.app_wallet_setting_item_pattern_lock_loading), LoadingType.MESSAGE);
                w(context, f2);
            } else {
                z = true;
            }
            if (z) {
                this.b.setCheckedSilently(true);
            }
        } else if (i == 1004) {
            if (intent != null && (f = j.f(intent, "pay_token")) != null) {
                t(f);
            } else {
                this.b.setCheckedSilently(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        this.b.setCheckedSilently(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        if (this.b.isChecked()) {
            EventTrackSafetyUtils.trackEvent(this.f25297a, EventWrapper.wrap(EventStat.Op.CLICK), NewEventTrackerUtils.getPageMap(4617000));
            v();
        }
    }

    public d(PDDFragment pDDFragment, View view) {
        this.f25297a = pDDFragment;
        this.n = view;
        if (pDDFragment instanceof a) {
            this.e = (a) pDDFragment;
        }
        if (view != null) {
            this.b = (SilentCheckSwitch) view.findViewById(R.id.pdd_res_0x7f0915f8);
            this.c = view.findViewById(R.id.pdd_res_0x7f091d88);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091a28);
            SilentCheckSwitch silentCheckSwitch = this.b;
            if (silentCheckSwitch != null) {
                silentCheckSwitch.setOnCheckedChangeListener(this);
            }
            View view2 = this.c;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.b.g

                    /* renamed from: a  reason: collision with root package name */
                    private final d f25301a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view3) {
                        this.f25301a.m(view3);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25301a = this;
                    }
                });
            }
        }
    }

    private void w(final Context context, String str) {
        new u().o(n.a(), str, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.b.d.1
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                PatternLockHelper.walletPatternLock = null;
                l.T(d.this.c, 8);
                d.this.d.setText(R.string.app_wallet_setting_item_pattern_lock_sub_tip_off);
                d.this.b.setCheckedSilently(false);
                d.this.f25297a.hideLoading();
                if (d.this.e != null) {
                    d.this.e.a(2);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                d.this.f25297a.hideLoading();
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.getStringForAop(context, R.string.app_wallet_pattern_lock_network_dialog_content)).cancel(ImString.getStringForAop(context, R.string.app_wallet_pattern_lock_network_dialog_cancel)).confirm(ImString.getStringForAop(context, R.string.app_wallet_pattern_lock_network_dialog_confirm)).onCancel(d.this.f).onConfirm(d.this.g).setOnCloseBtnClickListener(d.this.f).show();
            }
        });
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        String str;
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(4615339);
        if (this.b.isChecked()) {
            str = "1";
        } else {
            str = "0";
        }
        l.I(pageMap, "on_off", str);
        EventTrackSafetyUtils.trackEvent(this.f25297a, EventWrapper.wrap(EventStat.Op.CLICK), pageMap);
        if (this.b.isChecked()) {
            s();
        } else {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        x();
    }
}
