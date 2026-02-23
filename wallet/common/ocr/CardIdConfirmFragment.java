package com.xunmeng.pinduoduo.wallet.common.ocr;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.almighty.ocr.AlmightyOcrDetector;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.ocr.b.a;
import com.xunmeng.pinduoduo.wallet.common.ocr.model.CardIdConfirmViewModel;
import com.xunmeng.pinduoduo.wallet.common.util.DynamicImageRegistry;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import java.util.ArrayList;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class CardIdConfirmFragment extends WalletBaseFragment implements View.OnClickListener, a.InterfaceC0938a {
    @EventTrackInfo(key = "type")
    private int cardDetectType;
    private View m;
    private int n;
    private JSONObject o;
    private View p;
    private com.xunmeng.pinduoduo.wallet.common.ocr.b.a q;
    private ImageView r;
    private ImageView s;
    private ImageView t;
    private String u;
    private CardIdConfirmViewModel v;
    @EventTrackInfo(key = "page_sn", value = "78227")
    private String pageSn = "78227";
    @EventTrackInfo(key = "page_name", value = "card_confirm")
    private String pageName = "card_confirm";
    private final o w = o.a();
    private boolean x = false;
    private final Runnable y = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.e

        /* renamed from: a  reason: collision with root package name */
        private final CardIdConfirmFragment f25603a;

        @Override // java.lang.Runnable
        public void run() {
            this.f25603a.l();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25603a = this;
        }
    };
    private final View.OnClickListener z = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.f

        /* renamed from: a  reason: collision with root package name */
        private final CardIdConfirmFragment f25604a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25604a.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25604a = this;
        }
    };

    private void A() {
        this.v.a(getLifecycle());
        this.v.d().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.g

            /* renamed from: a  reason: collision with root package name */
            private final CardIdConfirmFragment f25605a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25605a.j((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25605a = this;
            }
        });
        this.v.e().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.h

            /* renamed from: a  reason: collision with root package name */
            private final CardIdConfirmFragment f25606a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25606a.i((String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25606a = this;
            }
        });
        this.v.c().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.i

            /* renamed from: a  reason: collision with root package name */
            private final CardIdConfirmFragment f25607a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25607a.h((Integer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25607a = this;
            }
        });
    }

    private void C(com.xunmeng.pinduoduo.wallet.common.ocr.model.a aVar) {
        DynamicImageRegistry.DynamicImage dynamicImage;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hw", "0");
        if (aVar.g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Hx", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.t, 0);
            Context context = getContext();
            if (this.n == 2) {
                dynamicImage = DynamicImageRegistry.DynamicImage.OCR_RESULT_BANK_DEFAULT;
            } else {
                dynamicImage = DynamicImageRegistry.DynamicImage.OCR_RESULT_ID_DEFAULT;
            }
            DynamicImageRegistry.buildGlide(context, dynamicImage).into(this.t);
            this.x = true;
            this.w.b(requireContext(), this.n, null);
            this.w.g(getContext(), this.v);
            this.w.d(null);
            final String str = aVar.b;
            Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this, str) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.l

                /* renamed from: a  reason: collision with root package name */
                private final CardIdConfirmFragment f25610a;
                private final String b;

                @Override // android.os.MessageQueue.IdleHandler
                public boolean queueIdle() {
                    return this.f25610a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25610a = this;
                    this.b = str;
                }
            });
            return;
        }
        this.x = false;
        this.v.c().setValue(3);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.ocr.b.a.InterfaceC0938a
    public void a(boolean z, String str) {
        this.p.setEnabled(true);
        this.u = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(DialogInterface dialogInterface) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075ID", "0");
        if (this.x) {
            this.w.p(getContext()).d(AlmightyOcrDetector.ReportResult.DISCARD);
        }
        ITracker.event().with(this).impr().pageElSn(4022268).track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(String str) {
        if (this.w.n(this.n, str)) {
            this.v.c().setValue(1);
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view, boolean z) {
        if (z) {
            ITracker.event().with(this).pageElSn(4021552).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Integer num) {
        if (num == null) {
            return;
        }
        Logger.logI("DDPay.CardIdConfirmFragment", "[onRecognizeStateChange] : " + num, "0");
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b(num);
        if (b != 1) {
            if (b != 2) {
                if (b == 3) {
                    hideLoading();
                    com.xunmeng.pinduoduo.aop_defensor.l.T((View) this.q, 0);
                    this.q.setListener(this);
                    this.q.setNo(this.v.b().c);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.r, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                    com.xunmeng.pinduoduo.aop_defensor.l.U(this.t, 8);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.CardIdConfirmFragment#FAILURE", this.y);
            return;
        }
        showLoading(ImString.get(R.string.wallet_common_ocr_from_album_in_recognizing), true, LoadingType.MESSAGE.name);
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.y);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.CardIdConfirmFragment#RECOGNIZING", this.y, 5000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str) {
        Bitmap B;
        if (str != null && (B = this.w.B(str)) != null) {
            this.s.setImageBitmap(B);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str) {
        Bitmap B;
        if (str != null && (B = this.w.B(str)) != null) {
            this.r.setImageBitmap(B);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        Integer value = this.v.c().getValue();
        if (value != null && com.xunmeng.pinduoduo.aop_defensor.p.b(value) == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075I4", "0");
            return true;
        }
        if (this.x) {
            this.w.p(getContext()).d(AlmightyOcrDetector.ReportResult.DISCARD);
        } else {
            this.w.q(this.n).c(AlmightyOcrDetector.ReportResult.DISCARD);
        }
        return super.onBackPressed();
    }

    private void B(View view) {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        ((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091656)).setOnTitleBarListener(new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.CardIdConfirmFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                CardIdConfirmFragment.this.onActivityBackPressed();
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.title);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091650);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f09051e);
        this.p = findViewById;
        findViewById.setOnClickListener(this);
        this.m = view.findViewById(R.id.pdd_res_0x7f090ca4);
        this.r = (ImageView) view.findViewById(R.id.pdd_res_0x7f0903f4);
        this.s = (ImageView) view.findViewById(R.id.pdd_res_0x7f0903e6);
        this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f0903e8);
        float dip2px = ScreenUtil.dip2px(10.0f);
        ((BorderTextView) view.findViewById(R.id.pdd_res_0x7f09198d)).setFourCornerRadius(new float[]{0.0f, 0.0f, 0.0f, 0.0f, dip2px, dip2px, dip2px, dip2px});
        this.v.f(this.o);
        if (this.n == 1) {
            this.q = (com.xunmeng.pinduoduo.wallet.common.ocr.b.a) view.findViewById(R.id.pdd_res_0x7f090907);
        } else {
            this.q = (com.xunmeng.pinduoduo.wallet.common.ocr.b.a) view.findViewById(R.id.pdd_res_0x7f090315);
        }
        if (this.n == 1) {
            textView.setText(R.string.wallet_common_identity_confirm);
            textView2.setText(R.string.wallet_common_identity_tips);
        }
        this.q.a(new View.OnFocusChangeListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.j

            /* renamed from: a  reason: collision with root package name */
            private final CardIdConfirmFragment f25608a;

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z) {
                this.f25608a.g(view2, z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25608a = this;
            }
        });
        this.q.setOnInputEditViewClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.k

            /* renamed from: a  reason: collision with root package name */
            private final CardIdConfirmFragment f25609a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f25609a.f(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25609a = this;
            }
        });
        registerWalletKeyboardEt(this.q.getEditView());
        C(this.v.b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D */
    public void l() {
        int i;
        int i2;
        Context context = getContext();
        if (context == null) {
            return;
        }
        Integer value = this.v.c().getValue();
        if (value != null && com.xunmeng.pinduoduo.aop_defensor.p.b(value) != 3 && com.xunmeng.pinduoduo.aop_defensor.p.b(value) != 0) {
            com.xunmeng.pinduoduo.wallet.common.util.q.c(this.y);
            hideLoading();
            if (this.x) {
                this.w.o();
            }
            AlertDialogHelper.Builder a2 = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context);
            if (this.n == 2) {
                i = R.string.wallet_common_bank_ocr_from_album_failure_content_text;
            } else {
                i = R.string.wallet_common_identity_ocr_from_album_failure_content_text;
            }
            AlertDialogHelper.Builder title = a2.title(ImString.get(i));
            if (this.n == 2) {
                i2 = R.string.wallet_common_ocr_manually_input_bank_card_number;
            } else {
                i2 = R.string.wallet_common_ocr_manually_input_identity_card_number;
            }
            title.cancel(ImString.get(i2)).confirm(ImString.get(R.string.wallet_common_ocr_from_album_reselect_card)).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.m

                /* renamed from: a  reason: collision with root package name */
                private final CardIdConfirmFragment f25611a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25611a.d(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25611a = this;
                }
            }).onConfirm(this.z).setOnCloseBtnClickListener(this.z).onShow(new DialogInterface.OnShowListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.ocr.n

                /* renamed from: a  reason: collision with root package name */
                private final CardIdConfirmFragment f25613a;

                @Override // android.content.DialogInterface.OnShowListener
                public void onShow(DialogInterface dialogInterface) {
                    this.f25613a.c(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25613a = this;
                }
            }).create().show();
            return;
        }
        Logger.logI("DDPay.CardIdConfirmFragment", "[showOcrTimeoutDialog] abort, cuz recognition is success or not initialized yet,  with state = " + value, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        if (getActivity() != null && !com.xunmeng.pinduoduo.util.aa.a()) {
            ITracker.event().with(this).pageElSn(4022269).click().track();
            o.E();
            o.C(this, null, 18);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ITracker.event().with(this).pageElSn(4022343).click().track();
            o.E();
            activity.setResult(-1, new Intent());
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        ITracker.event().with(this).pageElSn(4021552).click().track();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0922, viewGroup, false);
        B(inflate);
        return inflate;
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 18) {
            if (i2 != -1) {
                if (i2 == 0) {
                    finish();
                    return;
                }
                return;
            }
            ArrayList<String> k = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "select_result");
            if (k != null && !k.isEmpty()) {
                this.v.b().e((String) com.xunmeng.pinduoduo.aop_defensor.l.y(k, 0));
                C(this.v.b());
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Hu", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof FragmentActivity) {
            this.v = (CardIdConfirmViewModel) ViewModelProviders.of((FragmentActivity) context).get(CardIdConfirmViewModel.class);
            A();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        FragmentActivity activity;
        AlmightyOcrDetector.ReportResult reportResult;
        if (view.getId() != R.id.pdd_res_0x7f09051e || (activity = getActivity()) == null) {
            return;
        }
        String no = this.q.getNo();
        if (no != null) {
            no = com.xunmeng.pinduoduo.aop_defensor.l.l(no).replace(" ", com.pushsdk.a.d);
        }
        if (!TextUtils.equals(this.v.b().d, no)) {
            reportResult = AlmightyOcrDetector.ReportResult.WRONG;
        } else {
            reportResult = AlmightyOcrDetector.ReportResult.OK;
        }
        if (this.x) {
            this.w.p(getContext()).d(reportResult);
        } else {
            this.w.q(this.n).c(reportResult);
        }
        if (!TextUtils.isEmpty(this.u)) {
            Logger.logE("DDPay.CardIdConfirmFragment", "[onConfirmClick] with illegal card format message: " + this.u, "0");
        }
        if (this.x) {
            o.E();
        }
        Intent intent = new Intent();
        intent.putExtra("SCAN_RESULT_KEY", no);
        intent.putExtra("CARD_IDENTITY_NAME_KEY", this.v.b().f25612a);
        activity.setResult(-1, intent);
        activity.finish();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        this.o = g;
        this.n = 2;
        if (g != null) {
            this.n = g.optInt("CARD_BIZ_TYPE_KEY", 2);
        }
        if (this.n == 2) {
            i = 1;
        } else {
            i = 0;
        }
        this.cardDetectType = i;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.x) {
            this.w.k(getContext());
        }
    }
}
