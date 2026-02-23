package com.xunmeng.pinduoduo.chat.biz.selectFile;

import android.app.Activity;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    static final View.OnClickListener f9693a = new c();

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActivityToastUtil.showActivityToast((Activity) view.getContext(), "不可发送该类型文件");
    }

    private c() {
    }
}
