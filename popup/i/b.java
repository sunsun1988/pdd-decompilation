package com.xunmeng.pinduoduo.popup.i;

import android.app.Activity;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.j;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements e, e.a {
    private Activity e;
    private String f;
    private com.aimi.android.common.interfaces.c g;

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a() {
        this.e.finish();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean a(PopupEntity popupEntity) {
        return !this.e.isFinishing();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean c() {
        Activity activity = this.e;
        if (activity instanceof LifecycleOwner) {
            return ((LifecycleOwner) activity).getLifecycle().c().isAtLeast(Lifecycle.State.STARTED);
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (!this.e.equals(bVar.e)) {
            return false;
        }
        return TextUtils.equals(getPageSn(), bVar.getPageSn());
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public FragmentManager getFragmentManager() {
        Activity activity = this.e;
        if (activity instanceof FragmentActivity) {
            return ((FragmentActivity) activity).getSupportFragmentManager();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Map<String, String> getPageContext() {
        com.aimi.android.common.interfaces.c cVar = this.g;
        if (cVar != null) {
            return cVar.getPageContext();
        }
        return com.xunmeng.pinduoduo.popup.u.f.c(this.e);
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public String getPageSn() {
        com.aimi.android.common.interfaces.c cVar = this.g;
        if (cVar != null) {
            return com.xunmeng.pinduoduo.popup.u.f.e(cVar);
        }
        String str = this.f;
        if (str != null) {
            return str;
        }
        return com.xunmeng.pinduoduo.popup.u.f.a(this.e);
    }

    public int hashCode() {
        int i;
        int q = l.q(this.e) * 31;
        com.aimi.android.common.interfaces.c cVar = this.g;
        if (cVar != null) {
            i = l.q(cVar);
        } else {
            i = 0;
        }
        return q + i;
    }

    public b(Activity activity) {
        this.e = activity;
    }

    public b(Activity activity, String str) {
        this.e = activity;
        this.f = str;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public UniPopupContainer getUniPopupContainer() {
        return j.v().d(getActivity(), getPageSn());
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a(e.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void b(e.b bVar) {
    }

    public void d(com.aimi.android.common.interfaces.c cVar) {
        this.g = cVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean b() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Activity getActivity() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public com.aimi.android.common.interfaces.c getPageContextDelegate() {
        return this.g;
    }
}
