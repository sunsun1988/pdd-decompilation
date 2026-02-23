package com.xunmeng.pinduoduo.friend;

import com.xunmeng.pinduoduo.app_base_ui.widget.ErrorStateView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes4.dex */
public final /* synthetic */ class ag implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    static final com.xunmeng.pinduoduo.arch.foundation.a.a b = new ag();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        ((ErrorStateView) obj).setRequestFailedHint(ImString.getString((int) R.string.app_friend_contact_risk_error_msg));
    }

    private ag() {
    }
}
