package com.xunmeng.pinduoduo.popup.i;

import android.app.Activity;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.i.e;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements e {
    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Map<String, String> getPageContext() {
        return new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean c() {
        return f.a(this);
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public Activity getActivity() {
        return com.xunmeng.pinduoduo.aa.a.a().c();
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public FragmentManager getFragmentManager() {
        Activity c = com.xunmeng.pinduoduo.aa.a.a().c();
        if (c instanceof FragmentActivity) {
            return ((FragmentActivity) c).getSupportFragmentManager();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a(e.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean a(PopupEntity popupEntity) {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void b(e.b bVar) {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public void a() {
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public boolean b() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public com.aimi.android.common.interfaces.c getPageContextDelegate() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public String getPageSn() {
        return "-10001";
    }

    @Override // com.xunmeng.pinduoduo.popup.i.e
    public UniPopupContainer getUniPopupContainer() {
        return null;
    }
}
