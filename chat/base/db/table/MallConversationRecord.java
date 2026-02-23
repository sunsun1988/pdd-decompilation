package com.xunmeng.pinduoduo.chat.base.db.table;

import android.text.TextUtils;
import com.orm.dsl.Column;
import com.orm.dsl.Table;
import com.orm.e;
import com.xunmeng.pinduoduo.aop_defensor.h;

/* compiled from: Pdd */
@Table(name = "t_mall_conversation", primary = false)
/* loaded from: classes3.dex */
public class MallConversationRecord extends e {
    @Column(name = "c_id", notNull = true, unique = true)
    private String c_id;
    @Column(name = "l_1")
    private long draftTs;
    @Column(name = "s_2")
    private String ext;
    @Column(name = "s_0")
    private String lastMallReadMsgId;
    @Column(name = "s_3")
    private String lastMsgSendStatus;
    @Column(name = "message", notNull = true)
    private String message;
    @Column(name = "i_1")
    private int messageEncoded;
    @Column(name = "s_1")
    private String minSupportReadMarkMsgId;
    @Column(name = "i_0")
    private int paymentSelectCount;
    @Column(name = "l_0")
    private long paymentTs;
    @Column(name = "ts")
    private long ts = 0;
    @Column(name = "unread_count")
    private long unreadCount = 0;

    public int getLastMsgSendStatus() {
        if (TextUtils.isEmpty(this.lastMsgSendStatus)) {
            return -1;
        }
        return h.c(this.lastMsgSendStatus);
    }

    public String getMessage() {
        if (this.messageEncoded == 1) {
            return com.xunmeng.pinduoduo.chat.api.utils.a.c(this.message);
        }
        return this.message;
    }

    public void setLastMsgSendStatus(int i) {
        this.lastMsgSendStatus = String.valueOf(i);
    }

    public void setMessage(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.messageEncoded = 1;
            this.message = com.xunmeng.pinduoduo.chat.api.utils.a.a(str);
            return;
        }
        this.message = str;
    }

    public void setC_id(String str) {
        this.c_id = str;
    }

    public void setDraftTs(long j) {
        this.draftTs = j;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setLastMallReadMsgId(String str) {
        this.lastMallReadMsgId = str;
    }

    public void setMinSupportReadMarkMsgId(String str) {
        this.minSupportReadMarkMsgId = str;
    }

    public void setPaymentSelectCount(int i) {
        this.paymentSelectCount = i;
    }

    public void setPaymentTs(long j) {
        this.paymentTs = j;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public void setUnreadCount(long j) {
        this.unreadCount = j;
    }

    public String getC_id() {
        return this.c_id;
    }

    public long getDraftTs() {
        return this.draftTs;
    }

    public String getExt() {
        return this.ext;
    }

    public String getLastMallReadMsgId() {
        return this.lastMallReadMsgId;
    }

    public String getMinSupportReadMarkMsgId() {
        return this.minSupportReadMarkMsgId;
    }

    public int getPaymentSelectCount() {
        return this.paymentSelectCount;
    }

    public long getPaymentTs() {
        return this.paymentTs;
    }

    public long getTs() {
        return this.ts;
    }

    public long getUnreadCount() {
        return this.unreadCount;
    }
}
