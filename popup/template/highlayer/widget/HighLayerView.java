package com.xunmeng.pinduoduo.popup.template.highlayer.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.android.efix.a;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.w;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.popup.base.FrameF;
import com.xunmeng.pinduoduo.popup.base.LoadResult;
import com.xunmeng.pinduoduo.popup.constant.RenderType;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.g.b;
import com.xunmeng.pinduoduo.popup.highlayer.b.c;
import com.xunmeng.pinduoduo.popup.highlayer.f;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.template.base.h;
import com.xunmeng.pinduoduo.popup.view.UniPopupRoot;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class HighLayerView extends UniPopupRoot {

    /* renamed from: a  reason: collision with root package name */
    public static a f19508a;
    private Boolean A;
    protected com.xunmeng.pinduoduo.popup.template.highlayer.a b;
    protected Fragment c;
    protected f d;
    protected List<FrameF> e;
    protected boolean f;
    protected e g;
    private boolean w;
    private Bitmap x;
    private c y;
    private int z;

    private Fragment B(String str) {
        com.android.efix.e c = d.c(new Object[]{str}, this, f19508a, false, 10740);
        if (c.f1422a) {
            return (Fragment) c.b;
        }
        String templateId = getTemplate().getPopupEntity().getTemplateId();
        if (TextUtils.isEmpty(templateId)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xR", "0");
            return null;
        }
        e eVar = this.g;
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xS", "0");
            return null;
        }
        Activity activity = eVar.getActivity();
        if (activity == null) {
            return null;
        }
        PopupEntity popupEntity = getTemplate().getPopupEntity();
        Fragment fragment = (Fragment) Router.build(str).getFragment(activity);
        if (fragment == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074xT", "0");
            return null;
        }
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            arguments.remove(BaseFragment.EXTRA_KEY_PROPS);
        }
        Bundle bundle = new Bundle();
        ForwardProps forwardProps = new ForwardProps(templateId);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_id", popupEntity.getRenderId());
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, popupEntity.getTemplateId());
            jSONObject.put("POPUP_ID", getTemplate().getId());
        } catch (JSONException e) {
            PLog.logE("Pdd.HighLayerView", e.getMessage(), "0");
        }
        forwardProps.setProps(jSONObject.toString());
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        fragment.setArguments(bundle);
        return fragment;
    }

    private boolean D(int i, int i2) {
        com.android.efix.e c = d.c(new Object[]{new Integer(i), new Integer(i2)}, this, f19508a, false, 10755);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        List<FrameF> list = this.e;
        if (list == null || l.u(list) == 0) {
            return true;
        }
        int px2dip = ScreenUtil.px2dip(i);
        int px2dip2 = ScreenUtil.px2dip(i2);
        Iterator V = l.V(list);
        while (V.hasNext()) {
            if (((FrameF) V.next()).contains(px2dip, px2dip2)) {
                return true;
            }
        }
        return false;
    }

    private boolean E() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10758);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = this.A;
        if (bool != null) {
            return p.g(bool);
        }
        this.A = false;
        if (this.b.getPopLayer().l() == RenderType.H5) {
            this.A = Boolean.valueOf(b.j());
        }
        return p.g(this.A);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = d.c(new Object[]{motionEvent}, this, f19508a, false, 10731);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        c cVar = this.y;
        if (cVar != null) {
            cVar.a(motionEvent);
        }
        if (i()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0 || action == 4) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.f = C(this, x, y);
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074xo\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.b.getPopupEntity().getPopupName(), Boolean.valueOf(this.f), Integer.valueOf(x), Integer.valueOf(y));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean getUserVisibleHint() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10757);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Fragment fragment = this.c;
        if (fragment instanceof BaseFragment) {
            return fragment.getUserVisibleHint();
        }
        return false;
    }

    public void h(e eVar) {
        if (d.c(new Object[]{eVar}, this, f19508a, false, 10724).f1422a) {
            return;
        }
        this.g = eVar;
        f fVar = new f();
        fVar.b = true;
        fVar.f19431a = true;
        setHighLayerOptions(fVar);
    }

    public boolean i() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10727);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (com.xunmeng.pinduoduo.popup.constant.a.b(getTemplate().getPopupEntity()) && this.d.e) {
            return this.b.getPopLayer().l() == RenderType.LEGO || this.b.getPopLayer().l() == RenderType.NATIVE;
        }
        return false;
    }

    public boolean j() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10736);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Fragment fragment = this.c;
        if (fragment instanceof BaseFragment) {
            return ((BaseFragment) fragment).onBackPressed();
        }
        return false;
    }

    public LoadResult k() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10745);
        if (c.f1422a) {
            return (LoadResult) c.b;
        }
        if (com.xunmeng.pinduoduo.popup.constant.a.f(this.b.getPopupEntity())) {
            return l();
        }
        if (com.xunmeng.pinduoduo.popup.constant.a.g(this.b.getPopupEntity())) {
            return n();
        }
        return m();
    }

    public LoadResult l() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10747);
        if (c.f1422a) {
            return (LoadResult) c.b;
        }
        ForwardProps forwardProps = new ForwardProps(getTemplate().h());
        forwardProps.setType("uni_popup");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_id", getTemplate().getPopupEntity().getRenderId());
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, getTemplate().h());
            jSONObject.put("POPUP_ID", getPopupTemplate().getId());
            jSONObject.put("activity_style_", 1);
        } catch (JSONException e) {
            PLog.logE("Pdd.HighLayerView", e.getMessage(), "0");
        }
        forwardProps.setProps(jSONObject.toString());
        HashMap hashMap = new HashMap();
        Map<String, String> hostPageContext = getTemplate().getHostPageContext();
        if (!ac.c(hostPageContext)) {
            hashMap.putAll(hostPageContext);
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        bundle.putSerializable("support_transition_animation_in_mask_activity", true);
        Router.build("NewPageMaskActivity").with(bundle).anim(0, 0).go(this.r.getPopupTemplateHost().getActivity());
        return LoadResult.SUCCESS;
    }

    public LoadResult m() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10748);
        if (c.f1422a) {
            return (LoadResult) c.b;
        }
        e eVar = this.g;
        if (eVar == null) {
            return LoadResult.FAILURE;
        }
        FragmentManager fragmentManager = eVar.getFragmentManager();
        if (fragmentManager == null) {
            return LoadResult.FAILURE;
        }
        Fragment B = B("uni_popup");
        if (!(B instanceof BaseFragment)) {
            return LoadResult.FAILURE;
        }
        this.c = (BaseFragment) B;
        try {
            fragmentManager.beginTransaction().add(getId(), B).commitNowAllowingStateLoss();
            return LoadResult.SUCCESS;
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074y4\u0005\u0007%s", "0", l.s(e));
            if (e instanceof IllegalStateException) {
                return LoadResult.RETRY_LATER;
            }
            com.xunmeng.pinduoduo.popup.base.f.b("Pdd.HighLayerView", e, getTemplate().getPopupEntity());
            return LoadResult.FAILURE;
        }
    }

    public LoadResult n() {
        com.android.efix.e c = d.c(new Object[0], this, f19508a, false, 10749);
        if (c.f1422a) {
            return (LoadResult) c.b;
        }
        e eVar = this.g;
        if (eVar == null) {
            return LoadResult.FAILURE;
        }
        FragmentManager fragmentManager = eVar.getFragmentManager();
        if (fragmentManager == null) {
            return LoadResult.FAILURE;
        }
        Fragment B = B("popup_dialog");
        if (!(B instanceof DialogFragment)) {
            return LoadResult.FAILURE;
        }
        this.c = B;
        try {
            fragmentManager.beginTransaction().add(B, "popup_dialog").commitNowAllowingStateLoss();
            return LoadResult.SUCCESS;
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yE\u0005\u0007%s", "0", l.s(e));
            if (e instanceof IllegalStateException) {
                return LoadResult.RETRY_LATER;
            }
            com.xunmeng.pinduoduo.popup.base.f.b("Pdd.HighLayerView", e, getTemplate().getPopupEntity());
            return LoadResult.FAILURE;
        }
    }

    public void o(String str, JSONObject jSONObject) {
        if (d.c(new Object[]{str, jSONObject}, this, f19508a, false, 10750).f1422a) {
            return;
        }
        Fragment fragment = this.c;
        if (fragment instanceof h) {
            ((h) fragment).b(str, jSONObject);
            return;
        }
        com.xunmeng.pinduoduo.popup.base.h templateDelegate = this.b.getTemplateDelegate();
        if (templateDelegate != null) {
            templateDelegate.e(str, jSONObject);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = d.c(new Object[]{motionEvent}, this, f19508a, false, 10729);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return this.f;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.android.efix.e c = d.c(new Object[]{motionEvent}, this, f19508a, false, 10734);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (i()) {
            return false;
        }
        return !this.f;
    }

    public void p() {
        if (d.c(new Object[0], this, f19508a, false, 10751).f1422a) {
            return;
        }
        e eVar = this.g;
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074xS", "0");
            return;
        }
        FragmentManager fragmentManager = eVar.getFragmentManager();
        if (fragmentManager != null && this.c != null) {
            try {
                fragmentManager.beginTransaction().remove(this.c).commitNowAllowingStateLoss();
            } catch (Exception e) {
                PLog.logE("Pdd.HighLayerView", "[unloadFragment]" + l.s(e), "0");
                try {
                    fragmentManager.beginTransaction().remove(this.c).commitAllowingStateLoss();
                } catch (Exception e2) {
                    PLog.logE("Pdd.HighLayerView", "[unloadFragment] exception" + l.s(e2), "0");
                }
            }
        }
    }

    public void q() {
        Page c;
        if (!d.c(new Object[0], this, f19508a, false, 10759).f1422a && (this.c instanceof h) && E() && (c = ((h) this.c).c()) != null) {
            c.aa(true);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zo", "0");
        }
    }

    public void setHighLayerOptions(f fVar) {
        if (d.c(new Object[]{fVar}, this, f19508a, false, 10753).f1422a) {
            return;
        }
        if (fVar == null) {
            fVar = new f();
        }
        this.d = fVar;
    }

    public void setHitTestingArea(List<FrameF> list) {
        if (d.c(new Object[]{list}, this, f19508a, false, 10754).f1422a) {
            return;
        }
        this.e = list;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074zm\u0005\u0007%s", "0", list);
    }

    public void setTemplate(com.xunmeng.pinduoduo.popup.template.highlayer.a aVar) {
        if (d.c(new Object[]{aVar}, this, f19508a, false, 10738).f1422a) {
            return;
        }
        this.b = aVar;
        this.y = aVar.getGesture();
    }

    public void setUserVisibleHint(boolean z) {
        if (!d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f19508a, false, 10756).f1422a && (this.c instanceof BaseFragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074zn\u0005\u0007%s", "0", Boolean.valueOf(z));
            this.c.setUserVisibleHint(z);
        }
    }

    private boolean C(View view, int i, int i2) {
        Page c;
        com.android.efix.e c2 = d.c(new Object[]{view, new Integer(i), new Integer(i2)}, this, f19508a, false, 10752);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (getAlphaThresholdHex() >= 255) {
            return true;
        }
        if (getAlphaThresholdHex() < 0) {
            return false;
        }
        if (this.w && !D(i, i2)) {
            return true;
        }
        if (this.z == 0) {
            com.xunmeng.pinduoduo.popup.r.a.d(this.b);
        }
        try {
            if ((this.c instanceof h) && E() && (c = ((h) this.c).c()) != null) {
                int Z = c.Z(i, i2);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074yQ\u0005\u0007%s\u0005\u0007%s", "0", this.b.getPopupEntity().getPopupName(), Integer.valueOf(Z));
                if (Z >= 0) {
                    if (Z > getAlphaThresholdHex()) {
                        return false;
                    }
                    return true;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074yR", "0");
            }
            int i3 = this.z + 1;
            this.z = i3;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yS\u0005\u0007%s\u0005\u0007%s", "0", this.b.getPopupEntity().getPopupName(), Integer.valueOf(i3));
            Bitmap bitmap = this.x;
            if (bitmap == null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.x = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
                } else {
                    this.x = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                }
            } else {
                bitmap.eraseColor(0);
            }
            Canvas canvas = new Canvas(this.x);
            canvas.translate(-i, -i2);
            view.draw(canvas);
            int alpha = Color.alpha(this.x.getPixel(0, 0));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074yT\u0005\u0007%s\u0005\u0007%s", "0", this.b.getPopupEntity().getPopupName(), Integer.valueOf(alpha));
            if (alpha > getAlphaThresholdHex()) {
                return false;
            }
            return true;
        } catch (Exception e) {
            Logger.logE("Pdd.HighLayerView", l.s(e), "0");
            return true;
        }
    }

    public int getAlphaThresholdHex() {
        int i = (int) (this.d.c * 255.0f);
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public void setAlphaThreshold(float f) {
        this.d.c = f;
    }

    public HighLayerView(Context context) {
        super(context);
        this.d = new f();
        this.e = null;
        this.w = TextUtils.equals("true", com.xunmeng.pinduoduo.apollo.a.l().I().e("enable_hit_testing_areas_feature", "true"));
        this.f = false;
        this.z = 0;
        setId(w.a());
    }

    public HighLayerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new f();
        this.e = null;
        this.w = TextUtils.equals("true", com.xunmeng.pinduoduo.apollo.a.l().I().e("enable_hit_testing_areas_feature", "true"));
        this.f = false;
        this.z = 0;
        setId(w.a());
    }

    public HighLayerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.d = new f();
        this.e = null;
        this.w = TextUtils.equals("true", com.xunmeng.pinduoduo.apollo.a.l().I().e("enable_hit_testing_areas_feature", "true"));
        this.f = false;
        this.z = 0;
        setId(w.a());
    }

    public com.xunmeng.pinduoduo.popup.template.highlayer.a getTemplate() {
        return this.b;
    }
}
