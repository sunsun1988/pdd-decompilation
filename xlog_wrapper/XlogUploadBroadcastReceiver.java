package com.xunmeng.pinduoduo.xlog_wrapper;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.build.ServerEnv;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogUploadBroadcastReceiver extends BroadcastReceiver {
    private static final Gson d = new Gson();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class XLogUploadInfo {
        @SerializedName("processes")
        List<String> processes;
        @SerializedName("time")
        String time;

        XLogUploadInfo(String str, List<String> list) {
            this.time = str;
            this.processes = list;
        }
    }

    private void e(XLogUploadInfo xLogUploadInfo) {
        if (xLogUploadInfo != null && xLogUploadInfo.processes != null && xLogUploadInfo.time != null) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(xLogUploadInfo.processes);
            while (V.hasNext()) {
                String str = (String) V.next();
                if (TextUtils.equals(com.pushsdk.a.d, str)) {
                    arrayList.add("main");
                } else {
                    arrayList.add(str);
                }
            }
            h.d(com.pushsdk.a.d).m(arrayList).o(xLogUploadInfo.time).r(UUID.randomUUID().toString()).s(XlogUpload.Scenes.HTQ_UPLOAD).t(true).u(false).v(new com.xunmeng.pinduoduo.xlog_upload.h() { // from class: com.xunmeng.pinduoduo.xlog_wrapper.XlogUploadBroadcastReceiver.1
                @Override // com.xunmeng.pinduoduo.xlog_upload.h
                public void a() {
                    Bundle bundle = new Bundle();
                    bundle.putString("business", "XlogUpload");
                    bundle.putString("key", GestureAction.ACTION_START);
                    XlogUploadBroadcastReceiver.this.f(bundle);
                }

                @Override // com.xunmeng.pinduoduo.xlog_upload.h
                public void b(long j, long j2) {
                    XLogUploadProgressInfo xLogUploadProgressInfo = new XLogUploadProgressInfo();
                    xLogUploadProgressInfo.current = j;
                    xLogUploadProgressInfo.total = j2;
                    String json = XlogUploadBroadcastReceiver.d.toJson(xLogUploadProgressInfo);
                    Bundle bundle = new Bundle();
                    bundle.putString("business", "XlogUpload");
                    bundle.putString("key", "progress");
                    bundle.putString("value", json);
                    XlogUploadBroadcastReceiver.this.f(bundle);
                }

                @Override // com.xunmeng.pinduoduo.xlog_upload.h
                public void c(boolean z, Map<String, String> map, Map<String, String> map2) {
                    boolean z2;
                    XLogUploadCompleteInfo xLogUploadCompleteInfo = new XLogUploadCompleteInfo();
                    if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    xLogUploadCompleteInfo.isHtj = z2;
                    xLogUploadCompleteInfo.pddId = com.xunmeng.pinduoduo.basekit.a.b.b().e();
                    xLogUploadCompleteInfo.uid = com.aimi.android.common.auth.b.g();
                    xLogUploadCompleteInfo.isSuccessful = z;
                    xLogUploadCompleteInfo.success = XlogUploadBroadcastReceiver.this.g(map);
                    xLogUploadCompleteInfo.failed = XlogUploadBroadcastReceiver.this.g(map2);
                    xLogUploadCompleteInfo.successTasks = map;
                    xLogUploadCompleteInfo.failedTasks = map2;
                    String json = XlogUploadBroadcastReceiver.d.toJson(xLogUploadCompleteInfo);
                    Bundle bundle = new Bundle();
                    bundle.putString("business", "XlogUpload");
                    bundle.putString("key", "completed");
                    bundle.putString("value", json);
                    XlogUploadBroadcastReceiver.this.f(bundle);
                }
            }).z();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076dY", "0");
        Bundle bundle = new Bundle();
        bundle.putString("business", "XlogUpload");
        bundle.putString("key", "error");
        bundle.putString("value", "Gson failed, some fields is null.");
        f(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Bundle bundle) {
        Uri a2 = r.a("content://com.xunmeng.hutaojie.bridge");
        Context context = NewBaseApplication.getContext();
        if (context != null) {
            try {
                com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.xlog_wrapper.XlogUploadBroadcastReceiver").call(a2, "business_data", (String) null, bundle);
            } catch (Exception e) {
                PLog.logI("XlogUploadBroadcastReceiver", l.s(e), "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<String> g(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                arrayList.add(entry.getValue());
            }
        }
        return arrayList;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (!com.xunmeng.pinduoduo.bridge.a.f()) {
            return;
        }
        Logger.logI("XlogUploadBroadcastReceiver", "intent:" + intent.toString(), "0");
        Bundle bundle = new Bundle();
        bundle.putString("business", "XlogUpload");
        bundle.putString("key", "touched");
        f(bundle);
        e((XLogUploadInfo) d.fromJson(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), (Class<Object>) XLogUploadInfo.class));
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class XLogUploadCompleteInfo {
        @SerializedName("failed")
        List<String> failed;
        @SerializedName("failed_tasks")
        Map<String, String> failedTasks;
        @SerializedName("isHtj")
        boolean isHtj;
        @SerializedName("isSuccessful")
        boolean isSuccessful;
        @SerializedName("pddId")
        String pddId;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        List<String> success;
        @SerializedName("success_tasks")
        Map<String, String> successTasks;
        @SerializedName(GroupMemberFTSPO.UID)
        String uid;

        private XLogUploadCompleteInfo() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class XLogUploadProgressInfo {
        @SerializedName("current")
        long current;
        @SerializedName("total")
        long total;

        private XLogUploadProgressInfo() {
        }
    }
}
