package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.chat.api.service.IChatCameraService;
import com.xunmeng.pinduoduo.chat.chatBiz.a.q;
import com.xunmeng.pinduoduo.chat.foundation.utils.a;
import com.xunmeng.pinduoduo.chat.foundation.utils.ag;
import com.xunmeng.pinduoduo.chat.foundation.widget.ChatBottomDialog;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.UploadImageResponse;
import com.xunmeng.pinduoduo.chat.unifylayer.util.ChatStorageType;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ag {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.foundation.utils.ag$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.foundation.b.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.d.b f11355a;
        final /* synthetic */ a b;

        AnonymousClass1(com.xunmeng.pinduoduo.chat.api.d.b bVar, a aVar) {
            this.f11355a = bVar;
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void c(a aVar, String str) {
            PLog.logI("PhotoHelper", "take photo success, path: " + str, "0");
            if (!TextUtils.isEmpty(str)) {
                aVar.g(Collections.singletonList(str));
            } else {
                aVar.h();
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.b.b
        public void f() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yh", "0");
            com.xunmeng.pinduoduo.chat.api.d.b bVar = this.f11355a;
            com.xunmeng.pinduoduo.chat.api.d.c<String, String> captureContract = ((IChatCameraService) Router.build("IChatCameraService").getModuleService(IChatCameraService.class)).getCaptureContract();
            final a aVar = this.b;
            com.xunmeng.pinduoduo.chat.api.d.d b = bVar.b(captureContract, new com.xunmeng.pinduoduo.chat.api.d.a(aVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ak
                private final ag.a b;

                @Override // com.xunmeng.pinduoduo.chat.api.d.a
                public void a(Object obj) {
                    ag.AnonymousClass1.c(this.b, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                }
            });
            b.a(com.xunmeng.pinduoduo.chat.unifylayer.util.a.d(System.currentTimeMillis() + com.pushsdk.a.d, ChatStorageType.IMAGE));
        }

        @Override // com.xunmeng.pinduoduo.chat.foundation.b.b
        public void g() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yi", "0");
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.foundation.utils.ag$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass2 implements q.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.xunmeng.pinduoduo.chat.api.d.b f11356a;
        final /* synthetic */ a b;
        final /* synthetic */ int e;

        AnonymousClass2(com.xunmeng.pinduoduo.chat.api.d.b bVar, a aVar, int i) {
            this.f11356a = bVar;
            this.b = aVar;
            this.e = i;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void f(a aVar, List list) {
            PLog.logI("PhotoHelper", "take photo success, list: " + list, "0");
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
                aVar.e(list);
            } else {
                aVar.h();
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
        public void c() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yh", "0");
            com.xunmeng.pinduoduo.chat.api.d.b bVar = this.f11356a;
            a.C0536a c0536a = new a.C0536a();
            final a aVar = this.b;
            com.xunmeng.pinduoduo.chat.api.d.d b = bVar.b(c0536a, new com.xunmeng.pinduoduo.chat.api.d.a(aVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.al
                private final ag.a b;

                @Override // com.xunmeng.pinduoduo.chat.api.d.a
                public void a(Object obj) {
                    ag.AnonymousClass2.f(this.b, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = aVar;
                }
            });
            Bundle bundle = new Bundle();
            bundle.putInt("max_select_count", this.e);
            bundle.putInt("show_mode", 0);
            bundle.putString("photo_edit_page_param", "{\"source\":\"app_chat\", \"hide_single\":true, \"finish_text\":\"完成\", \"use_doodle\":true}");
            b.a(bundle);
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.q.a
        public void d() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yi", "0");
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void e(List<String> list);

        void g(List<String> list);

        void h();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void f(String str);

        void g();
    }

    public static void a(final Activity activity, final com.xunmeng.pinduoduo.chat.api.d.b bVar, final int i, final a aVar) {
        if (activity != null && bVar != null) {
            PLog.logI("PhotoHelper", "show select dialog, maxSelectCount: " + i, "0");
            ChatBottomDialog chatBottomDialog = new ChatBottomDialog(activity);
            final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c(activity, chatBottomDialog);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.chatBiz.view.widget.BottomUpDialog");
            com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c.a(cVar);
            chatBottomDialog.a(new ChatBottomDialog.DialogTextView(activity, ImString.get(R.string.app_chat_action_capture), new View.OnClickListener(activity, bVar, aVar, cVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ah

                /* renamed from: a  reason: collision with root package name */
                private final Activity f11358a;
                private final com.xunmeng.pinduoduo.chat.api.d.b b;
                private final ag.a c;
                private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ag.h(this.f11358a, this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11358a = activity;
                    this.b = bVar;
                    this.c = aVar;
                    this.d = cVar;
                }
            })).a(new ChatBottomDialog.DialogTextView(activity, ImString.get(R.string.app_chat_select_from_album), new View.OnClickListener(activity, bVar, i, aVar, cVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ai

                /* renamed from: a  reason: collision with root package name */
                private final Activity f11359a;
                private final com.xunmeng.pinduoduo.chat.api.d.b b;
                private final int c;
                private final ag.a d;
                private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c e;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ag.g(this.f11359a, this.b, this.c, this.d, this.e, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11359a = activity;
                    this.b = bVar;
                    this.c = i;
                    this.d = aVar;
                    this.e = cVar;
                }
            })).a(new ChatBottomDialog.DialogDivider(activity)).a(new ChatBottomDialog.DialogTextView(activity, ImString.get(R.string.app_chat_cancel), new View.OnClickListener(cVar) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.aj

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c f11360a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f11360a.dismiss();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11360a = cVar;
                }
            }));
        }
    }

    public static void b(Activity activity, com.xunmeng.pinduoduo.chat.api.d.b bVar, a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Yk", "0");
        com.xunmeng.pinduoduo.chat.chatBiz.a.l.b(activity, new AnonymousClass1(bVar, aVar), 3, "android.permission.CAMERA");
    }

    public static void c(Activity activity, com.xunmeng.pinduoduo.chat.api.d.b bVar, int i, a aVar) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YE", "0");
        com.xunmeng.pinduoduo.chat.chatBiz.a.q.b(new AnonymousClass2(bVar, aVar, i), j.a.c);
    }

    public static String d(String str) {
        byte[] h = com.xunmeng.pinduoduo.basekit.util.d.h(com.xunmeng.pinduoduo.basekit.util.d.g(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.b.a.g(str, CommandConfig.VIDEO_DUMP), 76.0f, 76.0f), 3072L);
        if (h != null) {
            return Base64.encodeToString(h, 0);
        }
        return null;
    }

    public static void e(String str, String str2, final b bVar) {
        PLog.logI("PhotoHelper", "upload picture start, path: " + str2, "0");
        new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.d(str2, str, 0L, false, null).m(new com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c() { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ag.3
            @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
            public void onFailed(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.b bVar2, String str3, String str4) {
                PLog.logI("PhotoHelper", "upload picture failed, " + str3, "0");
                b.this.g();
            }

            @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.c
            public void onSuccess(com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.newUploadImage.b bVar2, String str3) {
                PLog.logI("PhotoHelper", "upload picture success, " + str3, "0");
                UploadImageResponse uploadImageResponse = (UploadImageResponse) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str3, UploadImageResponse.class);
                if (uploadImageResponse != null && !TextUtils.isEmpty(uploadImageResponse.getUrl())) {
                    b.this.f(uploadImageResponse.getUrl());
                } else {
                    b.this.g();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Activity activity, com.xunmeng.pinduoduo.chat.api.d.b bVar, int i, a aVar, com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar, View view) {
        c(activity, bVar, i, aVar);
        cVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(Activity activity, com.xunmeng.pinduoduo.chat.api.d.b bVar, a aVar, com.xunmeng.pinduoduo.chat.chatBiz.view.widget.c cVar, View view) {
        b(activity, bVar, aVar);
        cVar.dismiss();
    }
}
