package com.xunmeng.pinduoduo.sku_checkout.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.meepo.core.model.AnimationItem;
import com.xunmeng.pinduoduo.sku_checkout.checkout.b.g;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SkuCheckoutWebDialogFragment extends PDDFragment implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f21734a;
    private View d;
    private View e;

    public static void b(Context context, String str, String str2) {
        if (d.c(new Object[]{context, str, str2}, null, f21734a, true, 23222).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_style_", 1);
        } catch (JSONException e) {
            Logger.e("SkuCheckoutProtocolWindows", e);
        }
        RouterService.getInstance().builder(context, "checkout_web_dialog.html?url=" + Uri.encode(str) + "&title=" + Uri.encode(str2)).s(jSONObject).r();
    }

    private void f() {
        Window window;
        if (d.c(new Object[0], this, f21734a, false, 23229).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setBackgroundDrawableResource(R.color.pdd_res_0x7f0601ec);
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(window.getDecorView(), AnimationItem.TYPE_ALPHA, 0.0f, 1.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(getView(), "translationY", ScreenUtil.getDisplayHeight(), 0.0f);
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.start();
    }

    private void g() {
        Window window;
        if (d.c(new Object[0], this, f21734a, false, 23231).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(window.getDecorView(), AnimationItem.TYPE_ALPHA, 1.0f, 0.0f);
            ofFloat.setDuration(300L);
            ofFloat.start();
        }
        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(getView(), "translationY", 0.0f, ScreenUtil.getDisplayHeight());
        ofFloat2.setDuration(300L);
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.sku_checkout.view.SkuCheckoutWebDialogFragment.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f21735a;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (d.c(new Object[]{animator}, this, f21735a, false, 23220).f1422a) {
                    return;
                }
                SkuCheckoutWebDialogFragment.this.finish();
            }
        });
        ofFloat2.start();
    }

    private void h(String str) {
        Context context;
        if (d.c(new Object[]{str}, this, f21734a, false, 23233).f1422a || (context = getContext()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        com.xunmeng.pinduoduo.bc.b.a().b().checkInsetPageArgs(jSONObject);
        try {
            jSONObject.put("IS_FAKE_ISOLATE", true);
        } catch (JSONException e) {
            Logger.e("SkuCheckoutProtocolWindows", e);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Y2", "0");
        Fragment fragment = RouterService.getInstance().getFragment(context, str, jSONObject);
        if (fragment == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Yg", "0");
        } else {
            getChildFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f0906bb, fragment).commit();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        e c = d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f21734a, false, 23221);
        if (c.f1422a) {
            return (View) c.b;
        }
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c053a, viewGroup, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (d.c(new Object[]{view}, this, f21734a, false, 23235).f1422a || aa.a()) {
            return;
        }
        if (view == this.d || view == this.e) {
            g();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str = com.pushsdk.a.d;
        int i = 0;
        if (d.c(new Object[]{view, bundle}, this, f21734a, false, 23226).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        this.d = view.findViewById(R.id.pdd_res_0x7f090032);
        this.e = view.findViewById(R.id.pdd_res_0x7f091e1c);
        if (view.findViewById(R.id.pdd_res_0x7f0906bb) != null) {
            view.findViewById(R.id.pdd_res_0x7f0906bb).getLayoutParams().height = ((int) (ScreenUtil.getDisplayHeight(getActivity()) * 0.7f)) - 14;
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setOnClickListener(this);
            this.d.setContentDescription(ImString.get(R.string.app_sku_checkout_talk_back_close));
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setOnClickListener(this);
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        Bundle bundle2 = (Bundle) f.c(getActivity()).h(a.f21736a).h(b.f21737a).j(null);
        if (bundle2 != null && bundle2.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            Serializable serializable = bundle2.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (serializable instanceof ForwardProps) {
                ForwardProps forwardProps = (ForwardProps) serializable;
                try {
                    String props = forwardProps.getProps();
                    if (props == null) {
                        props = com.pushsdk.a.d;
                    }
                    JSONObject jSONObject = new JSONObject(props);
                    if (textView != null) {
                        textView.setText(jSONObject.optString("title"));
                    }
                } catch (Exception e) {
                    Logger.e("SkuCheckoutProtocolWindows", e);
                }
                String url = forwardProps.getUrl();
                if (url != null) {
                    str = url;
                }
                h(str);
            }
        }
        float displayHeight = (ScreenUtil.getDisplayHeight(getContext()) - ScreenUtil.getStatusBarHeight(getContext())) - ScreenUtil.getNavBarHeight(getContext());
        View view4 = this.e;
        if (view4 != null && view4.getLayoutParams() != null) {
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            if (Build.VERSION.SDK_INT >= 21) {
                i = ScreenUtil.getStatusBarHeight(getContext());
            }
            if (displayHeight > 0.0f) {
                if (g.I(getContext())) {
                    layoutParams.height = ((int) (displayHeight * 0.1f)) + i;
                } else {
                    layoutParams.height = ((int) (displayHeight * 0.12f)) + i;
                }
            }
        }
        f();
    }
}
