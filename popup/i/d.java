package com.xunmeng.pinduoduo.popup.i;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.j;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements c {
    private com.aimi.android.common.interfaces.c d;
    private Fragment e;

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a() {
        FragmentActivity activity = this.e.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Activity getActivity() {
        return this.e.getActivity();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public FragmentManager getFragmentManager() {
        return this.e.getChildFragmentManager();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Map<String, String> getPageContext() {
        com.aimi.android.common.interfaces.c cVar = this.d;
        if (cVar != null) {
            return cVar.getPageContext();
        }
        Fragment fragment = this.e;
        if (fragment instanceof com.aimi.android.common.interfaces.c) {
            return ((com.aimi.android.common.interfaces.c) fragment).getPageContext();
        }
        return new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public UniPopupContainer getUniPopupContainer() {
        ViewGroup viewGroup = (ViewGroup) this.e.getView();
        if (viewGroup == null) {
            return null;
        }
        return j.v().b(viewGroup);
    }

    public d(Fragment fragment) {
        this.e = fragment;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean a(PopupEntity popupEntity) {
        Activity activity = getActivity();
        if (activity == null) {
            return false;
        }
        return !activity.isFinishing();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean c() {
        return f.a(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public String getPageSn() {
        String str = (String) l.h(getPageContext(), "page_sn");
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a(e.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void b(e.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean b() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.c
    public Fragment getFragment() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public com.aimi.android.common.interfaces.c getPageContextDelegate() {
        return this.d;
    }
}
