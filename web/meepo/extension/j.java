package com.xunmeng.pinduoduo.web.meepo.extension;

import com.aimi.android.common.callback.ICommonCallBack;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final /* synthetic */ class j implements ICommonCallBack {

    /* renamed from: a  reason: collision with root package name */
    static final ICommonCallBack f26023a = new j();

    @Override // com.aimi.android.common.callback.ICommonCallBack
    public void invoke(int i, Object obj) {
        PageCustomConfigSubscriber.lambda$onPageStarted$0$PageCustomConfigSubscriber(i, (JSONObject) obj);
    }

    private j() {
    }
}
