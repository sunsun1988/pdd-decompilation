package com.xunmeng.pinduoduo.pay_core.error;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ErrorPayload {
    public static final String STYLE_ALERT = "alert";
    public static final String STYLE_CONFIRM = "confirm";
    public static final String STYLE_NOTHING = "nothing";
    public static final String STYLE_TOAST = "toast";
    public static final String STYLE_TOAST_SKIP = "toast_skip";
    @SerializedName("error_toast")
    private String errorToast;
    @SerializedName("view_object")
    private ErrorView errorView;
    @SerializedName("fallback_toast")
    private String fallBackToast;
    @SerializedName("view_style")
    private String style;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class ErrorView {
        @SerializedName("cancel_label")
        private String cancelMsg;
        @SerializedName("ok_label")
        private String confirmMsg;
        @SerializedName("confirm_style")
        private int confirmStyle;
        @SerializedName("message")
        private String message;
        @SerializedName("on_cancel")
        private ActionVO onCancel;
        @SerializedName("on_close")
        private ActionVO onClose;
        @SerializedName("on_ok")
        private ActionVO onConfirm;
        @SerializedName("on_show")
        private ActionVO onShow;
        @SerializedName("title")
        private String title;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        private String url;

        public String toString() {
            return JSONFormatUtils.toJson(this);
        }

        public String getCancelMsg() {
            return this.cancelMsg;
        }

        public String getConfirmMsg() {
            return this.confirmMsg;
        }

        public int getConfirmStyle() {
            return this.confirmStyle;
        }

        public String getMessage() {
            return this.message;
        }

        public ActionVO getOnCancel() {
            return this.onCancel;
        }

        public ActionVO getOnClose() {
            return this.onClose;
        }

        public ActionVO getOnConfirm() {
            return this.onConfirm;
        }

        public ActionVO getOnShow() {
            return this.onShow;
        }

        public String getTitle() {
            return this.title;
        }

        public String getUrl() {
            return this.url;
        }
    }

    public String toString() {
        return JSONFormatUtils.toJson(this);
    }

    public String getErrorToast() {
        return this.errorToast;
    }

    public ErrorView getErrorView() {
        return this.errorView;
    }

    public String getFallBackToast() {
        return this.fallBackToast;
    }

    public String getStyle() {
        return this.style;
    }
}
