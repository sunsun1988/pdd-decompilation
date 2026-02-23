package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o extends RecyclerView.Adapter {
    private LayoutInflater f;
    private com.xunmeng.pinduoduo.mall.a.h g;
    private String h;
    private int i;
    private int j;
    private boolean k = false;

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i != 3) {
            return 1;
        }
        return 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                return new EmptyHolder(this.f.inflate(R.layout.pdd_res_0x7f0c00ad, viewGroup, false));
            }
            return new com.xunmeng.pinduoduo.mall.holder.an(this.f.inflate(R.layout.pdd_res_0x7f0c031b, viewGroup, false));
        }
        return new com.xunmeng.pinduoduo.mall.holder.am(this.f.inflate(R.layout.pdd_res_0x7f0c031e, viewGroup, false));
    }

    private void m(com.xunmeng.pinduoduo.mall.holder.an anVar, int i) {
        int i2;
        if (this.k) {
            i2 = this.i;
        } else {
            i2 = this.j;
        }
        anVar.a(n(i), i2 / getItemCount(), this.h, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.q

            /* renamed from: a  reason: collision with root package name */
            private final o f17424a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17424a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17424a = this;
            }
        });
    }

    private String n(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return com.pushsdk.a.d;
                    }
                    return "价格";
                }
                return "上新";
            }
            return "销量";
        }
        return "默认";
    }

    private String o(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return com.pushsdk.a.d;
                }
                return "id";
            }
            return "_sales";
        }
        return "default";
    }

    public void a(String str) {
        this.h = str;
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("price", this.h)) {
            this.g.b("_price");
        } else {
            this.g.b("price");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(String str, View view) {
        if (!TextUtils.isEmpty(this.h) && !com.xunmeng.pinduoduo.aop_defensor.l.R(this.h, str)) {
            this.g.b(str);
        }
    }

    public o(Context context, com.xunmeng.pinduoduo.mall.a.h hVar) {
        this.f = LayoutInflater.from(context);
        this.g = hVar;
        this.j = ScreenUtil.getDisplayWidth(context);
    }

    private void l(com.xunmeng.pinduoduo.mall.holder.am amVar, int i) {
        int i2;
        final String o = o(i);
        boolean R = com.xunmeng.pinduoduo.aop_defensor.l.R(o, this.h);
        if (this.k) {
            i2 = this.i;
        } else {
            i2 = this.j;
        }
        amVar.a(n(i), R, i2 / getItemCount(), new View.OnClickListener(this, o) { // from class: com.xunmeng.pinduoduo.mall.b.p

            /* renamed from: a  reason: collision with root package name */
            private final o f17423a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17423a.e(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17423a = this;
                this.b = o;
            }
        });
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int itemViewType = getItemViewType(i);
        if (itemViewType != 1) {
            if (itemViewType == 2) {
                m((com.xunmeng.pinduoduo.mall.holder.an) viewHolder, i);
                return;
            }
            return;
        }
        l((com.xunmeng.pinduoduo.mall.holder.am) viewHolder, i);
    }

    public void b(boolean z) {
        this.k = z;
    }

    public void c(int i) {
        this.i = i;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 4;
    }
}
