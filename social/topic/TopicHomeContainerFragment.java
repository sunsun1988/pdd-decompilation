package com.xunmeng.pinduoduo.social.topic;

import android.animation.ObjectAnimator;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.pisces.Pisces;
import com.xunmeng.pinduoduo.pisces.config.DragBottomConfig;
import com.xunmeng.pinduoduo.pisces.config.MultiSelectConfig;
import com.xunmeng.pinduoduo.pisces.entity.Selection;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.common.util.y;
import com.xunmeng.pinduoduo.social.common.view.FlexiblePxqIconView;
import com.xunmeng.pinduoduo.social.common.vo.Status;
import com.xunmeng.pinduoduo.social.topic.a.aa;
import com.xunmeng.pinduoduo.social.topic.b.ai;
import com.xunmeng.pinduoduo.social.topic.base.TopicTabChildFragment;
import com.xunmeng.pinduoduo.social.topic.base.TopicTabFragment;
import com.xunmeng.pinduoduo.social.topic.component.TopicHomeComponentFragment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicResponse;
import com.xunmeng.pinduoduo.social.topic.viewmodel.TopicHomeContainerViewModel;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ISocialKeyboardWindowService;
import com.xunmeng.pinduoduo.timeline.view.bn;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicHomeContainerFragment extends TopicTabFragment implements TabLayout.b, ITrack {
    private TextView A;
    private TextView B;
    private View C;
    private FlexiblePxqIconView D;
    private int E;
    private String F;
    private boolean G;
    private String H;
    private String I;
    private String J;
    private String K;
    private View L;
    private TopicInfo M;
    private TopicHomeContainerViewModel N;
    private ImpressionTracker O;
    private View P;
    private View Q;
    private View R;
    private String S;
    private boolean T;
    private String W;
    private String X;
    @EventTrackInfo(key = "page_sn", value = "112559")
    private String pageSn;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String socFrom;
    @EventTrackInfo(key = "tab_id")
    private String tabId;
    private TabLayout z;
    @EventTrackInfo(key = "pxq")
    private final int pxq = 1;
    private boolean U = false;
    private boolean V = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.TopicHomeContainerFragment$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.amui.cache.l<String> {
        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void e(TopicInfo.TopicTab topicTab) {
            topicTab.setRound(false);
            topicTab.setIconNotice(null);
        }

        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        /* renamed from: d */
        public void a(String str) {
            TopicInfo topicInfo = (TopicInfo) JSONFormatUtils.fromJson(str, TopicInfo.class);
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007531\u0005\u0007%s\u0005\u0007%s", "0", topicInfo, TopicHomeContainerFragment.this.tabId);
            if (topicInfo != null && !topicInfo.getTopicTabList().isEmpty()) {
                TopicHomeContainerFragment.this.hideLoading();
                TopicResponse topicResponse = new TopicResponse();
                topicResponse.setTopicInfo(topicInfo);
                topicResponse.setTabId(TopicHomeContainerFragment.this.tabId);
                if (!TopicHomeContainerFragment.this.T) {
                    a.b.h(topicInfo.getTopicTabList()).l(r.b);
                    TopicHomeContainerFragment.this.ah(topicResponse, true);
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        public void b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(TopicResponse topicResponse, String str, com.xunmeng.pinduoduo.amui.cache.a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754Q\u0005\u0007%s\u0005\u0007%s", "0", topicResponse.toString(), str);
        if (topicResponse.getTopicInfo() != null && !topicResponse.getTopicInfo().getTopicTabList().isEmpty()) {
            aVar.e(ai.d(), JSONFormatUtils.toJson(topicResponse.getTopicInfo()));
        }
        aVar.e(ai.c(str), JSONFormatUtils.toJson(topicResponse));
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabReselected(TabLayout.d dVar) {
        ar(dVar, true);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabUnselected(TabLayout.d dVar) {
        ar(dVar, false);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.topic.TopicHomeContainerFragment$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22324a;

        static {
            int[] iArr = new int[Status.values().length];
            f22324a = iArr;
            try {
                iArr[Status.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22324a[Status.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void Y(final Message0 message0) {
        String optString = message0.payload.optString("topic_id");
        String optString2 = message0.payload.optString("post_sn");
        if (this.y != null && !TextUtils.isEmpty(optString2)) {
            com.xunmeng.pinduoduo.social.common.h.d.e(message0.payload.optInt("post_type"), message0.payload.optString("out_id"));
            PLog.logI("TopicHomeContainerFragment", "handle refresh after publish , post sn is " + optString2 + " topic id is " + optString, "0");
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(optString).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.a

                /* renamed from: a  reason: collision with root package name */
                private final TopicHomeContainerFragment f22325a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f22325a.w((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22325a = this;
                }
            }).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, message0) { // from class: com.xunmeng.pinduoduo.social.topic.b
                private final TopicHomeContainerFragment b;
                private final Message0 c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.s(this.c, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = message0;
                }
            });
        }
    }

    private void ab(TopicInfo.TopicTab topicTab) {
        if (this.M != null && this.x != null) {
            List<TopicInfo.TopicTab> topicTabList = this.M.getTopicTabList();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(topicTabList); i++) {
                TopicInfo.TopicTab topicTab2 = (TopicInfo.TopicTab) com.xunmeng.pinduoduo.aop_defensor.l.y(topicTabList, i);
                if (topicTab2 != null && TextUtils.equals(topicTab2.getTabId(), topicTab.getTabId())) {
                    if (i != this.x.getCurrentItem()) {
                        topicTab2.setRound(topicTab.isRound());
                        topicTab2.setIconNotice(topicTab.getIconNotice());
                        ac(i, topicTab2);
                        return;
                    }
                    return;
                }
            }
        }
    }

    private void ac(int i, TopicInfo.TopicTab topicTab) {
        View f;
        RoundedImageView roundedImageView;
        if (this.z == null) {
            return;
        }
        PLog.logI("TopicHomeContainerFragment", "to set round image view is " + topicTab, "0");
        TabLayout.d tabAt = this.z.getTabAt(i);
        if (tabAt != null && (f = tabAt.f()) != null && (roundedImageView = (RoundedImageView) f.findViewById(R.id.pdd_res_0x7f090c2e)) != null) {
            al(roundedImageView, topicTab);
        }
    }

    private void ae() {
        TopicHomeContainerViewModel topicHomeContainerViewModel = this.N;
        if (topicHomeContainerViewModel != null) {
            topicHomeContainerViewModel.b(this.J, this.H, this.I, this.K, this.tabId, this.F, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.social.topic.d.l.b().f22570a).j(com.xunmeng.pinduoduo.t.a.u()), getArguments(), this.socFrom, this.S);
        }
    }

    private void ag() {
        float f;
        int i;
        if (this.C != null) {
            boolean equals = TextUtils.equals("friend_zone", this.tabId);
            this.U = equals;
            this.C.setClickable(!equals);
            View view = this.C;
            if (this.U) {
                f = 0.0f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
            View view2 = this.C;
            if (com.xunmeng.pinduoduo.social.topic.b.b.g()) {
                i = 8;
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ah(TopicResponse topicResponse, boolean z) {
        if (this.V) {
            if (!z) {
                aa(topicResponse);
                return;
            }
            return;
        }
        this.V = true;
        TopicInfo topicInfo = topicResponse.getTopicInfo();
        if (topicInfo == null) {
            showErrorStateView(-1);
            return;
        }
        this.M = topicInfo;
        TextView textView = this.A;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, topicInfo.getTopicTitle());
        }
        TextView textView2 = this.B;
        if (textView2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, topicInfo.getTopicSubTitle());
        }
        if (topicInfo.getTopicTabList().isEmpty()) {
            return;
        }
        af();
        int b = b(topicInfo.getTopicTabList());
        PLog.logI(com.pushsdk.a.d, "\u0005\u000753S\u0005\u0007%s\u0005\u0007%s", "0", this.tabId, Integer.valueOf(b));
        if (this.y != null && (this.y instanceof aa)) {
            ((aa) this.y).h(topicInfo.getTopicTabList());
            this.y.notifyDataSetChanged();
        }
        if (this.z != null) {
            ak(topicInfo.getTopicTabList(), b);
            this.z.setVisibility(0);
        }
        if (this.x != null) {
            this.x.setCurrentItem(b);
            this.x.setVisibility(0);
        }
        View view = this.L;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
    }

    private void ak(List<TopicInfo.TopicTab> list, int i) {
        int dip2px;
        if (this.z != null && getContext() != null) {
            this.z.setIndicatorWidthWrapContent(false);
            this.z.setupWithViewPager(this.x, true);
            this.z.addOnTabSelectedListener(this);
            for (int i2 = 0; i2 < this.z.getTabCount(); i2++) {
                TabLayout.d tabAt = this.z.getTabAt(i2);
                if (tabAt != null) {
                    tabAt.d(Integer.valueOf(i2));
                    tabAt.h(R.layout.pdd_res_0x7f0c05c1);
                    View f = tabAt.f();
                    if (f != null) {
                        RoundedImageView roundedImageView = (RoundedImageView) f.findViewById(R.id.pdd_res_0x7f090c2e);
                        TextView textView = (TextView) f.findViewById(R.id.pdd_res_0x7f091bd2);
                        if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                            TopicInfo.TopicTab topicTab = (TopicInfo.TopicTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                            String topicName = topicTab.getTopicName();
                            if (!TextUtils.isEmpty(topicName) && textView != null) {
                                topicName.getClass();
                                if (com.xunmeng.pinduoduo.aop_defensor.l.m(topicName) > 5) {
                                    topicName = ac.b(topicName, "...", 8);
                                }
                                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, topicName);
                                topicTab.setTabWidth((int) textView.getPaint().measureText(topicName));
                            }
                            if (i2 == i) {
                                com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).load(topicTab.getIcon()).into(roundedImageView);
                                if (textView != null) {
                                    textView.setTextColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060253));
                                }
                                TabLayout tabLayout = this.z;
                                if (topicTab.getTabWidth() > 0) {
                                    dip2px = topicTab.getTabWidth();
                                } else {
                                    dip2px = ScreenUtil.dip2px(63.0f);
                                }
                                tabLayout.setSelectedTabIndicatorWidth(dip2px);
                            } else {
                                al(roundedImageView, topicTab);
                            }
                        }
                    }
                }
            }
        }
    }

    private void ap(String str) {
        if (this.x != null && this.y != null) {
            int l = ((aa) this.y).l(str);
            this.tabId = str;
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754l\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(l), str);
            this.x.setCurrentItem(l);
        }
    }

    public int b(List<TopicInfo.TopicTab> list) {
        if (TextUtils.isEmpty(this.tabId)) {
            return 0;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            if (TextUtils.equals(this.tabId, ((TopicInfo.TopicTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getTabId())) {
                return i;
            }
        }
        return 0;
    }

    public String c() {
        if (this.y == null) {
            return null;
        }
        return ((aa) this.y).k(this.E);
    }

    public String d(String str) {
        if (this.y == null) {
            return null;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u0007543\u0005\u0007%s", "0", str);
        return ((aa) this.y).m(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(TabLayout.d dVar, List list) {
        TopicInfo.TopicTab topicTab;
        RoundedImageView roundedImageView;
        int dip2px;
        int i = this.E;
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (topicTab = (TopicInfo.TopicTab) com.xunmeng.pinduoduo.aop_defensor.l.y(list, this.E)) != null) {
            String tabId = topicTab.getTabId();
            this.tabId = tabId;
            if (this.N != null && !TextUtils.isEmpty(tabId)) {
                this.N.g().setValue(this.tabId);
            }
            aq(this.tabId);
            int i2 = 1;
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754z\u0005\u0007%s", "0", this.tabId);
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(getContext()).append("tab_id", this.tabId).append("pxq", 1);
            if (topicTab.showChangeIcon()) {
                i2 = 2;
            }
            append.append("is_icon", i2).pageElSn(6684607).click().track();
            TabLayout tabLayout = this.z;
            if (tabLayout != null) {
                if (topicTab.getTabWidth() > 0) {
                    dip2px = topicTab.getTabWidth();
                } else {
                    dip2px = ScreenUtil.dip2px(63.0f);
                }
                tabLayout.setSelectedTabIndicatorWidth(dip2px);
            }
            if (topicTab.showChangeIcon()) {
                View f = dVar.f();
                topicTab.setIconNotice(null);
                if (f != null && (roundedImageView = (RoundedImageView) f.findViewById(R.id.pdd_res_0x7f090c2e)) != null) {
                    if (roundedImageView.isOval()) {
                        roundedImageView.setOval(false);
                        roundedImageView.setBorderWidth(0.0f);
                    }
                    com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).load(topicTab.getIcon()).into(roundedImageView);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        TopicInfo.TopicTab topicTab;
        TopicInfo topicInfo = this.M;
        if (topicInfo != null && !topicInfo.getTopicTabList().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (b >= 0 && b < com.xunmeng.pinduoduo.aop_defensor.l.u(this.M.getTopicTabList()) && (topicTab = (TopicInfo.TopicTab) com.xunmeng.pinduoduo.aop_defensor.l.y(this.M.getTopicTabList(), b)) != null) {
                    arrayList.add(new com.xunmeng.pinduoduo.social.topic.entity.track.c(topicTab));
                }
            }
            return arrayList;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(com.xunmeng.pinduoduo.amui.cache.a aVar) {
        if (aVar == null) {
            return;
        }
        aVar.h(ai.d(), new AnonymousClass1());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(com.xunmeng.pinduoduo.social.common.vo.b bVar) {
        if (bVar != null) {
            TopicResponse topicResponse = (TopicResponse) bVar.c;
            dismissErrorStateView();
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass2.f22324a, bVar.f22251a.ordinal());
            if (b != 1) {
                if (b == 2) {
                    hideLoading();
                    showErrorStateView(-1);
                    return;
                }
                return;
            }
            hideLoading();
            if (topicResponse == null) {
                showErrorStateView(-1);
                return;
            }
            com.xunmeng.pinduoduo.social.common.h.d.i(topicResponse.getTopicAuditInfoList());
            com.xunmeng.pinduoduo.social.topic.e.g.a().g(getContext(), topicResponse, this.J);
            this.T = true;
            ah(topicResponse, false);
            a(this.tabId, topicResponse);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(Message0 message0, String str) {
        TopicTabChildFragment n;
        if (!TextUtils.equals(str, this.tabId)) {
            str = "99999";
        }
        if ((this.y instanceof aa) && (n = ((aa) this.y).n(str)) != null) {
            ap(str);
            if (n instanceof TopicHomeComponentFragment) {
                ((TopicHomeComponentFragment) n).j(message0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void showErrorStateView(int i) {
        TopicInfo topicInfo = this.M;
        if (topicInfo != null && !topicInfo.getTopicTabList().isEmpty()) {
            ActivityToastUtil.showActivityToast(getActivity(), ImString.get(R.string.app_social_topic_network_error));
        } else {
            super.showErrorStateView(i);
        }
    }

    private void Z(View view) {
        int l;
        this.P = view.findViewById(R.id.pdd_res_0x7f09075e);
        this.Q = view.findViewById(R.id.pdd_res_0x7f090bda);
        this.R = view.findViewById(R.id.pdd_res_0x7f090bd4);
        this.C = view.findViewById(R.id.pdd_res_0x7f0906df);
        this.D = (FlexiblePxqIconView) view.findViewById(R.id.pdd_res_0x7f090a6b);
        this.z = (TabLayout) view.findViewById(R.id.pdd_res_0x7f09168b);
        this.L = view.findViewById(R.id.pdd_res_0x7f090789);
        this.x = (ViewPager) view.findViewById(R.id.pdd_res_0x7f091e5e);
        this.x.addOnPageChangeListener(this);
        if (this.z != null) {
            this.O = new ImpressionTracker(new com.xunmeng.pinduoduo.social.topic.g.a(getContext(), this.z, this));
        }
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091662);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090dd7);
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).h(j.f22611a).h(k.f22612a).j(false));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.findViewById(R.id.pdd_res_0x7f09011d).getLayoutParams();
        if (com.xunmeng.pinduoduo.basekit.c.e.c(getActivity())) {
            l = 0;
        } else {
            l = BarUtils.l(getActivity());
        }
        int dip2px = ScreenUtil.dip2px(51.0f);
        if (g) {
            dip2px += l;
        }
        marginLayoutParams.topMargin = dip2px;
        if (findViewById != null && this.P != null) {
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.l

                /* renamed from: a  reason: collision with root package name */
                private final TopicHomeContainerFragment f22613a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22613a.q(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22613a = this;
                }
            });
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) findViewById.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) linearLayout.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.P.getLayoutParams();
            if (g) {
                layoutParams.topMargin = l;
                layoutParams2.topMargin = l;
                layoutParams3.topMargin = l;
                if (com.xunmeng.pinduoduo.social.common.util.f.b(getActivity())) {
                    com.xunmeng.pinduoduo.social.common.util.f.a(getActivity(), true);
                } else {
                    BarUtils.n(getActivity().getWindow(), Integer.MIN_VALUE);
                }
            } else {
                layoutParams.topMargin = 0;
                layoutParams2.topMargin = 0;
            }
        }
        this.A = (TextView) view.findViewById(R.id.tv_title);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
    }

    private void aa(TopicResponse topicResponse) {
        TopicInfo topicInfo = topicResponse.getTopicInfo();
        if (topicInfo != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(topicInfo.getTopicTabList());
            while (V.hasNext()) {
                TopicInfo.TopicTab topicTab = (TopicInfo.TopicTab) V.next();
                if (topicTab != null && topicTab.showChangeIcon()) {
                    ab(topicTab);
                }
            }
        }
    }

    private void ad() {
        if (com.xunmeng.pinduoduo.social.topic.b.b.g()) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(n.f22663a).h(o.f22664a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.p
            private final TopicHomeContainerFragment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.n((com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void af() {
        if (!com.xunmeng.pinduoduo.social.topic.b.b.f()) {
            return;
        }
        View view = this.P;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
        ag();
        EventTrackSafetyUtils.with(getContext()).pageElSn(6649624).impr().track();
    }

    private void ai() {
        if (getActivity() != null) {
            this.N = (TopicHomeContainerViewModel) ViewModelProviders.of(getActivity()).get(TopicHomeContainerViewModel.class);
        }
        aa aaVar = new aa(getChildFragmentManager(), this.x, getContext());
        aaVar.j(this.H, this.I, this.J, this.G, this.socFrom, this.W, this.X);
        aaVar.i(this.tabId);
        this.y = aaVar;
        if (this.x != null) {
            this.x.setAdapter(this.y);
        }
        View view = this.C;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.e

                /* renamed from: a  reason: collision with root package name */
                private final TopicHomeContainerFragment f22588a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22588a.k(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22588a = this;
                }
            });
        }
        if (this.D != null && getContext() != null) {
            this.D.getRender().aJ(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060252)).aI(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060253));
        }
        bn.a(this.C, -1, ScreenUtil.dip2px(26.0f), com.xunmeng.pinduoduo.aop_defensor.h.a("#47000000"), ScreenUtil.dip2px(6.0f), 0, ScreenUtil.dip2px(2.0f), ScreenUtil.dip2px(6.0f));
        aj();
        View view2 = this.P;
        if (view2 != null) {
            view2.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.topic.f
                private final TopicHomeContainerFragment b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view3) {
                    this.b.g(view3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view3) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view3);
                }
            });
        }
        AMNotification.get().broadcast("kPDDMomentsEnterTopicPageNotification", com.pushsdk.a.d);
    }

    private void aj() {
        int i;
        boolean d = y.d();
        View view = this.R;
        if (view != null && this.Q != null) {
            int i2 = 8;
            if (d) {
                i = 8;
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            View view2 = this.Q;
            if (d) {
                i2 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, i2);
        }
    }

    private void al(RoundedImageView roundedImageView, TopicInfo.TopicTab topicTab) {
        Context context = getContext();
        if (context != null) {
            String iconNotice = topicTab.getIconNotice();
            if (TextUtils.isEmpty(iconNotice)) {
                com.xunmeng.pinduoduo.social.common.util.e.a(context).load(topicTab.getIcon()).into(roundedImageView);
                return;
            }
            boolean isRound = topicTab.isRound();
            roundedImageView.setOval(isRound);
            if (isRound) {
                roundedImageView.setBorderWidth(com.xunmeng.pinduoduo.aop_defensor.p.d(Float.valueOf(ScreenUtil.dip2px(0.5f))));
                roundedImageView.setBorderColor(ContextCompat.getColor(context, R.color.pdd_res_0x7f060254));
            }
            com.xunmeng.pinduoduo.social.common.util.e.a(context).load(iconNotice).into(roundedImageView);
        }
    }

    private void am() {
        if (an()) {
            ((ISocialKeyboardWindowService) Router.build("app_route_social_keyboard_service").getGlobalService(ISocialKeyboardWindowService.class)).hide();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).f(g.b);
        }
    }

    private boolean an() {
        if (isAdded() && !com.xunmeng.pinduoduo.util.a.c(getContext())) {
            return true;
        }
        return false;
    }

    private void ao() {
        MultiSelectConfig multiSelectConfig = MultiSelectConfig.getInstance();
        multiSelectConfig.setMaxCount(6).setMinCount(1).setLessMinCountTipString(ImString.getString((int) R.string.app_social_topic_less_min_tip)).setOverMaxCountTipString(ImString.getString((int) R.string.app_social_topic_over_max_tip));
        DragBottomConfig dragBottomConfig = DragBottomConfig.getInstance();
        dragBottomConfig.setDraggable(true);
        dragBottomConfig.setMainTitle(ImString.getString((int) R.string.app_social_topic_main_title));
        Pisces.o().h(multiSelectConfig).j(dragBottomConfig).l(1).k(true).m(true).n(15000L).i(2).f(ImString.get(R.string.app_pisces_topic_complete)).c(Selection.BUSINESS_TOPIC).b("128").g(21).d(com.xunmeng.pinduoduo.social.topic.constant.a.n(c())).e(Configuration.getInstance().getConfiguration("timeline.topic_pisces_param", "_lego_data_model")).p(getContext(), 0);
        EventTrackSafetyUtils.with(getContext()).pageElSn(6649624).click().track();
        com.xunmeng.pinduoduo.social.topic.b.c.j(this.tabId);
    }

    private void aq(String str) {
        boolean equals;
        float f;
        if (!com.xunmeng.pinduoduo.social.topic.b.b.f() || this.C == null || (equals = TextUtils.equals("friend_zone", str)) == this.U) {
            return;
        }
        this.U = equals;
        View view = this.C;
        float[] fArr = new float[2];
        float f2 = 1.0f;
        if (equals) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        fArr[0] = f;
        if (equals) {
            f2 = 0.0f;
        }
        fArr[1] = f2;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, AnimationItem.TYPE_ALPHA, fArr);
        ofFloat.setDuration(200L);
        ofFloat.start();
        this.C.setClickable(!equals);
    }

    private void ar(TabLayout.d dVar, boolean z) {
        TextView textView;
        int i;
        View f = dVar.f();
        if (f != null && getContext() != null && (textView = (TextView) f.findViewById(R.id.pdd_res_0x7f091bd2)) != null) {
            Resources resources = getContext().getResources();
            if (z) {
                i = R.color.pdd_res_0x7f060253;
            } else {
                i = R.color.pdd_res_0x7f060245;
            }
            textView.setTextColor(resources.getColor(i));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: as */
    public String w(String str) {
        TopicInfo topicInfo;
        if (!TextUtils.isEmpty(str) && (topicInfo = this.M) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(topicInfo.getTopicTabList());
            while (V.hasNext()) {
                TopicInfo.TopicTab topicTab = (TopicInfo.TopicTab) V.next();
                if (TextUtils.equals(str, topicTab.getTopicId())) {
                    return topicTab.getTabId();
                }
            }
        }
        return null;
    }

    public void a(final String str, final TopicResponse topicResponse) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getContext()).h(q.f22665a).h(c.f22414a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(topicResponse, str) { // from class: com.xunmeng.pinduoduo.social.topic.d
            private final TopicResponse b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                TopicHomeContainerFragment.l(this.b, this.c, (com.xunmeng.pinduoduo.amui.cache.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = topicResponse;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        boolean d = y.d();
        RouterService.getInstance().builder(getContext(), com.xunmeng.pinduoduo.aop_defensor.r.a("pxq_public_topic_user.html").buildUpon().appendQueryParameter("activity_style_", String.valueOf(2)).appendQueryParameter("show_yellow_banner", String.valueOf(d)).build().toString()).t(EventTrackSafetyUtils.with(getContext()).pageElSn(6834951).click().track()).r();
        if (d) {
            com.xunmeng.pinduoduo.social.common.h.d.h();
            y.c(false);
            aj();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c05a5, viewGroup, false);
        Z(this.rootView);
        ai();
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        TopicHomeContainerViewModel topicHomeContainerViewModel = this.N;
        if (topicHomeContainerViewModel != null) {
            topicHomeContainerViewModel.d().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.m

                /* renamed from: a  reason: collision with root package name */
                private final TopicHomeContainerFragment f22614a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f22614a.p((com.xunmeng.pinduoduo.social.common.vo.b) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22614a = this;
                }
            });
            showLoading(com.pushsdk.a.d, new String[0]);
            ad();
            ae();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        ImpressionTracker impressionTracker = this.O;
        if (impressionTracker != null) {
            if (z) {
                impressionTracker.startTracking();
            } else {
                impressionTracker.stopTracking();
            }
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
        registerEvent("tab_route_from_text", "SOCIAL_TOPIC_RISK_WAINING", "PDDTopicRefreshOnLaunchPageFromH5", "PDD_MOMENT_MY_INFO_CHANGE");
        Bundle arguments = getArguments();
        if (arguments != null && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null && forwardProps.getProps() != null) {
            String props = forwardProps.getProps();
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753m\u0005\u0007%s", "0", props);
            try {
                JSONObject jSONObject = new JSONObject(props);
                this.tabId = jSONObject.optString("tab_id");
                this.F = jSONObject.optString("topic_rec_trace_id");
                this.G = jSONObject.optBoolean("show_yellow_banner");
                this.H = jSONObject.optString("comment_sn");
                this.I = jSONObject.optString("main_comment_sn");
                this.J = jSONObject.optString("source_post_sn");
                this.K = jSONObject.optString("topic_entrance_scene");
                this.socFrom = jSONObject.optString("soc_from");
                this.S = jSONObject.optString("top_posts");
                this.W = jSONObject.optString("guide_like_avatar");
                this.X = jSONObject.optString("guide_like_action_text");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("tab_route_from_text", "SOCIAL_TOPIC_RISK_WAINING", "PDDTopicRefreshOnLaunchPageFromH5", "PDD_MOMENT_MY_INFO_CHANGE");
        com.xunmeng.pinduoduo.social.topic.d.l.b().f22570a = null;
        ImpressionTracker impressionTracker = this.O;
        if (impressionTracker != null) {
            impressionTracker.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        String str = message0.name;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PLog.logI("TopicHomeContainerFragment", "onReceive: message name is " + str, "0");
        if (TextUtils.equals(str, "tab_route_from_text")) {
            String optString = message0.payload.optString("tab_id");
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007532\u0005\u0007%s", "0", optString);
            ap(optString);
        } else if (TextUtils.equals(str, "SOCIAL_TOPIC_RISK_WAINING")) {
            aj();
        } else if (TextUtils.equals(str, "PDDTopicRefreshOnLaunchPageFromH5")) {
            Y(message0);
        } else if (TextUtils.equals(str, "PDD_MOMENT_MY_INFO_CHANGE")) {
            ag();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        super.onRetry();
        ae();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PLog.logD(com.pushsdk.a.d, "\u0005\u000753z", "0");
        bundle.putInt("KEY_INDEX", this.E);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(final TabLayout.d dVar, boolean z, boolean z2) {
        Object c = dVar.c();
        if (!(c instanceof Integer)) {
            return;
        }
        this.E = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) c);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.M).h(h.f22610a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, dVar) { // from class: com.xunmeng.pinduoduo.social.topic.i
            private final TopicHomeContainerFragment b;
            private final TabLayout.d c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.f(this.c, (List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = dVar;
            }
        });
        ar(dVar, true);
    }

    @Override // android.support.v4.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        if (bundle != null) {
            this.E = bundle.getInt("KEY_INDEX", 0);
            if (this.x != null) {
                this.x.setCurrentItem(this.E);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        TopicInfo.TopicTab topicTab;
        if (list.isEmpty()) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if ((trackable instanceof com.xunmeng.pinduoduo.social.topic.entity.track.c) && (topicTab = (TopicInfo.TopicTab) trackable.t) != null && !topicTab.isHasTrack()) {
                PLog.logI("TopicHomeContainerFragment", "trackTab: track tab is " + topicTab, "0");
                int i = 1;
                topicTab.setHasTrack(true);
                EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(getContext()).append("tab_id", topicTab.getTabId()).append("pxq", 1);
                if (topicTab.showChangeIcon()) {
                    i = 2;
                }
                append.append("is_icon", i).pageElSn(6684607).impr().track();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        ao();
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout.b
    public void onTabSelected(TabLayout.d dVar) {
        com.xunmeng.android_ui.tablayout.g.a(this, dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        am();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public String e() {
        return this.tabId;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
    }
}
