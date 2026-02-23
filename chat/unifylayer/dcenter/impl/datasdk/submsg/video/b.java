package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.video;

import com.aimi.android.common.util.ActivityToastUtil;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f13121a = new b();

    private b() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.util.a.f().g(), "不支持发送短于1秒的视频");
    }
}
