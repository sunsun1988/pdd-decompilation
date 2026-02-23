package com.xunmeng.pinduoduo.timeline.friends_selection.view;

import android.app.Activity;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.support.design.widget.AppBarLayout;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.friends_selection.Consts;
import com.xunmeng.pinduoduo.timeline.friends_selection.FriendsSelectorViewModel;
import com.xunmeng.pinduoduo.timeline.guide.RichTextGuideTitleLayout;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.view.CustomSearchLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class m implements View.OnClickListener {
    private static final int P = ScreenUtil.dip2px(56.0f);
    private IconView A;
    private TextView B;
    private TextView C;
    private LinearLayout D;
    private View E;
    private HorizontalSearchAvatarLayout F;
    private RelativeLayout G;
    private CustomSearchLayout H;
    private TextView I;
    private TextView J;
    private RichTextGuideTitleLayout K;
    private ViewStub L;
    private final FriendsSelectorViewModel M;
    private boolean N;
    private int O;
    private View r;
    private FrameLayout s;
    private FrameLayout t;
    private View u;
    private ViewStub v;
    private ViewStub w;
    private AppBarLayout x;
    private SearchResultLayout y;
    private TextView z;

    public void e(int i, boolean z) {
        String format;
        int i2;
        if (z) {
            FriendsSelectorViewModel friendsSelectorViewModel = this.M;
            if (friendsSelectorViewModel != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(friendsSelectorViewModel.n());
            } else {
                i2 = 0;
            }
            this.O = i - i2;
        }
        TextView textView = this.J;
        if (i == 0) {
            format = ImString.get(R.string.app_timeline_layout_select_top_action_confirm_selected_count_default_v2);
        } else {
            format = ImString.format(R.string.app_timeline_layout_select_top_action_confirm_selected_count_v2, Integer.valueOf(i));
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, format);
    }

    private void Q(View view) {
        this.u = view;
        view.findViewById(R.id.pdd_res_0x7f090def).setOnClickListener(this);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091783);
        this.z = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_moment_chat_top_layout_close_text));
        this.A = (IconView) view.findViewById(R.id.pdd_res_0x7f090afc);
        this.B = (TextView) view.findViewById(R.id.tv_title);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        this.D = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f77);
        this.G = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091423);
        this.I = (TextView) view.findViewById(R.id.pdd_res_0x7f091af1);
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0917df);
        this.J = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_layout_select_top_action_confirm_selected_count_default_v2));
        this.K = (RichTextGuideTitleLayout) view.findViewById(R.id.pdd_res_0x7f091665);
        this.L = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ec1);
        this.J.setVisibility(8);
        this.J.setOnClickListener(this);
        this.I.setOnClickListener(this);
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.n
            private final m b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.p();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Pdd.SelectorTopComponentManager");
    }

    private void R(AppBarLayout appBarLayout) {
        this.x = appBarLayout;
        this.E = appBarLayout.findViewById(R.id.pdd_res_0x7f091550);
        this.F = (HorizontalSearchAvatarLayout) this.x.findViewById(R.id.pdd_res_0x7f0908a1);
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.o
            private final m b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.m();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("Pdd.SelectorTopComponentManager");
    }

    private void S() {
        FriendsSelectorViewModel friendsSelectorViewModel = this.M;
        if (friendsSelectorViewModel != null) {
            friendsSelectorViewModel.e().observe((FragmentActivity) this.r.getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.z

                /* renamed from: a  reason: collision with root package name */
                private final m f23231a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f23231a.l((com.xunmeng.pinduoduo.timeline.extension.selection.d) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23231a = this;
                }
            });
            this.M.b().observe((FragmentActivity) this.r.getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.ad

                /* renamed from: a  reason: collision with root package name */
                private final m f23210a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f23210a.k((Consts.SelectStatus) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23210a = this;
                }
            });
            this.M.f().observe((FragmentActivity) this.r.getContext(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.ae

                /* renamed from: a  reason: collision with root package name */
                private final m f23211a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f23211a.j((Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23211a = this;
                }
            });
        }
    }

    private String T() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).h(af.f23212a).h(ag.f23213a).j(null);
    }

    private SpannableStringBuilder U() {
        com.xunmeng.pinduoduo.timeline.extension.selection.d dVar;
        SpannableStringBuilder spannableStringBuilder = null;
        com.xunmeng.pinduoduo.timeline.friends_selection.business.a aVar = (com.xunmeng.pinduoduo.timeline.friends_selection.business.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).j(null);
        if (aVar != null && (dVar = aVar.f) != null) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.g).j(com.pushsdk.a.d);
            spannableStringBuilder = new SpannableStringBuilder();
            if (!TextUtils.isEmpty(dVar.o)) {
                spannableStringBuilder.append((CharSequence) dVar.o);
            } else if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.append((CharSequence) str);
            } else if (!TextUtils.isEmpty(dVar.e)) {
                spannableStringBuilder.append((CharSequence) V(dVar.e, dVar.f));
            } else {
                spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_timeline_moment_chat_forward_title_share_timeline));
            }
        }
        return spannableStringBuilder;
    }

    private SpannableStringBuilder V(String str, String str2) {
        boolean z;
        int m;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            spannableStringBuilder.append((CharSequence) str);
            z = true;
        } else {
            z = false;
        }
        if (!TextUtils.isEmpty(str2)) {
            spannableStringBuilder.append((CharSequence) "#");
            com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(this.B, str2, ScreenUtil.dip2px(13.0f), ScreenUtil.dip2px(17.0f), new com.bumptech.glide.load.resource.bitmap.h(this.B.getContext()));
            eVar.k(ScreenUtil.dip2px(1.0f), 0);
            if (z) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
            }
            if (z) {
                m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) + com.xunmeng.pinduoduo.aop_defensor.l.m("#");
            } else {
                m = com.xunmeng.pinduoduo.aop_defensor.l.m("#");
            }
            spannableStringBuilder.setSpan(eVar, i, m, 33);
        }
        return spannableStringBuilder;
    }

    private String W() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).h(ah.f23214a).h(ai.f23215a).j(null);
    }

    private SpannableStringBuilder X() {
        com.xunmeng.pinduoduo.timeline.extension.selection.d dVar;
        SpannableStringBuilder spannableStringBuilder = null;
        com.xunmeng.pinduoduo.timeline.friends_selection.business.a aVar = (com.xunmeng.pinduoduo.timeline.friends_selection.business.a) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).j(null);
        if (aVar != null && (dVar = aVar.f) != null) {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(aVar.g).j(com.pushsdk.a.d);
            spannableStringBuilder = new SpannableStringBuilder();
            if (!TextUtils.isEmpty(dVar.p)) {
                spannableStringBuilder.append((CharSequence) dVar.p);
            } else if (!TextUtils.isEmpty(str)) {
                spannableStringBuilder.append((CharSequence) str);
            } else if (!TextUtils.isEmpty(dVar.e)) {
                spannableStringBuilder.append((CharSequence) V(dVar.e, dVar.f));
            } else {
                spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_timeline_moment_chat_forward_title_share_timeline));
            }
        }
        return spannableStringBuilder;
    }

    private void Y(CustomSearchLayout customSearchLayout) {
        this.H = customSearchLayout;
        customSearchLayout.setListener(new CustomSearchLayout.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.aj
            private final m b;

            @Override // com.xunmeng.pinduoduo.timeline.view.CustomSearchLayout.a
            public void a() {
                this.b.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.H.setVisibility(8);
    }

    private JSONArray Z() {
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.M.g());
        while (V.hasNext()) {
            jSONArray.put(((FriendInfo) V.next()).getScid());
        }
        return jSONArray;
    }

    private void aa() {
        Activity activity = (Activity) this.r.getContext();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public void a() {
        if (this.y == null) {
            this.y = (SearchResultLayout) this.w.inflate();
        }
    }

    public void b(com.xunmeng.pinduoduo.timeline.friends_selection.c.c cVar) {
        SearchResultLayout searchResultLayout = this.y;
        if (searchResultLayout != null) {
            searchResultLayout.a(cVar.f23180a, cVar.b());
        }
    }

    public void c(boolean z, int i) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.g());
        this.J.setVisibility(0);
        e(u, false);
        this.F.a(z, i);
    }

    public void d() {
        this.F.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.timeline.friends_selection.business.a aVar) {
        aVar.d((Activity) this.r.getContext(), this.M.g());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Selection.SelectMode selectMode) {
        if (selectMode == Selection.SelectMode.ALL) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.b()).h(t.f23226a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.u
                private final m b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.h((Consts.SelectStatus) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        } else {
            aa();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Consts.SelectStatus selectStatus) {
        if (selectStatus == Consts.SelectStatus.MULTI) {
            dk.e((Activity) this.r.getContext());
            this.M.b().setValue(Consts.SelectStatus.SINGLE);
            return;
        }
        aa();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        this.H.setVisibility(8);
        this.G.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(Boolean bool) {
        this.x.setExpanded(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Consts.SelectStatus selectStatus) {
        if (selectStatus == Consts.SelectStatus.SINGLE) {
            this.I.setText(R.string.app_timeline_friends_search_select_multi);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
            this.F.setVisibility(4);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, U());
            com.xunmeng.pinduoduo.timeline.extension.selection.d dVar = (com.xunmeng.pinduoduo.timeline.extension.selection.d) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).h(v.f23227a).j(null);
            if (dVar != null && dVar.b == Selection.SelectMode.ALL) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_timeline_moment_chat_top_layout_close_text));
                this.J.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.J, ImString.get(R.string.app_timeline_layout_select_top_action_confirm_selected_count_default_v2));
            }
            String T = T();
            if (TextUtils.isEmpty(T)) {
                this.D.setVisibility(8);
                this.G.getLayoutParams().height = ScreenUtil.dip2px(46.0f);
                return;
            }
            this.D.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, T);
            this.G.getLayoutParams().height = P;
            return;
        }
        this.I.setText(R.string.app_timeline_friends_search_select_single);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 4);
        this.F.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, X());
        com.xunmeng.pinduoduo.timeline.extension.selection.d dVar2 = (com.xunmeng.pinduoduo.timeline.extension.selection.d) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.z()).h(w.f23228a).j(null);
        if (dVar2 != null && dVar2.b == Selection.SelectMode.ALL) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, ImString.get(R.string.app_timeline_moment_chat_top_layout_cancel_text));
            this.J.setVisibility(0);
        }
        String W = W();
        if (TextUtils.isEmpty(W)) {
            this.D.setVisibility(8);
            this.G.getLayoutParams().height = ScreenUtil.dip2px(46.0f);
            return;
        }
        this.D.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, W);
        this.G.getLayoutParams().height = P;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(com.xunmeng.pinduoduo.timeline.extension.selection.d dVar) {
        boolean z;
        int i;
        Consts.SelectStatus selectStatus;
        int i2;
        if (dVar == null) {
            return;
        }
        if (dVar.q == 0) {
            this.z.setVisibility(0);
            this.A.setVisibility(8);
        } else {
            this.z.setVisibility(8);
            this.A.setVisibility(0);
        }
        boolean z2 = true;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.g()) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (dVar.b == Selection.SelectMode.SINGLE_ONLY) {
            this.I.setVisibility(8);
            this.M.b().setValue(Consts.SelectStatus.SINGLE);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, U());
        } else if (dVar.b == Selection.SelectMode.MULTI_ONLY) {
            this.I.setVisibility(8);
            this.J.setVisibility(0);
            this.M.b().setValue(Consts.SelectStatus.MULTI);
            this.N = dVar.m;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, X());
        } else {
            this.I.setVisibility(0);
            TextView textView = this.J;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
            MutableLiveData<Consts.SelectStatus> b = this.M.b();
            if (z) {
                selectStatus = Consts.SelectStatus.MULTI;
            } else {
                selectStatus = Consts.SelectStatus.SINGLE;
            }
            b.setValue(selectStatus);
        }
        if (dVar.w) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 0);
        }
        HorizontalSearchAvatarLayout horizontalSearchAvatarLayout = this.F;
        if (dVar.n == Selection.ChatShowType.MALL_OFFICIAL) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        horizontalSearchAvatarLayout.setDividerVisibility(i2);
        if ((dVar.w || !dVar.x) ? false : false) {
            this.K.setVisibility(0);
            this.K.a(dVar.y, dVar.z, false, 15, dVar.A, -10987173);
            return;
        }
        this.K.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).h(x.f23229a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.y

            /* renamed from: a  reason: collision with root package name */
            private final m f23230a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23230a.o((com.xunmeng.pinduoduo.timeline.friends_selection.business.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23230a = this;
            }
        }).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.aa
            private final m b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.n((List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ List o(com.xunmeng.pinduoduo.timeline.friends_selection.business.a aVar) {
        return aVar.j((Activity) this.r.getContext());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).h(ab.f23209a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.ac
            private final m b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.q((com.xunmeng.pinduoduo.timeline.friends_selection.business.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(com.xunmeng.pinduoduo.timeline.friends_selection.business.a aVar) {
        aVar.k((Activity) this.r.getContext(), this.L);
    }

    public m(View view) {
        this.r = view;
        this.M = FriendsSelectorViewModel.a(view.getContext());
        this.s = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090787);
        this.t = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906c6);
        this.v = (ViewStub) view.findViewById(R.id.pdd_res_0x7f090186);
        this.w = (ViewStub) view.findViewById(R.id.pdd_res_0x7f09147f);
        this.v.setLayoutResource(R.layout.pdd_res_0x7f0c0695);
        this.w.setLayoutResource(R.layout.pdd_res_0x7f0c0699);
        CustomSearchLayout customSearchLayout = new CustomSearchLayout(view.getContext());
        this.t.addView(customSearchLayout);
        this.t.setVisibility(0);
        Y(customSearchLayout);
        this.s.setVisibility(0);
        Q(LayoutInflater.from(view.getContext()).inflate(R.layout.pdd_res_0x7f0c0694, this.s));
        R((AppBarLayout) this.v.inflate());
        S();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(List list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i = 0;
        while (V.hasNext()) {
            Pair pair = (Pair) V.next();
            if (pair != null && pair.first != null) {
                if (((View) pair.first).getParent() != null) {
                    ((ViewGroup) ((View) pair.first).getParent()).removeView((View) pair.first);
                }
                this.x.addView((View) pair.first, i, (ViewGroup.LayoutParams) pair.second);
                i++;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090def) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(((com.xunmeng.pinduoduo.timeline.extension.selection.d) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M.e()).h(p.f23224a).j(null)).b).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.q
                private final m b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.g((Selection.SelectMode) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        } else if (id == R.id.pdd_res_0x7f091af1) {
            FriendsSelectorViewModel friendsSelectorViewModel = this.M;
            if (friendsSelectorViewModel == null) {
                return;
            }
            friendsSelectorViewModel.w(null);
            d();
            Consts.SelectStatus value = this.M.b().getValue();
            this.M.g().clear();
            if (value == Consts.SelectStatus.SINGLE) {
                this.M.b().setValue(Consts.SelectStatus.MULTI);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 4);
                this.F.setVisibility(0);
                return;
            }
            this.M.b().setValue(Consts.SelectStatus.SINGLE);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.E, 0);
            this.F.setVisibility(4);
        } else if (id == R.id.pdd_res_0x7f0917df) {
            EventTrackSafetyUtils.with(this.r.getContext()).append("scid_list", (Object) Z()).pageElSn(4433817).click().track();
            com.xunmeng.pinduoduo.timeline.extension.selection.d value2 = this.M.e().getValue();
            if (value2 != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(value2.G()) >= value2.j) {
                    aa();
                    return;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.g()) + com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.q()) < value2.k) {
                    ToastUtil.showCustomToast(com.xunmeng.pinduoduo.timeline.friends_selection.f.b.b(value2, com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.n()) + com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.q())));
                    return;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.g()) == com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.n()) && !this.N && this.O == 0) {
                    ToastUtil.showCustomToast(com.xunmeng.pinduoduo.timeline.friends_selection.f.b.a(value2));
                    return;
                }
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).h(r.f23225a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.view.s
                private final m b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.f((com.xunmeng.pinduoduo.timeline.friends_selection.business.a) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }
}
