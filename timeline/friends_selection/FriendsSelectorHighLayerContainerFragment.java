package com.xunmeng.pinduoduo.timeline.friends_selection;

import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentTransaction;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.popup.highlayer.model.PopupDataModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class FriendsSelectorHighLayerContainerFragment extends AbstractHighLayerFadePopup {
    private FrameLayout A;
    private ConstraintLayout x;
    private TextView y;
    private View z;

    private void C() {
        ForwardProps forwardProps = new ForwardProps("timeline_friends_selection.html");
        forwardProps.setType("pdd_timeline_friends_selection");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("selection", this.d.d().data);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        forwardProps.setProps(jSONObject.toString());
        Fragment createFragment = RouterService.getInstance().createFragment(getContext(), forwardProps);
        if (createFragment != null) {
            FragmentTransaction beginTransaction = getChildFragmentManager().beginTransaction();
            beginTransaction.replace(R.id.pdd_res_0x7f09076c, createFragment);
            beginTransaction.commitNowAllowingStateLoss();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075bD\u0005\u0007%s", "0", this.d.d().data);
        s();
    }

    private void D(com.xunmeng.pinduoduo.timeline.extension.selection.d dVar) {
        if (dVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, dVar.e);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).postDelayed("FriendsSelectorHighLayerContainerFragment#show", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.x

            /* renamed from: a  reason: collision with root package name */
            private final FriendsSelectorHighLayerContainerFragment f23233a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23233a.n();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23233a = this;
            }
        }, 200L);
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.y

            /* renamed from: a  reason: collision with root package name */
            private final FriendsSelectorHighLayerContainerFragment f23234a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f23234a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23234a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ com.xunmeng.pinduoduo.timeline.extension.selection.d k(PopupDataModel popupDataModel) throws Exception {
        Selection.Builder builder = (Selection.Builder) JSONFormatUtils.fromJson(popupDataModel.data, Selection.Builder.class);
        if (builder != null) {
            return com.xunmeng.pinduoduo.timeline.extension.selection.d.B(builder);
        }
        return com.xunmeng.pinduoduo.timeline.extension.selection.d.B(Selection.Builder.get());
    }

    private void B(View view) {
        this.x = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f091dc2);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e2);
        this.z = view.findViewById(R.id.pdd_res_0x7f090032);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09076c);
        this.A = frameLayout;
        frameLayout.getLayoutParams().height = ((int) (ScreenUtil.getDisplayHeight(getActivity()) * 0.8f)) - ScreenUtil.dip2px(40.0f);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.s

            /* renamed from: a  reason: collision with root package name */
            private final FriendsSelectorHighLayerContainerFragment f23201a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23201a.m(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23201a = this;
            }
        });
        this.z.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.t

            /* renamed from: a  reason: collision with root package name */
            private final FriendsSelectorHighLayerContainerFragment f23202a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23202a.l(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23202a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h() {
        q();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean i() throws Exception {
        return Boolean.valueOf(com.xunmeng.pinduoduo.util.x.a(getContext()));
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06ca, viewGroup, false);
        B(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean j(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        D((com.xunmeng.pinduoduo.timeline.extension.selection.d) bVar.l());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean n() {
        return q();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        final PopupDataModel d = this.d.d();
        C();
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "FriendsSelectorHighLayerContainerFragment#onViewCreated", new Callable(d) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.u

            /* renamed from: a  reason: collision with root package name */
            private final PopupDataModel f23203a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return FriendsSelectorHighLayerContainerFragment.k(this.f23203a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23203a = d;
            }
        }).h("handleGuideInfo", new com.xunmeng.pinduoduo.bolts.j(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.v
            private final FriendsSelectorHighLayerContainerFragment b;

            @Override // com.xunmeng.pinduoduo.bolts.j
            public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                return this.b.j(bVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }, new Callable(this) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.w

            /* renamed from: a  reason: collision with root package name */
            private final FriendsSelectorHighLayerContainerFragment f23232a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return this.f23232a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23232a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        r();
    }

    @Override // com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup
    protected View f() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup
    protected View g() {
        return this.rootView;
    }
}
