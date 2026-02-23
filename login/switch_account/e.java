package com.xunmeng.pinduoduo.login.switch_account;

import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aa;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.Adapter<C0714e> implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    boolean f17192a = false;
    List<com.xunmeng.pinduoduo.api_login.entity.b> b;
    d c;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends C0714e {

        /* renamed from: a  reason: collision with root package name */
        public View f17195a;
        public View b;
        public View c;
        public ConstraintLayout d;

        public void e(boolean z) {
            if (z) {
                this.d.setVisibility(4);
            } else {
                this.d.setVisibility(0);
            }
        }

        public a(View view) {
            super(view);
            this.f17195a = view.findViewById(R.id.pdd_res_0x7f090c88);
            this.b = view.findViewById(R.id.pdd_res_0x7f090bb6);
            this.c = view.findViewById(R.id.pdd_res_0x7f090b8a);
            this.d = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09048b);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends C0714e {

        /* renamed from: a  reason: collision with root package name */
        public RelativeLayout f17196a;

        public void b(boolean z) {
            if (z) {
                this.f17196a.setVisibility(0);
            } else {
                this.f17196a.setVisibility(4);
            }
        }

        public b(View view) {
            super(view);
            this.f17196a = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913db);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    interface d {
        void d(com.xunmeng.pinduoduo.api_login.entity.b bVar, int i);

        void e(com.xunmeng.pinduoduo.api_login.entity.b bVar, int i);

        void f();

        void g();

        void h();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public C0714e onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02d3, viewGroup, false));
        }
        if (i == 2) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02d2, viewGroup, false));
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02d1, viewGroup, false));
    }

    public void g() {
        this.f17192a = true;
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == 0) {
            return 1;
        }
        if (i == l.u(this.b) + 1) {
            return 2;
        }
        return 0;
    }

    public void h() {
        this.f17192a = false;
        notifyDataSetChanged();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c extends C0714e {

        /* renamed from: a  reason: collision with root package name */
        public RoundedImageView f17197a;
        public RoundedImageView b;
        public TextView c;
        public Button d;
        public TextView e;
        public TextView f;
        public View g;
        public View h;

        public c(View view) {
            super(view);
            this.f17197a = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.b = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1e);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c9);
            this.d = (Button) view.findViewById(R.id.pdd_res_0x7f0903ac);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091803);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091ae1);
            this.g = view.findViewById(R.id.pdd_res_0x7f090858);
            this.h = view.findViewById(R.id.pdd_res_0x7f091dcc);
        }

        public void i(com.xunmeng.pinduoduo.api_login.entity.b bVar, boolean z, boolean z2) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into(this.f17197a);
            if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f070256);
            } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f070253);
            } else if (bVar.m() == LoginInfo.LoginType.Phone.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f07024c);
            }
            l.O(this.c, bVar.j());
            if (bVar.t() == 0) {
                this.d.setVisibility(8);
                this.e.setVisibility(0);
                this.f.setVisibility(8);
                if (z) {
                    l.T(this.g, 0);
                } else {
                    l.T(this.g, 8);
                }
            } else if (bVar.t() == 1) {
                this.e.setVisibility(8);
                this.f.setVisibility(8);
                if (z) {
                    l.T(this.g, 0);
                    this.d.setVisibility(8);
                } else {
                    l.T(this.g, 8);
                    this.d.setVisibility(0);
                }
            } else if (bVar.t() == 2) {
                this.e.setVisibility(8);
                if (z) {
                    this.d.setVisibility(8);
                    this.f.setVisibility(0);
                } else {
                    this.d.setVisibility(0);
                    this.f.setVisibility(8);
                }
            }
            if (z2) {
                l.T(this.h, 8);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: f */
    public void onBindViewHolder(C0714e c0714e, int i) {
        if (c0714e instanceof b) {
            ((b) c0714e).b(this.f17192a);
        } else if (c0714e instanceof a) {
            a aVar = (a) c0714e;
            aVar.e(this.f17192a);
            aVar.c.setOnClickListener(this);
            aVar.b.setOnClickListener(this);
            aVar.f17195a.setOnClickListener(this);
        } else if (c0714e instanceof c) {
            boolean z = true;
            final int i2 = i - 1;
            c cVar = (c) c0714e;
            final com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.b, i2);
            if (i2 != l.u(this.b) - 1) {
                z = false;
            }
            cVar.i(bVar, this.f17192a, z);
            cVar.d.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.e.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    e.this.c.d(bVar, i2);
                }
            });
            cVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.switch_account.e.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aa.a()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073Qn", "0");
                    } else {
                        e.this.c.e(bVar, i2);
                    }
                }
            });
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<com.xunmeng.pinduoduo.api_login.entity.b> list = this.b;
        if (list == null) {
            return 0;
        }
        if (l.u(list) == 0) {
            return 2;
        }
        return l.u(this.b) + 2;
    }

    public void i(int i) {
        this.b.remove(i);
        notifyItemRemoved(i);
        notifyDataSetChanged();
    }

    public e(List<com.xunmeng.pinduoduo.api_login.entity.b> list) {
        this.b = list;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090c88) {
            this.c.f();
        } else if (id == R.id.pdd_res_0x7f090bb6) {
            this.c.g();
        } else if (id == R.id.pdd_res_0x7f090b8a) {
            this.c.h();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.switch_account.e$e  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0714e extends RecyclerView.ViewHolder {
        public C0714e(View view) {
            super(view);
        }
    }

    public void d(d dVar) {
        this.c = dVar;
    }
}
