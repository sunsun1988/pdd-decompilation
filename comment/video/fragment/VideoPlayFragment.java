package com.xunmeng.pinduoduo.comment.video.fragment;

import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.BarUtils;
import com.pushsdk.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pdd_av_foundation.playcontrol.control.d;
import com.xunmeng.pdd_av_foundation.playcontrol.data.BitStream;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.data.b;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.z;
import java.util.ArrayList;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VideoPlayFragment extends PDDFragment implements View.OnClickListener, o {

    /* renamed from: a  reason: collision with root package name */
    private ViewGroup f13739a;
    private IPlayController b;
    private b c;
    private FrameLayout d;
    private String e;
    private boolean f = false;

    private void g() {
        if (this.b == null) {
            return;
        }
        BitStream build = new BitStream.Builder().setPlayUrl(this.e).setDefaultStream(true).setWidth(ScreenUtil.getDisplayWidth(getActivity())).setHeight(ScreenUtil.getDisplayHeight(getActivity())).build();
        ArrayList arrayList = new ArrayList();
        arrayList.add(build);
        this.c = new b.a().K(1).R(arrayList).O(PlayConstant.BUSINESS_ID.BUSINESS_INFO_COMMENT_PREVIEW.value).P(PlayConstant.SUB_BUSINESS_ID.DEFAULT_NONE.value).ak();
    }

    private void j() {
        if (this.b != null) {
            this.f = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT < 21) {
            Logger.logE(a.d, "\u0005\u00073bs", "0");
            finish();
            return;
        }
        i();
        try {
            Bundle arguments = getArguments();
            if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
                Logger.logI("VideoPlayFragment", "onCreate.forward props:" + arguments.toString(), "0");
                ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
                if (forwardProps != null) {
                    String props = forwardProps.getProps();
                    if (!TextUtils.isEmpty(props)) {
                        this.e = new JSONObject(props).optString("video_play_path");
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("VideoPlayFragment", e);
        }
        if (TextUtils.isEmpty(this.e)) {
            Logger.logE(a.d, "\u0005\u00073bU", "0");
            finish();
        }
    }

    private void h() {
        if (z.a(getContext())) {
            FrameLayout frameLayout = this.d;
            frameLayout.setPadding(frameLayout.getPaddingLeft(), this.d.getPaddingTop() + ScreenUtil.dip2px(25.0f), this.d.getPaddingRight(), this.d.getPaddingBottom());
        }
    }

    private void i() {
        FragmentActivity activity = getActivity();
        if (activity instanceof BaseActivity) {
            BaseActivity baseActivity = (BaseActivity) activity;
            if (baseActivity.isSuitForDarkMode()) {
                baseActivity.setStatusBarDarkMode(true);
                BarUtils.n(baseActivity.getWindow(), 0);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0191, viewGroup, false);
        this.f13739a = (ViewGroup) this.rootView.findViewById(R.id.pdd_res_0x7f091da5);
        d dVar = new d(NewBaseApplication.getContext());
        this.b = dVar;
        dVar.g(this.f13739a);
        this.rootView.findViewById(R.id.pdd_res_0x7f0917a5).setOnClickListener(this);
        this.d = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0913d7);
        return this.rootView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0917a5) {
            finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        IPlayController iPlayController = this.b;
        if (iPlayController != null) {
            iPlayController.o();
            this.b = null;
        }
        Logger.logI(a.d, "\u0005\u00073c0", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        IPlayController iPlayController = this.b;
        if (iPlayController != null) {
            iPlayController.m();
        }
        Logger.logI(a.d, "\u0005\u00073bV", "0");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.f) {
            j();
            return;
        }
        IPlayController iPlayController = this.b;
        if (iPlayController != null) {
            iPlayController.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.e += a.d;
        h();
        if (this.b != null) {
            g();
            this.b.q(0);
            this.b.k(this.c);
            this.b.l();
        }
    }
}
