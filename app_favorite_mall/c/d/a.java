package com.xunmeng.pinduoduo.app_favorite_mall.c.d;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends SimpleHolder<b.c> {
    private Context d;
    private TextView e;
    private TextView f;
    private RecyclerView g;
    private C0403a h;
    private View.OnClickListener i;
    private View j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_favorite_mall.c.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0403a extends RecyclerView.Adapter<b> {
        private Context c;
        private List<b.a> d;

        @Override // android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: a */
        public b onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new b(LayoutInflater.from(this.c).inflate(R.layout.pdd_res_0x7f0c0234, viewGroup, false));
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: b */
        public void onBindViewHolder(b bVar, int i) {
            bVar.a((b.a) l.y(this.d, i));
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return Math.max(2, l.u(this.d));
        }

        public C0403a(Context context, List<b.a> list) {
            this.c = context;
            this.d = list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b extends RecyclerView.ViewHolder {
        private ImageView b;
        private TextView c;

        public void a(b.a aVar) {
            if (aVar == null) {
                l.T(this.itemView, 8);
                return;
            }
            String a2 = aVar.a();
            if (a2 != null) {
                GlideUtils.with(this.itemView.getContext()).load(a2).into(this.b);
            }
            this.c.setVisibility(8);
            b.C0405b b = aVar.b();
            if (b != null && !TextUtils.isEmpty(b.a())) {
                l.O(this.c, b.a());
                this.c.setVisibility(0);
            }
        }

        public b(View view) {
            super(view);
            this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f090816);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f09081b);
        }
    }

    void b() {
        this.e = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091300);
        this.f = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091301);
        this.g = (RecyclerView) this.itemView.findViewById(R.id.pdd_res_0x7f0912ff);
        View findViewById = this.itemView.findViewById(R.id.pdd_res_0x7f0904e1);
        this.j = findViewById;
        View.OnClickListener onClickListener = this.i;
        if (onClickListener != null) {
            findViewById.setOnClickListener(onClickListener);
        }
    }

    public a(View view, View.OnClickListener onClickListener) {
        super(view);
        this.d = view.getContext();
        this.i = onClickListener;
        b();
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0233, viewGroup, false);
        inflate.setTag(Integer.valueOf(com.xunmeng.pinduoduo.app_favorite_mall.c.d.b.f7358a));
        return new a(inflate, onClickListener);
    }

    public void c(b.c cVar, int i) {
        List<b.a> g;
        super.bindData(cVar);
        if (cVar != null && (g = cVar.g()) != null && l.u(g) >= 2) {
            l.O(this.e, cVar.e());
            l.O(this.f, cVar.f());
            C0403a c0403a = new C0403a(this.d, g);
            this.h = c0403a;
            this.g.setAdapter(c0403a);
            this.g.setLayoutManager(new GridLayoutManager(this.d, 2));
            this.g.setFocusableInTouchMode(false);
            this.g.requestFocus();
            this.j.setTag(Integer.valueOf(com.xunmeng.pinduoduo.app_favorite_mall.c.d.b.f7358a));
            this.j.setTag(R.id.pdd_res_0x7f090225, Integer.valueOf(i));
        }
    }
}
