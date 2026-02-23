package com.xunmeng.pinduoduo.chat.mallsdk.model;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.chat.api.entity.chat.User;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class MMessage extends Message implements Comparable<MMessage> {
    private long anomalousStatus;
    private String cmd;
    private MMessageExt mMessageExt = new MMessageExt();
    private boolean needShowTime;
    private int requestId;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class MMessageExt implements Serializable {
        public String identifier;
        public String imagePath;
        public String localFilePath;
        public String orderSn;
        public boolean quoteMsgDeleted;
        public boolean quoteMsgRevoked;
        public int type = 99;
        public String videoPath;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof MMessage)) {
            return getLstMessage().equals(((MMessage) obj).getLstMessage());
        }
        return false;
    }

    public void setMessageExt(MMessageExt mMessageExt) {
        if (mMessageExt == null) {
            return;
        }
        this.mMessageExt = mMessageExt;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("MessageListItem{content=");
        if (getLstMessage() != null) {
            str = getLstMessage().getContent();
        } else {
            str = a.d;
        }
        sb.append(com.xunmeng.pinduoduo.chat.mallsdk.d.a.a(str));
        sb.append(", status=");
        sb.append(getStatus());
        sb.append(", type=");
        sb.append(getType());
        sb.append(", requestId=");
        sb.append(this.requestId);
        sb.append(", msgId='");
        sb.append(getMsgId());
        sb.append('\'');
        sb.append(", id=");
        sb.append(getId());
        sb.append('}');
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(MMessage mMessage) {
        if (!TextUtils.isEmpty(getMsgId()) && !TextUtils.isEmpty(mMessage.getMsgId())) {
            if (b.b(getMsgId()) - b.b(mMessage.getMsgId()) > 0) {
                return 1;
            }
            return -1;
        }
        return getLstMessage().compareTo(mMessage.getLstMessage());
    }

    public int hashCode() {
        if (getMsgId() == null) {
            return 0;
        }
        return l.i(getMsgId());
    }

    public boolean isLeft() {
        User to;
        if (getLstMessage() == null || (to = getLstMessage().getTo()) == null || TextUtils.isEmpty(to.getUid())) {
            return true;
        }
        return l.R(com.aimi.android.common.auth.b.g(), to.getUid());
    }

    public boolean isSavedItem() {
        int type = getType();
        if (type != -2 && type != -5 && type != -7 && type != 96) {
            return true;
        }
        return false;
    }

    public void setAnomalousStatus(long j) {
        this.anomalousStatus = j;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setNeedShowTime(boolean z) {
        this.needShowTime = z;
    }

    public void setRequestId(int i) {
        this.requestId = i;
    }

    public long getAnomalousStatus() {
        return this.anomalousStatus;
    }

    public String getCmd() {
        return this.cmd;
    }

    public MMessageExt getMessageExt() {
        return this.mMessageExt;
    }

    public int getRequestId() {
        return this.requestId;
    }

    public boolean isNeedShowTime() {
        return this.needShowTime;
    }
}
