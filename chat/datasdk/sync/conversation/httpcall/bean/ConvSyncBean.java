package com.xunmeng.pinduoduo.chat.datasdk.sync.conversation.httpcall.bean;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ConvSyncBean {
    public long chat_type_id;
    public String conv_uid;
    public int conv_user_type;
    public StateData state_data;
    public int state_type;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class StateData {
        public boolean freq;
        public boolean keep_conv;
        public long op_msg_id;
        public boolean shield;
        public boolean top;

        public StateData() {
        }

        public String toString() {
            return "StateData{op_msg_id=" + this.op_msg_id + ", shield=" + this.shield + ", top=" + this.top + ", keep_conv=" + this.keep_conv + ", freq=" + this.freq + '}';
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class StateType {
        public static int TYPE_GROUP_FREQUENCE = 10;
        public static int TYPE_OTHER_READ = 2;
        public static int TYPE_SELF_DELETE = 3;
        public static int TYPE_SELF_READ = 1;
        public static int TYPE_SHIELD = 4;
        public static int TYPE_TOP = 5;
    }

    public String toString() {
        return "ConvSyncBean{chat_type_id=" + this.chat_type_id + ", state_type=" + this.state_type + ", conv_uid='" + this.conv_uid + "', conv_user_type=" + this.conv_user_type + ", state_data=" + this.state_data + '}';
    }
}
