package com.xunmeng.pinduoduo.common.upload.constants;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class UploadFileConstant {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum UploadPathEnvironment {
        DEFAULT_ENVIRONMENT,
        BAOGONG_ENVIRONMENT
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public enum ImageOperationType {
        BASE_TYPE("base_type"),
        MOGR_TYPE("mogr_type");
        
        private String imageOperationType;

        ImageOperationType(String str) {
            this.imageOperationType = str;
        }

        public String getImageOperationType() {
            return this.imageOperationType;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum SearchBreakPointStatus {
        MD5_FAIL("md5_fail"),
        MD5_IN_USE("md5_in_use"),
        NONE_MATCH("none_match"),
        SIZE_CONFLICT("size_conflict"),
        MODIFY_CONFLICT("modify_conflict"),
        SIGN_TIME_OVER("sign_time_over"),
        SUCCESS("success");
        
        private String checkBreakPointStatus;

        SearchBreakPointStatus(String str) {
            this.checkBreakPointStatus = str;
        }

        public String getStrValue() {
            return this.checkBreakPointStatus;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum SpecificImageUploadType {
        AVA_TAR_IMAGE("ava_tar_image");
        
        private String specificImageUploadType;

        SpecificImageUploadType(String str) {
            this.specificImageUploadType = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum UploadTaskType {
        FILE_UPLOAD("file_upload"),
        IMAGE_UPLOAD("image_upload"),
        VIDEO_UPLOAD("video_upload"),
        VIDEO_PIPELINE_UPLOAD("video_pipeline_upload");
        
        private String uploadTaskType;

        UploadTaskType(String str) {
            this.uploadTaskType = str;
        }

        public String getStrValue() {
            return this.uploadTaskType;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum VideoPipelineUploadBoostType {
        FMP4_UPLOAD(1),
        MP4_UPLOAD(2);
        
        private int uploadBoostType;

        VideoPipelineUploadBoostType(int i) {
            this.uploadBoostType = i;
        }

        public int getValue() {
            return this.uploadBoostType;
        }
    }
}
