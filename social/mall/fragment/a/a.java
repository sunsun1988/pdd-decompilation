package com.xunmeng.pinduoduo.social.mall.fragment.a;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.mall.entity.MallMomentListData;
import com.xunmeng.pinduoduo.social.mall.entity.RecMallMoment;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.e;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.social.mall.base.fragment.a.a<com.xunmeng.pinduoduo.social.mall.fragment.b.a> {
    private int i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(int i, MallMomentListData mallMomentListData) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        if (mallMomentListData != null) {
            if (!z) {
                this.i = 0;
            }
            if (l.u(mallMomentListData.getBroadcastList()) > 0) {
                List<RecMallMoment> broadcastList = mallMomentListData.getBroadcastList();
                com.xunmeng.pinduoduo.social.mall.c.d.a(broadcastList);
                for (int i2 = 0; i2 < l.u(broadcastList); i2++) {
                    RecMallMoment recMallMoment = (RecMallMoment) l.y(broadcastList, i2);
                    recMallMoment.setIndex(this.i + i2);
                    recMallMoment.getBroadcast().setIndex(recMallMoment.getIndex());
                    recMallMoment.getBroadcast().setJumpUrl(recMallMoment.getJumpUrl());
                    recMallMoment.getBroadcast().setIRec(recMallMoment.getIRec());
                }
            }
            if (z) {
                this.i += l.u(mallMomentListData.getBroadcastList());
            } else {
                this.i = l.u(mallMomentListData.getBroadcastList());
            }
        }
        if (this.b != 0) {
            ((com.xunmeng.pinduoduo.social.mall.fragment.b.a) this.b).y(mallMomentListData, z);
        }
    }

    public void g(String str, String str2, final int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(str)) {
                str = com.pushsdk.a.d;
            }
            jSONObject.put("mall_id", str);
            if (TextUtils.isEmpty(str2)) {
                str2 = com.pushsdk.a.d;
            }
            jSONObject.put("list_id", str2);
            jSONObject.put("page_index", Math.max(i, 0));
            jSONObject.put("page_size", com.xunmeng.pinduoduo.social.mall.c.b.a());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.f22305a.g(d(), jSONObject.toString(), new ModuleServiceCallback(this, i) { // from class: com.xunmeng.pinduoduo.social.mall.fragment.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f22309a;
            private final int b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f22309a.h(this.b, (MallMomentListData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22309a = this;
                this.b = i;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str3, String str4) {
                e.b(this, i2, str3, str4);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i2, String str3) {
                e.a(this, i2, str3);
            }
        });
    }
}
