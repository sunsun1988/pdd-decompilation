package com.xunmeng.pinduoduo.pay_ui.unipayment.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.pay_core.biz.PayBiz;
import com.xunmeng.pinduoduo.pay_core.common.PayResult;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayMethodInfo;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.widget.PaymentPICCView;
import com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class UniPaymentDialogImpl extends DialogFragment implements com.xunmeng.pinduoduo.pay_core.unipayment.b.c, i.a {
    public static com.android.efix.a b;
    private View q;
    private RecyclerView r;
    private i s;
    private com.xunmeng.pinduoduo.pay_core.unipayment.b.b t;
    private com.xunmeng.pinduoduo.pay_core.unipayment.c u;
    private com.xunmeng.pinduoduo.pay_core.common.b.a v;
    private a w;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a();
    }

    private void A() {
        float f;
        float f2;
        float f3;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22587).f1422a) {
            return;
        }
        boolean A = com.xunmeng.pinduoduo.app_pay.a.A();
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.q.findViewById(R.id.pdd_res_0x7f0913fb).getLayoutParams();
        if (layoutParams != null) {
            if (A) {
                f3 = 56.0f;
            } else {
                f3 = 48.0f;
            }
            layoutParams.height = ScreenUtil.dip2px(f3);
        }
        TextView textView = (TextView) this.q.findViewById(R.id.pdd_res_0x7f091a30);
        float f4 = 20.0f;
        if (A) {
            f = 20.0f;
        } else {
            f = 17.0f;
        }
        textView.setTextSize(1, f);
        IconView iconView = (IconView) this.q.findViewById(R.id.pdd_res_0x7f090b79);
        if (A) {
            f2 = 16.0f;
        } else {
            f2 = 13.0f;
        }
        iconView.setTextSize(f2);
        TextView textView2 = (TextView) this.q.findViewById(R.id.pdd_res_0x7f091a2f);
        if (!A) {
            f4 = 17.0f;
        }
        textView2.setTextSize(1, f4);
    }

    private void B() {
        List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22589).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar = this.t;
        if (bVar != null && !bVar.h().isEmpty()) {
            C(this.t);
            if (this.t.f18914a != null) {
                list = this.t.f18914a.t;
            } else {
                list = null;
            }
            i(list);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074iv\u0005\u0007%s", "0", this.t);
        E(true);
    }

    private void C(com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, b, false, 22591).f1422a) {
            return;
        }
        i iVar = this.s;
        if (iVar == null) {
            i iVar2 = new i(bVar, this);
            this.s = iVar2;
            iVar2.b = this.v;
            this.r.setAdapter(this.s);
            RecyclerView recyclerView = this.r;
            i iVar3 = this.s;
            new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView, iVar3, iVar3)).startTracking(true);
            return;
        }
        iVar.b = this.v;
        this.s.d(bVar);
    }

    private void D() {
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22599).f1422a || aa.b(1000L)) {
            return;
        }
        com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar = this.t;
        if (bVar != null) {
            dVar = bVar.f18914a;
        } else {
            dVar = null;
        }
        if (dVar != null) {
            a aVar = this.w;
            if (aVar != null) {
                aVar.a();
            }
            com.xunmeng.pinduoduo.pay_core.common.b.a aVar2 = this.v;
            if (aVar2 != null) {
                aVar2.b(dVar.b);
                return;
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074iU\u0005\u0007%s", "0", this.t);
    }

    private void E(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 22602).f1422a) {
            return;
        }
        if (getFragmentManager() != null) {
            dismissAllowingStateLoss();
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074iV", "0");
        }
        com.xunmeng.pinduoduo.pay_core.common.b.a aVar = this.v;
        if (aVar != null) {
            aVar.c();
        }
        if (z) {
            F();
        }
    }

    private void F() {
        com.xunmeng.pinduoduo.pay_core.unipayment.c cVar;
        IPaymentService.a aVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 22605).f1422a && (cVar = this.u) != null && cVar.k == PayBiz.ORDER_CONFIRM_RECEIPT && (aVar = this.u.i) != null) {
            aVar.b(new PayResult());
        }
    }

    private void x() {
        PayMethodInfo payMethodInfo;
        List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list;
        List<PayChannel.IconContentVO> list2;
        List<StyleTextEntity> list3;
        SpannableStringBuilder spannableStringBuilder;
        com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar;
        List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list4;
        if (com.android.efix.d.c(new Object[0], this, b, false, 22579).f1422a) {
            return;
        }
        A();
        com.xunmeng.pinduoduo.pay_core.unipayment.c cVar = this.u;
        if (cVar != null) {
            payMethodInfo = cVar.b;
        } else {
            payMethodInfo = null;
        }
        TextView textView = (TextView) this.q.findViewById(R.id.pdd_res_0x7f091a2f);
        if (textView != null) {
            com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar = this.t;
            if (bVar != null) {
                dVar = bVar.f18914a;
            } else {
                dVar = null;
            }
            if (dVar != null) {
                list4 = dVar.t;
            } else {
                list4 = null;
            }
            i(list4);
            textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.a

                /* renamed from: a  reason: collision with root package name */
                private final UniPaymentDialogImpl f18934a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18934a.o(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18934a = this;
                }
            });
        }
        TextView textView2 = (TextView) this.q.findViewById(R.id.pdd_res_0x7f090b79);
        if (textView2 != null) {
            textView2.setTextColor(637534208);
            textView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.b

                /* renamed from: a  reason: collision with root package name */
                private final UniPaymentDialogImpl f18935a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18935a.n(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18935a = this;
                }
            });
        }
        this.q.findViewById(R.id.pdd_res_0x7f091cfa).setBackgroundColor(218103808);
        TextView textView3 = (TextView) this.q.findViewById(R.id.pdd_res_0x7f091c7d);
        if (textView3 != null) {
            if (payMethodInfo != null) {
                list2 = payMethodInfo.channelListTips;
            } else {
                list2 = null;
            }
            if (list2 != null) {
                list3 = com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.c(list2);
            } else {
                list3 = null;
            }
            if (list3 != null) {
                spannableStringBuilder = RichTextUtil.getStyleTextAndImageFromNet(list3, textView3);
            } else {
                spannableStringBuilder = null;
            }
            if (!TextUtils.isEmpty(spannableStringBuilder)) {
                textView3.setVisibility(0);
                l.O(textView3, spannableStringBuilder);
            } else {
                textView3.setVisibility(8);
            }
        }
        CountDownTextView countDownTextView = (CountDownTextView) this.q.findViewById(R.id.pdd_res_0x7f091761);
        if (countDownTextView != null) {
            if (payMethodInfo != null) {
                list = payMethodInfo.bottomBenefitContents;
            } else {
                list = null;
            }
            y(countDownTextView, list, null);
        }
        this.r = (RecyclerView) this.q.findViewById(R.id.pdd_res_0x7f091474);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        linearLayoutManager.setAutoMeasureEnabled(true);
        this.r.setLayoutManager(linearLayoutManager);
        View findViewById = this.q.findViewById(R.id.pdd_res_0x7f091dc8);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.c

                /* renamed from: a  reason: collision with root package name */
                private final UniPaymentDialogImpl f18936a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18936a.m(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18936a = this;
                }
            });
        }
        PaymentPICCView paymentPICCView = (PaymentPICCView) this.q.findViewById(R.id.pdd_res_0x7f091d21);
        if (paymentPICCView != null) {
            com.xunmeng.pinduoduo.pay_core.unipayment.c cVar2 = this.u;
            if (cVar2 != null && !TextUtils.isEmpty(cVar2.z())) {
                paymentPICCView.a(this.u.z());
            }
            paymentPICCView.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060074));
            paymentPICCView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.d

                /* renamed from: a  reason: collision with root package name */
                private final UniPaymentDialogImpl f18937a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18937a.l(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18937a = this;
                }
            });
        }
    }

    private static void y(final CountDownTextView countDownTextView, final List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list, String str) {
        SpannableStringBuilder spannableStringBuilder = null;
        if (com.android.efix.d.c(new Object[]{countDownTextView, list, str}, null, b, true, 22581).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.pay_ui.unipayment.b.a e = com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.e(list);
        final long j = e.b;
        boolean z = e.f18923a;
        final int i = e.c;
        if (list != null) {
            spannableStringBuilder = z(list, p.c(TimeStamp.getRealLocalTime()), countDownTextView);
        }
        if (!TextUtils.isEmpty(spannableStringBuilder)) {
            if (z) {
                countDownTextView.setText(spannableStringBuilder);
                countDownTextView.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.UniPaymentDialogImpl.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f18933a;
                    private long f = 0;

                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onFinish() {
                        CountDownTextView countDownTextView2;
                        if (!com.android.efix.d.c(new Object[0], this, f18933a, false, 22552).f1422a && (countDownTextView2 = CountDownTextView.this) != null) {
                            countDownTextView2.stopResetInterval();
                            CountDownTextView.this.setCountDownListener(null);
                            List list2 = list;
                            if (list2 != null) {
                                CountDownTextView.this.setText(UniPaymentDialogImpl.z(list2, j * 1000, CountDownTextView.this), TextView.BufferType.SPANNABLE);
                            }
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onTick(long j2, long j3) {
                        CountDownTextView countDownTextView2;
                        if (!com.android.efix.d.c(new Object[]{new Long(j2), new Long(j3)}, this, f18933a, false, 22553).f1422a && (countDownTextView2 = CountDownTextView.this) != null && j3 - this.f >= i) {
                            this.f = j3;
                            CountDownTextView.this.setText(UniPaymentDialogImpl.z(list, j3, countDownTextView2), TextView.BufferType.SPANNABLE);
                        }
                    }
                });
                countDownTextView.start(j * 1000, Math.max(1, i / 10));
                countDownTextView.setVisibility(0);
                return;
            }
            countDownTextView.setText(spannableStringBuilder);
            countDownTextView.setVisibility(0);
        } else if (!TextUtils.isEmpty(str)) {
            countDownTextView.setText(str);
            countDownTextView.setVisibility(0);
        } else {
            countDownTextView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static SpannableStringBuilder z(List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list, long j, TextView textView) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, new Long(j), textView}, null, b, true, 22585);
        if (c.f1422a) {
            return (SpannableStringBuilder) c.b;
        }
        List<StyleTextEntity> d = com.xunmeng.pinduoduo.pay_ui.unipayment.b.b.d(list, j);
        if (d == null) {
            return null;
        }
        return RichTextUtil.getStyleTextAndImageFromNet(d, textView);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.b.c
    public void a(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        i iVar;
        if (com.android.efix.d.c(new Object[]{dVar}, this, b, false, 22606).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074j2", "0");
        if ((dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.e) && (iVar = this.s) != null) {
            iVar.notifyItemChanged(iVar.g(dVar), "item_locked");
        }
    }

    public void f(com.xunmeng.pinduoduo.pay_core.unipayment.c cVar, com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        if (com.android.efix.d.c(new Object[]{cVar, bVar}, this, b, false, 22559).f1422a) {
            return;
        }
        c(cVar);
        d(bVar);
        B();
        com.xunmeng.pinduoduo.pay_core.common.b.a aVar = this.v;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i.a
    public void g(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 22593).f1422a) {
            return;
        }
        this.r.scrollToPosition(i);
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i.a
    public void h(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, b, false, 22595).f1422a && getDialog() != null) {
            ActivityToastUtil.showActivityToastWithWindow(getContext(), getDialog().getWindow(), str);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.i.a
    public void i(List<com.xunmeng.pinduoduo.pay_core.entity.pay.a> list) {
        CountDownTextView countDownTextView;
        if (!com.android.efix.d.c(new Object[]{list}, this, b, false, 22597).f1422a && (countDownTextView = (CountDownTextView) this.q.findViewById(R.id.pdd_res_0x7f091a2f)) != null) {
            y(countDownTextView, list, ImString.getString((int) R.string.app_pay_pay_now));
        }
    }

    public void j() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 22601).f1422a) {
            return;
        }
        E(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        E(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        E(true);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 22561).f1422a) {
            return;
        }
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110250);
        if (bundle != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074hT", "0");
            E(true);
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        com.xunmeng.pinduoduo.pay_core.unipayment.a aVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bundle}, this, b, false, 22573);
        if (c.f1422a) {
            return (Dialog) c.b;
        }
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.setCanceledOnTouchOutside(true);
        com.xunmeng.pinduoduo.pay_core.unipayment.c cVar = this.u;
        if (cVar != null) {
            aVar = cVar.g;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            aVar.a(onCreateDialog);
        }
        return onCreateDialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, b, false, 22571);
        if (c.f1422a) {
            return (View) c.b;
        }
        Window window = getDialog().getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.getDecorView().setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = -1;
            attributes.height = -1;
            attributes.dimAmount = 0.7f;
            window.setAttributes(attributes);
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c03c4, viewGroup, false);
        inflate.setBackgroundColor(getResources().getColor(R.color.pdd_res_0x7f060191));
        return inflate;
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (com.android.efix.d.c(new Object[]{dialogInterface}, this, b, false, 22604).f1422a) {
            return;
        }
        super.onDismiss(dialogInterface);
        CountDownTextView countDownTextView = (CountDownTextView) this.q.findViewById(R.id.pdd_res_0x7f091761);
        if (countDownTextView != null) {
            countDownTextView.stopResetInterval();
            countDownTextView.setCountDownListener(null);
        }
        CountDownTextView countDownTextView2 = (CountDownTextView) this.q.findViewById(R.id.pdd_res_0x7f091a2f);
        if (countDownTextView2 != null) {
            countDownTextView2.stopResetInterval();
            countDownTextView2.setCountDownListener(null);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, b, false, 22578).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        this.q = view;
        if (this.u == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074ij", "0");
            return;
        }
        x();
        B();
        com.xunmeng.pinduoduo.pay_core.common.b.a aVar = this.v;
        if (aVar != null) {
            aVar.a();
        }
    }

    public void c(com.xunmeng.pinduoduo.pay_core.unipayment.c cVar) {
        this.u = cVar;
        this.v = cVar.h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        Context context = getContext();
        if (context != null && isAdded()) {
            PICCDialog pICCDialog = new PICCDialog(context, R.style.pdd_res_0x7f11028a);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
            pICCDialog.show();
        }
    }

    public void d(com.xunmeng.pinduoduo.pay_core.unipayment.b.b bVar) {
        this.t = bVar;
    }

    public void e(a aVar) {
        this.w = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        D();
    }

    @Override // android.support.v4.app.Fragment
    public View getView() {
        return this.q;
    }

    public com.xunmeng.pinduoduo.pay_core.unipayment.b.b k() {
        return this.t;
    }
}
