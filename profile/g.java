package com.xunmeng.pinduoduo.profile;

import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import com.aimi.android.common.auth.PDDUserGender;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.profile.entity.ProfileData;
import com.xunmeng.pinduoduo.profile.entity.ProfileDescriptionData;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends BaseLoadingListAdapter implements View.OnClickListener {
    private static final Byte l = (byte) 1;

    /* renamed from: a  reason: collision with root package name */
    public ProfileData f19622a;
    public ProfileFragment b;
    public Context c;
    public boolean d;
    public int e;
    public final List<com.xunmeng.pinduoduo.profile.entity.b> f;
    public boolean g;
    private LayoutInflater m;
    private int n;
    private a o;
    private final List<com.xunmeng.pinduoduo.profile.entity.b> p;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void b(View view, int i, com.xunmeng.pinduoduo.profile.entity.b bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class b extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public View f19623a;
        public View b;
        public View c;

        b(View view) {
            super(view);
            this.f19623a = view.findViewById(R.id.pdd_res_0x7f0903a7);
            this.b = view.findViewById(R.id.pdd_res_0x7f0903a6);
            this.c = view.findViewById(R.id.pdd_res_0x7f091766);
            this.f19623a.setOnClickListener(this);
            this.b.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            int id = view.getId();
            if (id == R.id.pdd_res_0x7f0903a7) {
                if (!aa.a()) {
                    g.this.b.f();
                    ITracker.event().with(g.this.b).pageElSn(4971725).click().track();
                }
            } else if (id == R.id.pdd_res_0x7f0903a6 && !aa.a()) {
                g.this.b.h("QQ");
                ITracker.event().with(g.this.b).pageElSn(4971725).click().track();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f19624a;
        public FrameLayout b;
        public ImageView c;
        public ImageView d;
        public ImageView e;
        public FlexibleTextView f;
        public ImageView g;
        public ImageView h;
        public Switch i;
        public View j;
        public View k;
        public View l;

        private c(View view) {
            super(view);
            this.k = view.findViewById(R.id.pdd_res_0x7f090f36);
            this.f19624a = (TextView) view.findViewById(R.id.tv_title);
            this.b = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0913b2);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f09090e);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f09090f);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090910);
            this.f = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091be7);
            this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b8c);
            this.g = (ImageView) view.findViewById(R.id.iv_red_dot);
            this.i = (Switch) view.findViewById(R.id.pdd_res_0x7f0915f6);
            this.j = view.findViewById(R.id.pdd_res_0x7f090bd5);
            this.l = view.findViewById(R.id.pdd_res_0x7f091e17);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class d extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f19625a;
        public TextView b;
        public TextView c;
        public TextView d;
        public TextView e;
        public TextView f;
        public View g;
        public View h;
        private RelativeLayout j;
        private RelativeLayout k;
        private RelativeLayout l;
        private RelativeLayout m;
        private RelativeLayout n;

        d(View view) {
            super(view);
            this.j = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091401);
            this.k = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091406);
            this.l = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091403);
            this.m = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091404);
            this.n = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091402);
            this.f19625a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ba9);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091a8f);
            this.g = view.findViewById(R.id.pdd_res_0x7f090b5d);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091a8c);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091a8e);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091a8a);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a91);
            this.h = view.findViewById(R.id.pdd_res_0x7f0909c6);
            this.j.setOnClickListener(this);
            this.k.setOnClickListener(this);
            this.l.setOnClickListener(this);
            this.m.setOnClickListener(this);
            this.n.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            int id = view.getId();
            boolean z = true;
            if (id == R.id.pdd_res_0x7f091401) {
                if ((g.this.f19622a == null || !g.this.f19622a.isModifyAvatar()) ? false : false) {
                    g.this.b.i();
                }
            } else if (id == R.id.pdd_res_0x7f091406) {
                if ((g.this.f19622a == null || !g.this.f19622a.isModifyNickname()) ? false : false) {
                    g.this.b.j();
                }
            } else if (id == R.id.pdd_res_0x7f091403) {
                g.this.b.k();
            } else if (id == R.id.pdd_res_0x7f091404) {
                g.this.b.l();
            } else if (id == R.id.pdd_res_0x7f091402) {
                g.this.b.m();
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private class e extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final View f19626a;

        public e(View view) {
            super(view);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f0914ed);
            this.f19626a = findViewById;
            if (findViewById != null) {
                findViewById.setOnClickListener(this);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (aa.a()) {
                return;
            }
            ITracker.event().with(g.this.c).pageElSn(7774849).impr().click();
            View view2 = this.f19626a;
            if (view2 != null) {
                l.T(view2, 8);
            }
            g.this.d = false;
            g.this.e = -1;
            if (g.this.f19622a.itemDataList != null) {
                g.this.f19622a.itemDataList.addAll(g.this.f);
                g.this.notifyDataSetChanged();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return new c(this.m.inflate(R.layout.pdd_res_0x7f0c0420, viewGroup, false));
        }
        if (i == 2) {
            return new EmptyHolder(this.m.inflate(R.layout.pdd_res_0x7f0c041c, viewGroup, false));
        }
        if (i == 3) {
            return new c(this.m.inflate(R.layout.pdd_res_0x7f0c0424, viewGroup, false));
        }
        if (i == 4) {
            return new d(this.m.inflate(R.layout.pdd_res_0x7f0c0419, viewGroup, false));
        }
        if (i == 5) {
            return new b(this.m.inflate(R.layout.pdd_res_0x7f0c041a, viewGroup, false));
        }
        if (i == 6) {
            return new e(this.m.inflate(R.layout.pdd_res_0x7f0c0422, viewGroup, false));
        }
        return null;
    }

    private void q(b bVar, boolean z, boolean z2) {
        int i;
        int i2;
        View view = bVar.f19623a;
        int i3 = 0;
        if (z2) {
            i = 0;
        } else {
            i = 8;
        }
        l.T(view, i);
        View view2 = bVar.b;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        l.T(view2, i2);
        l.T(bVar.c, (z2 || z) ? 8 : 8);
        bVar.b.setClickable(this.g);
        bVar.f19623a.setClickable(this.g);
    }

    private void r(d dVar) {
        l.O(dVar.b, com.aimi.android.common.auth.b.v());
        dVar.b.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
        String A = com.aimi.android.common.auth.b.A();
        if (l.R(A, PDDUserGender.MALE.code)) {
            l.O(dVar.c, PDDUserGender.MALE.text);
            dVar.c.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
        } else if (l.R(A, PDDUserGender.FEMALE.code)) {
            l.O(dVar.c, PDDUserGender.FEMALE.text);
            dVar.c.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
        } else {
            l.O(dVar.c, ImString.getStringForAop(this.b.getResources(), R.string.app_profile_no_context));
            dVar.c.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f060363));
        }
        GlideUtils.with(this.b).isWebp(true).load(com.aimi.android.common.auth.b.p()).signature(com.aimi.android.common.auth.b.I()).transform(new com.xunmeng.pinduoduo.glide.a(this.b.getContext())).build().into(dVar.f19625a);
        if (TextUtils.isEmpty(com.xunmeng.pinduoduo.profile.a.e.d())) {
            l.O(dVar.e, com.pushsdk.a.d);
            l.O(dVar.f, ImString.getStringForAop(this.b.getResources(), R.string.app_profile_no_context));
            dVar.f.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f060363));
        } else {
            long d2 = com.xunmeng.pinduoduo.aop_defensor.h.d(com.xunmeng.pinduoduo.profile.a.e.d());
            if (!DateUtil.isMills(d2)) {
                d2 *= 1000;
            }
            Date date = new Date(d2);
            String dateToString = DateUtil.dateToString(date, BotDateUtil.FORMAT_DATE);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            String a2 = ProfileModel.a(calendar.get(2) + 1, calendar.get(5));
            l.O(dVar.e, dateToString);
            l.O(dVar.f, a2);
            dVar.f.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
            dVar.e.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
        }
        if (com.xunmeng.pinduoduo.profile.a.a.q()) {
            String k = com.xunmeng.pinduoduo.profile.a.e.k();
            Logger.logI("Pdd.ProfileAdapter", "getAddressDesc: " + k, "0");
            if (TextUtils.isEmpty(k)) {
                k = ImString.getStringForAop(this.b.getResources(), R.string.app_profile_no_context);
                dVar.d.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f060363));
            } else {
                dVar.d.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
            }
            l.O(dVar.d, k);
        } else {
            String f = com.xunmeng.pinduoduo.profile.a.e.f();
            String g = com.xunmeng.pinduoduo.profile.a.e.g();
            String h = com.xunmeng.pinduoduo.profile.a.e.h();
            String i = com.xunmeng.pinduoduo.profile.a.e.i();
            StringBuilder sb = new StringBuilder();
            if (com.xunmeng.pinduoduo.profile.a.e.l()) {
                if (!TextUtils.isEmpty(f)) {
                    sb.append(f);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(g)) {
                    sb.append(g);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(h)) {
                    sb.append(h);
                }
            } else {
                if (!TextUtils.isEmpty(g)) {
                    sb.append(g);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(h)) {
                    sb.append(h);
                    sb.append(" ");
                }
                if (!TextUtils.isEmpty(i)) {
                    sb.append(i);
                }
            }
            dVar.d.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f06019d));
            String l2 = l.l(sb.toString());
            if (TextUtils.isEmpty(l2)) {
                l2 = ImString.getStringForAop(this.b.getResources(), R.string.app_profile_no_context);
                dVar.d.setTextColor(this.b.getResources().getColor(R.color.pdd_res_0x7f060363));
            }
            l.O(dVar.d, l2);
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) dVar.b.getLayoutParams();
        if (this.f19622a.isModifyNickname()) {
            l.T(dVar.g, 0);
            layoutParams.rightMargin = ScreenUtil.dip2px(27.0f);
        } else {
            l.T(dVar.g, 8);
            layoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
        }
        dVar.b.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) dVar.f19625a.getLayoutParams();
        if (!this.f19622a.isModifyAvatar()) {
            l.T(dVar.h, 8);
            layoutParams2.rightMargin = ScreenUtil.dip2px(12.0f);
        } else {
            l.T(dVar.h, 0);
            layoutParams2.rightMargin = ScreenUtil.dip2px(27.0f);
        }
        dVar.f19625a.setLayoutParams(layoutParams2);
    }

    private void s(c cVar) {
        l.T(cVar.k, 8);
        cVar.b.setVisibility(8);
        l.U(cVar.g, 8);
        cVar.f.setVisibility(8);
        l.U(cVar.c, 8);
        l.U(cVar.d, 8);
        l.U(cVar.e, 8);
        cVar.i.setVisibility(8);
        l.U(cVar.h, 8);
    }

    private void t() {
        if (this.e != -1 && this.f19622a.itemDataList != null) {
            this.p.clear();
            this.f.clear();
            boolean z = false;
            for (int i = 0; i < l.u(this.f19622a.itemDataList); i++) {
                com.xunmeng.pinduoduo.profile.entity.b bVar = (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.itemDataList, i);
                if (bVar != null) {
                    if (bVar.a() == this.e) {
                        z = true;
                    }
                    if (!z) {
                        this.p.add(bVar);
                    } else {
                        this.f.add(bVar);
                    }
                }
            }
            if (!z) {
                this.d = false;
                return;
            }
            this.d = true;
            this.f19622a.itemDataList = this.p;
            return;
        }
        this.d = false;
    }

    private void x(c cVar) {
        if (cVar.j.getVisibility() == 8) {
            if (cVar.g.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(cVar.g.getLayoutParams());
                layoutParams.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                cVar.g.setLayoutParams(layoutParams);
            } else if (cVar.f.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(cVar.f.getLayoutParams());
                layoutParams2.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                cVar.f.setLayoutParams(layoutParams2);
            } else if (cVar.b.getVisibility() == 0) {
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(cVar.b.getLayoutParams());
                layoutParams3.setMargins(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(12.0f), 0);
                cVar.b.setLayoutParams(layoutParams3);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f19622a.getItemDataList()) + 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int i2 = i - 1;
        if (com.xunmeng.pinduoduo.profile.a.a.s()) {
            if (i == 0) {
                return 4;
            }
            if (i >= i() + 1) {
                if (!this.d) {
                    return 5;
                }
                return 6;
            }
            com.xunmeng.pinduoduo.profile.entity.b bVar = (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), i2);
            if (bVar != null && bVar.a() == 101) {
                return 2;
            }
            com.xunmeng.pinduoduo.profile.entity.b bVar2 = (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), i2);
            if (bVar2 != null && bVar2.a() == 7) {
                return 3;
            }
        } else if (i == 0) {
            return 4;
        } else {
            if (i >= i() + 1) {
                return 5;
            }
            if (((com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), i2)).a() == 101) {
                return 2;
            }
            if (((com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), i2)).a() == 7) {
                return 3;
            }
        }
        return 1;
    }

    public int i() {
        return l.u(this.f19622a.getItemDataList());
    }

    public void j(boolean z) {
        this.g = z;
        notifyItemChanged(i() + 1, l);
    }

    public void k(ProfileData profileData) {
        this.f19622a = profileData;
        t();
        notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.o != null) {
            int b2 = p.b((Integer) view.getTag()) - 1;
            this.o.b(view, b2, (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), b2));
        }
    }

    public g(ProfileFragment profileFragment) {
        this.f19622a = new ProfileData();
        this.n = -1;
        this.o = null;
        this.d = false;
        this.e = -1;
        this.p = new ArrayList();
        this.f = new ArrayList();
        this.b = profileFragment;
        Context context = profileFragment.getContext();
        this.c = context;
        this.g = true;
        this.m = LayoutInflater.from(context);
        this.f19622a.itemDataList = com.xunmeng.pinduoduo.profile.a.e.b();
        if (this.f19622a.itemDataList != null) {
            for (int i = 0; i < l.u(this.f19622a.itemDataList); i++) {
                com.xunmeng.pinduoduo.profile.entity.b bVar = (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.itemDataList, i);
                if (bVar != null && bVar.a() != 10) {
                    bVar.e(new ProfileDescriptionData());
                }
            }
        }
    }

    public g(ProfileFragment profileFragment, int i) {
        this(profileFragment);
        this.e = i;
        t();
    }

    private void u(ImageView imageView, String str) {
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(this.c).load(str).isWebp(true).asBitmap().build().into(imageView);
            l.U(imageView, 0);
            return;
        }
        l.U(imageView, 8);
    }

    private void v(c cVar, com.xunmeng.pinduoduo.profile.entity.b bVar) {
        ProfileDescriptionData d2 = bVar.d();
        switch (d2.getType()) {
            case 1:
                l.U(cVar.g, 0);
                break;
            case 2:
            case 3:
                w(cVar.f, d2.getFont(), d2.getContent(), d2.getTextColor(), d2.getBgColor());
                l.U(cVar.g, 8);
                break;
            case 4:
                List<String> images = d2.getImages();
                if (l.u(images) > 0) {
                    String str = (String) l.y(images, 0);
                    if (d2.getImageHeight() != 0 && d2.getImageWidth() != 0) {
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(cVar.h.getLayoutParams());
                        layoutParams.gravity = 16;
                        layoutParams.height = ScreenUtil.dip2px(d2.getImageHeight());
                        layoutParams.width = ScreenUtil.dip2px(d2.getImageWidth());
                        cVar.h.setLayoutParams(layoutParams);
                    }
                    l.U(cVar.h, 0);
                    GlideUtils.with(this.c).load(str).centerCrop().build().into(cVar.h);
                    break;
                }
                break;
            case 5:
                List<String> images2 = d2.getImages();
                if (l.u(images2) > 0) {
                    cVar.b.setVisibility(0);
                    if (l.u(images2) > 0 && l.y(images2, 0) != null) {
                        u(cVar.c, (String) l.y(images2, 0));
                    }
                    if (l.u(images2) > 1 && l.y(images2, 1) != null) {
                        u(cVar.d, (String) l.y(images2, 1));
                    }
                    if (l.u(images2) > 2 && l.y(images2, 2) != null) {
                        u(cVar.e, (String) l.y(images2, 2));
                    }
                } else {
                    cVar.b.setVisibility(8);
                }
                w(cVar.f, d2.getFont(), d2.getContent(), d2.getTextColor(), d2.getBgColor());
                l.U(cVar.g, 0);
                break;
            case 6:
                cVar.i.setChecked(d2.getSwitchStatus());
                cVar.i.setVisibility(0);
                break;
            case 7:
                List<String> images3 = d2.getImages();
                if (l.u(images3) > 0) {
                    String str2 = (String) l.y(images3, 0);
                    if (d2.getImageHeight() != 0 && d2.getImageWidth() != 0) {
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(cVar.h.getLayoutParams());
                        layoutParams2.gravity = 16;
                        layoutParams2.height = ScreenUtil.dip2px(d2.getImageHeight());
                        layoutParams2.width = ScreenUtil.dip2px(d2.getImageWidth());
                        cVar.h.setLayoutParams(layoutParams2);
                    }
                    l.U(cVar.h, 0);
                    GlideUtils.with(this.c).load(str2).centerCrop().build().into(cVar.h);
                }
                w(cVar.f, d2.getFont(), d2.getContent(), d2.getTextColor(), d2.getBgColor());
                l.U(cVar.g, 8);
                break;
            default:
                l.T(cVar.k, 8);
                Logger.logI("Pdd.ProfileAdapter", "is illegal red type:" + d2.getType(), "0");
                return;
        }
        l.T(cVar.k, 0);
        x(cVar);
    }

    private void w(FlexibleTextView flexibleTextView, int i, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            flexibleTextView.setVisibility(8);
            return;
        }
        flexibleTextView.setTextSize(1, i);
        flexibleTextView.setText(str);
        flexibleTextView.getRender().aI(r.b(str2, com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C")));
        if (!TextUtils.isEmpty(str3)) {
            if (Build.VERSION.SDK_INT >= 16) {
                flexibleTextView.getRender().T(r.b(str3, com.xunmeng.pinduoduo.aop_defensor.h.a("#E02E24")));
                flexibleTextView.getRender().ai(ScreenUtil.dip2px(22.0f));
                flexibleTextView.setPadding(ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(2.0f));
            }
        } else if (Build.VERSION.SDK_INT >= 16) {
            flexibleTextView.setBackground(null);
        }
        flexibleTextView.setVisibility(0);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean z;
        int i2;
        super.onBindViewHolder(viewHolder, i);
        int i3 = i - 1;
        if (viewHolder instanceof c) {
            c cVar = (c) viewHolder;
            com.xunmeng.pinduoduo.profile.entity.b bVar = (com.xunmeng.pinduoduo.profile.entity.b) l.y(this.f19622a.getItemDataList(), i3);
            if (bVar == null) {
                Logger.logI("Pdd.ProfileAdapter", "onBindViewHolder() this data is null,position:" + i, "0");
                return;
            }
            cVar.setIsRecyclable(false);
            EventTrackSafetyUtils.Builder g = bVar.g(this.c);
            if (g != null) {
                g.impr().track();
            }
            viewHolder.itemView.setTag(Integer.valueOf(i));
            if (bVar.a() == 7) {
                l.T(cVar.j, 0);
                w(cVar.f, bVar.d().getFont(), bVar.d().getContent(), bVar.d().getTextColor(), bVar.d().getBgColor());
                viewHolder.itemView.setOnClickListener(this);
                return;
            }
            s(cVar);
            if (this.n == i3) {
                l.T(cVar.l, 8);
                this.n = -1;
            } else {
                l.T(cVar.l, 0);
            }
            l.O(cVar.f19624a, bVar.b());
            v(cVar, bVar);
            View view = cVar.j;
            if (TextUtils.isEmpty(bVar.c())) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            l.T(view, i2);
            if (bVar.a() == 10 || bVar.a() == 8) {
                l.T(cVar.j, 0);
            }
            if (cVar.j.getVisibility() == 0) {
                viewHolder.itemView.setOnClickListener(this);
            }
        } else if (viewHolder instanceof EmptyHolder) {
            this.n = i3 + 1;
        } else if (viewHolder instanceof d) {
            r((d) viewHolder);
        } else if (viewHolder instanceof b) {
            b bVar2 = (b) viewHolder;
            ProfileData profileData = this.f19622a;
            if (profileData != null && profileData.isAllowSyncUserInfo()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (this.b.f19595a == LoginInfo.LoginType.WX.app_id && bVar2.f19623a != null) {
                    q(bVar2, false, true);
                    ITracker.event().with(this.b).pageElSn(4971725).impr().track();
                    return;
                } else if (this.b.f19595a == LoginInfo.LoginType.QQ.app_id && bVar2.b != null) {
                    q(bVar2, true, false);
                    ITracker.event().with(this.b).pageElSn(4971725).impr().track();
                    return;
                } else {
                    q(bVar2, false, false);
                    return;
                }
            }
            q(bVar2, false, false);
        } else if (viewHolder instanceof e) {
            e eVar = (e) viewHolder;
            if (eVar.f19626a != null) {
                l.T(eVar.f19626a, 0);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if (!list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                if (l.equals(V.next()) && (viewHolder instanceof b)) {
                    b bVar = (b) viewHolder;
                    bVar.b.setClickable(this.g);
                    bVar.f19623a.setClickable(this.g);
                }
            }
            return;
        }
        super.onBindViewHolder(viewHolder, i, list);
    }

    public void h(a aVar) {
        this.o = aVar;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
    }
}
