package com.xunmeng.pinduoduo.deprecated.commonChat.common.entity;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CommandEntity {
    private String command_id;
    private String op;
    private ParamMap param_map;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class ParamMap {
        private String msg_group;

        public ParamMap() {
        }

        public void setMsg_group(String str) {
            this.msg_group = str;
        }

        public String getMsg_group() {
            return this.msg_group;
        }
    }

    public ParamMap getParam_map() {
        if (this.param_map == null) {
            this.param_map = new ParamMap();
        }
        return this.param_map;
    }

    public void setCommand_id(String str) {
        this.command_id = str;
    }

    public void setOp(String str) {
        this.op = str;
    }

    public void setParam_map(ParamMap paramMap) {
        this.param_map = paramMap;
    }

    public String getCommand_id() {
        return this.command_id;
    }

    public String getOp() {
        return this.op;
    }
}
