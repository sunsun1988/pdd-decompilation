package com.xunmeng.pinduoduo.wallet.common.sms;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.support.constraint.Group;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.v;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g extends com.xunmeng.pinduoduo.aop_defensor.o implements View.OnClickListener {
    private static long k = 0;
    private static String l = "";

    /* renamed from: a  reason: collision with root package name */
    public String f25649a;
    public int b;
    public TextView c;
    public b d;
    private final i m;
    private a n;
    private TextView o;
    private EditText p;
    private TextView q;
    private TextView r;
    private TextView s;
    private TextView t;
    private TextView u;
    private Group v;
    private Context w;
    private String x;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a implements PddHandler.b {
        private final Reference<g> d;
        private final PddHandler e = ThreadPool.getInstance().newMainHandler(ThreadBiz.Wallet, this);

        public void a(int i) {
            Reference<g> reference = this.d;
            if (reference != null && reference.get() != null) {
                g gVar = this.d.get();
                if (gVar != null && gVar.c != null) {
                    gVar.c.setTextColor(gVar.getContext().getResources().getColor(R.color.pdd_res_0x7f0603ae));
                    com.xunmeng.pinduoduo.aop_defensor.l.O(gVar.c, ImString.getStringForAop(gVar.getContext(), R.string.wallet_common_sms_countdown_2, Integer.valueOf(i)));
                }
                this.e.sendMessageDelayed("DDPay.SMSAuthDialog#CountdownHandler", this.e.obtainMessage("DDPay.SMSAuthDialog#CountdownHandler", 0, i, 0), 1000L);
            }
        }

        public void b() {
            this.e.removeMessages(0);
        }

        public void c() {
            g gVar;
            Reference<g> reference = this.d;
            if (reference != null && reference.get() != null && (gVar = this.d.get()) != null && gVar.c != null) {
                gVar.c.setText(R.string.wallet_common_sms_auth_re_sent);
                gVar.c.setTextColor(gVar.getContext().getResources().getColor(R.color.pdd_res_0x7f0603b7));
                gVar.c.setEnabled(true);
            }
        }

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            g gVar;
            Reference<g> reference = this.d;
            if (reference != null && reference.get() != null && (gVar = this.d.get()) != null) {
                int i = message.arg1;
                if (i > 1) {
                    int i2 = i - 1;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(gVar.c, ImString.getStringForAop(gVar.getContext(), R.string.wallet_common_sms_countdown_2, Integer.valueOf(i2)));
                    gVar.c.setTextColor(gVar.getContext().getResources().getColor(R.color.pdd_res_0x7f06039e));
                    a(i2);
                    return;
                }
                gVar.c.setText(R.string.wallet_common_sms_auth_re_sent);
                gVar.c.setTextColor(gVar.getContext().getResources().getColor(R.color.pdd_res_0x7f0603b7));
                gVar.c.setEnabled(true);
            }
        }

        public a(Reference<g> reference) {
            this.d = reference;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void c(String str);

        void d();

        void e();

        void f();
    }

    private void C() {
        D(false);
    }

    public void j() {
        l = null;
    }

    private void A() {
        this.p.setText(com.pushsdk.a.d);
        if (!this.m.d()) {
            TextView textView = this.r;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.m.e(textView));
        }
    }

    private void B() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075IW", "0");
        String obj = this.p.getText().toString();
        if (obj.isEmpty()) {
            ActivityToastUtil.showActivityToastWithWindow(getContext(), getWindow(), (int) R.string.wallet_common_sms_fill_verify_code);
            return;
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.c(com.xunmeng.pinduoduo.aop_defensor.l.l(obj));
        }
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (this.p != null) {
            v.a(getContext(), this.p);
        }
        super.dismiss();
    }

    public void e(String str) {
        this.m.f25650a = str;
    }

    public void f(String str, String str2) {
        this.m.b(str);
        this.m.c(str2);
    }

    public void g(String str, SmsButtonInfo smsButtonInfo) {
        if (TextUtils.equals(str, "SHOW_CHANGE_PHONE_BUTTON") && smsButtonInfo != null && TextUtils.equals(smsButtonInfo.buttonType, "CHANGE_VERIFY_MOBILE") && !TextUtils.isEmpty(smsButtonInfo.buttonText)) {
            this.x = smsButtonInfo.buttonText;
            TextView textView = this.u;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, smsButtonInfo.buttonText);
            }
            Group group = this.v;
            if (group != null) {
                group.setVisibility(0);
            }
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        this.x = null;
        Group group2 = this.v;
        if (group2 != null) {
            group2.setVisibility(8);
        }
        TextView textView3 = this.s;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
    }

    public void i() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Il", "0");
        j();
        C();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ju", "0");
        dismiss();
        b bVar = this.d;
        if (bVar != null) {
            bVar.e();
        }
    }

    public g(Context context, String str) {
        this(context, str, R.string.wallet_common_sms_verify_tip2);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.sms.a_0");
    }

    public g(Context context, String str, int i) {
        super(context, R.style.pdd_res_0x7f110295);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.b = 0;
        this.w = context;
        this.m = new i(i);
        e(str);
    }

    private void D(boolean z) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        this.c.setEnabled(false);
        String str = l;
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, this.f25649a)) {
            int i = (int) (currentTimeMillis - k);
            if (i <= 60) {
                this.n.a(60 - i);
                return;
            } else if (z) {
                this.n.c();
                return;
            } else {
                k = currentTimeMillis;
                this.n.a(60);
                return;
            }
        }
        k = currentTimeMillis;
        l = this.f25649a;
        this.n.a(60);
    }

    private void y(Dialog dialog) {
        dialog.findViewById(R.id.pdd_res_0x7f09047b).setBackgroundColor(this.b);
        this.n = new a(new WeakReference(this));
        dialog.findViewById(R.id.pdd_res_0x7f0904e8).setOnClickListener(this);
        TextView textView = (TextView) dialog.findViewById(R.id.pdd_res_0x7f090384);
        this.o = textView;
        textView.setOnClickListener(this);
        this.p = (EditText) dialog.findViewById(R.id.pdd_res_0x7f0905f6);
        this.r = (TextView) dialog.findViewById(R.id.pdd_res_0x7f0917e9);
        this.q = (TextView) dialog.findViewById(R.id.pdd_res_0x7f091b95);
        this.s = (TextView) dialog.findViewById(R.id.pdd_res_0x7f091b92);
        this.t = (TextView) dialog.findViewById(R.id.tv_sms_help_bottom);
        this.u = (TextView) dialog.findViewById(R.id.tv_sms_modify_tel);
        Group group = (Group) dialog.findViewById(R.id.pdd_res_0x7f091eee);
        this.v = group;
        if (group != null && this.u != null) {
            if (TextUtils.isEmpty(this.x)) {
                this.v.setVisibility(8);
                this.s.setVisibility(0);
                this.t.setVisibility(8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, this.x);
                this.v.setVisibility(0);
                this.s.setVisibility(8);
                this.t.setVisibility(0);
            }
            this.u.setOnClickListener(this);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, this.m.f());
        TextView textView2 = this.r;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, this.m.e(textView2));
        TextView textView3 = (TextView) dialog.findViewById(R.id.pdd_res_0x7f091507);
        this.c = textView3;
        textView3.setOnClickListener(this);
        this.s.setOnClickListener(this);
        this.t.setOnClickListener(this);
        this.p.requestFocus();
    }

    private void z() {
        dismiss();
        b bVar = this.d;
        if (bVar != null) {
            bVar.e();
        }
    }

    public void h() {
        super.show();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ij", "0");
        A();
        D(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        b bVar;
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075IY", "0");
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0904e8) {
            z();
        } else if (id == R.id.pdd_res_0x7f090384) {
            B();
        } else if (id == R.id.pdd_res_0x7f091507) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Js", "0");
            b bVar2 = this.d;
            if (bVar2 != null) {
                bVar2.d();
            }
        } else if (id != R.id.pdd_res_0x7f091b92 && id != R.id.tv_sms_help_bottom) {
            if (id == R.id.tv_sms_modify_tel && (bVar = this.d) != null) {
                bVar.f();
            }
        } else {
            this.m.g(this.w);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c0917);
        y(this);
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public void onStop() {
        super.onStop();
        this.n.b();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        Logger.logI("DDPay.SMSAuthDialog", "show", "0");
        A();
        C();
    }
}
