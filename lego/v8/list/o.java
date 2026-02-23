package com.xunmeng.pinduoduo.lego.v8.list;

import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.alibaba.android.vlayout.b;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends b.a<u> {
    private String B;
    private RecyclerView v;
    private com.xunmeng.pinduoduo.lego.b w;
    private boolean x;
    private boolean y;
    private u z;
    private int A = 4;
    private int C = 0;
    public PddHandler d = com.xunmeng.pinduoduo.lego.a.j(new PddHandler.b(this) { // from class: com.xunmeng.pinduoduo.lego.v8.list.p

        /* renamed from: a  reason: collision with root package name */
        private final o f16923a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            this.f16923a.u(message);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16923a = this;
        }
    });
    public boolean e = false;
    private RecyclerView.OnScrollListener D = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.lego.v8.list.o.1
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int i) {
            super.onScrollStateChanged(recyclerView, i);
            if (i == 0 && o.this.d.hasMessages(0)) {
                o.this.d.removeMessages(0);
            }
            o.this.d.sendEmptyMessageDelayed("LegoV8LoadMoreAdapter#onScrollStateChanged", 0, 10L);
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            int i3;
            super.onScrolled(recyclerView, i, i2);
            if (o.this.d.hasMessages(0)) {
                o.this.d.removeMessages(0);
            }
            if (i2 > 0) {
                if (recyclerView.getAdapter() != null) {
                    i3 = recyclerView.getAdapter().getItemCount();
                } else {
                    i3 = 0;
                }
                if (recyclerView.getChildCount() == i3) {
                    return;
                }
                o.this.d.sendEmptyMessageDelayed("LegoV8LoadMoreAdapter#onScrolled", 0, 20L);
            } else if (i2 == 0 && o.this.e) {
                o.this.e = false;
                o.this.d.sendEmptyMessageDelayed("LegoV8LoadMoreAdapter#onScrolled", 0, 20L);
            }
        }
    };

    public void f() {
        this.e = true;
    }

    public void h() {
        ImageView imageView;
        this.y = false;
        u uVar = this.z;
        if (uVar != null && (imageView = uVar.c) != null && imageView.getVisibility() == 0 && imageView.getAnimation() != null) {
            imageView.getAnimation().cancel();
        }
    }

    private void E() {
        RecyclerView.LayoutManager layoutManager;
        int i;
        if (!this.x) {
            return;
        }
        if ((this.v.getAdapter() != null && this.v.getAdapter().getItemCount() == 0) || this.y || (layoutManager = this.v.getLayoutManager()) == null) {
            return;
        }
        int itemCount = (this.v.getAdapter().getItemCount() - 1) - F();
        if (itemCount < 0) {
            itemCount = this.v.getAdapter().getItemCount() - 1;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            i = ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition();
        } else {
            i = -1;
        }
        if (i != -1 && i >= itemCount) {
            this.y = true;
            com.xunmeng.pinduoduo.lego.b bVar = this.w;
            if (bVar != null) {
                bVar.a();
                t(this.z);
            }
        }
    }

    private int F() {
        int i;
        if (this.v.getAdapter() != null) {
            i = this.v.getAdapter().getItemCount();
        } else {
            i = 0;
        }
        int i2 = this.A;
        if (i > i2) {
            return i2;
        }
        return i;
    }

    @Override // com.alibaba.android.vlayout.b.a
    public com.alibaba.android.vlayout.c a() {
        return new com.alibaba.android.vlayout.a.m();
    }

    public void i(String str) {
        this.B = str;
        u uVar = this.z;
        if (uVar != null) {
            uVar.j(str);
        }
    }

    public void j(int i) {
        this.C = i;
        u uVar = this.z;
        if (uVar != null) {
            uVar.h(i);
        }
    }

    public void l(RecyclerView recyclerView) {
        this.v = recyclerView;
        recyclerView.addOnScrollListener(this.D);
    }

    public boolean n() {
        if (this.w != null) {
            return true;
        }
        return false;
    }

    public void s() {
        u uVar = this.z;
        if (uVar != null) {
            t(uVar);
        }
    }

    public void t(RecyclerView.ViewHolder viewHolder) {
        View findViewById;
        View findViewById2;
        if (viewHolder instanceof u) {
            u uVar = (u) viewHolder;
            if (r()) {
                if (uVar.itemView != null && (findViewById2 = uVar.itemView.findViewById(R.id.pdd_res_0x7f0907b7)) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
                }
                if (this.y) {
                    if (uVar.b != null) {
                        uVar.b.setVisibility(8);
                    }
                    if (uVar.e != null) {
                        uVar.e.setVisibility(8);
                    }
                    if (uVar.f16928a != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(uVar.f16928a, 0);
                    }
                    if (uVar.c != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(uVar.c, 0);
                        uVar.c.startAnimation(AnimationUtils.loadAnimation(viewHolder.itemView.getContext(), R.anim.pdd_res_0x7f010084));
                    }
                    if (uVar.d != null) {
                        uVar.d.setVisibility(0);
                    }
                } else {
                    if (uVar.f16928a != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.T(uVar.f16928a, 8);
                    }
                    if (uVar.c != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.U(uVar.c, 8);
                        if (uVar.c.getAnimation() != null) {
                            uVar.c.getAnimation().cancel();
                        }
                    }
                    if (uVar.d != null) {
                        uVar.d.setVisibility(8);
                    }
                    if (uVar.b != null) {
                        uVar.b.setVisibility(8);
                    }
                    if (uVar.e != null) {
                        uVar.e.setVisibility(8);
                    }
                }
            } else {
                if (uVar.f16928a != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(uVar.f16928a, 8);
                }
                if (uVar.c != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(uVar.c, 8);
                    if (uVar.c.getAnimation() != null) {
                        uVar.c.getAnimation().cancel();
                    }
                }
                if (uVar.d != null) {
                    uVar.d.setVisibility(8);
                }
                if (uVar.b != null) {
                    uVar.b.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(uVar.b, uVar.i());
                }
                if (uVar.e != null) {
                    uVar.e.setVisibility(8);
                }
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, this.B) && uVar.itemView != null && (findViewById = uVar.itemView.findViewById(R.id.pdd_res_0x7f0907b7)) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                }
            }
            if (this.z == null) {
                this.z = uVar;
            }
        }
    }

    public u o(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0853, viewGroup, false);
        inflate.findViewById(R.id.pdd_res_0x7f0907b7).setBackgroundColor(this.C);
        u uVar = new u(inflate);
        this.z = uVar;
        String str = this.B;
        if (str != null) {
            uVar.j(str);
        }
        return uVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: p */
    public u onCreateViewHolder(ViewGroup viewGroup, int i) {
        return o(viewGroup);
    }

    public void g(int i) {
        this.A = i;
    }

    public void k(boolean z) {
        this.x = z;
    }

    public void m(com.xunmeng.pinduoduo.lego.b bVar) {
        this.w = bVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(Message message) {
        E();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public boolean r() {
        return this.x;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: q */
    public void onBindViewHolder(u uVar, int i) {
        t(uVar);
    }
}
