package com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.android_ui.red_packet.RedPacketDialogInterface;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public RedPacketDialogInterface f7485a;
    public boolean b;

    public void c(String str, HashMap<String, String> hashMap, final String str2) {
        if (this.b) {
            return;
        }
        this.b = true;
        HttpCall.get().method("POST").tag(str).url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/mall_red_packet_activity/take_prize").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<RedPacketTakePrize>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.widget.red_packet_view.d.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RedPacketTakePrize redPacketTakePrize) {
                d.this.b = false;
                if (redPacketTakePrize != null && d.this.f7485a != null) {
                    if (redPacketTakePrize.errorCodeToLink()) {
                        d.this.f7485a.responseSuccess(str2);
                    } else if (redPacketTakePrize.getErrorCode() > 0) {
                        d.this.f7485a.responseFail();
                    } else if (redPacketTakePrize.getErrorCode() < 0) {
                        d.this.f7485a.responseSuccess(str2);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (d.this.f7485a != null) {
                    d.this.f7485a.responseFail();
                }
                d.this.b = false;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                if (d.this.f7485a != null) {
                    d.this.f7485a.responseFail();
                }
                d.this.b = false;
            }
        }).build().execute();
    }

    public d(RedPacketDialogInterface redPacketDialogInterface) {
        this.f7485a = redPacketDialogInterface;
    }
}
