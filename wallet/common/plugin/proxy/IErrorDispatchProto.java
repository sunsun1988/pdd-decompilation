package com.xunmeng.pinduoduo.wallet.common.plugin.proxy;

import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public interface IErrorDispatchProto {
    IErrorDispatchProto addInterceptor(int i, ErrorMethodInvoker errorMethodInvoker);

    IErrorDispatchProto addInterceptor(ErrorInterceptor errorInterceptor);

    void handle(ErrorInfo errorInfo, ErrorMethodInvoker errorMethodInvoker);
}
