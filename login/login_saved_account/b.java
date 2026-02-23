package com.xunmeng.pinduoduo.login.login_saved_account;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.login.View.LastLoginPhoneTextView;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends RecyclerView.Adapter<e> {
    List<com.xunmeng.pinduoduo.api_login.entity.b> b;
    d c;
    private com.xunmeng.pinduoduo.arch.foundation.a.a<View> k;

    /* renamed from: a  reason: collision with root package name */
    boolean f17145a = false;
    private String j = com.pushsdk.a.d;
    private boolean l = com.xunmeng.pinduoduo.login.a.a.as();

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends e {

        /* renamed from: a  reason: collision with root package name */
        TextView f17151a;

        public void b(boolean z) {
            if (z) {
                this.f17151a.setVisibility(4);
            } else {
                this.f17151a.setVisibility(0);
            }
        }

        public a(View view) {
            super(view);
            this.f17151a = (TextView) view.findViewById(R.id.pdd_res_0x7f091c36);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.login.login_saved_account.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0712b extends e {

        /* renamed from: a  reason: collision with root package name */
        ImageView f17152a;
        LinearLayout b;

        public void c(boolean z) {
            if (z) {
                l.U(this.f17152a, 8);
                this.b.setVisibility(0);
                return;
            }
            l.U(this.f17152a, 0);
            this.b.setVisibility(8);
        }

        public C0712b(View view) {
            super(view);
            this.f17152a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b81);
            this.b = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f3e);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    interface d {
        void b(com.xunmeng.pinduoduo.api_login.entity.b bVar, boolean z);

        void c(com.xunmeng.pinduoduo.api_login.entity.b bVar, int i);

        void d();
    }

    public void e() {
        this.f17145a = true;
        notifyDataSetChanged();
    }

    public void f() {
        this.f17145a = false;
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

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: h */
    public e onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new C0712b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02c3, viewGroup, false));
        }
        if (i == 2) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02c2, viewGroup, false));
        }
        return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02c1, viewGroup, false));
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c extends e {

        /* renamed from: a  reason: collision with root package name */
        public RoundedImageView f17153a;
        public RoundedImageView b;
        public TextView c;
        public TextView d;
        public TextView e;
        public Button f;
        public TextView g;
        public View h;
        public TextView i;
        public LastLoginPhoneTextView j;
        public IconSVGView k;

        public c(View view) {
            super(view);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            int i = (int) ((NewBaseApplication.getContext().getResources().getDisplayMetrics().density * 24.0f) + 0.5f);
            marginLayoutParams.leftMargin = i;
            marginLayoutParams.rightMargin = i;
            view.setLayoutParams(marginLayoutParams);
            this.f17153a = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.b = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090b1e);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c9);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0919ca);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091930);
            this.f = (Button) view.findViewById(R.id.pdd_res_0x7f090392);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091ae1);
            this.h = view.findViewById(R.id.pdd_res_0x7f091dcc);
            this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091b6c);
            this.k = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091379);
            this.j = (LastLoginPhoneTextView) view.findViewById(R.id.pdd_res_0x7f090578);
        }

        public void l(com.xunmeng.pinduoduo.api_login.entity.b bVar, boolean z, boolean z2) {
            GlideUtils.with(NewBaseApplication.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(bVar.h()).placeHolder(R.color.pdd_res_0x7f060087).error(R.color.pdd_res_0x7f060087).build().into(this.f17153a);
            if (bVar.m() == LoginInfo.LoginType.WX.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f070256);
            } else if (bVar.m() == LoginInfo.LoginType.QQ.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f070253);
            } else if (bVar.m() == LoginInfo.LoginType.Phone.app_id) {
                this.b.setImageResource(R.drawable.pdd_res_0x7f07024c);
            }
            String j = bVar.j();
            l.O(this.c, j);
            l.O(this.d, j);
            if (z) {
                this.f.setVisibility(8);
                this.g.setVisibility(0);
            } else {
                this.f.setVisibility(0);
                this.g.setVisibility(8);
            }
            if (z2) {
                l.T(this.h, 0);
            }
        }
    }

    public void g(int i) {
        this.b.remove(i);
        notifyItemRemoved(i);
        notifyDataSetChanged();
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

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: i */
    public void onBindViewHolder(e eVar, int i) {
        if (eVar instanceof C0712b) {
            C0712b c0712b = (C0712b) eVar;
            c0712b.c(this.f17145a);
            com.xunmeng.pinduoduo.arch.foundation.a.a<View> aVar = this.k;
            if (aVar != null) {
                aVar.a(c0712b.itemView);
                this.k = null;
            }
        } else if (eVar instanceof a) {
            a aVar2 = (a) eVar;
            aVar2.b(this.f17145a);
            aVar2.f17151a.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    b.this.c.d();
                }
            });
        } else if (eVar instanceof c) {
            boolean z = true;
            final int i2 = i - 1;
            c cVar = (c) eVar;
            LastLoginPhoneTextView lastLoginPhoneTextView = cVar.j;
            TextView textView = cVar.i;
            IconSVGView iconSVGView = cVar.k;
            TextView textView2 = cVar.c;
            TextView textView3 = cVar.d;
            final com.xunmeng.pinduoduo.api_login.entity.b bVar = (com.xunmeng.pinduoduo.api_login.entity.b) l.y(this.b, i2);
            boolean z2 = this.f17145a;
            if (i2 != l.u(this.b) - 1) {
                z = false;
            }
            cVar.l(bVar, z2, z);
            cVar.f.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    b.this.c.b(bVar, false);
                }
            });
            cVar.g.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (aa.a()) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00073PX", "0");
                    } else {
                        b.this.c.c(bVar, i2);
                    }
                }
            });
            if (com.xunmeng.pinduoduo.login.a.a.L()) {
                if (com.xunmeng.pinduoduo.login.a.a.ad()) {
                    this.j = bVar.c();
                } else {
                    this.j = com.xunmeng.pinduoduo.login.login_saved_account.c.d().k(bVar.e());
                }
            }
            if (this.l) {
                if (!TextUtils.isEmpty(this.j)) {
                    lastLoginPhoneTextView.setText(this.j);
                    lastLoginPhoneTextView.setVisibility(0);
                    NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_el_sn", 5947018).impr().track();
                    textView2.setVisibility(4);
                    textView3.setVisibility(0);
                    lastLoginPhoneTextView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b.4
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            b.this.c.b(bVar, true);
                            NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_el_sn", 5947018).click().track();
                        }
                    });
                    return;
                }
                lastLoginPhoneTextView.setVisibility(8);
                lastLoginPhoneTextView.setText(com.pushsdk.a.d);
                textView2.setVisibility(0);
                textView3.setVisibility(4);
            } else if (!TextUtils.isEmpty(this.j)) {
                String str = this.j;
                iconSVGView.setVisibility(0);
                textView.setVisibility(0);
                l.O(textView, str);
                NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_el_sn", 5947018).impr().track();
                textView2.setVisibility(4);
                textView3.setVisibility(0);
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.login.login_saved_account.b.5
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        b.this.c.b(bVar, true);
                        NewEventTrackerUtils.with(NewBaseApplication.getContext()).append("page_el_sn", 5947018).click().track();
                    }
                });
            } else {
                iconSVGView.setVisibility(8);
                textView.setVisibility(8);
                l.O(textView, com.pushsdk.a.d);
                textView2.setVisibility(0);
                textView3.setVisibility(4);
            }
        }
    }

    public b(List<com.xunmeng.pinduoduo.api_login.entity.b> list, com.xunmeng.pinduoduo.arch.foundation.a.a<View> aVar) {
        this.b = list;
        this.k = aVar;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class e extends RecyclerView.ViewHolder {
        public e(View view) {
            super(view);
        }
    }

    public void d(d dVar) {
        this.c = dVar;
    }
}
