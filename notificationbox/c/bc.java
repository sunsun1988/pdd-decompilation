package com.xunmeng.pinduoduo.notificationbox.c;

import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.notificationbox.c.bc;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationItem;
import com.xunmeng.pinduoduo.notificationbox.entity.WalletRedPackage;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bc extends com.xunmeng.pinduoduo.notificationbox.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends com.xunmeng.pinduoduo.notificationbox.a.b {
        private View A;
        private View B;
        private com.xunmeng.pinduoduo.notificationbox.au x;
        private Typeface y;
        private View z;

        private void E(WalletRedPackage walletRedPackage, final View view, SafetyPayNumberView safetyPayNumberView, SafetyPayNumberView safetyPayNumberView2, TextView textView, TextView textView2) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(safetyPayNumberView, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bm

                /* renamed from: a  reason: collision with root package name */
                private final bc.a f18431a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f18431a.o((SafetyPayNumberView) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18431a = this;
                }
            });
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(safetyPayNumberView2, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bn

                /* renamed from: a  reason: collision with root package name */
                private final bc.a f18432a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f18432a.n((SafetyPayNumberView) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18432a = this;
                }
            });
            if (!TextUtils.isEmpty(walletRedPackage.getAmount())) {
                safetyPayNumberView2.setText(walletRedPackage.getAmount());
            }
            if (!TextUtils.isEmpty(walletRedPackage.getRedPackageDesc())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, walletRedPackage.getRedPackageDesc());
            }
            List<WalletRedPackage.Button> button = walletRedPackage.getButton();
            if (!com.xunmeng.pinduoduo.chat.base.c.b.b(button)) {
                final WalletRedPackage.Button button2 = (WalletRedPackage.Button) com.xunmeng.pinduoduo.aop_defensor.l.y(button, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, button2.getText());
                if (!TextUtils.isEmpty(button2.getLinkUrl())) {
                    view.setOnClickListener(new View.OnClickListener(view, button2) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bf

                        /* renamed from: a  reason: collision with root package name */
                        private final View f18424a;
                        private final WalletRedPackage.Button b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view2) {
                            bc.a.b(this.f18424a, this.b, view2);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18424a = view;
                            this.b = button2;
                        }
                    });
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void n(SafetyPayNumberView safetyPayNumberView) {
            safetyPayNumberView.setTypeface(this.y);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void o(SafetyPayNumberView safetyPayNumberView) {
            safetyPayNumberView.setTypeface(this.y);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void s(View.OnLongClickListener onLongClickListener) {
            this.B.setOnLongClickListener(onLongClickListener);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void u(View.OnLongClickListener onLongClickListener) {
            this.A.setOnLongClickListener(onLongClickListener);
        }

        public a(View view) {
            super(view);
            this.y = com.xunmeng.pinduoduo.widget.pay.a.e(view.getContext());
            this.z = view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.A = view.findViewById(R.id.pdd_res_0x7f0904cc);
            this.B = view.findViewById(R.id.pdd_res_0x7f0904cd);
        }

        private void C(WalletRedPackage walletRedPackage, View view) {
            E(walletRedPackage, view, (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f091b04), (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f091a70), (TextView) view.findViewById(R.id.pdd_res_0x7f091812), (TextView) view.findViewById(R.id.pdd_res_0x7f091773));
        }

        private void D(WalletRedPackage walletRedPackage, View view) {
            final SafetyPayNumberView safetyPayNumberView = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f091b05);
            final SafetyPayNumberView safetyPayNumberView2 = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f091a71);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091813);
            final TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091774);
            TextView textView3 = (TextView) view.findViewById(R.id.tv_tag);
            final TextView textView4 = (TextView) view.findViewById(R.id.pdd_res_0x7f0905c7);
            final TextView textView5 = (TextView) view.findViewById(R.id.pdd_res_0x7f0905c8);
            E(walletRedPackage, view, safetyPayNumberView, safetyPayNumberView2, textView, textView2);
            if (!TextUtils.isEmpty(walletRedPackage.getRedPackageRemarks())) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, walletRedPackage.getRedPackageRemarks());
            }
            WalletRedPackage.Bubble bubble = walletRedPackage.getBubble();
            if (bubble != null) {
                List<WalletRedPackage.BubbleItem> items = bubble.getItems();
                if (!com.xunmeng.pinduoduo.chat.base.c.b.b(items)) {
                    final SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(items);
                    int i = 0;
                    while (V.hasNext()) {
                        WalletRedPackage.BubbleItem bubbleItem = (WalletRedPackage.BubbleItem) V.next();
                        if (bubbleItem.getType() == 1) {
                            spannableStringBuilder.append((CharSequence) "   ");
                            GlideCenterImageSpan.a aVar = new GlideCenterImageSpan.a();
                            aVar.n(bubbleItem.getContent()).k(ScreenUtil.dip2px(13.0f)).l(ScreenUtil.dip2px(13.0f));
                            spannableStringBuilder.setSpan(new GlideCenterImageSpan(textView5, aVar, null), i + 1, i + 2, 33);
                            i += 3;
                        } else {
                            spannableStringBuilder.append((CharSequence) bubbleItem.getContent());
                            i += com.xunmeng.pinduoduo.aop_defensor.l.m(bubbleItem.getContent());
                        }
                    }
                    com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.y, new com.xunmeng.pinduoduo.chat.api.foundation.c(textView4, textView5) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bj

                        /* renamed from: a  reason: collision with root package name */
                        private final TextView f18428a;
                        private final TextView b;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            bc.a.r(this.f18428a, this.b, (Typeface) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18428a = textView4;
                            this.b = textView5;
                        }
                    });
                    if (bubble.getType() == 0) {
                        com.xunmeng.pinduoduo.notificationbox.utils.b.a(textView2, 0, ScreenUtil.dip2px(33.0f), ScreenUtil.dip2px(16.0f), 0);
                        textView5.setVisibility(8);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, spannableStringBuilder);
                        ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("WalletRedPacketBinder", new Runnable(textView4, safetyPayNumberView, safetyPayNumberView2, textView2, spannableStringBuilder) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bk

                            /* renamed from: a  reason: collision with root package name */
                            private final TextView f18429a;
                            private final SafetyPayNumberView b;
                            private final SafetyPayNumberView c;
                            private final TextView d;
                            private final SpannableStringBuilder e;

                            @Override // java.lang.Runnable
                            public void run() {
                                bc.a.q(this.f18429a, this.b, this.c, this.d, this.e);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f18429a = textView4;
                                this.b = safetyPayNumberView;
                                this.c = safetyPayNumberView2;
                                this.d = textView2;
                                this.e = spannableStringBuilder;
                            }
                        });
                        return;
                    }
                    com.xunmeng.pinduoduo.notificationbox.utils.b.a(textView2, 0, ScreenUtil.dip2px(47.0f), ScreenUtil.dip2px(16.0f), 0);
                    textView4.setVisibility(8);
                    textView5.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView5, spannableStringBuilder);
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).post("WalletRedPacketBinder", new Runnable(textView5, safetyPayNumberView, safetyPayNumberView2) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bl

                        /* renamed from: a  reason: collision with root package name */
                        private final TextView f18430a;
                        private final SafetyPayNumberView b;
                        private final SafetyPayNumberView c;

                        @Override // java.lang.Runnable
                        public void run() {
                            bc.a.p(this.f18430a, this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18430a = textView5;
                            this.b = safetyPayNumberView;
                            this.c = safetyPayNumberView2;
                        }
                    });
                    return;
                }
                textView4.setVisibility(8);
                textView5.setVisibility(8);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void b(View view, WalletRedPackage.Button button, View view2) {
            RouterService.getInstance().builder(view.getContext(), button.getLinkUrl()).r();
            EventTrackSafetyUtils.with(view2.getContext()).pageElSn(4049649).click().track();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void p(TextView textView, SafetyPayNumberView safetyPayNumberView, SafetyPayNumberView safetyPayNumberView2) {
            int displayWidthV2 = ScreenUtil.getDisplayWidthV2(textView.getContext());
            textView.setMaxWidth((int) ((displayWidthV2 - ScreenUtil.dip2px(113.0f)) - (safetyPayNumberView.getPaint().measureText(safetyPayNumberView.getText().toString()) + safetyPayNumberView2.getPaint().measureText(safetyPayNumberView2.getText().toString()))));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void q(TextView textView, SafetyPayNumberView safetyPayNumberView, SafetyPayNumberView safetyPayNumberView2, TextView textView2, SpannableStringBuilder spannableStringBuilder) {
            int displayWidthV2 = ScreenUtil.getDisplayWidthV2(textView.getContext());
            float measureText = safetyPayNumberView.getPaint().measureText(safetyPayNumberView.getText().toString()) + safetyPayNumberView2.getPaint().measureText(safetyPayNumberView2.getText().toString());
            int dip2px = (int) (((displayWidthV2 - ScreenUtil.dip2px(119.0f)) - measureText) - (textView2.getPaint().measureText(textView2.getText().toString()) + ScreenUtil.dip2px(24.0f)));
            if (textView.getPaint().measureText(spannableStringBuilder.toString()) + ScreenUtil.dip2px(7.0f) > dip2px) {
                textView.setVisibility(8);
                return;
            }
            textView.setMaxWidth(dip2px);
            textView.setVisibility(0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void r(TextView textView, TextView textView2, Typeface typeface) {
            textView.setTypeface(typeface);
            textView2.setTypeface(typeface);
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: a */
        public void bindData(NotificationItem notificationItem) {
            WalletRedPackage walletRedPackage = notificationItem.getWalletRedPackage();
            if (walletRedPackage != null) {
                if (walletRedPackage.getRedPackage() == 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 0);
                    this.z.setOnClickListener(bd.f18422a);
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 0);
                    this.A.setTag(R.id.pdd_res_0x7f09161e, notificationItem);
                    m.b.a(this.x).g(be.f18423a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bg

                        /* renamed from: a  reason: collision with root package name */
                        private final bc.a f18425a;

                        @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                        public void accept(Object obj) {
                            this.f18425a.u((View.OnLongClickListener) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18425a = this;
                        }
                    });
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 8);
                    C(walletRedPackage, this.A);
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.z, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.A, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.B, 0);
                this.B.setTag(R.id.pdd_res_0x7f09161e, notificationItem);
                m.b.a(this.x).g(bh.f18426a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.c.bi

                    /* renamed from: a  reason: collision with root package name */
                    private final bc.a f18427a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f18427a.s((View.OnLongClickListener) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f18427a = this;
                    }
                });
                D(walletRedPackage, this.B);
            }
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public void e(NotificationItem notificationItem, com.xunmeng.pinduoduo.notificationbox.au auVar) {
            super.e(notificationItem, auVar);
            this.x = auVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void w(View view) {
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public boolean j() {
            return true;
        }

        @Override // com.xunmeng.pinduoduo.notificationbox.a.b
        public boolean k() {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: e */
    public a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(com.xunmeng.pinduoduo.notificationbox.a.b.d(layoutInflater, viewGroup, R.layout.pdd_res_0x7f0c0399, false));
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.a.a
    /* renamed from: f */
    public void c(a aVar, NotificationItem notificationItem) {
        aVar.bindData(notificationItem);
    }
}
