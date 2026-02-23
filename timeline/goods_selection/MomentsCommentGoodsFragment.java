package com.xunmeng.pinduoduo.timeline.goods_selection;

import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.fragment.PDDTabFragment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.timeline.c.bi;
import com.xunmeng.pinduoduo.timeline.goods_selection.viewmodel.MomentsCommentGoodsViewModel;
import com.xunmeng.pinduoduo.timeline.guide.RichTextGuideTitleLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.TextTabBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentsCommentGoodsFragment extends PDDTabFragment implements View.OnClickListener {
    private boolean A;
    private int B;
    private JsonObject C;
    private boolean D;
    private boolean E;
    private boolean F;
    private boolean G;
    private int H;
    private int I;
    private String J;
    private int K;
    private TextView L;
    private View M;
    private TextView N;
    private TextView O;
    private boolean P;
    private boolean Q;
    private List<CommentPostcard> S;
    private MomentsCommentGoodsViewModel T;
    @EventTrackInfo(key = "page_sn", value = "36733")
    private String pageSn;
    @EventTrackInfo(key = "tab_id")
    private int tabId;
    private TextTabBar u;
    private View v;
    private View w;
    private TextView x;
    private View y;
    private boolean z;
    private final String[] R = {ImString.get(R.string.app_timeline_comment_goods_purchased_tab_name), ImString.get(R.string.app_timeline_comment_goods_collection_tab_name), ImString.get(R.string.app_timeline_comment_goods_browse_history_tab_name), ImString.get(R.string.app_timeline_comment_selected_mall_tab_name)};
    private List<CommentPostcard> U = new ArrayList();

    private void V(View view) {
        String string;
        String string2;
        this.L = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0919b8);
        this.M = this.rootView.findViewById(R.id.pdd_res_0x7f0906a0);
        this.N = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0917e0);
        TextView textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091932);
        this.O = textView;
        if (a()) {
            string = ImString.getString((int) R.string.app_timeline_comment_goods_selected_left_btn_text1);
        } else {
            string = ImString.getString((int) R.string.app_timeline_comment_goods_selected_left_btn_text);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, string);
        this.w = view.findViewById(R.id.pdd_res_0x7f091656);
        this.x = (TextView) view.findViewById(R.id.tv_title);
        this.u = (TextTabBar) view.findViewById(R.id.pdd_res_0x7f0915d4);
        this.ad = (ViewPager) view.findViewById(R.id.pdd_res_0x7f091e57);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090dbf);
        this.v = findViewById;
        findViewById.setOnClickListener(this);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f0908cf);
        this.y = findViewById2;
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
        this.y.setOnClickListener(this);
        com.xunmeng.pinduoduo.app_base_ui.helper.c.a(this.w, new com.xunmeng.pinduoduo.widget.i(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ah

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23261a;

            @Override // com.xunmeng.pinduoduo.widget.i
            public boolean b(View view2) {
                return this.f23261a.q(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23261a = this;
            }
        });
        RichTextGuideTitleLayout richTextGuideTitleLayout = (RichTextGuideTitleLayout) view.findViewById(R.id.pdd_res_0x7f091665);
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ai

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23262a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23262a.p((JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23262a = this;
            }
        }).j(false));
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.aj

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23263a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f23263a.o((JsonObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23263a = this;
            }
        }).j(2));
        if (this.E) {
            richTextGuideTitleLayout.setVisibility(0);
            richTextGuideTitleLayout.b(ImString.getString((int) R.string.app_timeline_middle_module_guide_title_v12), false, 14, ImString.get(R.string.app_timeline_comment_goods_sub_title_hint_url_default), -12105913);
        } else if (this.A) {
            richTextGuideTitleLayout.setVisibility(0);
            if (this.K == 6) {
                string2 = ImString.getString((int) R.string.app_timeline_middle_module_guide_title_v13);
            } else {
                string2 = ImString.getString((int) R.string.app_timeline_middle_module_guide_title_v9);
            }
            richTextGuideTitleLayout.a(string2, 2, false, 14, ImString.get(R.string.app_timeline_comment_goods_sub_title_hint_url_group), -10987173);
        } else if (this.z && g) {
            richTextGuideTitleLayout.setVisibility(0);
            richTextGuideTitleLayout.a(ImString.getString((int) R.string.app_timeline_middle_module_guide_title_v9), b, false, 14, ImString.get(R.string.app_timeline_comment_goods_sub_title_hint_url_default), -10987173);
        }
        if (this.E) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, ImString.getString((int) R.string.app_timeline_question_recommend_goods_title_v3));
        } else if (this.z || this.A) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, ImString.getString((int) R.string.app_timeline_question_recommend_goods_title_v2));
        }
    }

    private void W() {
        if (this.F && a()) {
            this.L.setVisibility(0);
            aa();
        } else {
            this.L.setVisibility(8);
        }
        this.L.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ak

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23264a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23264a.n(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23264a = this;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(al.f23265a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.am
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.g((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.N, ImString.getString((int) R.string.app_timeline_comment_goods_selected_send));
        this.N.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.an

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23266a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f23266a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23266a = this;
            }
        });
        if (this.P) {
            aj(0);
        }
    }

    private void X() {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.U);
        if (this.G) {
            int i = this.I;
            if (u < i) {
                ToastUtil.showCustomToast(ImString.getString(R.string.app_timeline_comment_goods_selected_min, Integer.valueOf(i)));
                return;
            }
            int i2 = this.H;
            if (u > i2) {
                ToastUtil.showCustomToast(ImString.getString(R.string.app_timeline_comment_goods_selected_max, Integer.valueOf(i2)));
            } else {
                Z(JSONFormatUtils.toJson(this.U));
            }
        } else if (u == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075d2", "0");
        } else {
            Z(JSONFormatUtils.toJson(this.U));
        }
    }

    private void Y(String str) {
        Intent intent = new Intent();
        intent.putExtra("moments_comment_selected_postcard", str);
        if (getActivity() != null) {
            getActivity().setResult(-1, intent);
        }
        finish();
    }

    private void Z(String str) {
        Intent intent = new Intent();
        intent.putExtra("moments_goods_selected_postcard", str);
        if (getActivity() != null) {
            getActivity().setResult(-1, intent);
        }
        finish();
    }

    private void aa() {
        if (this.G) {
            ab();
        } else {
            ac();
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.y
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.e((MomentsCommentGoodsViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(z.f23294a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.aa
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.d((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void ab() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.L, ImString.getString((int) R.string.app_timeline_comment_goods_selected_multi));
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.M, 0);
        this.U.clear();
    }

    private void ac() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.L, ImString.getString((int) R.string.app_timeline_comment_goods_selected_single));
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.M, 8);
        this.U.clear();
    }

    private void af() {
        this.L.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.M, 8);
        this.Q = true;
    }

    private void ag() {
        if (this.F && a()) {
            this.L.setVisibility(0);
        }
        if (this.G) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.M, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.y, 8);
        }
    }

    private void ah() {
        if (this.ae != null) {
            PDDTabChildFragment A = this.ae.A();
            if (A instanceof MomentsCommentGoodsBaseFragment) {
                ((MomentsCommentGoodsBaseFragment) A).n();
            }
        }
    }

    private void ai() {
        this.u.setViewPager(this.ad);
        List<String> arrayList = new ArrayList<>(Arrays.asList(this.R));
        if (!this.D) {
            arrayList = arrayList.subList(0, 3);
        }
        bi biVar = new bi(getChildFragmentManager(), this.ad, com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList), this.B, getContext());
        biVar.a(this.J, this.P, arrayList);
        this.ae = biVar;
        this.ad.setAdapter(this.ae);
        this.u.j(arrayList, this);
        this.u.setVisibility(0);
    }

    private void aj(int i) {
        if (i == 0 && this.P) {
            af();
        } else if (this.Q) {
            ag();
        }
    }

    protected boolean a() {
        if (this.B == 2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(MutableLiveData mutableLiveData) {
        mutableLiveData.setValue(Boolean.valueOf(this.G));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        momentsCommentGoodsViewModel.j(this.G);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(final CommentPostcard commentPostcard) {
        String string;
        if (this.G) {
            if (commentPostcard != null) {
                if (this.U.contains(commentPostcard)) {
                    this.U.remove(commentPostcard);
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(ac.f23259a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(commentPostcard) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ad
                        private final CommentPostcard b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((MutableLiveData) obj).setValue(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = commentPostcard;
                        }
                    });
                } else {
                    int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.U);
                    int i = this.H;
                    if (u < i) {
                        this.U.add(commentPostcard);
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(ae.f23260a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(commentPostcard) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.af
                            private final CommentPostcard b;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                ((MutableLiveData) obj).setValue(this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = commentPostcard;
                            }
                        });
                    } else {
                        ToastUtil.showCustomToast(ImString.getString(R.string.app_timeline_comment_goods_selected_max, Integer.valueOf(i)));
                    }
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.U) > 0) {
                string = ImString.getString(R.string.app_timeline_comment_goods_selected_send_with_count, Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.U)));
            } else {
                string = ImString.getString((int) R.string.app_timeline_comment_goods_selected_send);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.N, string);
        } else if (commentPostcard != null) {
            this.U.clear();
            this.U.add(commentPostcard);
            X();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(View view) {
        this.G = !this.G;
        EventTrackSafetyUtils.with(getContext()).pageElSn(5532540).click().track();
        aa();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Integer o(JsonObject jsonObject) {
        return Integer.valueOf(com.xunmeng.pinduoduo.social.common.util.c.g(this.C, "deduct_type"));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        JSONObject jSONObject;
        if (message0 == null) {
            return;
        }
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("moments_comment_selected_postcard", str)) {
            JSONObject jSONObject2 = message0.payload;
            if (jSONObject2 != null) {
                Y(jSONObject2.optString("comment_selected_goods"));
            }
        } else if ((com.xunmeng.pinduoduo.aop_defensor.l.R("moments_goods_selected_postcard", str) || com.xunmeng.pinduoduo.aop_defensor.l.R("MOMENTS_SELECT_GOODS_FROM_H5", str)) && (jSONObject = message0.payload) != null) {
            Z(jSONObject.optString("selected_goods_list"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean p(JsonObject jsonObject) {
        return Boolean.valueOf(com.xunmeng.pinduoduo.social.common.util.c.i(this.C, "availability"));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        momentsCommentGoodsViewModel.h(this.J);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        momentsCommentGoodsViewModel.f(this.B);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        EventTrackSafetyUtils.with(getContext()).pageElSn(5532541).click().track();
        X();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(MutableLiveData mutableLiveData) {
        mutableLiveData.observe(getViewLifecycleOwner(), new Observer(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ab

            /* renamed from: a  reason: collision with root package name */
            private final MomentsCommentGoodsFragment f23258a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f23258a.k((CommentPostcard) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23258a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void h(int i, TextView textView) {
        super.h(i, textView);
        this.tabId = i;
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664728).click().track();
        aj(i);
    }

    @Override // com.xunmeng.pinduoduo.fragment.PDDTabFragment, com.xunmeng.pinduoduo.widget.TextTabBar.b
    public void i(int i, TextView textView) {
        super.i(i, textView);
        this.tabId = i;
        EventTrackSafetyUtils.with(getContext()).pageElSn(3664728).append("tab_id", i).click().track();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0640, viewGroup, false);
        V(this.rootView);
        ai();
        W();
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        finish();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.overridePendingTransition(0, R.anim.pdd_res_0x7f010068);
        }
        return super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (view.getId() == R.id.pdd_res_0x7f090dbf) {
            finish();
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.overridePendingTransition(0, R.anim.pdd_res_0x7f010068);
            }
        } else if (view.getId() == R.id.pdd_res_0x7f0908cf) {
            com.xunmeng.pinduoduo.timeline.b.ar.f(view.getContext(), this.S, this.B, this.J);
            EventTrackSafetyUtils.with(getContext()).pageElSn(3664726).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        if (bundle != null) {
            List<Fragment> fragments = getChildFragmentManager().getFragments();
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(fragments);
            while (V.hasNext()) {
                beginTransaction.remove((Fragment) V.next());
            }
            beginTransaction.commitNow();
        }
        registerEvent("moments_comment_selected_postcard", "moments_goods_selected_postcard", "MOMENTS_SELECT_GOODS_FROM_H5");
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            try {
                String props = forwardProps.getProps();
                this.S = JSONFormatUtils.a(props, "list", new TypeToken<List<CommentPostcard>>() { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentGoodsFragment.1
                }.getType());
                JSONObject jSONObject = new JSONObject(props);
                this.z = jSONObject.optBoolean("is_from_chat", false);
                this.A = jSONObject.optBoolean("is_group", false);
                this.B = jSONObject.optInt("sceneType", 0);
                this.D = jSONObject.optBoolean("can_show_mall", true);
                this.E = jSONObject.optBoolean("is_from_group_question", false);
                this.C = (JsonObject) JSONFormatUtils.fromJson(jSONObject.optString("red_envelope"), JsonObject.class);
                this.G = jSONObject.optBoolean("multi_select", false);
                this.F = jSONObject.optBoolean("show_multi_select", false);
                this.H = jSONObject.optInt("max_select_num", 10);
                this.I = jSONObject.optInt("min_select_num", 1);
                this.J = jSONObject.optString("chat_group_id", com.pushsdk.a.d);
                this.K = jSONObject.optInt("group_tag", 0);
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
        }
        String configuration = Configuration.getInstance().getConfiguration("timeline.rec_tag_group_tag_list", "[5,6,7]");
        PLog.logI("PDDFragment", "recommendTagGroupTabListStr: " + configuration, "0");
        if (JSONFormatUtils.fromJson2List(configuration, Integer.class).contains(Integer.valueOf(this.K))) {
            this.P = true;
        }
        if (this.E) {
            this.D = false;
        }
        MomentsCommentGoodsViewModel a2 = MomentsCommentGoodsViewModel.a(getContext());
        this.T = a2;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(a2).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.w
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.t((MomentsCommentGoodsViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.x
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.s((MomentsCommentGoodsViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.goods_selection.ag
            private final MomentsCommentGoodsFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.r((MomentsCommentGoodsViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PLog.logD(com.pushsdk.a.d, "\u0005\u00075cz", "0");
        bundle.putBoolean("KEY_MULTI_SELECT", this.G);
        bundle.putInt("KEY_INDEX", this.tabId);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.G = bundle.getBoolean("KEY_MULTI_SELECT", false);
            aa();
            int i = bundle.getInt("KEY_INDEX", 0);
            this.tabId = i;
            this.u.setSelected(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean q(View view) {
        ah();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(MomentsCommentGoodsViewModel momentsCommentGoodsViewModel) {
        this.U = momentsCommentGoodsViewModel.k();
    }

    public List<CommentPostcard> b() {
        return this.S;
    }

    public int c() {
        return this.B;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
    }
}
