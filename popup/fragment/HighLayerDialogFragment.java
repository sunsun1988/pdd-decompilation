package com.xunmeng.pinduoduo.popup.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.e;
import com.xunmeng.pinduoduo.popup.base.f;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.h;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.safemode.o;
import com.xunmeng.router.Router;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class HighLayerDialogFragment extends DialogFragment implements h {

    /* renamed from: a  reason: collision with root package name */
    public static String f19416a = "UniPopup.HighLayerDialogFragment";
    private PopupEntity f;
    private com.xunmeng.pinduoduo.popup.template.highlayer.a h;
    private e i;
    private BaseFragment j;
    private View e = null;
    private View g = null;

    @Override // com.xunmeng.pinduoduo.popup.template.base.h
    public void b(String str, JSONObject jSONObject) {
        BaseFragment baseFragment = this.j;
        if (baseFragment instanceof h) {
            ((h) baseFragment).b(str, jSONObject);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.h
    public Page c() {
        BaseFragment baseFragment = this.j;
        if (baseFragment instanceof h) {
            return ((h) baseFragment).c();
        }
        return null;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Logger.logI(f19416a, "\u0005\u00071lx", "0");
        if (this.h == null) {
            return null;
        }
        View view = this.e;
        if (view != null) {
            return view;
        }
        if (getDialog() != null) {
            setCancelable(false);
            getDialog().setOnKeyListener(new DialogInterface.OnKeyListener(this) { // from class: com.xunmeng.pinduoduo.popup.fragment.a

                /* renamed from: a  reason: collision with root package name */
                private final HighLayerDialogFragment f19420a;

                @Override // android.content.DialogInterface.OnKeyListener
                public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return this.f19420a.d(dialogInterface, i, keyEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19420a = this;
                }
            });
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c08e3, (ViewGroup) null);
        this.e = inflate;
        if (inflate != null) {
            this.g = inflate.findViewById(R.id.pdd_res_0x7f091c8c);
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean d(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        boolean z;
        if (4 != keyEvent.getKeyCode() || keyEvent.getAction() != 1) {
            return false;
        }
        Logger.logI(f19416a, "\u0005\u00074u5\u0005\u0007%s", "0", this.h);
        if (this.j != null) {
            Logger.logI(f19416a, "\u0005\u00074u6", "0");
            z = this.j.onBackPressed();
        } else {
            com.xunmeng.pinduoduo.popup.template.highlayer.a aVar = this.h;
            if (aVar != null) {
                Logger.logI(f19416a, "\u0005\u00074u7\u0005\u0007%s", "0", aVar);
                this.h.dismiss();
            } else {
                dismissAllowingStateLoss();
            }
            z = true;
        }
        if (!z) {
            Logger.logW(f19416a, "\u0005\u00074ub", "0");
            com.xunmeng.pinduoduo.popup.template.highlayer.a aVar2 = this.h;
            if (aVar2 != null) {
                Logger.logW(f19416a, "\u0005\u00074uc\u0005\u0007%s", "0", aVar2);
                this.h.dismiss();
            } else {
                dismissAllowingStateLoss();
            }
        }
        return true;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f11021b);
        Logger.logI(f19416a, "\u0005\u00071l5", "0");
        if (o.e.k() > 0) {
            dismissAllowingStateLoss();
            return;
        }
        e h = e.h(getArguments());
        this.i = h;
        if (h != null) {
            this.h = (com.xunmeng.pinduoduo.popup.template.highlayer.a) j.c().k(this.i.u());
        }
        Logger.logI(f19416a, "\u0005\u00074sG\u0005\u0007%s", "0", this.h);
        if (bundle != null) {
            Logger.logW(f19416a, "\u0005\u00074sN", "0");
            dismissAllowingStateLoss();
            return;
        }
        com.xunmeng.pinduoduo.popup.template.highlayer.a aVar = this.h;
        if (aVar != null && aVar.getPopupState() == PopupState.LOADING) {
            this.f = this.h.getPopupEntity();
            this.h.addTemplateListener(new l() { // from class: com.xunmeng.pinduoduo.popup.fragment.HighLayerDialogFragment.1
                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
                    HighLayerDialogFragment.this.dismissAllowingStateLoss();
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
                    m.d(this, cVar, i, str);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
                    m.e(this, cVar, popupState, popupState2);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
                    m.h(this, cVar, str, str2);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
                    m.f(this, cVar);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
                    m.a(this, cVar, forwardModel);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
                    m.b(this, cVar, i);
                }

                @Override // com.xunmeng.pinduoduo.popup.template.base.l
                public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
                    m.c(this, cVar, z);
                }
            });
            return;
        }
        Logger.logI(f19416a, "\u0005\u00074sO", "0");
        dismissAllowingStateLoss();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Logger.logI(f19416a, "\u0005\u00071lZ", "0");
        this.h = null;
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        Logger.logI(f19416a, "\u0005\u00071Lr", "0");
        if (this.h == null || this.f == null || this.j != null) {
            return;
        }
        BaseFragment baseFragment = (BaseFragment) Router.build("uni_popup").getFragment(this);
        this.j = baseFragment;
        if (baseFragment == null) {
            Logger.logW(f19416a, "\u0005\u00074tx", "0");
            this.h.dismissWithError(630600, "error when load uni_popup fragment in dialogWindow");
            dismissAllowingStateLoss();
            return;
        }
        Bundle arguments = baseFragment.getArguments();
        if (arguments != null) {
            arguments.remove(BaseFragment.EXTRA_KEY_PROPS);
        }
        Bundle bundle2 = new Bundle();
        ForwardProps forwardProps = new ForwardProps(this.f.getTemplateId());
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("render_id", this.f.getRenderId());
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, this.f.getTemplateId());
            jSONObject.put("POPUP_ID", this.h.getId());
        } catch (JSONException e) {
            PLog.logE(f19416a, e.getMessage(), "0");
        }
        forwardProps.setProps(jSONObject.toString());
        bundle2.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        this.j.setArguments(bundle2);
        try {
            getChildFragmentManager().beginTransaction().add(this.g.getId(), this.j).commitNowAllowingStateLoss();
        } catch (Exception e2) {
            f.b(f19416a, e2, this.f);
        }
    }
}
