package com.xunmeng.pinduoduo.review.constants;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public enum ReviewPmmError {
    PMM_ERROR_REVIEW_RISK(4700, "pmm_error_review_risk_error"),
    PMM_ERROR_CALL_SKU_FAILED(58200, "pmm_error_call_sku_failed"),
    PMM_ERROR_CONTROLLER_RELEASED(58202, "pmm_error_acquire_controller_released"),
    PMM_ERROR_COMMENT_SAVE_EFFECT_FAILED(59801, "pmm_error_comment_save_effect_error"),
    PMM_ERROR_PGC_BROWSER_SAVE_EFFECT_FAILED(60101, "pmm_error_pgc_browser_save_effect_error"),
    PMM_ERROR_REVIEW_BROWSER_FINISH(60901, "pmm_error_review_browser_finish");
    
    public final int errorCode;
    public final String errorMsg;

    ReviewPmmError(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }
}
