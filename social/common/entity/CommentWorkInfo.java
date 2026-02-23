package com.xunmeng.pinduoduo.social.common.entity;

import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.timeline.work.model.WorkInfo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommentWorkInfo {
    @SerializedName("broadcast_sn")
    private String broadcastSn;
    @SerializedName("comment_id")
    private String commentId;
    @SerializedName("comment_sn")
    private String commentSn;
    @SerializedName("conversation_info")
    private List<ConversationInfo> conversationInfos;
    private HttpError error;
    private String id;
    @SerializedName("post_sn")
    private String postSn;
    @SerializedName("request_nano_time")
    private String requestNanoTime;
    private String scid;
    private int state;
    private String success;
    private long timestamp;

    public static CommentWorkInfo parseInputData(final WorkInfo workInfo) {
        JSONObject jSONObject = null;
        try {
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(workInfo).h(a.f21810a).j(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str)) {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        final String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(c.f21812a).j(com.pushsdk.a.d);
        final String str3 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(d.f21813a).j(com.pushsdk.a.d);
        CommentWorkInfo commentWorkInfo = (CommentWorkInfo) JSONFormatUtils.fromJson((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(b.f21811a).j(com.pushsdk.a.d), CommentWorkInfo.class);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentWorkInfo).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(workInfo, str2, str3) { // from class: com.xunmeng.pinduoduo.social.common.entity.e
            private final WorkInfo b;
            private final String c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                CommentWorkInfo.lambda$parseInputData$3$CommentWorkInfo(this.b, this.c, this.d, (CommentWorkInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = workInfo;
                this.c = str2;
                this.d = str3;
            }
        });
        return commentWorkInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CommentWorkInfo commentWorkInfo = (CommentWorkInfo) obj;
        if (this.state != commentWorkInfo.state) {
            return false;
        }
        return com.xunmeng.pinduoduo.arch.foundation.b.e.c(this.id, commentWorkInfo.id);
    }

    public List<ConversationInfo> getConversationInfos() {
        if (this.conversationInfos == null) {
            this.conversationInfos = new ArrayList(0);
        }
        return this.conversationInfos;
    }

    public int hashCode() {
        int i;
        String str = this.id;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        return (i * 31) + this.state;
    }

    public String toString() {
        return "CommentWorkInfo{id='" + this.id + "', scid='" + this.scid + "', timestamp=" + this.timestamp + ", state=" + this.state + ", conversationInfos=" + this.conversationInfos + ", requestNanoTime='" + this.requestNanoTime + "', error=" + this.error + ", commentId='" + this.commentId + "'}";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$parseInputData$3$CommentWorkInfo(WorkInfo workInfo, String str, String str2, CommentWorkInfo commentWorkInfo) {
        commentWorkInfo.setId(workInfo.getId());
        commentWorkInfo.setRequestNanoTime(str);
        commentWorkInfo.setState(workInfo.getState());
        commentWorkInfo.setCommentSn(str2);
        if (workInfo.getState() == 4) {
            commentWorkInfo.setError((HttpError) JSONFormatUtils.fromJson(workInfo.getOutput(), HttpError.class));
        } else if (workInfo.getState() == 3) {
            commentWorkInfo.setSuccess(workInfo.getOutput());
        }
    }

    public void setBroadcastSn(String str) {
        this.broadcastSn = str;
    }

    public void setCommentId(String str) {
        this.commentId = str;
    }

    public void setCommentSn(String str) {
        this.commentSn = str;
    }

    public void setConversationInfos(List<ConversationInfo> list) {
        this.conversationInfos = list;
    }

    public void setError(HttpError httpError) {
        this.error = httpError;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setPostSn(String str) {
        this.postSn = str;
    }

    public void setRequestNanoTime(String str) {
        this.requestNanoTime = str;
    }

    public void setScid(String str) {
        this.scid = str;
    }

    public void setState(int i) {
        this.state = i;
    }

    public void setSuccess(String str) {
        this.success = str;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public String getBroadcastSn() {
        return this.broadcastSn;
    }

    public String getCommentId() {
        return this.commentId;
    }

    public String getCommentSn() {
        return this.commentSn;
    }

    public HttpError getError() {
        return this.error;
    }

    public String getId() {
        return this.id;
    }

    public String getPostSn() {
        return this.postSn;
    }

    public String getRequestNanoTime() {
        return this.requestNanoTime;
    }

    public String getScid() {
        return this.scid;
    }

    public int getState() {
        return this.state;
    }

    public String getSuccess() {
        return this.success;
    }

    public long getTimestamp() {
        return this.timestamp;
    }
}
