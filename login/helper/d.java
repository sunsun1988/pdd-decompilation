package com.xunmeng.pinduoduo.login.helper;

import android.support.v4.app.Fragment;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.api_login.interfaces.h;
import com.xunmeng.pinduoduo.api_login.interfaces.i;
import com.xunmeng.pinduoduo.api_login.interfaces.j;
import com.xunmeng.pinduoduo.login.login_view.LoginViewStyleFiveImpl;
import com.xunmeng.pinduoduo.login.login_view.LoginViewStyleOneImpl;
import com.xunmeng.pinduoduo.login.login_view.LoginViewStyleThreeImpl;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements com.xunmeng.pinduoduo.api_login.interfaces.d {
    @Override // com.xunmeng.pinduoduo.api_login.interfaces.d
    public com.xunmeng.pinduoduo.api_login.interfaces.e a(Fragment fragment, String str) {
        return new LoginMethodsImpl(fragment, str);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.d
    public com.xunmeng.pinduoduo.api_login.interfaces.g b() {
        return new g();
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.d
    public i c(Fragment fragment, ViewGroup viewGroup, String str) {
        return new LoginViewStyleOneImpl(fragment, viewGroup, str);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.d
    public j d(Fragment fragment, ViewGroup viewGroup, String str) {
        return new LoginViewStyleThreeImpl(fragment, viewGroup, str);
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.d
    public h e(Fragment fragment, ViewGroup viewGroup, String str) {
        return new LoginViewStyleFiveImpl(fragment, viewGroup, str);
    }
}
