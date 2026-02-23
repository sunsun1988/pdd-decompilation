package com.xunmeng.pinduoduo.social.topic.c;

import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.timeline.a.h;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends RecyclerView.ViewHolder implements com.xunmeng.pinduoduo.social.common.k.d {
    protected PDDFragment e;
    protected final int f;

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public boolean L_() {
        PDDFragment pDDFragment = this.e;
        if (pDDFragment != null && pDDFragment.isAdded() && !com.xunmeng.pinduoduo.util.a.c(this.itemView.getContext())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public Object c() {
        PDDFragment pDDFragment = this.e;
        if (pDDFragment != null) {
            return pDDFragment.requestTag();
        }
        return null;
    }

    public void g(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        if (z) {
            layoutParams.height = -2;
            layoutParams.width = -1;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            layoutParams.height = 0;
            layoutParams.width = 0;
        }
        this.itemView.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h(final Comment comment, final TopicMoment topicMoment) {
        com.xunmeng.pinduoduo.social.topic.dialog.p pVar = new com.xunmeng.pinduoduo.social.topic.dialog.p(this.itemView.getContext(), R.layout.pdd_res_0x7f0c072c);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.social.topic.dialog.b_3");
        pVar.a(new h.a() { // from class: com.xunmeng.pinduoduo.social.topic.c.a.1
            @Override // com.xunmeng.pinduoduo.timeline.a.h.a
            public void d(boolean z) {
                a.this.i(comment, topicMoment);
            }
        });
        pVar.d = true;
        pVar.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean k(User user) {
        if (user == null) {
            return false;
        }
        return com.xunmeng.pinduoduo.timeline.extension.b.b.a(user.getScid());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> l() {
        HashMap hashMap = new HashMap();
        PDDFragment pDDFragment = this.e;
        if (pDDFragment != null) {
            hashMap.putAll(pDDFragment.getPageContext());
        }
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a(View view) {
        super(view);
        this.f = ScreenUtil.dip2px(12.0f);
        if (view.getContext() instanceof BaseActivity) {
            Fragment currentFragment = ((BaseActivity) view.getContext()).currentFragment();
            if (currentFragment instanceof PDDFragment) {
                this.e = (PDDFragment) currentFragment;
            }
        }
    }

    protected void i(final Comment comment, final TopicMoment topicMoment) {
        j(comment);
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("post_sn", com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(b.f22434a).j(com.pushsdk.a.d));
            jSONObject.put("comment_sn", comment.getCommentSn());
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.social.topic.e.g.a().f(StringUtil.get32UUID(), comment.getCommentSn(), new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.c.a.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                if (jSONObject2 != null && jSONObject2.optBoolean("executed") && a.this.L_()) {
                    if (topicMoment == null) {
                        return;
                    }
                    Message0 message0 = new Message0("PDD_topic_delete_comment_to_remind");
                    message0.put("post_sn", topicMoment.getPostSn());
                    message0.put("comment_sn", comment.getCommentSn());
                    MessageCenter.getInstance().send(message0);
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_deleted));
                    com.xunmeng.pinduoduo.social.topic.b.c.a(com.xunmeng.pinduoduo.social.topic.constant.a.l(), jSONObject2);
                    return;
                }
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_social_common_base_request_fail));
                com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.l(), jSONObject2, -1, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                super.onErrorWithOriginResponse(i, httpError, str);
                if (httpError != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.l(), jSONObject, httpError.getError_code(), httpError.getError_msg());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (exc != null) {
                    com.xunmeng.pinduoduo.social.topic.b.c.b(com.xunmeng.pinduoduo.social.topic.constant.a.l(), jSONObject, -1, com.xunmeng.pinduoduo.aop_defensor.l.s(exc));
                }
            }
        });
    }

    protected void j(Comment comment) {
    }

    @Override // com.xunmeng.pinduoduo.social.common.k.d
    public Fragment d() {
        return this.e;
    }
}
