package com.xunmeng.pinduoduo.social.common.comment;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentStatus;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PostCommentProcedure extends PostProcedure<y> {
    private static final String SUB_TYPE = "comment";
    private static final String TAG = "PostCommentProcedure";
    private static final String TYPE = "timeline";

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.comment.PostCommentProcedure$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends CMTCallback<JSONObject> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.arch.foundation.a.c f21783a;
        final /* synthetic */ com.xunmeng.pinduoduo.arch.foundation.a.c b;

        AnonymousClass1(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
            this.f21783a = cVar;
            this.b = cVar2;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
            int error_code;
            ((y) PostCommentProcedure.this.request).o(CommentStatus.FAIL);
            y yVar = (y) PostCommentProcedure.this.request;
            if (httpError == null) {
                error_code = -1;
            } else {
                error_code = httpError.getError_code();
            }
            yVar.l = error_code;
            this.b.apply(httpError);
            PostCommentProcedure.report((y) PostCommentProcedure.this.request, httpError);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            ((y) PostCommentProcedure.this.request).l = -1;
            ((y) PostCommentProcedure.this.request).o(CommentStatus.NET_ERROR);
            HttpError httpError = new HttpError();
            httpError.setError_code(-1);
            this.b.apply(httpError);
            PostCommentProcedure.report((y) PostCommentProcedure.this.request, httpError);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: d */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            CommentStatus commentStatus;
            String str;
            JSONObject jSONObject2;
            boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(a.f21785a).j(false));
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(b.f21787a).j(com.pushsdk.a.d);
            y yVar = (y) PostCommentProcedure.this.request;
            if (g) {
                commentStatus = CommentStatus.SUCCESS;
            } else {
                commentStatus = CommentStatus.FAIL;
            }
            yVar.o(commentStatus);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Ye\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(g), str2);
            if (g) {
                String optString = jSONObject.optString("comment_sn");
                String optString2 = jSONObject.optString("broadcast_sn");
                Comment comment = ((y) PostCommentProcedure.this.request).f;
                if (comment != null) {
                    str = comment.getCommentSn();
                    if (!TextUtils.isEmpty(str2)) {
                        comment.setNanoTime(str2);
                    }
                    if (!TextUtils.isEmpty(optString)) {
                        comment.setCommentSn(optString);
                    }
                    comment.setLocal(false);
                } else {
                    str = null;
                }
                try {
                    jSONObject2 = new JSONObject();
                } catch (JSONException e) {
                    e = e;
                    jSONObject2 = null;
                }
                try {
                    jSONObject2.put("comment", JSONFormatUtils.toJson(comment));
                    jSONObject2.put("comment_sn", str);
                    jSONObject2.put("broadcast_sn", optString2);
                } catch (JSONException e2) {
                    e = e2;
                    ThrowableExtension.printStackTrace(e);
                    AMNotification.get().broadcast("moments_update_comment_lego", jSONObject2);
                    this.f21783a.apply(PostCommentProcedure.this.request);
                    PostCommentProcedure.report((y) PostCommentProcedure.this.request, null);
                    return;
                }
                AMNotification.get().broadcast("moments_update_comment_lego", jSONObject2);
                this.f21783a.apply(PostCommentProcedure.this.request);
                PostCommentProcedure.report((y) PostCommentProcedure.this.request, null);
                return;
            }
            HttpError httpError = new HttpError();
            httpError.setError_code(-1);
            this.b.apply(httpError);
            PostCommentProcedure.report((y) PostCommentProcedure.this.request, httpError);
        }
    }

    public static void report(y yVar, HttpError httpError) {
        String error_msg;
        String str;
        if (yVar.n) {
            return;
        }
        a.C0904a h = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(TYPE, "comment").h("page", yVar.v).h(Consts.PAGE_SOURCE, String.valueOf(yVar.g)).h(BaseFragment.EXTRA_KEY_SCENE, String.valueOf(yVar.h)).h(Consts.ERRPR_CODE, String.valueOf(yVar.l));
        if (httpError == null) {
            error_msg = "-1";
        } else {
            error_msg = httpError.getError_msg();
        }
        a.C0904a j = h.n(Consts.ERROR_MSG, error_msg).j("broadcast_sn", yVar.w());
        if (yVar.f != null) {
            str = yVar.f.getConversation();
        } else {
            str = com.pushsdk.a.d;
        }
        j.j("comment_txt", str).o();
    }

    @Override // com.xunmeng.pinduoduo.social.common.p.u
    public void call(com.xunmeng.pinduoduo.arch.foundation.a.c<Object, Object> cVar, com.xunmeng.pinduoduo.arch.foundation.a.c<Object, Object> cVar2) {
        String str = ((y) this.request).d;
        PLog.logI(TAG, "call param is " + str, "0");
        HttpCall.get().method("POST").url(com.xunmeng.pinduoduo.social.common.constant.a.b()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(new AnonymousClass1(cVar, cVar2)).build().execute();
    }

    public PostCommentProcedure(y yVar) {
        super(yVar);
    }
}
