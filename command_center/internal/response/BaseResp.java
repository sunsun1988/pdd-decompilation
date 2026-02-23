package com.xunmeng.pinduoduo.command_center.internal.response;

import com.android.efix.a;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.command_center.internal.command.BaseCommand;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BaseResp implements Serializable {
    private static final int RESP_TYPE_CDN_URL = 1;
    private static final int RESP_TYPE_JSON = 2;
    public static a efixTag;
    @SerializedName("command_id")
    public long commandId;
    @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
    private String data;
    @SerializedName(Consts.ERROR_MSG)
    public String errorMsg;
    public String payload;
    @SerializedName("sub_type")
    private int subType = 2;
    public String templateId;
    @SerializedName("type")
    private int type;
    @SerializedName("user_unique_id")
    public long userUniqueId;

    public static BaseResp create(int i, String str, String str2, BaseCommand baseCommand) {
        e c = d.c(new Object[]{new Integer(i), str, str2, baseCommand}, null, efixTag, true, 21693);
        if (c.f1422a) {
            return (BaseResp) c.b;
        }
        BaseResp baseResp = new BaseResp();
        baseResp.type = i;
        baseResp.data = str;
        baseResp.commandId = baseCommand.id;
        baseResp.userUniqueId = baseCommand.userUniqueId;
        baseResp.subType = 2;
        baseResp.errorMsg = str2;
        baseResp.templateId = baseCommand.templateId;
        baseResp.payload = baseCommand.payload;
        return baseResp;
    }

    public static BaseResp createCdnUrlResp(String str, BaseCommand baseCommand) {
        e c = d.c(new Object[]{str, baseCommand}, null, efixTag, true, 21691);
        if (c.f1422a) {
            return (BaseResp) c.b;
        }
        return create(1, str, null, baseCommand);
    }

    public static BaseResp createErrorResp(String str, BaseCommand baseCommand) {
        e c = d.c(new Object[]{str, baseCommand}, null, efixTag, true, 21684);
        if (c.f1422a) {
            return (BaseResp) c.b;
        }
        return create(2, str, str, baseCommand);
    }

    public static BaseResp createJsonResp(String str, BaseCommand baseCommand) {
        e c = d.c(new Object[]{str, baseCommand}, null, efixTag, true, 21687);
        if (c.f1422a) {
            return (BaseResp) c.b;
        }
        return create(2, str, null, baseCommand);
    }
}
