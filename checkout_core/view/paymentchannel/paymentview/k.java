package com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayChannel;
import com.xunmeng.pinduoduo.checkout_core.data.pay.PayGroupStatus;
import com.xunmeng.pinduoduo.checkout_core.widget.NoDispatchTouchRecyclerView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k extends n {
    public static final int e = ScreenUtil.dip2px(40.0f);
    public static final int f = ScreenUtil.dip2px(44.0f);

    /* renamed from: a  reason: collision with root package name */
    public String f13234a;
    public final boolean b;
    public final int c;
    public final boolean d;
    private NoDispatchTouchRecyclerView l;
    private View m;
    private a n;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        public List<PayChannel.b> f13236a;
        public b b;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0571a extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            TextView f13237a;
            TextView b;
            TextView c;
            View d;
            View e;
            private PayChannel.b i;

            public C0571a(View view) {
                super(view);
                this.f13237a = (TextView) view.findViewById(R.id.pdd_res_0x7f09178a);
                this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f09178d);
                this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f090407);
                this.d = view.findViewById(R.id.pdd_res_0x7f091d3f);
                this.e = view.findViewById(R.id.pdd_res_0x7f090fe8);
            }

            public void g(final PayChannel.b bVar, int i) {
                View.OnClickListener onClickListener;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int i2;
                int i3;
                int i4;
                boolean z = false;
                if (this.i != bVar) {
                    List<PayGroupStatus.GroupContent> list = bVar.b;
                    List<PayGroupStatus.GroupContent> list2 = bVar.c;
                    if (list != null && !list.isEmpty()) {
                        TextView textView = this.f13237a;
                        int dip2px = ScreenUtil.dip2px(4.0f);
                        if (k.this.b) {
                            i4 = k.this.c;
                        } else {
                            i4 = 0;
                        }
                        textView.setText(com.xunmeng.pinduoduo.checkout_core.a.f.b(list, textView, 0, false, false, dip2px, i4), TextView.BufferType.SPANNABLE);
                    }
                    if (list2 != null && !list2.isEmpty()) {
                        TextView textView2 = this.b;
                        int dip2px2 = ScreenUtil.dip2px(4.0f);
                        if (k.this.b) {
                            i3 = k.this.c;
                        } else {
                            i3 = 0;
                        }
                        textView2.setText(com.xunmeng.pinduoduo.checkout_core.a.f.b(list2, textView2, 0, false, false, dip2px2, i3), TextView.BufferType.SPANNABLE);
                    }
                    this.i = bVar;
                }
                if (a.this.f13236a != null && i == com.xunmeng.pinduoduo.aop_defensor.l.u(a.this.f13236a) - 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.d, 8);
                }
                View view = this.e;
                if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
                    if (k.this.d) {
                        i2 = k.f;
                    } else {
                        i2 = k.e;
                    }
                    marginLayoutParams.leftMargin = i2;
                }
                if (!k.this.b && TextUtils.equals(k.this.f13234a, bVar.f13189a)) {
                    z = true;
                }
                h(z);
                View view2 = this.itemView;
                if (k.this.b) {
                    onClickListener = null;
                } else {
                    onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.k.a.a.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view3) {
                            k.this.g(bVar.f13189a, false);
                            a.this.b.b(bVar.f13189a);
                        }
                    };
                }
                view2.setOnClickListener(onClickListener);
            }

            public void h(boolean z) {
                if (z) {
                    this.c.setTextSize(1, 14.0f);
                    this.c.setVisibility(0);
                    this.c.setTextColor(-10987173);
                    TextView textView = this.c;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getStringForAop(textView.getResources(), R.string.app_checkout_core_payment_channel_selected_icon));
                    return;
                }
                this.c.setVisibility(4);
            }
        }

        public a(List<PayChannel.b> list) {
            this.f13236a = list;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<PayChannel.b> list = this.f13236a;
            if (list != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            }
            return 0;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            List<PayChannel.b> list;
            if ((viewHolder instanceof C0571a) && (list = this.f13236a) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) >= i) {
                ((C0571a) viewHolder).g((PayChannel.b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13236a, i), i);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            List<PayChannel.b> list = this.f13236a;
            if (list != null && !list.isEmpty()) {
                return new C0571a(k.this.x.n().inflate(R.layout.pdd_res_0x7f0c016d, viewGroup, false));
            }
            return com.xunmeng.pinduoduo.checkout_core.view.a.a.a();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void b(String str);
    }

    private void o() {
        List<PayChannel.b> duoDuoAvailableBindCardList;
        NoDispatchTouchRecyclerView noDispatchTouchRecyclerView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        PayChannel payChannel = this.y.f13214a;
        if (payChannel != null) {
            if (!this.b || payChannel.isValidDuoDuoBindCardVO()) {
                if (this.b || payChannel.isValidDuoDuoAvBindCard()) {
                    NoDispatchTouchRecyclerView noDispatchTouchRecyclerView2 = (NoDispatchTouchRecyclerView) this.E.findViewById(R.id.pdd_res_0x7f09132a);
                    this.l = noDispatchTouchRecyclerView2;
                    noDispatchTouchRecyclerView2.setNoDispatchTouch(this.b);
                    View findViewById = this.E.findViewById(R.id.split);
                    this.m = findViewById;
                    if (findViewById != null) {
                        if (this.b) {
                            i = 8;
                        } else {
                            i = 0;
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i);
                    }
                    if (this.b && (noDispatchTouchRecyclerView = this.l) != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) noDispatchTouchRecyclerView.getLayoutParams()) != null) {
                        marginLayoutParams.topMargin = ScreenUtil.dip2px(-12.0f);
                        this.l.setLayoutParams(marginLayoutParams);
                    }
                    if (this.b) {
                        duoDuoAvailableBindCardList = payChannel.getDuoDuoBindCardVOList();
                    } else {
                        duoDuoAvailableBindCardList = payChannel.getDuoDuoAvailableBindCardList();
                    }
                    a aVar = new a(duoDuoAvailableBindCardList);
                    this.n = aVar;
                    NoDispatchTouchRecyclerView noDispatchTouchRecyclerView3 = this.l;
                    if (noDispatchTouchRecyclerView3 != null) {
                        noDispatchTouchRecyclerView3.setAdapter(aVar);
                        this.l.setLayoutManager(new LinearLayoutManager(this.E.getContext()));
                    }
                    this.n.b = new b() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.k.1
                        @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.k.b
                        public void b(String str) {
                            k.this.x.B(k.this.y, str);
                        }
                    };
                    if (this.b) {
                        this.E.setBackgroundResource(R.drawable.pdd_res_0x7f070fc5);
                        if (this.C != null) {
                            this.C.setBackgroundColor(0);
                            this.C.setOnClickListener(null);
                            this.C.setClickable(false);
                        }
                    }
                }
            }
        }
    }

    public void g(String str, boolean z) {
        List<PayChannel.b> list;
        if (z) {
            if (this.y.f13214a != null) {
                list = this.y.f13214a.getDuoDuoAvailableBindCardList();
            } else {
                list = null;
            }
            if (list != null && !list.isEmpty()) {
                String str2 = ((PayChannel.b) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).f13189a;
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.z.extra, "select_bank_code", str2);
                this.f13234a = str2;
                this.x.B(this.y, str2);
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.z.extra, "select_bank_code", str);
        this.f13234a = str;
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    protected View i() {
        return this.x.n().inflate(R.layout.pdd_res_0x7f0c0170, (ViewGroup) this.x.m(), false);
    }

    public void k() {
        this.n.notifyDataSetChanged();
    }

    public k(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar, boolean z, boolean z2, boolean z3) {
        super(bVar, aVar, z);
        int i;
        this.b = z2;
        if (z) {
            i = 14;
        } else {
            i = 15;
        }
        this.c = i;
        this.d = z3;
        o();
    }
}
