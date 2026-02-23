package com.xunmeng.pinduoduo.social.topic.interfaces;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.router.preload.IPreloadListener;
import com.xunmeng.pinduoduo.social.topic.d.l;
import com.xunmeng.pinduoduo.social.topic.e.e;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicHomePreloadListener implements IPreloadListener {
    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public void preload(Bundle bundle) {
        ForwardProps forwardProps;
        if (bundle != null) {
            forwardProps = (ForwardProps) bundle.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
        } else {
            forwardProps = null;
        }
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                JSONObject jSONObject = new JSONObject(forwardProps.getProps());
                String optString = jSONObject.optString("tab_id");
                String optString2 = jSONObject.optString("topic_rec_trace_id");
                String optString3 = jSONObject.optString("comment_sn");
                String optString4 = jSONObject.optString("main_comment_sn");
                String optString5 = jSONObject.optString("source_post_sn");
                String optString6 = jSONObject.optString("topic_entrance_scene");
                String optString7 = jSONObject.optString("top_posts");
                String optString8 = jSONObject.optString("soc_from");
                e eVar = new e();
                String u = com.xunmeng.pinduoduo.t.a.u();
                l.b().f22570a = u;
                eVar.a(null, null, optString5, optString3, optString4, optString6, optString, optString2, null, u, bundle, optString8, optString7);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean csEnable() {
        return com.xunmeng.pinduoduo.router.preload.a.c(this);
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean enable() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public String owner() {
        return "pxq_public_topic_page";
    }

    @Override // com.xunmeng.pinduoduo.router.preload.IPreloadListener
    public boolean radical() {
        return true;
    }
}
