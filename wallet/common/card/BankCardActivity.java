package com.xunmeng.pinduoduo.wallet.common.card;

import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.RecyclerBindBankCardFragment;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.biz.CardBiz;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment;
import com.xunmeng.pinduoduo.wallet.common.auth.passwd.PasswdFragment;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity;
import com.xunmeng.pinduoduo.wallet.common.base.services.LiveDataBus;
import com.xunmeng.pinduoduo.wallet.common.card.auth.BioAuthInfo;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardBindInfo;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.o;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker;
import com.xunmeng.pinduoduo.wallet.common.error.v2.h;
import com.xunmeng.pinduoduo.wallet.common.fastbind.FastBindHandler;
import com.xunmeng.pinduoduo.wallet.common.foreign.ForeignBindHandler;
import com.xunmeng.pinduoduo.wallet.common.foreign.entity.ForeignBindResult;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankCardActivity extends WalletBaseFragmentActivity implements o.e {
    private o.d be;
    private PasswdFragment bf;
    private SMSAuthFragment bg;
    private PageDataViewModel bh;
    private ForeignBindHandler bj;
    private Fragment bl;
    private Toast bn;
    @EventTrackInfo(key = "wormhole_ext_map")
    private String wormholeExtMap;
    private final FastBindHandler bi = new FastBindHandler();
    private final AtomicInteger bk = new AtomicInteger(0);
    private Observer<String> bm = new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.a

        /* renamed from: a  reason: collision with root package name */
        private final BankCardActivity f25481a;

        @Override // android.arch.lifecycle.Observer
        public void onChanged(Object obj) {
            this.f25481a.as((String) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25481a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(int i, int i2, String str, ErrorInfo errorInfo) {
        if (i == 1) {
            r(i2, str);
        } else {
            aS(str);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void y() {
        az(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void I(CardBiz.c cVar, ForeignBindResult foreignBindResult) {
        if (foreignBindResult == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fp", "0");
            return;
        }
        int i = foreignBindResult.bindStatus;
        if (((!TextUtils.isEmpty(cVar.f25380a) && foreignBindResult.bindStatus != 3) || i == 2) && cVar.d != null) {
            cVar.d.c(foreignBindResult);
        }
    }

    private void bo(Bundle bundle) {
        if (bundle != null) {
            FragmentTransaction beginTransaction = this.aK.beginTransaction();
            bq(beginTransaction, PasswdFragment.class);
            bq(beginTransaction, SMSAuthFragment.class);
            bq(beginTransaction, RecyclerBindBankCardFragment.class);
            bq(beginTransaction, BankCardPhoneInputFragment.class);
            bq(beginTransaction, BankCardHolderInfoInputFragment.class);
            beginTransaction.commitAllowingStateLoss();
        }
        this.bg = new SMSAuthFragment();
        r rVar = new r();
        this.be = rVar;
        rVar.a().A().observeForever(this.bm);
        this.be.r(this);
        this.be.b(getIntent(), bundle);
        bp();
    }

    private void bp() {
        PasswdFragment passwdFragment = new PasswdFragment();
        this.bf = passwdFragment;
        passwdFragment.a(this.be.a());
        this.bf.L(this.bl);
    }

    private void bq(FragmentTransaction fragmentTransaction, Class cls) {
        if (this.aK != null && fragmentTransaction != null) {
            this.am = this.aK.findFragmentByTag(cls.getCanonicalName());
            if (this.am != null) {
                fragmentTransaction.remove(this.am);
            }
        }
    }

    private void bu(final CardEntity cardEntity, final CardBiz.c cVar) {
        BankCardHolderInfoInputFragment bankCardHolderInfoInputFragment = (BankCardHolderInfoInputFragment) aX(BankCardHolderInfoInputFragment.class);
        BankCardHolderInfoInputFragment.a aVar = new BankCardHolderInfoInputFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.4
            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment.a
            public void a() {
                BankCardActivity.this.onBackPressed();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardHolderInfoInputFragment.a
            public void b(com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar) {
                if (cVar.d != null) {
                    cVar.d.d(cardEntity, dVar);
                }
            }
        };
        if (bankCardHolderInfoInputFragment != null) {
            bankCardHolderInfoInputFragment.b(cardEntity, aVar);
        } else {
            bankCardHolderInfoInputFragment = BankCardHolderInfoInputFragment.a(cardEntity, aVar);
        }
        aU(bankCardHolderInfoInputFragment, true);
        this.bl = bankCardHolderInfoInputFragment;
    }

    private void bv(final CardEntity cardEntity, final CardBiz.c cVar) {
        BankCardPhoneInputFragment bankCardPhoneInputFragment = (BankCardPhoneInputFragment) aX(BankCardPhoneInputFragment.class);
        BankCardPhoneInputFragment.a aVar = new BankCardPhoneInputFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.5
            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment.a
            public void a() {
                BankCardActivity.this.onBackPressed();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment.a
            public void b(com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar) {
                if (cVar.d != null) {
                    cVar.d.d(cardEntity, dVar);
                }
            }
        };
        String z = this.be.a().z();
        String C = this.be.a().C();
        if (bankCardPhoneInputFragment != null) {
            bankCardPhoneInputFragment.c(cardEntity, z, C, aVar);
        } else {
            bankCardPhoneInputFragment = BankCardPhoneInputFragment.a(cardEntity, z, C, aVar);
        }
        bankCardPhoneInputFragment.d(this.aM);
        aU(bankCardPhoneInputFragment, true);
        this.bl = bankCardPhoneInputFragment;
    }

    private ForeignBindHandler bx() {
        if (this.bj == null) {
            this.bj = new ForeignBindHandler();
            getLifecycle().a(this.bj);
        }
        return this.bj;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void B() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075F5", "0");
        aQ();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void C(String str) {
        D(str, new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.h

            /* renamed from: a  reason: collision with root package name */
            private final BankCardActivity f25490a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25490a.F();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25490a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void D(String str, final Runnable runnable) {
        int incrementAndGet = this.bk.incrementAndGet();
        Logger.logI("DDPay.BankCardActivity", "[showToastThenExec] with latch: " + incrementAndGet, "0");
        this.bn = com.xunmeng.pinduoduo.wallet.common.widget.k.c(this, str);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.BankCardActivity#showToastThenExecute", new Runnable(this, runnable) { // from class: com.xunmeng.pinduoduo.wallet.common.card.i

            /* renamed from: a  reason: collision with root package name */
            private final BankCardActivity f25491a;
            private final Runnable b;

            @Override // java.lang.Runnable
            public void run() {
                this.f25491a.E(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25491a = this;
                this.b = runnable;
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(Runnable runnable) {
        Toast toast = this.bn;
        if (toast != null) {
            toast.cancel();
        }
        if (runnable != null) {
            runnable.run();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fo\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.bk.getAndDecrement()), Integer.valueOf(this.bk.get()));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H(Action action, List list, ErrorInfo errorInfo, int i, ErrorInfo errorInfo2) {
        if (action != null && action.checkValidAction(list)) {
            bw(errorInfo, list);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J(com.xunmeng.pinduoduo.wallet.common.fastbind.a aVar) {
        if (aVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fq", "0");
            this.bi.forward(this, aVar);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Fr", "0");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity
    protected void a() {
        this.af = new ConcurrentHashMap();
        this.aL = LiveDataBus.getInstance(this);
        this.bh = (PageDataViewModel) ViewModelProviders.of(this).get(PageDataViewModel.class);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity
    public boolean aB() {
        int i = this.bk.get();
        Logger.logI("DDPay.BankCardActivity", "[processCancellable]: " + i, "0");
        if (i == 0) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity, com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void aR() {
        aa a2 = this.be.a();
        if (a2.v != null) {
            setResult(-1, a2.v);
            aQ();
            return;
        }
        super.aR();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ar(View view) {
        this.bg.m();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity, com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.Q.setProperty(0, "app_wallet_bank_card_container");
        super.onCreate(bundle);
        com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.f25404a = false;
        bo(bundle);
        getLifecycle().a(this.bi);
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void q(String str, String str2, String str3, com.xunmeng.pinduoduo.wallet.common.card.entity.b bVar, final CardEntity cardEntity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DR", "0");
        if (this.be.a().y != null) {
            this.bh.f25480a = this.be.a().y;
        }
        this.bg.a(new SMSAuthFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.1
            @Override // com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment.a
            public void b(String str4, String str5) {
                BankCardActivity.this.be.d(BankCardActivity.this.requestTag(), str4, str5);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment.a
            public void c() {
                BankCardActivity.this.be.c(BankCardActivity.this.requestTag());
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment.a
            public void e() {
                BankCardActivity.this.be.g(1);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment.a
            public CardEntity d() {
                return cardEntity;
            }
        });
        this.bg.c(str3, str2);
        this.bg.e(bVar.b);
        this.bg.d(str);
        this.bg.f(bVar.c);
        this.bg.g(bVar.d);
        this.bg.h(bVar.e);
        this.bg.i(bVar.f);
        this.bg.n(this.aM);
        aU(this.bg, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(int r5, java.lang.String r6) {
        /*
            r4 = this;
            com.xunmeng.pinduoduo.wallet.common.sms.SMSAuthFragment r0 = r4.bg
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            boolean r0 = r0.isAdded()
            if (r0 == 0) goto L5c
            r0 = 2000061(0x1e84bd, float:2.802682E-39)
            r3 = 2131759447(0x7f101157, float:1.9149887E38)
            if (r0 != r5) goto L36
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(r4)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.content(r6)
            java.lang.String r3 = com.xunmeng.pinduoduo.util.ImString.get(r3)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.confirm(r3)
            com.xunmeng.pinduoduo.wallet.common.card.b r3 = new com.xunmeng.pinduoduo.wallet.common.card.b
            r3.<init>(r4)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.onConfirm(r3)
            com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog r0 = r0.create()
            r0.show()
        L34:
            r0 = 1
            goto L5d
        L36:
            r0 = 2000060(0x1e84bc, float:2.802681E-39)
            if (r0 != r5) goto L5c
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(r4)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.content(r6)
            java.lang.String r3 = com.xunmeng.pinduoduo.util.ImString.get(r3)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.confirm(r3)
            com.xunmeng.pinduoduo.wallet.common.card.c r3 = new com.xunmeng.pinduoduo.wallet.common.card.c
            r3.<init>(r4)
            com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper$Builder r0 = r0.onConfirm(r3)
            com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog r0 = r0.create()
            r0.show()
            goto L34
        L5c:
            r0 = 0
        L5d:
            if (r0 == 0) goto L74
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0[r1] = r5
            r0[r2] = r6
            java.lang.String r5 = ""
            java.lang.String r6 = "\u0005\u00075Ee\u0005\u0007%s\u0005\u0007%s"
            java.lang.String r1 = "0"
            com.xunmeng.core.log.Logger.logI(r5, r6, r1, r0)
            goto L77
        L74:
            r4.aS(r6)
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.r(int, java.lang.String):void");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void t(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar, com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<JSONObject> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ef", "0");
        bp();
        this.bf.h(this.be.a().g);
        this.bf.d(0);
        this.bf.K(bVar);
        if (eVar != null) {
            this.bf.i(eVar.bindId);
            this.bf.n(eVar.payToken);
        }
        this.bf.o(this.be.a().z());
        this.bf.c();
        if (this.be.a().o) {
            this.aO = false;
        }
        aU(this.bf, false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void u(final CardBiz.c cVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Eg", "0");
        com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b bVar = new com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.2
            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b
            public void a(CardBindInfo cardBindInfo) {
                if (cardBindInfo != null) {
                    if (!TextUtils.isEmpty(cardBindInfo.getWormholeExtMap())) {
                        BankCardActivity.this.be.a().B(cardBindInfo.getWormholeExtMap());
                    }
                    BankCardActivity.this.be.a().D(cardBindInfo.wormholeExtendMapInfo);
                    BankCardActivity.this.be.a().n = cardBindInfo.needIdentity();
                    if (cardBindInfo.needIdentity() && cardBindInfo.getPayPasswordStatus() == 0) {
                        BankCardActivity.this.be.a().b = 1007;
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b
            public void b(CardEntity cardEntity) {
                BankCardActivity.this.bt(cardEntity, cVar);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b
            public void c(CardEntity cardEntity, com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar) {
                if (cVar.d != null) {
                    cardEntity.cardDistribution = 1;
                    com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar2 = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
                    dVar2.f = dVar.b;
                    dVar2.d = dVar.f25514a;
                    cVar.d.d(cardEntity, dVar2);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b
            public void e(JSONObject jSONObject) {
                BankCardActivity.this.be.f(jSONObject);
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.bind.a.b
            public void d(com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar) {
                if (aVar.j()) {
                    BankCardActivity.this.aL.getChannel("bind_card_v2_bank_input_view_focus").postValue(Boolean.TRUE);
                } else if (aVar.k()) {
                    BankCardActivity.this.br(aVar, cVar);
                } else {
                    HashMap hashMap = new HashMap(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bank_code", aVar.l);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "one_key_flag", aVar.h);
                    WalletMarmot.d(WalletMarmot.MarmotError.WALLET_BIND_PAGE_FAST_BIND_CLICK_NOT_HANDLE).g(hashMap).l();
                }
            }
        };
        RecyclerBindBankCardFragment recyclerBindBankCardFragment = (RecyclerBindBankCardFragment) aX(RecyclerBindBankCardFragment.class);
        if (recyclerBindBankCardFragment == null) {
            recyclerBindBankCardFragment = RecyclerBindBankCardFragment.b(bVar, this.be.a());
        } else {
            recyclerBindBankCardFragment.d(bVar);
            recyclerBindBankCardFragment.c(this.be.a());
        }
        recyclerBindBankCardFragment.setPayPasswordStatus(cVar.c);
        this.bl = recyclerBindBankCardFragment;
        aU(recyclerBindBankCardFragment, false);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void v(Bundle bundle, Bundle bundle2, com.xunmeng.pinduoduo.wallet.common.fastbind.d dVar) {
        if (this.be.a().p == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Eh", "0");
            this.bh.f25480a = new com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a();
        }
        this.bi.registerAndForward(this, com.xunmeng.pinduoduo.wallet.common.fastbind.a.k().D(bundle).t().y(bundle2).B(), dVar);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void x(String str, Object obj) {
        if (this.aL != null) {
            this.aL.getChannel(str).setValue(obj);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void z(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b<String> bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075EO", "0");
        bp();
        this.bf.h(this.be.a().g);
        this.bf.d(1);
        this.bf.g(1);
        this.bf.f(this.be.a().j);
        this.bf.J(bVar);
        BioAuthInfo bioAuthInfo = this.be.a().x;
        if (bioAuthInfo != null) {
            this.bf.m(bioAuthInfo.verifyTip);
        }
        aU(this.bf, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void br(com.xunmeng.pinduoduo.wallet.common.card.entity.a aVar, final CardBiz.c cVar) {
        String a2 = com.xunmeng.pinduoduo.wallet.common.util.n.a();
        boolean z = this.be.a().n;
        com.xunmeng.pinduoduo.wallet.common.fastbind.a B = com.xunmeng.pinduoduo.wallet.common.fastbind.a.l(a2).h(this.be.a().b).j(aVar.l).k(aVar.m).l(cVar.c).m(cVar.b).o(cVar.f25380a).p(this.be.a().z()).q(this.be.a().C()).r(z).s(this.be.a().l).x("bind_card_page").t().B();
        this.bi.register(B, new com.xunmeng.pinduoduo.wallet.common.fastbind.d() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.3
            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void b(String str, int i) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dn\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i));
                if (i == 1) {
                    BankCardActivity.this.aL.getChannel("bind_card_v2_bank_input_view_focus").postValue(Boolean.TRUE);
                } else if (cVar.d != null) {
                    cVar.d.a(str, i);
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.fastbind.d
            public void c(com.xunmeng.pinduoduo.wallet.common.card.entity.e eVar) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075DY\u0005\u0007%s", "0", eVar);
                if (cVar.d != null) {
                    cVar.d.b(eVar);
                }
            }
        });
        if (!z && com.xunmeng.pinduoduo.wallet.common.util.o.g()) {
            this.aM.hideWalletKeyboard();
            this.aM.setLastFocusEditText(null);
            new com.xunmeng.pinduoduo.wallet.common.fastbind.b().b(this, B, new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.d
                private final BankCardActivity b;

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.b
                public void a(Object obj) {
                    this.b.J((com.xunmeng.pinduoduo.wallet.common.fastbind.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            return;
        }
        this.bi.forward(this, B);
    }

    private void bs(CardEntity cardEntity, final CardBiz.c cVar) {
        bx().registerAndForward(this, com.xunmeng.pinduoduo.wallet.common.foreign.a.l(com.xunmeng.pinduoduo.wallet.common.util.n.a()).h(this.be.a().b).o(cVar.f25380a).p(this.be.a().z()).q(this.be.a().C()).i(cardEntity.cardId).n(cVar.b).C(), new com.xunmeng.pinduoduo.wallet.common.foreign.b(cVar) { // from class: com.xunmeng.pinduoduo.wallet.common.card.e
            private final CardBiz.c b;

            @Override // com.xunmeng.pinduoduo.wallet.common.foreign.b
            public void a(ForeignBindResult foreignBindResult) {
                BankCardActivity.I(this.b, foreignBindResult);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = cVar;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bt(CardEntity cardEntity, CardBiz.c cVar) {
        if (cardEntity.isForeignCard()) {
            bs(cardEntity, cVar);
        } else if (this.be.a().n) {
            bu(cardEntity, cVar);
        } else {
            bv(cardEntity, cVar);
        }
    }

    private void bw(ErrorInfo errorInfo, final List<Integer> list) {
        final Fragment currentFragment = currentFragment();
        new com.xunmeng.pinduoduo.wallet.common.error.v2.h(errorInfo, new h.a() { // from class: com.xunmeng.pinduoduo.wallet.common.card.BankCardActivity.6
            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            public void c(boolean z, int i, int i2, JsonObject jsonObject) {
                JsonElement jsonElement;
                if (i == 4) {
                    if (jsonObject != null && (jsonElement = jsonObject.get(BaseFragment.EXTRA_KEY_PUSH_URL)) != null) {
                        RouterService.getInstance().builder(BankCardActivity.this, jsonElement.getAsString()).r();
                    }
                } else if (i == 7) {
                    BankCardActivity.this.onBackPressed();
                } else if (i == 8 && (BankCardActivity.this.aM instanceof RecyclerBindBankCardFragment)) {
                    ((RecyclerBindBankCardFragment) BankCardActivity.this.aM).g();
                }
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            protected String f() {
                if (currentFragment instanceof BankCardPhoneInputFragment) {
                    return "4731809";
                }
                return com.pushsdk.a.d;
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            protected List<Integer> d() {
                return list;
            }
        }).d(this);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public Object A() {
        return requestTag();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        if (!isFinishing()) {
            aR();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity
    public void aP() {
        if (aB()) {
            super.aP();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity
    protected void aV(WalletBaseFragment walletBaseFragment) {
        super.aV(walletBaseFragment);
        if (this.bh.f25480a != null && (walletBaseFragment instanceof com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b) && ((com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b) walletBaseFragment).l()) {
            com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.c(this);
        } else {
            com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.e(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isChangeStatusBarColor() {
        if (super.isChangeStatusBarColor() && !com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.f25404a) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        ForeignBindHandler foreignBindHandler;
        super.onActivityResult(i, i2, intent);
        if (this.bi.onActivityResult(i, i2, intent)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dt", "0");
        } else if (AbTest.instance().isFlowControl("ab_wallet_foreign_bind_activity_result_6130", true) && (foreignBindHandler = this.bj) != null && foreignBindHandler.onActivityResult(i, i2, intent)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Du", "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Dv", "0");
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (aA()) {
            this.be.e(this.O);
        }
        if (this.aM != null && this.aM.isLoading()) {
            WalletBaseFragment walletBaseFragment = this.aM;
            PasswdFragment passwdFragment = this.bf;
            if (walletBaseFragment == passwdFragment) {
                passwdFragment.I();
                aP();
                return;
            }
            this.be.e(this.aM.requestTags);
            return;
        }
        showKeyboard(false);
        if (this.aM instanceof PasswdFragment) {
            ((PasswdFragment) this.aM).q();
        }
        if (this.aM != null && !this.aM.backFromSlide() && aB() && this.aM.onBackPressed()) {
            return;
        }
        aP();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.be.a().A().removeObserver(this.bm);
        this.be.q(false);
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.card.o.e
    public void w(final int i, HttpError httpError, final Action action, final int i2) {
        int i3;
        final String stringForAop;
        if (isFinishing()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Ew", "0");
            return;
        }
        final ErrorInfo errorInfo = new ErrorInfo();
        if (httpError != null) {
            i3 = httpError.getError_code();
        } else {
            i3 = i;
        }
        errorInfo.errorCode = i3;
        if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
            stringForAop = httpError.getError_msg();
        } else {
            stringForAop = ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_err_network);
        }
        errorInfo.errorMsg = stringForAop;
        errorInfo.action = action;
        final ArrayList arrayList = new ArrayList();
        arrayList.add(4);
        arrayList.add(7);
        arrayList.add(1);
        arrayList.add(8);
        new com.xunmeng.pinduoduo.wallet.common.error.v2.d().addInterceptor(new ErrorInterceptor(this, action, arrayList, errorInfo) { // from class: com.xunmeng.pinduoduo.wallet.common.card.f

            /* renamed from: a  reason: collision with root package name */
            private final BankCardActivity f25488a;
            private final Action b;
            private final List c;
            private final ErrorInfo d;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor
            public boolean intercept(int i4, ErrorInfo errorInfo2) {
                return this.f25488a.H(this.b, this.c, this.d, i4, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25488a = this;
                this.b = action;
                this.c = arrayList;
                this.d = errorInfo;
            }
        }).handle(errorInfo, new ErrorMethodInvoker(this, i2, i, stringForAop) { // from class: com.xunmeng.pinduoduo.wallet.common.card.g

            /* renamed from: a  reason: collision with root package name */
            private final BankCardActivity f25489a;
            private final int b;
            private final int c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo2) {
                this.f25489a.G(this.b, this.c, this.d, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25489a = this;
                this.b = i2;
                this.c = i;
                this.d = stringForAop;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void K(View view) {
        aP();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void as(String str) {
        this.wormholeExtMap = str;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragmentActivity
    protected com.xunmeng.pinduoduo.wallet.common.accountbiz.b.a s() {
        return this.be;
    }
}
