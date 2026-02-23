package com.xunmeng.pinduoduo.wallet.common.widget.dialog;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.ScaleXSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletFaceIdentifyDialog extends BaseDialogFragment implements View.OnClickListener {
    private View t;
    private Runnable u;
    private String v;
    private String w;
    private String x;
    private a y;
    private boolean z = true;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c();

        void d();

        void e();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {
        private WeakReference<FragmentActivity> j;
        private com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a k;
        private String l;
        private String m;
        private String n;
        private String o;
        private a p;

        public b a(FragmentActivity fragmentActivity) {
            this.j = new WeakReference<>(fragmentActivity);
            return this;
        }

        public boolean h() {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            if (this.j == null) {
                z = true;
            } else {
                z = false;
            }
            if (WalletFaceIdentifyDialog.B(z, "not set Activity")) {
                return false;
            }
            if (this.k == null) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (WalletFaceIdentifyDialog.B(z2, "not set FaceAntiSpoofingCallback") || WalletFaceIdentifyDialog.B(TextUtils.isEmpty(this.l), "not set faceAppId")) {
                return false;
            }
            FragmentActivity fragmentActivity = this.j.get();
            if (fragmentActivity == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (WalletFaceIdentifyDialog.B(z3, "activity is null, may be recyclered") || WalletFaceIdentifyDialog.B(fragmentActivity.isFinishing(), "activity isFinishing")) {
                return false;
            }
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (supportFragmentManager == null) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!WalletFaceIdentifyDialog.B(z4, "supportFragmentManager is null") && !WalletFaceIdentifyDialog.B(supportFragmentManager.isDestroyed(), "supportFragmentManager is Destroyed")) {
                supportFragmentManager.beginTransaction().add(new WalletFaceIdentifyDialog().a(new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.dialog.d

                    /* renamed from: a  reason: collision with root package name */
                    private final WalletFaceIdentifyDialog.b f25679a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25679a.i();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25679a = this;
                    }
                }).e(this.m, this.n, this.o).A(this.p), "WalletFaceIdentifyDialog").commitAllowingStateLoss();
                return true;
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i() {
            boolean z;
            FragmentActivity fragmentActivity = this.j.get();
            if (fragmentActivity == null) {
                z = true;
            } else {
                z = false;
            }
            if (WalletFaceIdentifyDialog.B(z, "activity is null, may be recyclered") || WalletFaceIdentifyDialog.B(fragmentActivity.isFinishing(), "activity isFinishing")) {
                return;
            }
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().b(fragmentActivity, new b.a().k(this.l).n(this.k).l(true).j(1).q());
        }

        public b b(com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a aVar) {
            this.k = aVar;
            return this;
        }

        public b c(String str) {
            this.l = str;
            return this;
        }

        public b d(String str) {
            this.m = str;
            return this;
        }

        public b e(String str) {
            this.n = str;
            return this;
        }

        public b f(String str) {
            this.o = str;
            return this;
        }

        public b g(a aVar) {
            this.p = aVar;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean B(boolean z, String str) {
        if (z) {
            Logger.logW("DDPay.WalletFaceIdentifyDialog", str, "0");
        }
        return z;
    }

    public WalletFaceIdentifyDialog e(String str, String str2, String str3) {
        this.v = str;
        this.w = str2;
        this.x = str3;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c091a, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void d() {
        super.d();
        a aVar = this.y;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // android.support.v4.app.DialogFragment, com.xunmeng.android_ui.dialog.IDialog
    public void dismiss() {
        a aVar;
        if (getFragmentManager() != null) {
            super.dismissAllowingStateLoss();
            if (this.z && (aVar = this.y) != null) {
                aVar.c();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091c61) {
            if (this.u == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075IM", "0");
            } else if (aa.a()) {
            } else {
                Runnable runnable = this.u;
                this.u = null;
                runnable.run();
                a aVar = this.y;
                if (aVar != null) {
                    aVar.d();
                }
                this.z = false;
                dismiss();
            }
        } else if (id == R.id.pdd_res_0x7f091c60) {
            if (aa.a()) {
                return;
            }
            a aVar2 = this.y;
            if (aVar2 != null) {
                aVar2.e();
            }
            dismiss();
        } else if (id == R.id.pdd_res_0x7f0915ed) {
            dismiss();
            d();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        this.t = view.findViewById(R.id.pdd_res_0x7f091431);
        super.onViewCreated(view, bundle);
        IconView iconView = (IconView) view.findViewById(R.id.pdd_res_0x7f091c62);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c61);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c60);
        view.findViewById(R.id.pdd_res_0x7f0915ed).setOnClickListener(this);
        flexibleTextView.setOnClickListener(this);
        textView.setOnClickListener(this);
        DynamicImageRegistry.buildGlide(this.g, DynamicImageRegistry.DynamicImage.FACE_DETECT_ICON).into((ImageView) view.findViewById(R.id.pdd_res_0x7f090a79));
        if (TextUtils.isEmpty(this.v)) {
            SpannableString spannableString = new SpannableString(ImString.getString(R.string.wallet_common_face_identify_text, "\ue9e6"));
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(h.a("#25B513"));
            ScaleXSpan scaleXSpan = new ScaleXSpan(0.5f);
            spannableString.setSpan(new com.xunmeng.pinduoduo.wallet.common.widget.span.a(), 0, 1, 33);
            spannableString.setSpan(foregroundColorSpan, 0, 1, 33);
            spannableString.setSpan(scaleXSpan, 1, 2, 33);
            iconView.setText(spannableString);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) iconView.getLayoutParams();
            marginLayoutParams.topMargin = ScreenUtil.dip2px(18.0f);
            iconView.setLayoutParams(marginLayoutParams);
            iconView.setText(this.v);
            iconView.setTextSize(1, 17.0f);
        }
        if (TextUtils.isEmpty(this.w)) {
            flexibleTextView.setText(R.string.wallet_common_face_identify_confirm);
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) flexibleTextView.getLayoutParams();
            marginLayoutParams2.topMargin = ScreenUtil.dip2px(20.0f);
            marginLayoutParams2.bottomMargin = 0;
            flexibleTextView.setLayoutParams(marginLayoutParams2);
            flexibleTextView.setText(this.w);
        }
        if (TextUtils.isEmpty(this.x)) {
            textView.setVisibility(8);
            return;
        }
        l.O(textView, this.x);
        textView.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public WalletFaceIdentifyDialog A(a aVar) {
        this.y = aVar;
        return this;
    }

    public WalletFaceIdentifyDialog a(Runnable runnable) {
        this.u = runnable;
        return this;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View c() {
        return this.t;
    }
}
