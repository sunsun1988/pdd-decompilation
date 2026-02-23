package com.xunmeng.pinduoduo.arch.vita.constants;

import com.android.efix.d;
import com.android.efix.e;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class VitaConstants {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        public static int a(int i) {
            if (i != 4) {
                if (i != 8) {
                    return 1;
                }
                return 3;
            }
            return 2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum ReportMoveDiffCode {
        MOVE_COMP_BACK_SUCCESS(1, "move_comp_back_succ"),
        MOVE_COMP_BACK_FAILURE(2, "move_comp_back_fail");
        
        public static com.android.efix.a efixTag;
        public final String name;
        public final int value;

        public static ReportMoveDiffCode valueOf(String str) {
            e c = d.c(new Object[]{str}, null, efixTag, true, 21146);
            if (c.f1422a) {
                return (ReportMoveDiffCode) c.b;
            }
            return (ReportMoveDiffCode) Enum.valueOf(ReportMoveDiffCode.class, str);
        }

        /* renamed from: values  reason: to resolve conflict with enum method */
        public static ReportMoveDiffCode[] valuesCustom() {
            e c = d.c(new Object[0], null, efixTag, true, 21137);
            if (c.f1422a) {
                return (ReportMoveDiffCode[]) c.b;
            }
            return (ReportMoveDiffCode[]) values().clone();
        }

        ReportMoveDiffCode(int i, String str) {
            this.value = i;
            this.name = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum ReportPatchCode {
        START_DOWNLOAD(1, "download_start"),
        DOWNLOAD_SUCCESS(2, "download_succ"),
        DOWNLOAD_FAILURE(3, "download_fail"),
        START_PATCH(4, "decompress_start"),
        PATCH_SUCCESS(5, "decompress_succ"),
        PATCH_FAILURE(6, "decompress_fail"),
        START_DECRYPT(7, "decrypt_start"),
        DECRYPT_FAILURE(8, "decrypt_fail"),
        DECRYPT_SUCCESS(9, "decrypt_succ"),
        DIR_MODIFY(10, "dir_modify"),
        ZIP_DIFF_START_PATCH(12, "zip_diff_start_patch"),
        FILE_SEPA_PREPARE_SUCCESS(13, "file_sepa_prepare_succ"),
        FILE_SEPA_PREPARE_FAILURE(14, "file_sepa_prepare_fail"),
        FILE_SEPA_CALLBACK_START(15, "file_sepa_callback_start"),
        FILE_SEPA_CALLBACK_SUCCESS(16, "file_sepa_callback_succ"),
        FILE_SEPA_CALLBACK_FAILURE(17, "file_sepa_callback_fail"),
        PATCH_TO_EXTRA_DIR_START(18, "patch_to_extra_dir_start"),
        PATCH_TO_EXTRA_DIR_SUCCESS(19, "patch_to_extra_dir_succ"),
        PATCH_UPGRADE_SUCCESS(20, "patch_upgrade_succ");
        
        public static com.android.efix.a efixTag;
        public final String name;
        public final int value;

        public static ReportPatchCode valueOf(String str) {
            e c = d.c(new Object[]{str}, null, efixTag, true, 21145);
            if (c.f1422a) {
                return (ReportPatchCode) c.b;
            }
            return (ReportPatchCode) Enum.valueOf(ReportPatchCode.class, str);
        }

        /* renamed from: values  reason: to resolve conflict with enum method */
        public static ReportPatchCode[] valuesCustom() {
            e c = d.c(new Object[0], null, efixTag, true, 21140);
            if (c.f1422a) {
                return (ReportPatchCode[]) c.b;
            }
            return (ReportPatchCode[]) values().clone();
        }

        ReportPatchCode(int i, String str) {
            this.value = i;
            this.name = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum SubComponentUpdateStatus {
        START_CHECK_UPDATE(1, "start_check_update"),
        CHECK_UPDATE_RESULT(2, "check_update_result"),
        CALLBACK_COST_TIME(3, "callback_cost_time"),
        CONFIG_CHECK_UPDATE(4, "config_check_update"),
        REAL_MANUAL_REQUEST(5, "real_manual_request"),
        WAIT_DOWNLOAD_COST_TIME(6, "wait_download_cost_time");
        
        public static com.android.efix.a efixTag;
        public final String name;
        public final int value;

        public static SubComponentUpdateStatus valueOf(String str) {
            e c = d.c(new Object[]{str}, null, efixTag, true, 21144);
            if (c.f1422a) {
                return (SubComponentUpdateStatus) c.b;
            }
            return (SubComponentUpdateStatus) Enum.valueOf(SubComponentUpdateStatus.class, str);
        }

        /* renamed from: values  reason: to resolve conflict with enum method */
        public static SubComponentUpdateStatus[] valuesCustom() {
            e c = d.c(new Object[0], null, efixTag, true, 21139);
            if (c.f1422a) {
                return (SubComponentUpdateStatus[]) c.b;
            }
            return (SubComponentUpdateStatus[]) values().clone();
        }

        SubComponentUpdateStatus(int i, String str) {
            this.value = i;
            this.name = str;
        }
    }
}
