package com.xunmeng.pinduoduo.chat.api.service.messagebox;

import com.google.gson.g;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PushMessage {
    public SyncDataItem push_data;
    public int push_type;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class SyncDataItem {
        public long base_seq_id;
        public g data;
        public boolean has_more;
        public boolean reset_seq_id;
        public long seq_id;
        public int seq_type;
    }
}
