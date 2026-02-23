package com.xunmeng.pinduoduo.map.poi;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.DialogFragment;
import android.support.v7.app.b;
import android.support.v7.widget.LinearLayoutManager;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleEditText;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.app_search_common.widgets.SearchBarView;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import com.xunmeng.pinduoduo.location_api.LIdData;
import com.xunmeng.pinduoduo.location_api.e;
import com.xunmeng.pinduoduo.map.base.utils.ABMapUtils;
import com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment;
import com.xunmeng.pinduoduo.map.poi.b;
import com.xunmeng.pinduoduo.map.poi.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VideoEditPoiDialogFragment extends DialogFragment {
    private static final String J = d.a.f18041a;
    private static String N = com.pushsdk.a.d;
    private SearchBarView A;
    private IconSVGView B;
    private IconSVGView C;
    private ProductListView D;
    private b E;
    private ImageView F;
    private TextView G;
    private String H;
    private a K;
    private POIEntityModel M;
    private Activity u;
    private View v;
    private FlexibleEditText w;
    private TextView x;
    private TextView y;
    private View z;
    private String I = "2410082885018058901";
    private String L = "000no0poi0id000";
    private String O = com.pushsdk.a.d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment$8  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass8 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ boolean f18034a;

        AnonymousClass8(boolean z) {
            this.f18034a = z;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: c */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            PLog.logI("VideoEditPoiDialogFragment", "onResponseSuccess : " + jSONObject, "0");
            if (jSONObject != null) {
                if (VideoEditPoiDialogFragment.this.E != null) {
                    VideoEditPoiDialogFragment.this.E.stopLoadingMore(true);
                }
                final MapPoiResponseModel mapPoiResponseModel = (MapPoiResponseModel) JSONFormatUtils.fromJson(jSONObject.optJSONObject("result"), MapPoiResponseModel.class);
                if (this.f18034a) {
                    ThreadPool.getInstance().uiTask(ThreadBiz.Sagera, "requestPoiList#POIResult", new Runnable(this, mapPoiResponseModel) { // from class: com.xunmeng.pinduoduo.map.poi.f

                        /* renamed from: a  reason: collision with root package name */
                        private final VideoEditPoiDialogFragment.AnonymousClass8 f18043a;
                        private final MapPoiResponseModel b;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f18043a.d(this.b);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f18043a = this;
                            this.b = mapPoiResponseModel;
                        }
                    });
                    VideoEditPoiDialogFragment.this.a();
                }
                VideoEditPoiDialogFragment.this.E.e(mapPoiResponseModel, this.f18034a, VideoEditPoiDialogFragment.this.L);
                if (mapPoiResponseModel != null) {
                    VideoEditPoiDialogFragment.this.H = mapPoiResponseModel.getCursor();
                }
                if (VideoEditPoiDialogFragment.this.E.f18037a != null) {
                    VideoEditPoiDialogFragment.this.E.f18037a.stopScroll();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(MapPoiResponseModel mapPoiResponseModel) {
            if (mapPoiResponseModel != null) {
                if (l.u(mapPoiResponseModel.getPoiList()) == 0) {
                    if (VideoEditPoiDialogFragment.this.x != null) {
                        VideoEditPoiDialogFragment.this.x.setVisibility(0);
                    }
                } else if (VideoEditPoiDialogFragment.this.x != null) {
                    VideoEditPoiDialogFragment.this.x.setVisibility(8);
                }
            } else if (VideoEditPoiDialogFragment.this.x != null) {
                VideoEditPoiDialogFragment.this.x.setVisibility(8);
            }
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onEndCall() {
            super.onEndCall();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wy", "0");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            super.onFailure(exc);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wa", "0");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(int i, HttpError httpError) {
            super.onResponseError(i, httpError);
            PLog.logI("VideoEditPoiDialogFragment", "code = " + i + ", onResponseError : " + httpError, "0");
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void c(POIEntityModel pOIEntityModel, String str);
    }

    private void Q() {
        b bVar = new b(getContext(), this.O);
        this.E = bVar;
        bVar.setPreLoading(true);
        this.E.setHasMorePage(true);
        this.E.setOnLoadMoreListener(new BaseLoadingListAdapter.OnLoadMoreListener(this) { // from class: com.xunmeng.pinduoduo.map.poi.e

            /* renamed from: a  reason: collision with root package name */
            private final VideoEditPoiDialogFragment f18042a;

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void onLoadMore() {
                this.f18042a.t();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18042a = this;
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
            public void tellLoadMoreScene(int i) {
                BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
            }
        });
        this.E.b = new b.a() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.6
            @Override // com.xunmeng.pinduoduo.map.poi.b.a
            public void a(POIEntityModel pOIEntityModel, String str) {
                VideoEditPoiDialogFragment.this.M = pOIEntityModel;
                VideoEditPoiDialogFragment.this.L = str;
                String unused = VideoEditPoiDialogFragment.N = com.pushsdk.a.d;
                VideoEditPoiDialogFragment.this.c();
            }
        };
        Activity activity = this.u;
        if (activity != null) {
            ProductListView productListView = this.D;
            if (productListView != null) {
                productListView.setLayoutManager(new LinearLayoutManager(activity));
            }
            this.D.setAdapter(this.E);
            this.E.setRecyclerView(this.D);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073XI", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public void t() {
        b(this.I, N, this.H, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(final String str) {
        long j;
        ILocationService iLocationService = (ILocationService) Router.build("ILocationService").getModuleService(ILocationService.class);
        if (ABMapUtils.enableShorterTimeOut()) {
            j = 500;
        } else {
            j = VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT;
        }
        iLocationService.getLocationId(e.a.c().i("short_video_position").g(j).h(200.0d).f(false).j(new com.xunmeng.pinduoduo.location_api.d() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.7
            @Override // com.xunmeng.pinduoduo.location_api.d
            public void c(HttpError httpError, LIdData lIdData) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wd", "0");
                if (lIdData != null) {
                    if (!TextUtils.isEmpty(lIdData.getLocationId())) {
                        VideoEditPoiDialogFragment.this.I = lIdData.getLocationId();
                        VideoEditPoiDialogFragment.this.b(lIdData.getLocationId(), str, null, true);
                        return;
                    }
                    VideoEditPoiDialogFragment videoEditPoiDialogFragment = VideoEditPoiDialogFragment.this;
                    videoEditPoiDialogFragment.b(videoEditPoiDialogFragment.I, str, null, true);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Ww", "0");
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wx", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void d() {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073WG", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void f() {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073WH", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void g(int i) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073X2", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void h(int i) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00073X0", "0");
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void b(Exception exc) {
                super.b(exc);
            }

            @Override // com.xunmeng.pinduoduo.location_api.d
            public void e(int i, HttpError httpError) {
                super.e(i, httpError);
            }
        }).k(), "com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment");
    }

    public void a() {
        b bVar = this.E;
        if (bVar != null) {
            bVar.c();
        }
    }

    public void b(String str, String str2, String str3, boolean z) {
        HashMap hashMap = new HashMap();
        if (str3 != null && !z) {
            l.I(hashMap, "cursor", str3);
        }
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, BaseFragment.EXTRA_KEY_SCENE, "short_video_position");
        l.I(hashMap, "user_location_id", str);
        l.I(hashMap, "anchor_location_id", str);
        l.I(hashMap, "mix_word", str2);
        l.I(hashMap, "payload", hashMap2);
        l.I(hashMap, "size", 10);
        if (z) {
            N = str2;
        }
        HttpCall.get().method("POST").url(J).header(com.xunmeng.pinduoduo.aj.c.b()).params(JSONFormatUtils.toJson(hashMap)).callback(new AnonymousClass8(z)).build().execute();
    }

    public void c() {
        a aVar = this.K;
        if (aVar != null) {
            aVar.c(this.M, this.L);
        }
        dismiss();
    }

    public void e(POIEntityModel pOIEntityModel) {
        this.M = pOIEntityModel;
        if (pOIEntityModel != null && pOIEntityModel.getPoiInfo() != null) {
            this.L = pOIEntityModel.getPoiInfo().getPoiTicket();
        }
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        String str;
        Activity activity = this.u;
        if (activity == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073WI", "0");
            return super.onCreateDialog(bundle);
        }
        b.a aVar = new b.a(activity);
        View inflate = LayoutInflater.from(this.u).inflate(R.layout.pdd_res_0x7f0c0900, (ViewGroup) null);
        FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f090760);
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (AbTest.instance().isFlowControl("ab_app_map_white_theme_6340", true)) {
            this.O = arguments.getString("background_color", com.pushsdk.a.d);
        }
        if (flexibleConstraintLayout != null && TextUtils.equals(this.O, "white")) {
            flexibleConstraintLayout.getRender().T(-1);
        }
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091a5b);
        this.G = textView;
        if (textView != null && TextUtils.equals(this.O, "white")) {
            this.G.setTextColor(-15395562);
        }
        this.v = inflate.findViewById(R.id.pdd_res_0x7f090c6d);
        this.D = (ProductListView) inflate.findViewById(R.id.pdd_res_0x7f091491);
        this.z = inflate.findViewById(R.id.pdd_res_0x7f0904b3);
        FlexibleLinearLayout flexibleLinearLayout = (FlexibleLinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f50);
        IconSVGView iconSVGView = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0908f2);
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b1f);
        this.A = (SearchBarView) inflate.findViewById(R.id.pdd_res_0x7f0914c8);
        ConstraintLayout constraintLayout = (ConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f0914ca);
        this.w = (FlexibleEditText) inflate.findViewById(R.id.pdd_res_0x7f0914d0);
        this.B = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0914c7);
        this.C = (IconSVGView) inflate.findViewById(R.id.pdd_res_0x7f0914d4);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) inflate.findViewById(R.id.pdd_res_0x7f0904b4);
        this.x = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091b22);
        this.y = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0914c6);
        this.F = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090b98);
        TextView textView3 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0918f1);
        if (textView3 != null && TextUtils.equals(this.O, "white")) {
            textView3.setTextColor(-15395562);
            textView3.setBackgroundColor(-1);
        }
        if (TextUtils.equals(this.O, "white")) {
            str = "https://commimg.pddpic.com/upload/login/49ab37f0-267d-49be-9b5c-8f2e8e18c500.png.slim.png";
        } else {
            str = "https://commimg.pddpic.com/upload/login/411372fc-c9a5-4f1b-917d-7ebbb157b613.png.slim.png";
        }
        GlideUtils.with(getContext()).load(str).build().into(this.F);
        View view = this.z;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    VideoEditPoiDialogFragment.this.a();
                    if (VideoEditPoiDialogFragment.this.z != null) {
                        l.T(VideoEditPoiDialogFragment.this.z, 8);
                    }
                    if (VideoEditPoiDialogFragment.this.A != null) {
                        VideoEditPoiDialogFragment.this.A.setVisibility(0);
                    }
                    if (VideoEditPoiDialogFragment.this.w != null) {
                        VideoEditPoiDialogFragment.this.w.setFocusable(true);
                    }
                    VideoEditPoiDialogFragment.this.w.setFocusableInTouchMode(true);
                    VideoEditPoiDialogFragment.this.w.requestFocus();
                    Context context = VideoEditPoiDialogFragment.this.w.getContext();
                    if (context != null) {
                        ((InputMethodManager) l.P(context, "input_method")).showSoftInput(VideoEditPoiDialogFragment.this.w, 0);
                    }
                }
            });
        }
        if (flexibleLinearLayout != null && TextUtils.equals(this.O, "white")) {
            flexibleLinearLayout.getRender().T(-1184275);
        }
        if (iconSVGView != null && TextUtils.equals(this.O, "white")) {
            iconSVGView.setTextColor(-6513508);
        }
        if (textView2 != null && TextUtils.equals(this.O, "white")) {
            textView2.setTextColor(-6513508);
        }
        if (constraintLayout != null && TextUtils.equals(this.O, "white")) {
            constraintLayout.setBackgroundColor(-1);
        }
        if (constraintLayout2 != null && TextUtils.equals(this.O, "white")) {
            constraintLayout2.setBackgroundColor(-1);
        }
        if (this.x != null && TextUtils.equals(this.O, "white")) {
            this.x.setTextColor(-6513508);
        }
        if (this.B != null && TextUtils.equals(this.O, "white")) {
            this.B.setTextColor(-6513508);
        }
        IconSVGView iconSVGView2 = this.C;
        if (iconSVGView2 != null) {
            iconSVGView2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    if (VideoEditPoiDialogFragment.this.w != null) {
                        VideoEditPoiDialogFragment.this.w.getText().clear();
                    }
                }
            });
        }
        if (this.w != null) {
            if (TextUtils.equals(this.O, "white")) {
                this.w.setHintTextColor(-6513508);
                this.w.setTextColor(-16777216);
                this.w.getRender().T(-1184275);
            }
            this.w.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.3
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable editable) {
                    if (VideoEditPoiDialogFragment.this.w != null) {
                        PLog.logI("VideoEditPoiDialogFragment", "此时搜索框中的内容 ：" + ((Object) VideoEditPoiDialogFragment.this.w.getText()), "0");
                        if (VideoEditPoiDialogFragment.this.w.getText() != null) {
                            VideoEditPoiDialogFragment videoEditPoiDialogFragment = VideoEditPoiDialogFragment.this;
                            videoEditPoiDialogFragment.S(videoEditPoiDialogFragment.w.getText().toString());
                            String unused = VideoEditPoiDialogFragment.N = VideoEditPoiDialogFragment.this.w.getText().toString();
                        }
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }
            });
        }
        if (this.y != null) {
            if (TextUtils.equals(this.O, "white")) {
                this.y.setTextColor(-6513508);
            }
            this.y.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    Context context = view2.getContext();
                    if (context != null) {
                        InputMethodManager inputMethodManager = (InputMethodManager) l.P(context, "input_method");
                        if (inputMethodManager != null) {
                            inputMethodManager.hideSoftInputFromWindow(view2.getWindowToken(), 0);
                        }
                        if (VideoEditPoiDialogFragment.this.z != null) {
                            l.T(VideoEditPoiDialogFragment.this.z, 0);
                        }
                        if (VideoEditPoiDialogFragment.this.A != null) {
                            VideoEditPoiDialogFragment.this.A.setVisibility(8);
                        }
                        String unused = VideoEditPoiDialogFragment.N = com.pushsdk.a.d;
                        VideoEditPoiDialogFragment.this.S(VideoEditPoiDialogFragment.N);
                    }
                }
            });
        }
        View view2 = this.v;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.map.poi.VideoEditPoiDialogFragment.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    String unused = VideoEditPoiDialogFragment.N = com.pushsdk.a.d;
                    VideoEditPoiDialogFragment.this.c();
                }
            });
        }
        aVar.h(inflate);
        P();
        return aVar.i();
    }

    private void P() {
        Q();
        S(N);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        this.u = getActivity();
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.requestWindowFeature(1);
            dialog.setCanceledOnTouchOutside(false);
            Window window = dialog.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                if (TextUtils.equals(this.O, "white")) {
                    window.setDimAmount(0.5f);
                } else {
                    window.setDimAmount(0.0f);
                }
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073We", "0");
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Wv", "0");
        }
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        c();
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Activity activity = this.u;
        if (activity == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073WZ", "0");
            return;
        }
        if (activity.getWindowManager() != null) {
            if (this.u.getWindowManager().getDefaultDisplay() != null) {
                com.xunmeng.pinduoduo.aop_defensor.d.e(this.u.getWindowManager().getDefaultDisplay(), displayMetrics);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Xj", "0");
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Xk", "0");
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                if (window.getAttributes() != null) {
                    window.setLayout(displayMetrics.widthPixels, window.getAttributes().height);
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.gravity = 80;
                    window.setAttributes(attributes);
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073Xl", "0");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Xm", "0");
        }
    }

    public void d(a aVar) {
        this.K = aVar;
    }
}
