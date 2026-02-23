package com.xunmeng.pinduoduo.command_upgrade.command.action;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PatchActionCommand {
    @SerializedName("resource_version")
    private String f;
    @SerializedName("resource_type")
    private String g;
    @SerializedName("end_timestamp")
    private long h;
    @SerializedName("internal_no")
    private String i;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)
    private int j;
    @SerializedName("commitId")
    private String k;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum Action {
        CLEAN(1),
        GET_PATCH(2),
        UNKNOWN(0);
        
        public int code;

        Action(int i) {
            this.code = i;
        }
    }

    public String a() {
        return this.f;
    }

    public String b() {
        return this.g;
    }

    public String c() {
        return this.i;
    }

    public int d() {
        return this.j;
    }

    public String e() {
        return this.k;
    }
}
