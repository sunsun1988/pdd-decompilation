package com.xunmeng.pinduoduo.wallet.pay.internal.installments;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.b;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentBank;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.InstallmentCard;
import com.xunmeng.pinduoduo.wallet.pay.internal.installments.InstallmentCardListDialogFragment;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a  reason: collision with root package name */
    public a f25853a;
    private List<InstallmentCard> f;
    private List<InstallmentBank> g;
    private String h;
    private InstallmentCard i;
    private boolean j;
    private ItemFlex e = new ItemFlex();
    private final LayoutInflater k = LayoutInflater.from(NewBaseApplication.c());

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(InstallmentCard installmentCard);

        void c(InstallmentBank installmentBank);

        void d();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return com.xunmeng.pinduoduo.wallet.common.widget.f.a();
                    }
                    return new SimpleHolder(this.k.inflate(R.layout.pdd_res_0x7f0c092a, viewGroup, false));
                }
                SimpleHolder simpleHolder = new SimpleHolder(this.k.inflate(R.layout.pdd_res_0x7f0c0955, viewGroup, false));
                if (this.j && this.f25853a != null) {
                    View findViewById = simpleHolder.findViewById(R.id.pdd_res_0x7f0908e1);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                    findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.l

                        /* renamed from: a  reason: collision with root package name */
                        private final k f25854a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f25854a.d(view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f25854a = this;
                        }
                    });
                }
                TextView textView = (TextView) simpleHolder.findViewById(R.id.tv_title);
                if (!TextUtils.isEmpty(this.h)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.h);
                } else {
                    textView.setText(R.string.wallet_pay_installment_recommend_bank_header);
                }
                return simpleHolder;
            }
            return new o(this.k.inflate(R.layout.pdd_res_0x7f0c0953, viewGroup, false));
        }
        return new com.xunmeng.pinduoduo.wallet.common.paytypelist.b(this.k.inflate(R.layout.pdd_res_0x7f0c092f, viewGroup, false));
    }

    private void l() {
        boolean z;
        this.e = new ItemFlex();
        List<InstallmentCard> list = this.f;
        boolean z2 = false;
        if (list != null && !list.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        List<InstallmentBank> list2 = this.g;
        if (list2 != null && !list2.isEmpty()) {
            z2 = true;
        }
        if (z) {
            this.e.add(1, this.f);
        }
        if (z && z2) {
            this.e.add(4);
            this.e.add(3);
        }
        if (z2) {
            this.e.add(2, this.g);
        }
        if (!z && !z2) {
            WalletMarmot.c("信用卡分期列表");
        }
    }

    private void m(com.xunmeng.pinduoduo.wallet.common.paytypelist.b bVar, int i) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        int positionStart = i - this.e.getPositionStart(1);
        final InstallmentCard installmentCard = (InstallmentCard) com.xunmeng.pinduoduo.wallet.common.util.f.a(this.f, positionStart);
        if (installmentCard != null) {
            b.C0940b c0940b = new b.C0940b();
            c0940b.b = installmentCard.isSupport();
            List<InstallmentCard> list = this.f;
            if (list != null && positionStart == com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                z = true;
            } else {
                z = false;
            }
            c0940b.c = z;
            List<InstallmentBank> list2 = this.g;
            if (list2 != null && !list2.isEmpty()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c0940b.f = z2;
            InstallmentCard installmentCard2 = this.i;
            c0940b.f25633a = (installmentCard2 == null || !installmentCard2.equals(installmentCard)) ? false : false;
            bVar.h.b();
            installmentCard.subTitle = null;
            if (installmentCard.isSupport()) {
                bVar.h.a(installmentCard.displayMsgList);
            } else {
                installmentCard.subTitle = installmentCard.displayMsg;
            }
            bVar.k(installmentCard, c0940b, new b.a(this, installmentCard) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.m
                private final k c;
                private final InstallmentCard d;

                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                public void a() {
                    this.c.c(this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                    this.d = installmentCard;
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b.a
                public void b(CardInfo cardInfo) {
                    com.xunmeng.pinduoduo.wallet.common.paytypelist.d.a(this, cardInfo);
                }
            });
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075M3\u0005\u0007%s", "0", Integer.valueOf(i));
        bVar.i();
    }

    private void n(o oVar, int i) {
        int positionStart = i - this.e.getPositionStart(2);
        final InstallmentBank installmentBank = (InstallmentBank) com.xunmeng.pinduoduo.wallet.common.util.f.a(this.g, positionStart);
        boolean z = false;
        if (installmentBank != null) {
            List<InstallmentBank> list = this.g;
            if (list != null && positionStart == com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                z = true;
            }
            oVar.b(installmentBank, z);
            oVar.d(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c(this, installmentBank) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.installments.n
                private final k b;
                private final InstallmentBank c;

                @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
                public void a(Object obj) {
                    this.b.b(this.c, (InstallmentBank) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = installmentBank;
                }
            });
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Mh\u0005\u0007%s", "0", Integer.valueOf(i));
        oVar.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(InstallmentBank installmentBank, InstallmentBank installmentBank2) {
        a aVar = this.f25853a;
        if (aVar != null) {
            aVar.c(installmentBank);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(InstallmentCard installmentCard) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Mi", "0");
        a aVar = this.f25853a;
        if (aVar != null) {
            aVar.b(installmentCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        this.f25853a.d();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.e.getItemViewType(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.wallet.common.paytypelist.b) {
            m((com.xunmeng.pinduoduo.wallet.common.paytypelist.b) viewHolder, i);
        } else if (viewHolder instanceof o) {
            n((o) viewHolder, i);
        }
    }

    public k(InstallmentCardListDialogFragment.UIParams uIParams, boolean z) {
        this.f = uIParams.cardList;
        this.g = uIParams.recommendBankList;
        this.h = uIParams.bindCardTip;
        this.j = z;
        List<InstallmentCard> list = this.f;
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                InstallmentCard installmentCard = (InstallmentCard) V.next();
                if (installmentCard.isSelected()) {
                    this.i = installmentCard;
                    break;
                }
            }
        }
        l();
    }
}
