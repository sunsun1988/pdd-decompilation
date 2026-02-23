package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import android.support.v4.app.FragmentActivity;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes4.dex */
public final /* synthetic */ class gf implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f11158a = new gf();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        AlertDialogHelper.build((FragmentActivity) obj).title(ImString.getString((int) R.string.app_chat_group_setting_group_full_alert)).confirm("知道了").showCloseBtn(true).show();
    }

    private gf() {
    }
}
