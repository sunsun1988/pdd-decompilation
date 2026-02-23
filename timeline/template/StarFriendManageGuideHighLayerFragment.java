package com.xunmeng.pinduoduo.timeline.template;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class StarFriendManageGuideHighLayerFragment extends PDDHighLayerFragment {
    private void g(int i) {
        final CompleteModel completeModel = new CompleteModel();
        completeModel.type = i;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(completeModel) { // from class: com.xunmeng.pinduoduo.timeline.template.e
            private final CompleteModel b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.popup.highlayer.b) obj).g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = completeModel;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c064d, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.d == null) {
            g(0);
            return;
        }
        String str = this.d.d().data;
        if (TextUtils.isEmpty(str)) {
            g(0);
            return;
        }
        JsonObject jsonObject = null;
        try {
            jsonObject = (JsonObject) JSONFormatUtils.fromJson(str, JsonObject.class);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        String e2 = com.xunmeng.pinduoduo.social.common.util.c.e(jsonObject, "tip_text");
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pd", "0");
            g(0);
        } else if (this.d.a()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pe", "0");
            Message0 message0 = new Message0("MOMENTS_PROFILE_STAR_FRIEND_MANAGE_TIP_SHOW");
            message0.put("tip_text", e2);
            MessageCenter.getInstance().send(message0);
            g(0);
        }
    }
}
