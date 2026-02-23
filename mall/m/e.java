package com.xunmeng.pinduoduo.mall.m;

import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes5.dex */
public final /* synthetic */ class e implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    static final Runnable f17794a = new e();

    private e() {
    }

    @Override // java.lang.Runnable
    public void run() {
        ToastUtil.showCustomToast(ImString.get(R.string.app_mall_browse_red_packet_net_error_toast));
    }
}
