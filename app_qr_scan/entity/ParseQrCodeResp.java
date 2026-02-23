package com.xunmeng.pinduoduo.app_qr_scan.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ParseQrCodeResp {
    @SerializedName("accept_btn")
    private String acceptBtn;
    @SerializedName("deny_btn")
    private String denyBtn;
    @SerializedName(Consts.ERRPR_CODE)
    private int errorCode;
    @SerializedName(Consts.ERROR_MSG)
    private String errorMsg;
    @SerializedName("op_code")
    private int opCode;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private String text;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public boolean confirmAlert() {
        if (this.opCode == 1003) {
            return true;
        }
        return false;
    }

    public boolean finishSelf() {
        if (this.opCode == 1001) {
            return true;
        }
        return false;
    }

    public boolean finishSelfAlert() {
        if (this.opCode == 1004) {
            return true;
        }
        return false;
    }

    public boolean finishSelfAlertNotify() {
        if (this.opCode == 1005) {
            return true;
        }
        return false;
    }

    public boolean finishSelfAndNotify() {
        if (this.opCode == 1002) {
            return true;
        }
        return false;
    }

    public boolean goNextPage() {
        if (this.opCode == 1000) {
            return true;
        }
        return false;
    }

    public boolean invalid() {
        int i = this.errorCode;
        if (i != 60020 && i != 60018) {
            return false;
        }
        return true;
    }

    public boolean lowVersion() {
        if (this.errorCode == 60023) {
            return true;
        }
        return false;
    }

    public boolean scanFailed() {
        if (this.errorCode == 60021) {
            return true;
        }
        return false;
    }

    public String getAcceptBtn() {
        return this.acceptBtn;
    }

    public String getDenyBtn() {
        return this.denyBtn;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public String getText() {
        return this.text;
    }

    public String getUrl() {
        return this.url;
    }
}
