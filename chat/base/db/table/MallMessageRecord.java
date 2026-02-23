package com.xunmeng.pinduoduo.chat.base.db.table;

import android.text.TextUtils;
import com.orm.dsl.Column;
import com.orm.dsl.Index;
import com.orm.dsl.Indexes;
import com.orm.dsl.Table;
import com.orm.e;
import com.xunmeng.pinduoduo.basekit.commonutil.b;

/* compiled from: Pdd */
@Indexes({@Index(columns = "c_id,ts", name = "index_t_mall_msg_cid_ts"), @Index(columns = "msg_id", name = "index_t_mall_msg_msgId"), @Index(columns = "c_id,sort_id", name = "index_t_mall_msg_cid_sort_id")})
@Table(name = "t_mall_msg", primary = false)
/* loaded from: classes3.dex */
public class MallMessageRecord extends e {
    @Column(name = "i_0")
    private long anomalousStatus;
    @Column(name = "audio_unread")
    private int audioUnread;
    @Column(name = "c_id", notNull = true)
    private String c_id;
    @Column(name = "s_0")
    private String client_msg_id;
    @Column(name = "cmd")
    private String cmd;
    @Column(name = "s_2")
    private String data2;
    @Column(name = "s_3")
    private String data3;
    @Column(name = "l_0")
    private long data4;
    @Column(name = "l_1")
    private long data5;
    @Column(name = "s_1")
    private String ext;
    @Column(name = "message", notNull = true)
    private String message;
    @Column(name = "i_1")
    private long messageEncoded;
    @Column(name = "msg_id")
    private String msg_id;
    @Column(name = "offline_state")
    private int offlineState;
    @Column(name = "request_id")
    private int request_id;
    @Column(name = "sort_id")
    private long sort_id;
    @Column(name = "uuid")
    private String uuid;
    @Column(name = "send_status")
    private int send_status = 1;
    @Column(name = "ts")
    private long ts = 0;

    public String getMessage() {
        if (this.messageEncoded == 1) {
            return com.xunmeng.pinduoduo.chat.api.utils.a.b(this.message);
        }
        return this.message;
    }

    @Override // com.orm.e
    public long save() {
        this.sort_id = b.b(getMsg_id());
        return super.save();
    }

    public void setMessage(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.messageEncoded = 1L;
            this.message = com.xunmeng.pinduoduo.chat.api.utils.a.a(str);
            return;
        }
        this.message = str;
    }

    @Override // com.orm.e
    public long update() {
        this.sort_id = b.b(getMsg_id());
        return super.update();
    }

    public void setAnomalousStatus(long j) {
        this.anomalousStatus = j;
    }

    public void setAudioUnread(int i) {
        this.audioUnread = i;
    }

    public void setC_id(String str) {
        this.c_id = str;
    }

    public void setClientMsgId(String str) {
        this.client_msg_id = str;
    }

    public void setCmd(String str) {
        this.cmd = str;
    }

    public void setExt(String str) {
        this.ext = str;
    }

    public void setMsg_id(String str) {
        this.msg_id = str;
    }

    public void setOfflineState(int i) {
        this.offlineState = i;
    }

    public void setRequest_id(int i) {
        this.request_id = i;
    }

    public void setSend_status(int i) {
        this.send_status = i;
    }

    public void setTs(long j) {
        this.ts = j;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public long getAnomalousStatus() {
        return this.anomalousStatus;
    }

    public int getAudioUnread() {
        return this.audioUnread;
    }

    public String getC_id() {
        return this.c_id;
    }

    public String getClientMsgId() {
        return this.client_msg_id;
    }

    public String getCmd() {
        return this.cmd;
    }

    public String getExt() {
        return this.ext;
    }

    public String getMsg_id() {
        return this.msg_id;
    }

    public int getOfflineState() {
        return this.offlineState;
    }

    public int getRequest_id() {
        return this.request_id;
    }

    public int getSend_status() {
        return this.send_status;
    }

    public long getTs() {
        return this.ts;
    }

    public String getUuid() {
        return this.uuid;
    }
}
