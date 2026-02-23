package com.xunmeng.pinduoduo.search.fragment;

import android.app.Activity;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProvider;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentTransaction;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.animation.Animation;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.android_ui.util.g;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryResponse;
import com.xunmeng.pinduoduo.app_search_common.hot.ShadeQueryEntity;
import com.xunmeng.pinduoduo.app_search_common.hot.a;
import com.xunmeng.pinduoduo.app_search_common.widgets.OverEffectNestScrollView;
import com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.image_search.api.services.ISearchImageAlmightService;
import com.xunmeng.pinduoduo.search.apm.SearchApmViewModel;
import com.xunmeng.pinduoduo.search.decoration.SearchDecoratedBoard;
import com.xunmeng.pinduoduo.search.rank.SuggestBackVisibleKeyBoardViewModel;
import com.xunmeng.pinduoduo.search.search_bar.InputSearchBarView;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.OptionsViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.SearchRequestParamsViewModel;
import com.xunmeng.pinduoduo.search.voice.VoiceComponent;
import com.xunmeng.pinduoduo.search.voice.VoiceTopLayout;
import com.xunmeng.pinduoduo.search.widgets.SearchSuggestionEditText;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.ui.widget.SuggestionEditText;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import com.xunmeng.pinduoduo.util.impr.ListIdProvider;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchInputFragment extends BaseSearchHistoryFragment implements g.a, a.InterfaceC0424a, com.xunmeng.pinduoduo.search.search_bar.j, VoiceComponent.b, KeyboardAwareLinearLayout.OnKeyboardChangedListener {
    public static com.android.efix.a b;
    private SearchSuggestFragment aA;
    private VoiceComponent aB;
    private com.xunmeng.android_ui.util.g aC;
    private View aD;
    private String aG;
    private String aH;
    private String aI;
    private com.xunmeng.pinduoduo.app_search_common.hot.a aK;
    private SearchRequestParamsViewModel aL;
    private ShadeQueryEntity aM;
    private String aN;
    private String aO;
    private String aP;
    private MainSearchViewModel aS;
    private LiveDataBus aT;
    private String aU;
    private boolean aX;
    private com.xunmeng.pinduoduo.search.j.a.a aZ;
    private InputSearchBarView ax;
    private com.xunmeng.pinduoduo.search.decoration.c ay;
    private com.xunmeng.pinduoduo.search.h.b az;
    private com.xunmeng.pinduoduo.search.rank.f ba;
    private SuggestBackVisibleKeyBoardViewModel bb;
    private Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> bd;
    private com.xunmeng.pinduoduo.search.l.a be;
    OptionsViewModel c;
    @EventTrackInfo(key = Consts.PAGE_SOURCE)
    private String source;
    @EventTrackInfo(key = "page_sn", value = "31592")
    private final String pageSn = "31592";
    @EventTrackInfo(key = "page_name", value = "search_active")
    private final String pageName = "search_active";
    @EventTrackInfo(key = "search_type")
    private String searchType = "goods";
    private boolean aE = false;
    private com.xunmeng.pinduoduo.search.voice.n aF = new com.xunmeng.pinduoduo.search.voice.n();
    private com.xunmeng.pinduoduo.search.i.h aJ = new com.xunmeng.pinduoduo.search.i.h();
    private boolean aQ = false;
    private ListIdProvider aR = new LetterNumberListIdProvider();
    private boolean aV = false;
    private boolean aW = false;
    private final com.xunmeng.pinduoduo.search.r.ab aY = new com.xunmeng.pinduoduo.search.r.ab();
    private Observer<String> bc = new Observer<String>() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20181a;

        @Override // android.arch.lifecycle.Observer
        /* renamed from: c */
        public void onChanged(String str) {
            if (com.android.efix.d.c(new Object[]{str}, this, f20181a, false, 11265).f1422a || !com.xunmeng.pinduoduo.util.x.c(SearchInputFragment.this)) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Km", "0");
            if (SearchInputFragment.this.az != null) {
                SearchInputFragment.this.az.l();
            }
            if (SearchInputFragment.this.ba != null) {
                SearchInputFragment.this.ba.e();
            }
        }
    };
    private Observer<String> bf = null;
    private List<String> bg = new ArrayList();
    private com.xunmeng.pinduoduo.search.i.b bh = new com.xunmeng.pinduoduo.search.i.b(this) { // from class: com.xunmeng.pinduoduo.search.fragment.t
        private final SearchInputFragment b;

        @Override // com.xunmeng.pinduoduo.search.i.b
        public void a(int i, HotQueryEntity hotQueryEntity, JsonElement jsonElement) {
            this.b.ac(i, hotQueryEntity, jsonElement);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };
    private com.xunmeng.pinduoduo.app_search_common.g.k bi = new com.xunmeng.pinduoduo.app_search_common.g.k() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.5

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20185a;

        @Override // com.xunmeng.pinduoduo.app_search_common.g.k
        public void b(CharSequence charSequence, int i, int i2, int i3) {
            int i4 = 0;
            if (com.android.efix.d.c(new Object[]{charSequence, new Integer(i), new Integer(i2), new Integer(i3)}, this, f20185a, false, 11283).f1422a) {
                return;
            }
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            if (SearchInputFragment.this.ax != null) {
                InputSearchBarView inputSearchBarView = SearchInputFragment.this.ax;
                if (!isEmpty) {
                    i4 = 8;
                }
                inputSearchBarView.setCameraIconVisibility(i4);
            }
            SearchInputFragment.this.bx(!isEmpty);
        }
    };
    private TextWatcher bj = new TextWatcher() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.6

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20186a;
        private String c = com.pushsdk.a.d;

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            if (com.android.efix.d.c(new Object[]{charSequence, new Integer(i), new Integer(i2), new Integer(i3)}, this, f20186a, false, 11284).f1422a) {
                return;
            }
            this.c = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }
    };
    private TagCloudLayout.TagItemClickListener bk = new TagCloudLayout.TagItemClickListener(this) { // from class: com.xunmeng.pinduoduo.search.fragment.u

        /* renamed from: a  reason: collision with root package name */
        private final SearchInputFragment f20252a;

        @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
        public void onItemClick(int i) {
            this.f20252a.W(i);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f20252a = this;
        }
    };

    public static boolean P(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, b, true, 11503);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("index", str) || com.xunmeng.pinduoduo.aop_defensor.l.R("search", str) || TextUtils.isEmpty(str);
    }

    private void bA() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11483).f1422a) {
            return;
        }
        bB(com.xunmeng.pinduoduo.app_search_common.g.g.U);
    }

    private void bB(int i) {
        InputSearchBarView inputSearchBarView;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, b, false, 11484).f1422a || (inputSearchBarView = this.ax) == null) {
            return;
        }
        inputSearchBarView.setRightPadding(i);
    }

    private void bC() {
        MainSearchViewModel mainSearchViewModel;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 11489).f1422a && (mainSearchViewModel = this.aS) != null) {
            int i = R.string.app_search_common_search_content_can_not_empty;
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall", mainSearchViewModel.u().getValue())) {
                i = R.string.app_search_mall_search_word_can_not_empty;
            }
            ToastUtil.showToast(this.l, ImString.get(i));
        }
    }

    private void bD(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 11495).f1422a || this.j == null) {
            return;
        }
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        if (bVar != null && bVar.i()) {
            this.j.add(str, str, 2);
        } else {
            this.j.add(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bE(ShadeQueryEntity shadeQueryEntity, boolean z) {
        if (com.android.efix.d.c(new Object[]{shadeQueryEntity, new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11497).f1422a) {
            return;
        }
        if (shadeQueryEntity != null && !TextUtils.isEmpty(shadeQueryEntity.getQuery()) && (z || TextUtils.isEmpty(this.aO) || com.xunmeng.pinduoduo.aop_defensor.l.R(ImString.getString((int) R.string.app_search_et_input_hint), this.aN))) {
            this.aO = shadeQueryEntity.getQuery();
        }
        bz();
    }

    private void bF() {
        VoiceComponent voiceComponent;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11509).f1422a || (voiceComponent = this.aB) == null) {
            return;
        }
        voiceComponent.setVoiceBtnTextNormal(this.aG);
        this.aB.setVoiceBtnTextPress(this.aH);
        this.aB.setVoiceBtnTextPressCancel(this.aI);
        this.aB.setVoiceConfig(this.aF);
        this.aB.setVoiceBtnDownListener(new VoiceComponent.a() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20187a;

            @Override // com.xunmeng.pinduoduo.search.voice.VoiceComponent.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f20187a, false, 11287).f1422a) {
                    return;
                }
                SearchInputFragment.this.bt();
            }

            @Override // com.xunmeng.pinduoduo.search.voice.VoiceComponent.a
            public void d(boolean z) {
            }
        });
        if (!J()) {
            this.aB.setVisibility(0);
            this.aB.d(true);
            ThreadPool.getInstance().uiTaskWithView(this.aB, ThreadBiz.Search, "SearchInputFragment#showVoiceComponent", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ab

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20212a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20212a.T();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20212a = this;
                }
            });
            return;
        }
        this.aB.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bl(Activity activity) {
        if (com.android.efix.d.c(new Object[]{activity}, this, b, false, 11364).f1422a) {
            return;
        }
        com.xunmeng.android_ui.util.g gVar = new com.xunmeng.android_ui.util.g(activity);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.android_ui.util.KeyboardMonitor");
        this.aC = gVar;
        gVar.c();
        this.aC.f2281a = this;
    }

    private void bm() {
        FragmentActivity activity;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11368).f1422a || (activity = getActivity()) == null || !com.xunmeng.pinduoduo.search.s.u.O()) {
            return;
        }
        if (this.be == null) {
            this.be = new com.xunmeng.pinduoduo.search.l.a(activity, ThreadBiz.Search, "Search.SIF#initIdleTask");
        } else {
            ThreadPool.getInstance().removeMainIdleHandler(this.be);
        }
        ThreadPool.getInstance().addMainIdleHandler(this.be);
    }

    private void bn(final Activity activity) {
        VoiceComponent voiceComponent;
        if (com.android.efix.d.c(new Object[]{activity}, this, b, false, 11373).f1422a) {
            return;
        }
        if (!this.c.d()) {
            VoiceComponent voiceComponent2 = this.aB;
            if (voiceComponent2 != null) {
                voiceComponent2.setVisibility(8);
            }
        } else if ((Build.VERSION.SDK_INT >= 24 && activity.isInMultiWindowMode()) || com.xunmeng.pinduoduo.basekit.c.e.c(activity)) {
            if (!this.aX && (voiceComponent = this.aB) != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) voiceComponent.getLayoutParams();
                layoutParams.bottomMargin = 0;
                this.aB.setKeyboardHeight(0);
                layoutParams.gravity = 80;
                this.aB.setLayoutParams(layoutParams);
                bF();
            }
            this.aX = true;
        } else {
            if (this.aX) {
                com.xunmeng.android_ui.util.g gVar = this.aC;
                if (gVar != null) {
                    gVar.dismiss();
                }
                if (this.ax != null) {
                    com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.ax.getEtInput());
                }
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Search, "Search#updateMultiWindow", new Runnable() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f20182a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f20182a, false, 11271).f1422a) {
                            return;
                        }
                        SearchInputFragment.this.bl(activity);
                    }
                }, 200L);
                VoiceComponent voiceComponent3 = this.aB;
                if (voiceComponent3 != null) {
                    voiceComponent3.setVisibility(8);
                }
            }
            this.aX = false;
        }
    }

    private boolean bo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11391);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (com.xunmeng.pinduoduo.aop_defensor.l.R("index", this.source) || com.xunmeng.pinduoduo.aop_defensor.l.R("search", this.source)) && !com.xunmeng.pinduoduo.app_search_common.g.s.a() && com.xunmeng.pinduoduo.search.s.u.s();
    }

    private void bp() {
        View view;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11395).f1422a || !com.xunmeng.pinduoduo.aop_defensor.l.R("10001", this.source) || (view = this.f7817a) == null) {
            return;
        }
        if (this.aZ == null) {
            this.aZ = new com.xunmeng.pinduoduo.search.j.a.a(this);
        }
        this.aZ.a(view);
    }

    private void bq() {
        InputSearchBarView inputSearchBarView;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 11415).f1422a && (inputSearchBarView = this.ax) != null && !J()) {
            com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), inputSearchBarView.getEtInput());
            this.aY.d();
        }
    }

    private int br() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11417);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.app_search_common.g.s.a()) {
            return R.layout.pdd_res_0x7f0c047c;
        }
        return R.layout.pdd_res_0x7f0c0486;
    }

    private void bs() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11426).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, Consts.PAGE_SOURCE, this.source);
        MainSearchViewModel mainSearchViewModel = this.aS;
        if (mainSearchViewModel != null && !TextUtils.isEmpty(mainSearchViewModel.y())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "extra_params", this.aS.y());
        }
        this.aJ.b.postValue(true);
        this.aK.b(new a.InterfaceC0424a() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20183a;

            @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
            public void onLoadingComplete(HotQueryResponse hotQueryResponse) {
                if (com.android.efix.d.c(new Object[]{hotQueryResponse}, this, f20183a, false, 11277).f1422a) {
                    return;
                }
                ShadeQueryEntity shade = hotQueryResponse.getShade();
                if (!hotQueryResponse.getItems().isEmpty()) {
                    SearchInputFragment.this.aJ.d(hotQueryResponse.getTitle(), hotQueryResponse.getItems());
                    com.xunmeng.pinduoduo.search.entity.p C = SearchInputFragment.this.aS.C();
                    C.d(hotQueryResponse.getReqId());
                    if (shade != null) {
                        C.e(shade.getQ_search());
                    }
                }
                SearchInputFragment.this.aJ.b.postValue(false);
                SearchInputFragment.this.aM = hotQueryResponse.getShowingShade();
                SearchInputFragment.this.bE(shade, false);
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
            public void onLoadingFailed() {
                if (com.android.efix.d.c(new Object[0], this, f20183a, false, 11281).f1422a) {
                    return;
                }
                if (SearchInputFragment.this.aJ.f()) {
                    SearchInputFragment.this.aJ.d(com.pushsdk.a.d, null);
                }
                SearchInputFragment.this.aJ.b.postValue(false);
            }
        }, hashMap, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bt() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11429).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "source_id", "10030");
        MainSearchViewModel mainSearchViewModel = this.aS;
        if (mainSearchViewModel != null && !TextUtils.isEmpty(mainSearchViewModel.y())) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "extra_params", this.aS.y());
        }
        this.aK.a(new a.InterfaceC0424a(this) { // from class: com.xunmeng.pinduoduo.search.fragment.aj

            /* renamed from: a  reason: collision with root package name */
            private final SearchInputFragment f20218a;

            @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
            public void onLoadingComplete(HotQueryResponse hotQueryResponse) {
                this.f20218a.ae(hotQueryResponse);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20218a = this;
            }

            @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
            public void onLoadingFailed() {
                com.xunmeng.pinduoduo.app_search_common.hot.b.a(this);
            }
        }, hashMap);
    }

    private void bu() {
        InputSearchBarView inputSearchBarView;
        EditText etInput;
        final boolean z = false;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 11438).f1422a && this.aD != null) {
            if (RomOsUtil.d() && com.xunmeng.pinduoduo.search.s.u.t()) {
                z = true;
            }
            if (z && (inputSearchBarView = this.ax) != null && (etInput = inputSearchBarView.getEtInput()) != null) {
                etInput.clearFocus();
            }
            ThreadPool.getInstance().postDelayTaskWithView(this.aD, ThreadBiz.Search, "SearchInputFragment#onBecomeVisible", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.search.fragment.ak

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20219a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20219a.ad(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20219a = this;
                    this.b = z;
                }
            }, 100L);
        }
    }

    private void bv() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11460).f1422a) {
            return;
        }
        bx(false);
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView != null) {
            inputSearchBarView.setSearchContent(com.pushsdk.a.d);
        }
    }

    private void bw() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11472).f1422a || this.bd != null) {
            return;
        }
        this.bd = new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.z

            /* renamed from: a  reason: collision with root package name */
            private final SearchInputFragment f20257a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f20257a.V((List) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20257a = this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bx(boolean z) {
        VoiceComponent voiceComponent;
        Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer;
        boolean z2 = true;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11473).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kx\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (!isAdded()) {
            return;
        }
        FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
        if (z) {
            if (this.aA == null) {
                SearchSuggestFragment searchSuggestFragment = new SearchSuggestFragment();
                this.aA = searchSuggestFragment;
                InputSearchBarView inputSearchBarView = this.ax;
                if (inputSearchBarView != null) {
                    searchSuggestFragment.c((SuggestionEditText) inputSearchBarView.getEtInput());
                }
            }
            boolean K = com.xunmeng.pinduoduo.search.s.u.K();
            this.aA.g(this.aV);
            SearchSuggestFragment searchSuggestFragment2 = this.aA;
            com.xunmeng.pinduoduo.search.h.b bVar = this.az;
            searchSuggestFragment2.f((bVar == null || !bVar.i()) ? false : false);
            SearchSuggestFragment searchSuggestFragment3 = this.aA;
            boolean z3 = this.aE;
            com.xunmeng.android_ui.util.g gVar = this.aC;
            if (gVar != null) {
                i = gVar.b;
            }
            searchSuggestFragment3.h(z3, i);
            SearchSuggestFragment searchSuggestFragment4 = this.aA;
            if (searchSuggestFragment4 == null) {
                return;
            }
            if (searchSuggestFragment4.isVisible() && !K) {
                return;
            }
            if (!this.aA.isAdded()) {
                try {
                    beginTransaction.add(R.id.pdd_res_0x7f0915cf, this.aA, "search_suggest");
                    if (K) {
                        beginTransaction.hide(this.aA);
                    }
                    beginTransaction.commitNowAllowingStateLoss();
                    if (K) {
                        bw();
                        SearchSuggestFragment searchSuggestFragment5 = this.aA;
                        if (searchSuggestFragment5 != null && (observer = this.bd) != null) {
                            searchSuggestFragment5.a(observer);
                        }
                    }
                } catch (IllegalStateException e) {
                    PLog.e("Search.SearchInputFragment", e);
                }
            } else {
                if (!K) {
                    try {
                        beginTransaction.show(this.aA).commitNowAllowingStateLoss();
                    } catch (IllegalStateException e2) {
                        PLog.e("Search.SearchInputFragment", e2);
                    }
                }
                this.aA.d(K);
            }
            VoiceComponent voiceComponent2 = this.aB;
            if (voiceComponent2 != null) {
                voiceComponent2.setVisibility(8);
                return;
            }
            return;
        }
        SearchSuggestFragment searchSuggestFragment6 = this.aA;
        if (searchSuggestFragment6 != null && searchSuggestFragment6.isAdded()) {
            beginTransaction.hide(this.aA).commitNowAllowingStateLoss();
            if ((this.aE || this.aX) && this.c.d() && (voiceComponent = this.aB) != null) {
                voiceComponent.setVisibility(0);
            }
        }
    }

    private void by() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11478).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.voice.n nVar = (com.xunmeng.pinduoduo.search.voice.n) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("search.voice_info", com.pushsdk.a.d), com.xunmeng.pinduoduo.search.voice.n.class);
        if (nVar != null) {
            this.aF = nVar;
        } else {
            this.aF = new com.xunmeng.pinduoduo.search.voice.n();
        }
    }

    private void bz() {
        String str;
        boolean z = false;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11480).f1422a || this.ax == null) {
            return;
        }
        if (TextUtils.isEmpty(this.aN)) {
            this.aN = ImString.get(R.string.app_search_et_input_hint);
        }
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        if (bVar != null && bVar.i()) {
            z = true;
        }
        if (z) {
            MainSearchViewModel mainSearchViewModel = this.aS;
            if (mainSearchViewModel != null && !TextUtils.isEmpty(mainSearchViewModel.w().getValue())) {
                str = this.aS.w().getValue();
            } else {
                str = ImString.get(R.string.app_search_mall_search_bar_hint);
            }
        } else {
            if (TextUtils.isEmpty(this.aO)) {
                str = this.aN;
            } else {
                str = this.aO;
            }
            this.aN = str;
        }
        if (z) {
            bA();
        }
        this.ax.setHint(str);
    }

    public void H() {
        com.xunmeng.pinduoduo.search.h.b bVar;
        if (!com.android.efix.d.c(new Object[0], this, b, false, 11419).f1422a && (bVar = this.az) != null && !bVar.i()) {
            Q("mall");
            this.az.c();
            InputSearchBarView inputSearchBarView = this.ax;
            if (inputSearchBarView != null) {
                inputSearchBarView.setCameraIconVisibility(0);
            }
            this.ay.o(getResources());
            bz();
        }
    }

    public boolean I(boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11420);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        if (bVar != null && bVar.i()) {
            if (this.az.i() && this.c.e()) {
                if (!z) {
                    InputSearchBarView inputSearchBarView = this.ax;
                    if (inputSearchBarView != null) {
                        inputSearchBarView.setCameraIconVisibility(0);
                    }
                    this.az.d();
                    Q("goods");
                    VoiceComponent voiceComponent = this.aB;
                    if (voiceComponent != null) {
                        voiceComponent.e();
                    }
                    Fragment parentFragment = getParentFragment();
                    if ((parentFragment instanceof NewSearchFragment) && parentFragment.isVisible() && this.ax != null) {
                        com.xunmeng.pinduoduo.basekit.util.v.b(this.l, this.ax.getEtInput());
                    }
                    bz();
                    this.aY.f();
                }
                return false;
            } else if (this.az.d()) {
                Q("goods");
                InputSearchBarView inputSearchBarView2 = this.ax;
                if (inputSearchBarView2 != null) {
                    inputSearchBarView2.setCameraIconVisibility(0);
                }
                VoiceComponent voiceComponent2 = this.aB;
                if (voiceComponent2 != null) {
                    voiceComponent2.e();
                }
                bz();
                return !this.c.e();
            }
        }
        return false;
    }

    public boolean J() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11423);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        SearchSuggestFragment searchSuggestFragment = this.aA;
        return searchSuggestFragment != null && searchSuggestFragment.isVisible();
    }

    public void L() {
        InputSearchBarView inputSearchBarView;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11431).f1422a) {
            return;
        }
        if (this.j != null && !this.j.isRead()) {
            this.j.readFromCache();
        }
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps())) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(forwardProps.getProps());
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("search_view", forwardProps.getType())) {
                    String optString = a2.optString("search_key");
                    if (!com.xunmeng.pinduoduo.app_search_common.g.m.b(optString) && (inputSearchBarView = this.ax) != null) {
                        inputSearchBarView.getEtInput().setText(optString);
                    }
                }
                this.aG = a2.optString("audio_btn_title", ImString.getString((int) R.string.app_search_voice_btn_normal));
                this.aH = a2.optString("audio_btn_highlight_title", ImString.getString((int) R.string.app_search_voice_btn_pressed));
                this.aI = a2.optString("audio_btn_highlight_cancel_title", ImString.getString((int) R.string.app_search_voice_btn_cancel));
                MainSearchViewModel mainSearchViewModel = this.aS;
                if (mainSearchViewModel != null) {
                    this.aO = mainSearchViewModel.s();
                }
                String optString2 = a2.optString("hot_query_response");
                if (!TextUtils.isEmpty(optString2)) {
                    HotQueryResponse hotQueryResponse = (HotQueryResponse) JSONFormatUtils.fromJson(optString2, HotQueryResponse.class);
                    if (hotQueryResponse != null) {
                        ShadeQueryEntity showingShade = hotQueryResponse.getShowingShade();
                        this.aM = showingShade;
                        bE(showingShade, true);
                        this.aS.F(this.aM);
                        this.aS.C().d(hotQueryResponse.getReqId());
                        if (this.aM != null) {
                            this.aS.C().e(this.aM.getQ_search());
                        }
                        if (hotQueryResponse.getItems().isEmpty()) {
                            bs();
                        } else {
                            this.aJ.d(hotQueryResponse.getTitle(), hotQueryResponse.getItems());
                        }
                    } else {
                        bs();
                    }
                } else {
                    bs();
                }
                bE(this.aM, true);
            } catch (JSONException e) {
                PLog.e("Search.SearchInputFragment", e);
            }
        }
        com.xunmeng.pinduoduo.search.j.a.a aVar = this.aZ;
        if (aVar != null) {
            aVar.b(this.source);
        }
    }

    public void M(String str, int i, com.xunmeng.pinduoduo.search.entity.r rVar, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i), rVar, map}, this, b, false, 11491).f1422a) {
            return;
        }
        if (rVar == null) {
            rVar = com.xunmeng.pinduoduo.search.entity.r.e();
        }
        if (this.aS != null) {
            rVar.f(str).T(true).p(com.xunmeng.pinduoduo.app_search_common.b.d.a(i)).H(this.aS.u().getValue()).N(true).ae(map);
        }
        if (this.aJ.f()) {
            bs();
        }
        this.aT.a("search", com.xunmeng.pinduoduo.search.entity.r.class).setValue(rVar);
    }

    public SuggestionEditText O() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11493);
        if (c.f1422a) {
            return (SuggestionEditText) c.b;
        }
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView != null) {
            return (SuggestionEditText) inputSearchBarView.getEtInput();
        }
        return null;
    }

    public void Q(String str) {
        MainSearchViewModel mainSearchViewModel;
        if (com.android.efix.d.c(new Object[]{str}, this, b, false, 11505).f1422a || (mainSearchViewModel = this.aS) == null || com.xunmeng.pinduoduo.aop_defensor.l.R(str, mainSearchViewModel.u().getValue())) {
            return;
        }
        this.aS.v(str);
    }

    @Override // com.xunmeng.pinduoduo.search.search_bar.j
    public void R(String str) {
        MainSearchViewModel mainSearchViewModel;
        InputSearchBarView inputSearchBarView;
        if (!com.android.efix.d.c(new Object[]{str}, this, b, false, 11506).f1422a && (mainSearchViewModel = this.aS) != null && str != null) {
            mainSearchViewModel.v(str);
            VoiceComponent voiceComponent = this.aB;
            if (voiceComponent != null) {
                voiceComponent.setSearchType(SearchConstants.c(str));
            }
            Fragment parentFragment = getParentFragment();
            if (isVisible() && parentFragment != null && parentFragment.isVisible() && (inputSearchBarView = this.ax) != null) {
                EditText etInput = inputSearchBarView.getEtInput();
                if (etInput != null) {
                    etInput.requestFocus();
                }
                ThreadPool.getInstance().postDelayTaskWithView(this.aD, ThreadBiz.Search, "SearchInputFragment#onSearchTypeSwitch", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.aa

                    /* renamed from: a  reason: collision with root package name */
                    private final SearchInputFragment f20211a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20211a.U();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20211a = this;
                    }
                }, 200L);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.search.voice.VoiceComponent.b
    public void S(CharSequence charSequence, String str, JsonElement jsonElement) {
        if (!com.android.efix.d.c(new Object[]{charSequence, str, jsonElement}, this, b, false, 11514).f1422a && this.aS != null) {
            this.aT.a("search", com.xunmeng.pinduoduo.search.entity.r.class).setValue(com.xunmeng.pinduoduo.search.entity.r.e().f(charSequence.toString()).ag("voice_search_extra", jsonElement).T(true).p("rec_sort").H(this.aS.u().getValue()).Z(str).J("voice").N(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(IDialog iDialog, View view) {
        iDialog.p(false);
        if (this.ax != null) {
            com.xunmeng.pinduoduo.basekit.util.v.a(this.l, this.ax.getEtInput());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvBackExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11522);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (com.xunmeng.pinduoduo.search.s.u.L()) {
            return getPageContext();
        }
        return super.getEpvBackExtra();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public Map<String, String> getEpvLeaveExtra() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11524);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (com.xunmeng.pinduoduo.search.s.u.L()) {
            return getPageContext();
        }
        return super.getEpvLeaveExtra();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public ForwardProps getForwardProps() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11499);
        if (c.f1422a) {
            return (ForwardProps) c.b;
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment instanceof BaseFragment) {
            return ((BaseFragment) parentFragment).getForwardProps();
        }
        return super.getForwardProps();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean hasPageContext() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11517);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.search.s.u.L();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        InputSearchBarView inputSearchBarView;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 11369).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        if (bundle != null) {
            Fragment parentFragment = getParentFragment();
            if (parentFragment instanceof NewSearchFragment) {
                ((NewSearchFragment) parentFragment).g(this);
            }
            if (com.xunmeng.pinduoduo.search.s.o.e() && (inputSearchBarView = this.ax) != null) {
                inputSearchBarView.t(bundle.getInt("input_search_bar_left", 0), bundle.getInt("input_search_bar_right", 0));
            }
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.c = (OptionsViewModel) ViewModelProviders.of(activity).get(OptionsViewModel.class);
        }
        MainSearchViewModel mainSearchViewModel = this.aS;
        if (mainSearchViewModel != null) {
            mainSearchViewModel.u().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ae

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20215a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f20215a.aj((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20215a = this;
                }
            });
        }
        MainSearchViewModel mainSearchViewModel2 = this.aS;
        if (mainSearchViewModel2 != null) {
            mainSearchViewModel2.w().observe(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.af

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20216a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f20216a.ai((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20216a = this;
                }
            });
        }
        L();
        if (activity != null) {
            bn(activity);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, b, false, 11360).f1422a) {
            return;
        }
        super.onAttach(context);
        ViewModelProvider of = ViewModelProviders.of((FragmentActivity) context);
        this.aS = (MainSearchViewModel) of.get(MainSearchViewModel.class);
        this.aT = (LiveDataBus) of.get(LiveDataBus.class);
        this.aL = (SearchRequestParamsViewModel) of.get(SearchRequestParamsViewModel.class);
        this.source = ((MainSearchViewModel) of.get(MainSearchViewModel.class)).i();
        this.searchType = ((MainSearchViewModel) of.get(MainSearchViewModel.class)).u().getValue();
        this.aU = ((MainSearchViewModel) of.get(MainSearchViewModel.class)).k();
        if (bo()) {
            this.bb = (SuggestBackVisibleKeyBoardViewModel) of.get(SuggestBackVisibleKeyBoardViewModel.class);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.c = (OptionsViewModel) ViewModelProviders.of(activity).get(OptionsViewModel.class);
            ((SearchApmViewModel) ViewModelProviders.of(activity).get(SearchApmViewModel.class)).setFragmentAttachedTimeMills();
            bl(activity);
        }
        ISearchImageAlmightService iSearchImageAlmightService = (ISearchImageAlmightService) Router.build("ImageSearchAlmightService").getModuleService(ISearchImageAlmightService.class);
        if (iSearchImageAlmightService != null && iSearchImageAlmightService.getLocalFocusAb()) {
            iSearchImageAlmightService.preload();
        }
        if (bo()) {
            this.aJ.e(this, new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ad

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20214a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f20214a.ak((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20214a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11455);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.search.s.u.m() && J()) {
            bv();
            return true;
        }
        return I(true);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11435).f1422a) {
            return;
        }
        super.onBecomeVisible(z);
        if (z) {
            MainSearchViewModel mainSearchViewModel = this.aS;
            if (mainSearchViewModel != null) {
                mainSearchViewModel.L(UUID.randomUUID().toString());
            }
            if (this.aW) {
                this.aY.e();
                com.xunmeng.pinduoduo.search.rank.f fVar = this.ba;
                if (fVar != null) {
                    fVar.c(true);
                }
            }
            if (this.j != null) {
                this.j.notifyOnMainThread();
            }
            InputSearchBarView inputSearchBarView = this.ax;
            if (inputSearchBarView == null) {
                return;
            }
            inputSearchBarView.getEtInput().requestFocus();
            String str = this.aP;
            if (str != null) {
                this.ax.setSearchContent(str);
            } else {
                this.ax.s();
            }
            if (this.aQ) {
                this.aQ = false;
                s();
            }
            com.xunmeng.pinduoduo.search.h.b bVar = this.az;
            if (bVar != null) {
                bVar.f();
                this.az.g();
            }
            com.xunmeng.pinduoduo.search.decoration.b.b(getActivity(), true);
            bu();
            if (!J()) {
                this.aY.c();
            }
            SearchRequestParamsViewModel searchRequestParamsViewModel = this.aL;
            if (searchRequestParamsViewModel != null) {
                searchRequestParamsViewModel.f(null);
            }
        } else if (this.aA != null && com.xunmeng.pinduoduo.search.s.u.K()) {
            getChildFragmentManager().beginTransaction().hide(this.aA).commitNowAllowingStateLoss();
        }
        com.xunmeng.pinduoduo.search.rank.f fVar2 = this.ba;
        if (fVar2 != null) {
            fVar2.d(z);
        }
        com.xunmeng.pinduoduo.search.h.b bVar2 = this.az;
        if (bVar2 != null) {
            bVar2.a(z);
        }
        this.aP = null;
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout.OnKeyboardChangedListener
    @Deprecated
    public void onChanged(boolean z) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11465).f1422a && z) {
            EventTrackSafetyUtils.trackEvent(this.l, EventStat.Event.SEARCH_VIEW_ONCLICK, (Map<String, String>) null);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 11463).f1422a) {
            return;
        }
        final int id = view.getId();
        if (id == R.id.pdd_res_0x7f0908c3) {
            com.xunmeng.pinduoduo.app_search_common.g.d.b(getActivity(), this.source, com.xunmeng.pinduoduo.search.r.af.d(this, 294115));
        } else if (id != R.id.ic_delete && id != R.id.pdd_res_0x7f090118) {
            super.onClick(view);
        } else {
            com.xunmeng.pinduoduo.search.r.af.d(this, 3157832);
            DialogHelper.showContentWithBottomTwoBtn(getActivity(), true, ImString.get(R.string.app_search_delete_history_dialog_content), ImString.get(R.string.app_popup_cancel), new IDialog.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.fragment.v

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20253a;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view2) {
                    this.f20253a.ab(iDialog, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20253a = this;
                }
            }, ImString.get(R.string.app_search_confirm_delete), new IDialog.OnClickListener(this, id) { // from class: com.xunmeng.pinduoduo.search.fragment.w

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20254a;
                private final int b;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view2) {
                    this.f20254a.aa(this.b, iDialog, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20254a = this;
                    this.b = id;
                }
            }, new IDialog.OnCreateViewListener(this) { // from class: com.xunmeng.pinduoduo.search.fragment.x

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20255a;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCreateView(IDialog iDialog, View view2) {
                    this.f20255a.Z(iDialog, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20255a = this;
                }

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnCreateViewListener
                public void onCloseBtnClick(IDialog iDialog, View view2) {
                    com.xunmeng.android_ui.dialog.f.a(this, iDialog, view2);
                }
            }, new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.search.fragment.y

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20256a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f20256a.X(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20256a = this;
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (com.android.efix.d.c(new Object[]{configuration}, this, b, false, 11371).f1422a) {
            return;
        }
        super.onConfigurationChanged(configuration);
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        bn(activity);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 11366).f1422a) {
            return;
        }
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((SearchApmViewModel) ViewModelProviders.of(activity).get(SearchApmViewModel.class)).setFragmentCreatedTimeMills();
            Window window = activity.getWindow();
            if (window != null) {
                window.setSoftInputMode(36);
            }
        }
        bm();
        com.xunmeng.pinduoduo.search.lego.i.a();
    }

    @Override // android.support.v4.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Integer(i2)}, this, b, false, 11448);
        if (c.f1422a) {
            return (Animation) c.b;
        }
        if (!z && i2 != 0) {
            this.aQ = true;
        }
        return super.onCreateAnimation(i, z, i2);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer;
        if (com.android.efix.d.c(new Object[0], this, b, false, 11451).f1422a) {
            return;
        }
        com.xunmeng.android_ui.util.g gVar = this.aC;
        if (gVar != null) {
            gVar.f2281a = null;
            this.aC.dismiss();
        }
        super.onDestroy();
        SearchSuggestFragment searchSuggestFragment = this.aA;
        if (searchSuggestFragment != null && (observer = this.bd) != null) {
            searchSuggestFragment.b(observer);
        }
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView != null) {
            inputSearchBarView.getEtInput().removeTextChangedListener(this.bi);
            if (this.ax.getEtInput() instanceof SearchSuggestionEditText) {
                ((SearchSuggestionEditText) this.ax.getEtInput()).setInputTextChangeWatcher(null);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Kp", "0");
        this.aJ.g();
        this.aT.a("coupon_refresh", String.class).removeObserver(this.bc);
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        if (bVar != null) {
            bVar.m();
        }
        com.xunmeng.pinduoduo.search.rank.f fVar = this.ba;
        if (fVar != null) {
            fVar.g();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11376).f1422a) {
            return;
        }
        super.onDestroyView();
        if (!com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
            this.aT.a("history_save", String.class).removeObserver(this.bf);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onHiddenChanged(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11502).f1422a) {
            return;
        }
        super.onHiddenChanged(z);
    }

    @Override // com.xunmeng.android_ui.util.g.a
    public void onKeyboardShowingStatusChanged(boolean z) {
        FragmentActivity activity;
        com.xunmeng.android_ui.util.g gVar;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, b, false, 11507).f1422a && (activity = getActivity()) != null && this.c.d()) {
            this.aE = z;
            if (activity.getWindow() == null || (gVar = this.aC) == null || this.aX) {
                return;
            }
            SearchSuggestFragment searchSuggestFragment = this.aA;
            if (searchSuggestFragment != null) {
                searchSuggestFragment.h(z, gVar.b);
            }
            VoiceComponent voiceComponent = this.aB;
            if (voiceComponent != null) {
                if (z) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) voiceComponent.getLayoutParams();
                    layoutParams.bottomMargin = this.aC.b;
                    this.aB.setKeyboardHeight(this.aC.b);
                    layoutParams.gravity = 80;
                    this.aB.setLayoutParams(layoutParams);
                    bF();
                    return;
                }
                voiceComponent.setVisibility(8);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11374).f1422a) {
            return;
        }
        this.aW = false;
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ((SearchApmViewModel) ViewModelProviders.of(activity).get(SearchApmViewModel.class)).setFragmentResumedTimeMills();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        InputSearchBarView inputSearchBarView;
        if (com.android.efix.d.c(new Object[]{bundle}, this, b, false, 11512).f1422a) {
            return;
        }
        super.onSaveInstanceState(bundle);
        if (com.xunmeng.pinduoduo.search.s.o.e() && (inputSearchBarView = this.ax) != null) {
            bundle.putInt("input_search_bar_left", inputSearchBarView.getEtInput().getPaddingLeft());
            bundle.putInt("input_search_bar_right", this.ax.getEtInput().getPaddingRight());
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11441).f1422a) {
            return;
        }
        super.onStop();
        VoiceComponent voiceComponent = this.aB;
        if (voiceComponent != null) {
            voiceComponent.e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, b, false, 11370).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        if (!com.xunmeng.pinduoduo.app_search_common.g.a.a()) {
            this.bf = this.aT.a("history_save", String.class).d(new Observer(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ag

                /* renamed from: a  reason: collision with root package name */
                private final SearchInputFragment f20217a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f20217a.ah((String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20217a = this;
                }
            });
        }
        this.aT.a("coupon_refresh", String.class).d(this.bc);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment
    public void q(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, b, false, 11379).f1422a) {
            return;
        }
        this.aD = view;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        by();
        ((SearchApmViewModel) ViewModelProviders.of(activity).get(SearchApmViewModel.class)).setFragmentInitViewStartTimeMills();
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e24);
        if (viewStub != null) {
            viewStub.setLayoutResource(br());
            viewStub.inflate();
        }
        this.aJ.c(view, this.bh, this);
        if (bo()) {
            com.xunmeng.pinduoduo.search.rank.f fVar = new com.xunmeng.pinduoduo.search.rank.f(view, this);
            this.ba = fVar;
            fVar.c(false);
        }
        this.f = (SearchBarView) view.findViewById(R.id.pdd_res_0x7f0914c8);
        this.g = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0914ca);
        if (this.f != null) {
            this.f.setListener(this);
        }
        this.f7817a = view.findViewById(R.id.pdd_res_0x7f090117);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0915d7);
        this.e = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090118);
        this.e.setContentDescription(ImString.getString((int) R.string.app_search_input_clear_view_description));
        this.e.setOnClickListener(this);
        VoiceComponent voiceComponent = (VoiceComponent) view.findViewById(R.id.pdd_res_0x7f091e49);
        this.aB = voiceComponent;
        if (voiceComponent != null) {
            voiceComponent.setFragment(this);
            VoiceTopLayout voiceTopLayout = this.aB.getVoiceTopLayout();
            if (voiceTopLayout != null) {
                voiceTopLayout.setFragment(this);
                voiceTopLayout.setOnVoiceSearchListener(this);
            }
        }
        this.ax = (InputSearchBarView) this.f;
        SearchDecoratedBoard searchDecoratedBoard = (SearchDecoratedBoard) view.findViewById(R.id.pdd_res_0x7f0914cb);
        this.az = new com.xunmeng.pinduoduo.search.h.b(view, this, this.ax, this.aR, this.aS);
        this.ay = new com.xunmeng.pinduoduo.search.decoration.c(searchDecoratedBoard, this.ax, (IconSVGView) this.f.getBackBtn(), (TextView) this.f.getSearchBtn(), null);
        ((KeyboardAwareLinearLayout) view.findViewById(R.id.pdd_res_0x7f090c92)).setOnKeyboardListener(this);
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView != null) {
            inputSearchBarView.setOnCameraClickListener(this);
            this.ax.setTypeSwitchListener(this);
            this.ax.p(this);
        }
        this.f.getEtInput().addTextChangedListener(this.bi);
        if (this.f.getEtInput() instanceof SearchSuggestionEditText) {
            SearchSuggestionEditText searchSuggestionEditText = (SearchSuggestionEditText) this.f.getEtInput();
            searchSuggestionEditText.setInputTextChangeWatcher(this.bj);
            if (Build.VERSION.SDK_INT == 29) {
                searchSuggestionEditText.setImportantForAutofill(2);
            }
        }
        Fragment parentFragment = getParentFragment();
        if ((parentFragment instanceof NewSearchFragment) && ((NewSearchFragment) parentFragment).e()) {
            com.xunmeng.pinduoduo.search.decoration.b.e(getContext(), view, searchDecoratedBoard, this.f7817a, findViewById, view.findViewById(R.id.pdd_res_0x7f0915cf), view.findViewById(R.id.pdd_res_0x7f091e49));
            searchDecoratedBoard.setImmersive(true);
        }
        if (this.f7817a instanceof OverEffectNestScrollView) {
            ((OverEffectNestScrollView) this.f7817a).setOnScrollChangedListener(new com.xunmeng.pinduoduo.app_search_common.d.b(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ah
                private final SearchInputFragment b;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.b
                public void a(int i, int i2, int i3, int i4) {
                    this.b.ag(i, i2, i3, i4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        if (findViewById instanceof OverEffectNestScrollView) {
            ((OverEffectNestScrollView) findViewById).setOnScrollChangedListener(new com.xunmeng.pinduoduo.app_search_common.d.b(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ai
                private final SearchInputFragment b;

                @Override // com.xunmeng.pinduoduo.app_search_common.d.b
                public void a(int i, int i2, int i3, int i4) {
                    this.b.af(i, i2, i3, i4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        this.aK = new com.xunmeng.pinduoduo.app_search_common.hot.a(this);
        this.az.b(this.j, this, this.bk);
        com.xunmeng.pinduoduo.search.d.a.a().c(com.xunmeng.pinduoduo.search.d.a.a().b());
        ((SearchApmViewModel) ViewModelProviders.of(activity).get(SearchApmViewModel.class)).setFragmentInitViewEndTimeMills();
        this.aY.a(this, this.aS, this.az);
        bp();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment
    public void s() {
        if (com.android.efix.d.c(new Object[0], this, b, false, 11467).f1422a || this.aQ) {
            return;
        }
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        boolean e = bVar != null ? bVar.e() : false;
        View view = getView();
        if (e && !J() && isAdded() && !isHidden() && view != null && view.getVisibility() == 0) {
            this.aY.b();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void statPV(Map map) {
        if (com.android.efix.d.c(new Object[]{map}, this, b, false, 11519).f1422a || !isAdded() || !com.xunmeng.pinduoduo.search.s.u.L()) {
            return;
        }
        if (this.pvCount > 0) {
            if (this.epvTracker != null) {
                this.epvTracker.e();
            }
        } else {
            EventTrackSafetyUtils.trackEvent(this, EventTrackSafetyUtils.FragmentType.CURRENT, new EventWrapper(EventStat.Op.PV), (Map<String, String>) null);
        }
        this.pvCount++;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment
    public String u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, b, false, 11485);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!P(this.aU)) {
            return "search_view_" + this.aU;
        }
        return "C0DF4AB11EA3CF51B836F72E31098AA9";
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView.a
    public void x(View view) {
        InputSearchBarView inputSearchBarView;
        if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 11470).f1422a && (inputSearchBarView = this.ax) != null) {
            inputSearchBarView.setSearchContent(com.pushsdk.a.d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0120  */
    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment, com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(java.lang.String r15, int r16) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.y(java.lang.String, int):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T() {
        VoiceTopLayout voiceTopLayout;
        VoiceComponent voiceComponent = this.aB;
        if (voiceComponent != null && (voiceTopLayout = voiceComponent.getVoiceTopLayout()) != null) {
            voiceTopLayout.setVoiceSuggestion(this.bg);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U() {
        if (this.ax != null) {
            com.xunmeng.pinduoduo.basekit.util.v.b(this.l, this.ax.getEtInput());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void V(List list) {
        boolean z;
        SearchSuggestFragment searchSuggestFragment;
        EditText etInput;
        Editable text;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        InputSearchBarView inputSearchBarView = this.ax;
        if ((inputSearchBarView == null || (etInput = inputSearchBarView.getEtInput()) == null || (text = etInput.getText()) == null || !TextUtils.isEmpty(text.toString())) && !z && (searchSuggestFragment = this.aA) != null && searchSuggestFragment.isAdded() && !this.aA.isVisible()) {
            try {
                getChildFragmentManager().beginTransaction().show(this.aA).commitNowAllowingStateLoss();
            } catch (IllegalStateException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void W(int i) {
        List<String> list;
        if (this.j != null) {
            list = this.j.getMallHistoryList();
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty() && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
            y((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void X(DialogInterface dialogInterface) {
        if (this.ax == null) {
            return;
        }
        ThreadPool.getInstance().uiTaskDelayWithView(this.ax.getEtInput(), ThreadBiz.Search, "SearchInputFragment#onClick", new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.fragment.ac

            /* renamed from: a  reason: collision with root package name */
            private final SearchInputFragment f20213a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20213a.Y();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20213a = this;
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y() {
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView == null) {
            return;
        }
        inputSearchBarView.getEtInput().requestFocus();
        com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.ax.getEtInput());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aa(int i, IDialog iDialog, View view) {
        if (this.aS != null) {
            EventTrackSafetyUtils.with(this).pageElSn(3157834).append("search_type", this.aS.u().getValue()).impr().track();
        }
        if (this.j != null) {
            if (i == R.id.ic_delete) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074KY", "0");
                this.j.clearMallHistory();
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074KZ", "0");
            this.j.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(int i, HotQueryEntity hotQueryEntity, JsonElement jsonElement) {
        MainSearchViewModel mainSearchViewModel = this.aS;
        if (mainSearchViewModel == null) {
            return;
        }
        EventTrackSafetyUtils.Builder p = com.xunmeng.pinduoduo.search.r.c.p(this, i, hotQueryEntity, mainSearchViewModel.C().c());
        String k = com.xunmeng.pinduoduo.search.s.j.k(hotQueryEntity.getPddRoute());
        boolean b2 = com.xunmeng.pinduoduo.app_search_common.g.m.b(k);
        if (b2 && !TextUtils.isEmpty(hotQueryEntity.getPddRoute())) {
            com.xunmeng.pinduoduo.search.s.j.g(getContext(), hotQueryEntity.getPddRoute(), p.getEventMap());
            return;
        }
        if (b2) {
            k = hotQueryEntity.getQuery();
        }
        if (com.xunmeng.pinduoduo.app_search_common.g.m.c(k)) {
            com.xunmeng.pinduoduo.search.entity.r t = com.xunmeng.pinduoduo.search.entity.r.e().J("hot").L(i).t(true);
            String transParams = hotQueryEntity.getTransParams();
            if (!TextUtils.isEmpty(transParams) && this.aL != null) {
                t.ag("trans_params", transParams);
            }
            M(k, 8, t, p.getEventMap());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad(boolean z) {
        EditText etInput;
        com.xunmeng.android_ui.util.g gVar = this.aC;
        if (gVar != null) {
            gVar.onGlobalLayout();
        }
        InputSearchBarView inputSearchBarView = this.ax;
        if (inputSearchBarView != null && (etInput = inputSearchBarView.getEtInput()) != null) {
            SuggestBackVisibleKeyBoardViewModel suggestBackVisibleKeyBoardViewModel = this.bb;
            if (suggestBackVisibleKeyBoardViewModel != null) {
                if (!suggestBackVisibleKeyBoardViewModel.a()) {
                    if (z) {
                        etInput.requestFocus();
                    }
                    com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), etInput);
                    return;
                }
                this.bb.b(false);
                if (z) {
                    com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), etInput);
                    return;
                }
                return;
            }
            if (z) {
                etInput.requestFocus();
            }
            com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), etInput);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(String str) {
        InputSearchBarView inputSearchBarView;
        com.xunmeng.pinduoduo.search.h.b bVar = this.az;
        if (bVar != null && bVar.i() && (inputSearchBarView = this.ax) != null) {
            inputSearchBarView.setHint(str);
            this.aY.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aj(String str) {
        if (this.c.e()) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("mall", str)) {
                H();
            } else {
                I(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(List list) {
        com.xunmeng.pinduoduo.search.rank.f fVar = this.ba;
        if (fVar != null) {
            fVar.f(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(IDialog iDialog, View view) {
        com.xunmeng.pinduoduo.search.r.af.d(this, 3157834);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae(HotQueryResponse hotQueryResponse) {
        if (!hotQueryResponse.getItems().isEmpty()) {
            this.bg.clear();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(hotQueryResponse.getItems());
            while (V.hasNext()) {
                this.bg.add(((HotQueryEntity) V.next()).getQuery());
            }
        } else {
            this.bg = this.aF.j();
        }
        if (this.aB != null) {
            ThreadPool.getInstance().postTaskWithView(this.aB, ThreadBiz.Search, "SearchInputFragment#loadVoiceHotQueryData", new Runnable() { // from class: com.xunmeng.pinduoduo.search.fragment.SearchInputFragment.4

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20184a;

                @Override // java.lang.Runnable
                public void run() {
                    VoiceTopLayout voiceTopLayout;
                    if (!com.android.efix.d.c(new Object[0], this, f20184a, false, 11276).f1422a && SearchInputFragment.this.aB != null && (voiceTopLayout = SearchInputFragment.this.aB.getVoiceTopLayout()) != null) {
                        voiceTopLayout.setVoiceSuggestion(SearchInputFragment.this.bg);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(String str) {
        if (!TextUtils.isEmpty(str)) {
            bD(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void af(int i, int i2, int i3, int i4) {
        bq();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(int i, int i2, int i3, int i4) {
        bq();
    }

    public void F(boolean z) {
        this.aV = z;
    }

    public void G(boolean z) {
        this.aW = z;
    }

    public void K(SearchSuggestFragment searchSuggestFragment) {
        this.aA = searchSuggestFragment;
    }

    public void N(String str) {
        this.aP = str;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
    public void onLoadingComplete(HotQueryResponse hotQueryResponse) {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment
    public void o() {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.hot.a.InterfaceC0424a
    public void onLoadingFailed() {
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.history.internal.BaseSearchHistoryFragment
    public int r() {
        return R.layout.pdd_res_0x7f0c0481;
    }
}
