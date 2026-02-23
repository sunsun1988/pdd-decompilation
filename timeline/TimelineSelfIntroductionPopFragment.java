package com.xunmeng.pinduoduo.timeline;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.constraint.ConstraintLayout;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.location_api.ILocationService;
import com.xunmeng.pinduoduo.location_api.PoiData;
import com.xunmeng.pinduoduo.location_api.h;
import com.xunmeng.pinduoduo.timeline.view.CustomPreviewFrameLayout;
import com.xunmeng.pinduoduo.timeline.view.SocialAddressView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.LetterNumberListIdProvider;
import com.xunmeng.router.Router;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineSelfIntroductionPopFragment extends PDDFragment implements View.OnClickListener, com.xunmeng.pinduoduo.timeline.template.a.a<PoiData>, CustomPreviewFrameLayout.a {
    private CustomPreviewFrameLayout A;
    private ImageView B;
    private View C;
    private boolean D;
    private boolean E;
    private boolean F;
    private String G;
    private String H;
    private String I;
    private String J;
    private ILocationService K;
    private ViewTreeObserver.OnGlobalLayoutListener L;
    private ViewTreeObserver M;
    private SocialAddressView O;
    private String P;
    private String Q;
    @EventTrackInfo(key = "page_sn", value = "62667")
    private String pageSn;
    private EditText t;
    private TextView u;
    private TextView v;
    private IconView w;
    private IconView x;
    private IconView y;
    private ConstraintLayout z;
    private int N = ScreenUtil.dip2px(100.0f);
    private LetterNumberListIdProvider R = new LetterNumberListIdProvider();

    private void ab() {
        Context context;
        this.E = true;
        this.w.setVisibility(4);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.B, 0);
        Animation animation = this.B.getAnimation();
        if (animation == null && (context = this.B.getContext()) != null) {
            animation = AnimationUtils.loadAnimation(context, R.anim.pdd_res_0x7f01002c);
        }
        if (animation != null) {
            if (!animation.hasStarted() || animation.hasEnded()) {
                this.B.startAnimation(animation);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ac() {
        this.E = false;
        this.B.clearAnimation();
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.B, 8);
        this.w.setVisibility(0);
    }

    private void S(ForwardProps forwardProps) {
        boolean z;
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                String optString = jSONObject.optString("self_introduction");
                String optString2 = jSONObject.optString("permanent_address");
                this.I = ImString.getString((int) R.string.app_timeline_dialog_self_name_head_text);
                this.J = ImString.getString((int) R.string.app_timeline_dialog_self_address_head_text);
                if (TextUtils.isEmpty(optString) && TextUtils.isEmpty(optString2)) {
                    z = true;
                } else {
                    z = false;
                }
                this.F = z;
                this.G = T(optString, this.I);
                this.H = T(optString2, this.J);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String T(String str, String str2) {
        return (str != null && str.startsWith(str2) && str.startsWith(str2)) ? com.xunmeng.pinduoduo.aop_defensor.i.a(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str2)) : com.pushsdk.a.d;
    }

    private void U(View view) {
        view.setBackgroundColor(-872415232);
        this.t = (EditText) view.findViewById(R.id.pdd_res_0x7f09061c);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f090610);
        this.v = (TextView) view.findViewById(R.id.pdd_res_0x7f091b3e);
        this.x = (IconView) view.findViewById(R.id.pdd_res_0x7f090a50);
        this.w = (IconView) view.findViewById(R.id.pdd_res_0x7f0909c2);
        this.z = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090473);
        this.A = (CustomPreviewFrameLayout) view.findViewById(R.id.pdd_res_0x7f0906db);
        this.B = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bab);
        this.y = (IconView) view.findViewById(R.id.pdd_res_0x7f090bf4);
        ((LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f55)).setVisibility(8);
        ((TextView) view.findViewById(R.id.pdd_res_0x7f0919bd)).setText(R.string.app_timeline_dialog_self_name_head_text);
        ((TextView) view.findViewById(R.id.pdd_res_0x7f0916bf)).setText(R.string.app_timeline_dialog_self_address_head_text);
        this.z.getLayoutParams().width = ScreenUtil.getDialogWidth();
        this.A.getLayoutParams().width = ScreenUtil.getDialogWidth();
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.tv_title), ImString.getString((int) R.string.app_timeline_dialog_self_main_title));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091bbe), ImString.getString((int) R.string.app_timeline_dialog_self_sub_title_v2));
        if (!TextUtils.isEmpty(this.G)) {
            this.t.setText(this.G);
            this.t.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(this.G));
            this.x.setVisibility(0);
        } else {
            this.x.setVisibility(4);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, this.H);
        this.t.addTextChangedListener(new TextWatcher() { // from class: com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment.1
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (TextUtils.isEmpty(charSequence)) {
                    TimelineSelfIntroductionPopFragment.this.x.setVisibility(4);
                } else {
                    TimelineSelfIntroductionPopFragment.this.x.setVisibility(0);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }
        });
        this.v.setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.w.setOnClickListener(this);
        this.u.setOnClickListener(this);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090a15);
        this.C = findViewById;
        findViewById.setOnClickListener(this);
    }

    private void V(boolean z) {
        this.D = z;
        if (z) {
            this.y.setTextColor(-2085340);
        } else {
            this.y.setTextColor(-2039584);
        }
    }

    private JSONObject W() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("list_id", this.R.getListId());
            jSONObject.put("page_sn", com.xunmeng.pinduoduo.aop_defensor.l.h(getPageContext(), "page_sn"));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    private void Y() {
        this.R.generateListId();
        if (this.K == null) {
            this.K = (ILocationService) Router.build("ILocationService").getModuleService(ILocationService.class);
        }
        final JSONObject W = W();
        this.K.getPOIList(h.a.d().f(true).e(1).g(1).h("pinxiaoquan").i(W).j(new com.xunmeng.pinduoduo.location_api.g() { // from class: com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment.3
            @Override // com.xunmeng.pinduoduo.location_api.g
            public void a(HttpError httpError, List<PoiData> list) {
                if (!list.isEmpty()) {
                    TimelineSelfIntroductionPopFragment.this.O.a(list, W.optString("list_id"));
                    TimelineSelfIntroductionPopFragment.this.A.d();
                }
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void b(Exception exc) {
                super.b(exc);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000758q", "0");
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_base_request_fail));
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void c(int i, HttpError httpError) {
                super.c(i, httpError);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000758r", "0");
                if (httpError != null) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_base_request_fail));
                }
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void d() {
                super.d();
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void e(int i) {
                super.e(i);
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void f(int i) {
                super.f(i);
                TimelineSelfIntroductionPopFragment.this.ac();
            }

            @Override // com.xunmeng.pinduoduo.location_api.g
            public void g() {
                super.g();
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_dialog_locate_fail));
                TimelineSelfIntroductionPopFragment.this.ac();
            }
        }).k(), "com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment");
    }

    private void Z() {
        String str;
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.t.getText().toString());
        String l2 = com.xunmeng.pinduoduo.aop_defensor.l.l(this.u.getText().toString());
        boolean isEmpty = TextUtils.isEmpty(l);
        String str2 = com.pushsdk.a.d;
        if (isEmpty) {
            str = com.pushsdk.a.d;
        } else {
            str = this.I + l;
        }
        if (!TextUtils.isEmpty(l2)) {
            str2 = this.J + l2;
        }
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("self_introduction", str);
        jsonObject.addProperty("self_introduction_enabled", (Boolean) true);
        jsonObject.addProperty("permanent_address", str2);
        jsonObject.addProperty("permanent_address_enabled", (Boolean) true);
        jsonObject.addProperty("timeline_enabled", Boolean.valueOf(this.D));
        HttpCall.get().url(com.xunmeng.pinduoduo.timeline.constant.b.ak()).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(jsonObject.toString()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject.optBoolean("success")) {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_dialog_self_introduction_save_succ_v2));
                }
                if (TimelineSelfIntroductionPopFragment.this.isAdded() && !com.xunmeng.pinduoduo.util.a.d(TimelineSelfIntroductionPopFragment.this.getActivity())) {
                    TimelineSelfIntroductionPopFragment timelineSelfIntroductionPopFragment = TimelineSelfIntroductionPopFragment.this;
                    timelineSelfIntroductionPopFragment.hideSoftInputFromWindow(timelineSelfIntroductionPopFragment.getContext(), TimelineSelfIntroductionPopFragment.this.t);
                    TimelineSelfIntroductionPopFragment.this.getActivity().setResult(-1);
                }
                TimelineSelfIntroductionPopFragment.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (httpError != null) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_base_request_fail));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_base_request_fail));
            }
        }).build().execute();
    }

    private void aa() {
        this.t.clearFocus();
        com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.rootView);
        if (this.O == null) {
            SocialAddressView socialAddressView = new SocialAddressView(getContext());
            this.O = socialAddressView;
            socialAddressView.setShowFooter(true);
            this.O.setOnFragmentBackListener(this);
            this.A.c(this.O, this.z.getMeasuredHeight(), this.z.getMeasuredHeight(), this);
        }
        Y();
    }

    private void ad(final View view, final View view2) {
        this.L = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                Window window;
                if (TimelineSelfIntroductionPopFragment.this.getActivity() != null && (window = TimelineSelfIntroductionPopFragment.this.getActivity().getWindow()) != null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758l", "0");
                    Rect rect = new Rect();
                    window.getDecorView().getWindowVisibleDisplayFrame(rect);
                    int height = window.getDecorView().getHeight() - rect.bottom;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758m\u0005\u0007%s", "0", Integer.valueOf(height));
                    if (height > TimelineSelfIntroductionPopFragment.this.N) {
                        int[] iArr = new int[2];
                        view2.getLocationInWindow(iArr);
                        int height2 = view2.getHeight() + iArr[1];
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000758z\u0005\u0007%s", "0", Integer.valueOf(height2));
                        if (rect.bottom > ScreenUtil.dip2px(20.0f) + height2) {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000758O\u0005\u0007%s", "0", Integer.valueOf(rect.bottom));
                            if (TimelineSelfIntroductionPopFragment.this.L != null && TimelineSelfIntroductionPopFragment.this.M.isAlive()) {
                                if (Build.VERSION.SDK_INT >= 16) {
                                    TimelineSelfIntroductionPopFragment.this.M.removeOnGlobalLayoutListener(this);
                                } else {
                                    PLog.logI(com.pushsdk.a.d, "\u0005\u000758P", "0");
                                }
                            }
                            TimelineSelfIntroductionPopFragment.this.L = null;
                            return;
                        }
                        int dip2px = (height2 - rect.bottom) + ScreenUtil.dip2px(40.0f);
                        PLog.logI(com.pushsdk.a.d, "\u0005\u0007593\u0005\u0007%s", "0", Integer.valueOf(dip2px));
                        view.scrollTo(0, dip2px);
                        return;
                    }
                    view.scrollTo(0, 0);
                }
            }
        };
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.M = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this.L);
    }

    @Override // com.xunmeng.pinduoduo.timeline.view.CustomPreviewFrameLayout.a
    public void c() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 8);
    }

    @Override // com.xunmeng.pinduoduo.timeline.view.CustomPreviewFrameLayout.a
    public void d() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.C, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e() {
        this.t.requestFocus();
        com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.t);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        CustomPreviewFrameLayout customPreviewFrameLayout = this.A;
        if (customPreviewFrameLayout != null && customPreviewFrameLayout.e()) {
            this.A.f();
            return true;
        }
        return super.onBackPressed();
    }

    private void X() {
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.timeline.constant.b.al()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.TimelineSelfIntroductionPopFragment.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    String optString = jSONObject.optString("self_introduction", com.pushsdk.a.d);
                    String optString2 = jSONObject.optString("permanent_address", com.pushsdk.a.d);
                    TimelineSelfIntroductionPopFragment timelineSelfIntroductionPopFragment = TimelineSelfIntroductionPopFragment.this;
                    String T = timelineSelfIntroductionPopFragment.T(optString, timelineSelfIntroductionPopFragment.I);
                    TimelineSelfIntroductionPopFragment.this.t.setEnabled(true);
                    TimelineSelfIntroductionPopFragment.this.t.setText(T);
                    TimelineSelfIntroductionPopFragment.this.t.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(T));
                    TextView textView = TimelineSelfIntroductionPopFragment.this.u;
                    TimelineSelfIntroductionPopFragment timelineSelfIntroductionPopFragment2 = TimelineSelfIntroductionPopFragment.this;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, timelineSelfIntroductionPopFragment2.T(optString2, timelineSelfIntroductionPopFragment2.J));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                TimelineSelfIntroductionPopFragment.this.t.setEnabled(true);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000757T", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                TimelineSelfIntroductionPopFragment.this.t.setEnabled(true);
                PLog.logI(com.pushsdk.a.d, "\u0005\u000758p", "0");
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.template.a.a
    /* renamed from: b */
    public void a(PoiData poiData) {
        onBackPressed();
        if (poiData != null && !TextUtils.isEmpty(poiData.getTitle())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, poiData.getTitle());
            this.P = poiData.getPoiId();
            this.Q = poiData.getOuterPoiId();
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0639, viewGroup, false);
        U(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.timeline.cs

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSelfIntroductionPopFragment f23096a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f23096a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23096a = this;
            }
        });
        ad(this.rootView, this.v);
        if (this.F) {
            this.t.setEnabled(false);
            X();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public void onBecomeVisible(boolean z) {
        super.onBecomeVisible(z);
        if (z && this.E) {
            ac();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091b3e) {
            Z();
            EventTrackSafetyUtils.with(getContext()).pageElSn(2377842).append("selected_status", this.D).append("poi_id", this.P).append("outer_poi_id", this.Q).append("list_id", this.R.getListId()).click().track();
        } else if (id == R.id.pdd_res_0x7f090a50) {
            this.t.setText(com.pushsdk.a.d);
        } else if (id == R.id.pdd_res_0x7f09061c) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(2377850).click().track();
        } else if (id != R.id.pdd_res_0x7f0909c2 && id != R.id.pdd_res_0x7f090610) {
            if (id == R.id.pdd_res_0x7f090a15) {
                hideSoftInputFromWindow(getContext(), this.t);
                EventTrackSafetyUtils.with(getContext()).pageElSn(2377841).click().track();
                finish();
            } else if (id == R.id.pdd_res_0x7f090f55) {
                V(!this.D);
                EventTrackSafetyUtils.with(getContext()).pageElSn(2534365).append("selected_status", this.D).click().track();
            }
        } else {
            aa();
            ab();
            EventTrackSafetyUtils.with(getContext()).pageElSn(2377851).append("list_id", this.R.getListId()).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        ForwardProps forwardProps;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        } else {
            forwardProps = null;
        }
        S(forwardProps);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.L != null && this.M.isAlive()) {
            if (Build.VERSION.SDK_INT >= 16) {
                this.M.removeOnGlobalLayoutListener(this.L);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000757S", "0");
            }
        }
        this.L = null;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStop() {
        hideSoftInputFromWindow(getContext(), this.t);
        super.onStop();
    }

    @Override // com.xunmeng.pinduoduo.timeline.template.a.a
    public void onBackClick() {
        onBackPressed();
    }
}
