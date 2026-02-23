package com.xunmeng.pinduoduo.wallet.common.auth.passwd;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.j;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.card.aa;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PasswdFragment extends BaseHeaderPromptFragment implements View.OnClickListener, com.xunmeng.pinduoduo.fragment_slide.b.a, j.c {
    private TextView ab;
    private TextView ac;
    private TextView ad;
    private com.xunmeng.pinduoduo.wallet.common.keyboard.a.b ae;
    private FrameLayout af;
    private TextView ag;
    private String ah;
    private String ai;
    private Intent an;
    private com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b ap;
    private Fragment aq;
    private boolean as;
    private boolean at;
    private m au;
    private i av;
    private Toast ax;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> ay;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> az;
    @EventTrackInfo(key = "page_name")
    private String pageName = "set_paypassword";
    @EventTrackInfo(key = "page_sn")
    private String pageSn = "78111";
    private int Z = 0;
    private int aa = 0;
    private final g aj = new g(this, this);
    private final n ak = new n(this);
    private final h al = new h();
    private String am = com.pushsdk.a.d;
    private boolean ao = false;
    private boolean ar = false;
    private final Runnable aw = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.a

        /* renamed from: a  reason: collision with root package name */
        private final PasswdFragment f25423a;

        @Override // java.lang.Runnable
        public void run() {
            this.f25423a.w();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25423a = this;
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements com.xunmeng.pinduoduo.wallet.common.keyboard.a.a {
        @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
        public void d(int i) {
            if (i == 1) {
                PasswdFragment.this.aK("password", EventStat.Op.IMPR);
            }
        }

        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
        public boolean b() {
            if (PasswdFragment.this.isAdded() && !PasswdFragment.this.isLoading()) {
                return true;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075CF", "0");
            return false;
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.keyboard.a.a
        public void c(String str) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075CK", "0");
            PasswdFragment.this.am = str;
            com.xunmeng.pinduoduo.wallet.common.util.q.a("DDPay.PasswdFragment#onResult", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.f

                /* renamed from: a  reason: collision with root package name */
                private final PasswdFragment.AnonymousClass2 f25431a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25431a.e();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25431a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            PasswdFragment.this.aj.o(PasswdFragment.this.am);
        }
    }

    private void aE(int i) {
        if (i != 1) {
            if (i != 2) {
                this.af.setVisibility(8);
                i iVar = this.av;
                if (iVar != null) {
                    iVar.f(false);
                    return;
                }
                return;
            }
            this.af.setVisibility(0);
            this.ag.setVisibility(8);
            i iVar2 = this.av;
            if (iVar2 != null) {
                iVar2.f(true);
                return;
            }
            return;
        }
        this.af.setVisibility(0);
        this.ag.setVisibility(0);
        i iVar3 = this.av;
        if (iVar3 != null) {
            iVar3.f(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x() {
        /*
            r6 = this;
            r0 = 2
            r6.aL(r0)
            boolean r1 = r6.at
            if (r1 == 0) goto L19
            int r1 = r6.Z
            if (r1 != 0) goto L19
            android.widget.TextView r1 = r6.ab
            r2 = 2131759450(0x7f10115a, float:1.9149893E38)
            java.lang.String r2 = com.xunmeng.pinduoduo.util.ImString.getString(r2)
            com.xunmeng.pinduoduo.aop_defensor.l.O(r1, r2)
            goto L21
        L19:
            android.widget.TextView r1 = r6.ab
            r2 = 2131759401(0x7f101129, float:1.9149793E38)
            r1.setText(r2)
        L21:
            int r1 = r6.Z
            if (r1 != 0) goto L39
            boolean r1 = r6.at
            if (r1 == 0) goto L31
            r1 = 2131759451(0x7f10115b, float:1.9149895E38)
            java.lang.String r1 = com.xunmeng.pinduoduo.util.ImString.getString(r1)
            goto L40
        L31:
            r1 = 2131759452(0x7f10115c, float:1.9149897E38)
            java.lang.String r1 = com.xunmeng.pinduoduo.util.ImString.getString(r1)
            goto L40
        L39:
            r1 = 2131759448(0x7f101158, float:1.9149889E38)
            java.lang.String r1 = com.xunmeng.pinduoduo.util.ImString.getString(r1)
        L40:
            int r2 = r6.Z
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L48
            r2 = 1
            goto L49
        L48:
            r2 = 0
        L49:
            r6.aN(r1, r2, r4)
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.m r1 = r6.au
            if (r1 == 0) goto L91
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.i r2 = r6.av
            if (r2 == 0) goto L91
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO r1 = r1.h
            if (r1 == 0) goto L5f
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.m r1 = r6.au
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO r1 = r1.h
            java.lang.String r1 = r1.frontSelectedMsg
            goto L60
        L5f:
            r1 = 0
        L60:
            boolean r1 = r2.b(r1)
            if (r1 == 0) goto L91
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.i r1 = r6.av
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.m r2 = r6.au
            com.xunmeng.pinduoduo.wallet.common.auth.passwd.NoSecretNewStyleVO r2 = r2.h
            java.lang.String r2 = r2.noSecretDefaultSelected
            java.lang.String r5 = "1"
            boolean r2 = com.xunmeng.pinduoduo.aop_defensor.l.R(r5, r2)
            r1.e(r2)
            r6.aE(r0)
            com.xunmeng.core.track.api.IEventTrack r0 = com.xunmeng.core.track.ITracker.event()
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.with(r6)
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.impr()
            r1 = 5586431(0x553dff, float:7.828257E-39)
            com.xunmeng.core.track.api.IEventTrack$Builder r0 = r0.pageElSn(r1)
            r0.track()
            goto L92
        L91:
            r3 = 0
        L92:
            if (r3 != 0) goto L97
            r6.aE(r4)
        L97:
            com.xunmeng.pinduoduo.wallet.common.keyboard.a.b r0 = r6.ae
            r0.f()
            r6.w()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment.x():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b aB() {
        com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.b aVar;
        if (this.ap == null) {
            if (this.ao) {
                aVar = new com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.c(getActivity());
            } else {
                aVar = new com.xunmeng.pinduoduo.wallet.common.auth.passwd.b.a(this.ay, this.az);
            }
            this.ap = aVar;
        }
        return this.ap;
    }

    private void aC(Context context) {
        if (context != null) {
            com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aw);
            com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PasswdFragment#showDelay", this.aw, 400L);
        }
    }

    private void aD(Context context) {
        if (context != null) {
            com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aw);
            com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PasswdFragment#showDelay", this.aw, 10L);
        }
    }

    private void aG() {
        int i = this.Z;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.ab.setText(R.string.wallet_common_modify_passwd);
                        return;
                    }
                    return;
                }
                this.ab.setText(R.string.wallet_common_reset_title);
                return;
            }
            this.ab.setText(R.string.wallet_common_verify_passwd);
        } else if (this.at) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, ImString.getString((int) R.string.wallet_common_set_pwd_withdraw));
        } else {
            this.ab.setText(R.string.wallet_common_set_passwd);
        }
    }

    private View.OnClickListener aH(final int i) {
        return new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.d

            /* renamed from: a  reason: collision with root package name */
            private final PasswdFragment f25429a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25429a.O(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25429a = this;
                this.b = i;
            }
        };
    }

    private void aJ(int i) {
        Logger.logI("DDPay.PasswdFragment", "retry " + i, "0");
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    return;
                }
            } else {
                this.aj.n(1);
                return;
            }
        }
        this.aj.k(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aK(String str, EventStat.Op op) {
        Integer d = this.al.d(str);
        if (d != null) {
            EventTrackSafetyUtils.trackEvent(this, EventWrapper.wrap(op), NewEventTrackerUtils.getPageMap(com.xunmeng.pinduoduo.aop_defensor.p.b(d)));
        }
    }

    private void aL(int i) {
        Pair<String, String> e = this.al.e(i);
        if (e != null) {
            if (!TextUtils.equals(this.pageSn, (CharSequence) e.first)) {
                this.pageContext.remove("page_id");
            }
            this.pageSn = (String) e.first;
            this.pageName = (String) e.second;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075EE\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), this.pageSn, this.pageName);
    }

    private void aM(boolean z) {
        RichTextData richTextData;
        m mVar = this.au;
        if (mVar != null && mVar.i()) {
            int i = this.aj.e;
            RichTextData richTextData2 = null;
            if (i != 1) {
                if (i != 2) {
                    Logger.logI("DDPay.PasswdFragment", "[showPromotionText] passwdResponse exist , but unknown currentState " + this.aj.e + ", assign subRichTextData and mainRichTextData null", "0");
                    richTextData = null;
                } else {
                    richTextData2 = this.au.d;
                    richTextData = this.au.e;
                }
            } else if (z) {
                richTextData2 = this.au.f;
                richTextData = this.au.g;
            } else {
                richTextData2 = this.au.b;
                richTextData = this.au.c;
            }
            if (this.ab != null && richTextData2 != null) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                com.xunmeng.pinduoduo.wallet.common.accountbiz.i.a(spannableStringBuilder, this.ab, richTextData2);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, spannableStringBuilder);
            }
            if (this.ac != null && richTextData != null) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                com.xunmeng.pinduoduo.wallet.common.accountbiz.i.a(spannableStringBuilder2, this.ac, richTextData);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ac, spannableStringBuilder2);
            }
        }
    }

    private void aN(String str, boolean z, boolean z2) {
        String str2;
        m mVar = this.au;
        if (mVar != null && mVar.i()) {
            aM(z2);
        } else if (z2) {
            this.ac.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ac, str);
            this.ac.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0603ba));
        } else if (!TextUtils.isEmpty(str)) {
            if (z) {
                str2 = "\n" + ImString.getString((int) R.string.wallet_common_passwd_tip);
            } else {
                str2 = com.pushsdk.a.d;
            }
            this.ac.setVisibility(0);
            com.xunmeng.pinduoduo.wallet.common.b.c.b(getContext(), this.ac, ImString.format(R.string.wallet_common_join_str, "#shield", str + str2), "#shield", null, null, false, false, 0.0f);
            this.ac.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0603c3));
        } else {
            this.ac.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void A(JSONObject jSONObject) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dh", "0");
        aB().a(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void B() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Di", "0");
        this.ax = com.xunmeng.pinduoduo.wallet.common.widget.k.b(getContext(), R.string.wallet_common_passwd_reset_success);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PasswdFragment#showResetSuccess", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.c

            /* renamed from: a  reason: collision with root package name */
            private final PasswdFragment f25428a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25428a.P();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25428a = this;
            }
        }, 1500L);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void C(final String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dj", "0");
        final Toast b = com.xunmeng.pinduoduo.wallet.common.widget.k.b(getContext(), R.string.wallet_common_passwd_modify_success);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.PasswdFragment#showModifySuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment.4
            @Override // java.lang.Runnable
            public void run() {
                Toast toast = b;
                if (toast != null) {
                    toast.cancel();
                }
                PasswdFragment.this.aB().d(str);
            }
        }, 1500L);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void F() {
        String str;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075E4", "0");
        aL(3);
        TextView textView = this.ab;
        if (TextUtils.isEmpty(this.ai)) {
            str = ImString.get(R.string.wallet_common_verify_passwd);
        } else {
            str = this.ai;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        String str2 = this.ah;
        if (str2 == null) {
            str2 = ImString.getString((int) R.string.wallet_common_passwd_verify);
        }
        aN(str2, false, false);
        aE(1);
        ITracker.event().with(this).impr().pageElSn(4677166).track();
        this.ae.f();
        aD(getContext());
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void H() {
        loadingWithDelay(com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void P() {
        Toast toast = this.ax;
        if (toast != null) {
            toast.cancel();
            this.ax = null;
        }
        aB().c();
    }

    public void a(aa aaVar) {
        boolean z;
        this.ak.c = aaVar;
        if (aaVar.l == 5) {
            z = true;
        } else {
            z = false;
        }
        this.at = z;
    }

    public void c() {
        if (!this.ar) {
            return;
        }
        Logger.logI("DDPay.PasswdFragment", "doBusiness " + this.Z, "0");
        int i = this.Z;
        if (i != 0) {
            if (i != 1) {
                if (i == 2 || i == 3) {
                    this.aj.k(i);
                    return;
                }
                return;
            }
            this.aj.n(this.aa);
            return;
        }
        aF();
    }

    public void h(String str) {
        this.aj.g(str);
    }

    public void i(String str) {
        this.aj.h(str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CG", "0");
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0927, viewGroup, false);
        this.r = (PddTitleBar) inflate.findViewById(R.id.pdd_res_0x7f091d4d);
        initPddTitleBar(this.r, new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view) {
                PasswdFragment.this.onActivityBackPressed();
                PasswdFragment.this.aK("navigation_bar", EventStat.Op.CLICK);
            }
        });
        this.ab = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091669);
        this.ac = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0914e1);
        this.ad = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0910d5);
        this.af = (FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f090747);
        this.ad.setEnabled(false);
        this.ad.setOnClickListener(this);
        this.ae = new com.xunmeng.pinduoduo.wallet.common.keyboard.a.b((com.xunmeng.pinduoduo.wallet.common.widget.i) inflate.findViewById(R.id.pdd_res_0x7f09112a), new AnonymousClass2());
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091899);
        this.ag = textView;
        textView.setOnClickListener(this);
        i iVar = new i(this, inflate.findViewById(R.id.pdd_res_0x7f090ef3), (TextView) inflate.findViewById(R.id.pdd_res_0x7f0919dd), (TextView) inflate.findViewById(R.id.pdd_res_0x7f0908e6));
        this.av = iVar;
        iVar.f25435a = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.b

            /* renamed from: a  reason: collision with root package name */
            private final PasswdFragment f25427a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25427a.Q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25427a = this;
            }
        };
        return inflate;
    }

    public void n(String str) {
        this.aj.j(str);
    }

    public void o(String str) {
        this.aj.l(str);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void p() {
        com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a aVar;
        String string;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075CJ", "0");
        boolean z = true;
        aL(1);
        m mVar = this.au;
        if (mVar != null) {
            aVar = mVar.f25440a;
        } else {
            aVar = null;
        }
        v(aVar);
        aG();
        aD(getContext());
        this.ae.f();
        if (this.Z == 0) {
            if (this.at) {
                string = ImString.getString((int) R.string.wallet_common_set_pwd_withdraw_tip);
            } else {
                string = ImString.getString((int) R.string.wallet_common_set_pwd_second);
            }
        } else {
            string = ImString.getString((int) R.string.wallet_common_set_pwd_second_reset);
        }
        int i = this.Z;
        aN(string, (i == 1 || i == 0) ? false : false, false);
        aE(0);
    }

    public void q() {
        com.xunmeng.pinduoduo.wallet.common.keyboard.a.b bVar = this.ae;
        if (bVar != null) {
            bVar.e();
            com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aw);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public boolean y() {
        i iVar = this.av;
        if (iVar != null && iVar.c()) {
            return true;
        }
        return false;
    }

    private void aA() {
        String str;
        String str2;
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        if (g != null) {
            this.Z = g.optInt("type");
            this.aa = g.optInt("verify_type");
            this.aj.i(g.optString("biz_type"));
            this.aj.g(g.optString("trade_id"));
            this.aj.j(g.optString("pay_token"));
            this.aj.m(g.optString("verify_ticket"));
            this.aj.l(g.optString("wormhole_ext_map"));
            this.aj.c = g.optBoolean("pre_set_pwd", false);
            if (g.has("verify_tip")) {
                str = g.optString("verify_tip");
            } else {
                str = this.ah;
            }
            this.ah = str;
            if (g.has("title")) {
                str2 = g.optString("title");
            } else {
                str2 = this.ai;
            }
            this.ai = str2;
            this.ao = true;
        }
    }

    private void aF() {
        u();
        H();
        com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100136);
        String str = this.aj.d;
        if (!TextUtils.isEmpty(str)) {
            c.c("wormhole_ext_map", str);
        }
        c.c("pre_set_pwd", Integer.valueOf(this.aj.c ? 1 : 0));
        com.xunmeng.pinduoduo.wallet.common.util.n.h(requestTag(), c, new com.xunmeng.pinduoduo.wallet.common.network.a<m>() { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment.3
            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: b */
            public void onResponseErrorWithAction(int i, HttpError httpError, m mVar, Action action) {
                onResponseSuccess(i, null);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: c */
            public void onResponseSuccess(int i, m mVar) {
                if (!PasswdFragment.this.isAdded()) {
                    return;
                }
                PasswdFragment.this.au = mVar;
                PasswdFragment.this.hideLoading();
                PasswdFragment.this.ak.e(PasswdFragment.this.requestTag());
                PasswdFragment.this.aj.k(0);
            }
        });
    }

    private void aI(Context context) {
        j.a h = com.xunmeng.pinduoduo.wallet.common.card.j.h(context);
        if (this.ao) {
            h.d(this, 1001).o().e();
        } else {
            h.l(this.an).o().e();
        }
        this.ae.f();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void D(int i) {
        aB().b(i);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void E(String str) {
        Context context = getContext();
        if (context != null && isAdded()) {
            Logger.logI("DDPay.PasswdFragment", "showSetFailed " + str, "0");
            if (TextUtils.isEmpty(str)) {
                str = ImString.getStringForAop(this, R.string.wallet_common_err_network);
            }
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(str).confirm(ImString.getStringForAop(this, R.string.wallet_common_retry)).setOnCloseBtnClickListener(aH(this.Z)).onConfirm(aH(this.Z)).create().show();
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075E2", "0");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void G(boolean z, String str, int i) {
        Context context = getContext();
        if (context != null && isAdded()) {
            Logger.logI("DDPay.PasswdFragment", "verifyResult " + z + " msg " + str + " type " + i, "0");
            if (z) {
                aB().e(str);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                str = ImString.getStringForAop(this, R.string.wallet_common_err_network);
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(ImString.getStringForAop(this, R.string.wallet_common_err_network), str)) {
                ToastUtil.showCustomToast(str);
                this.ae.f();
                this.ae.d(context);
                return;
            }
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(str).confirm(ImString.getStringForAop(this, R.string.wallet_common_retry)).cancel(ImString.getStringForAop(this, R.string.wallet_common_reset_passwd)).onConfirm(aH(i)).setOnCloseBtnClickListener(aH(i)).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.auth.passwd.e

                /* renamed from: a  reason: collision with root package name */
                private final PasswdFragment f25430a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f25430a.N(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25430a = this;
                }
            }).create().show();
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075E2", "0");
    }

    public void I() {
        hideLoading();
        q();
        HttpCall.cancel(this.requestTags);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(View view) {
        aI(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q() {
        ITracker.event().with(this).click().pageElSn(5586431).track();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment, com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b
    public void j(int i) {
        super.j(i);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.ab.getLayoutParams();
        layoutParams.topToBottom = i;
        layoutParams.topMargin = ScreenUtil.dip2px(16.0f);
        this.ab.setLayoutParams(layoutParams);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment, com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b
    public void k() {
        super.k();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.ab.getLayoutParams();
        layoutParams.topToBottom = R.id.pdd_res_0x7f091d4d;
        layoutParams.topMargin = ScreenUtil.dip2px(6.0f);
        this.ab.setLayoutParams(layoutParams);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        FragmentActivity activity = getActivity();
        if (i2 == -1 && activity != null && i == 1001) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075De", "0");
            if (this.Z == 3) {
                aB().d(null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        if (super.onBackPressed() || this.ax != null || this.ak.d()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z) {
            Context context = getContext();
            if (context != null) {
                if (this.as) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Df", "0");
                    return;
                } else {
                    aC(context);
                    return;
                }
            }
            return;
        }
        this.ae.e();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0910d5) {
            if (this.ay != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075CH", "0");
                this.ay.a(this.am);
            }
        } else if (id == R.id.pdd_res_0x7f091899) {
            aI(view.getContext());
            ITracker.event().with(this).click().pageElSn(4677166).track();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        aA();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.aj.q(false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.ar = true;
        c();
    }

    public void w() {
        Context context = getContext();
        com.xunmeng.pinduoduo.wallet.common.keyboard.a.b bVar = this.ae;
        if (bVar != null && context != null) {
            bVar.d(context);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.auth.passwd.j.c
    public void z() {
        aG();
        aN(ImString.getString((int) R.string.wallet_common_confirm_failed_passwd), false, true);
        aE(0);
        this.ad.setVisibility(8);
        this.ae.f();
        w();
        this.ad.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(int i, View view) {
        aJ(i);
    }

    public void J(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar) {
        this.ay = bVar;
    }

    public void K(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar) {
        this.az = bVar;
    }

    public void L(Fragment fragment) {
        this.aq = fragment;
    }

    public void M(boolean z) {
        this.as = z;
    }

    public void d(int i) {
        this.Z = i;
    }

    public void f(Intent intent) {
        this.an = intent;
    }

    public void g(int i) {
        this.aa = i;
    }

    public void m(String str) {
        this.ah = str;
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.b.a
    public Fragment b() {
        return this.aq;
    }

    public int e() {
        return this.Z;
    }
}
