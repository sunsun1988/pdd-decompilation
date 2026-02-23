package com.xunmeng.pinduoduo.social.topic.dialog;

import android.app.Activity;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.interfaces.TopicService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q extends com.xunmeng.pinduoduo.timeline.a.h implements View.OnTouchListener {

    /* renamed from: a  reason: collision with root package name */
    public final Context f22586a;
    private final TopicMoment g;

    @Override // com.xunmeng.pinduoduo.timeline.a.h
    protected void b() {
        ((TopicService) Router.build("app_route_topic_service").getModuleService(TopicService.class)).reportTopicMoment(this.f22586a, this.g, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.dialog.q.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject != null) {
                    String optString = jSONObject.optString(ErrorPayload.STYLE_TOAST);
                    if ((q.this.f22586a instanceof Activity) && !TextUtils.isEmpty(optString)) {
                        ActivityToastUtil.showActivityToast((Activity) q.this.f22586a, optString);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i, httpError, str);
                if (q.this.f22586a instanceof Activity) {
                    ActivityToastUtil.showActivityToast((Activity) q.this.f22586a, ImString.getString((int) R.string.app_social_topic_network_error));
                }
            }
        });
        al.a(this.f22586a, this.g).pageElSn(7127117).click().track();
    }

    public q(Context context, int i, TopicMoment topicMoment) {
        super(context, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.c_0");
        this.f22586a = context;
        this.g = topicMoment;
        TextView textView = (TextView) this.o.findViewById(R.id.pdd_res_0x7f09180b);
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_social_topic_report_moment));
            textView.setTextColor(ContextCompat.getColor(context, R.color.pdd_res_0x7f060361));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void c() {
        super.c();
        al.a(this.f22586a, this.g).pageElSn(7127117).impr().track();
    }
}
