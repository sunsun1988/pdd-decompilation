package com.xunmeng.pinduoduo.chat.biz.a;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.api.service.IChatCameraService;
import com.xunmeng.pinduoduo.chat.chatBiz.a.l;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ab;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public String f9068a;
    public String b;

    public void e(final Fragment fragment, int i) {
        boolean z;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        final Context context = fragment.getContext();
        if (z) {
            ab.b bVar = new ab.b(context);
            bVar.e = "继续拍摄";
            bVar.f = new View.OnClickListener(this, fragment, context) { // from class: com.xunmeng.pinduoduo.chat.biz.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a f9070a;
                private final Fragment b;
                private final Context c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9070a.g(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9070a = this;
                    this.b = fragment;
                    this.c = context;
                }
            };
            bVar.g = new View.OnClickListener(this, fragment) { // from class: com.xunmeng.pinduoduo.chat.biz.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a f9071a;
                private final Fragment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9071a.f(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9071a = this;
                    this.b = fragment;
                }
            };
            bVar.h();
        } else {
            new ab.c(context).h();
        }
        if (z) {
            h(fragment.getContext(), false, 6075253);
        }
    }

    private void h(Context context, boolean z, int i) {
        if ((context instanceof com.aimi.android.common.interfaces.c) && TextUtils.equals((String) l.h(((com.aimi.android.common.interfaces.c) context).getPageContext(), "page_sn"), "10041")) {
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(context).pageElSn(i);
            if (z) {
                pageElSn.click();
            } else {
                pageElSn.impr();
            }
            pageElSn.track();
        }
    }

    public a(String str, String str2) {
        this.f9068a = str;
        this.b = str2;
    }

    public void c(final Fragment fragment) {
        l.a aVar;
        l.a aVar2;
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            l.b bVar = new l.b() { // from class: com.xunmeng.pinduoduo.chat.biz.a.a.1
                @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.l.b
                public void c() {
                    a aVar3 = a.this;
                    aVar3.d(fragment, aVar3.f9068a, a.this.b);
                }

                @Override // com.xunmeng.pinduoduo.chat.chatBiz.a.l.b
                public void d(int i, String... strArr) {
                    if (strArr != null && strArr.length > 0 && com.xunmeng.pinduoduo.chat.camera.b.a.b()) {
                        a.this.e(fragment, i);
                    }
                }
            };
            l.a[] aVarArr = new l.a[2];
            if (com.xunmeng.pinduoduo.chat.camera.b.a.b()) {
                aVar = new l.a(3, false, "android.permission.CAMERA");
            } else {
                aVar = new l.a(3, "android.permission.CAMERA");
            }
            aVarArr[0] = aVar;
            if (com.xunmeng.pinduoduo.chat.camera.b.a.b()) {
                aVar2 = new l.a(2, false, "android.permission.RECORD_AUDIO");
            } else {
                aVar2 = new l.a(2, "android.permission.RECORD_AUDIO");
            }
            aVarArr[1] = aVar2;
            com.xunmeng.pinduoduo.chat.chatBiz.a.l.a(activity, bVar, aVarArr);
        }
    }

    public void d(Fragment fragment, String str, String str2) {
        NewEventTrackerUtils.with(fragment.getContext()).pageElSn(276622).click().track();
        ((IChatCameraService) Router.build("IChatCameraService").getModuleService(IChatCameraService.class)).startCamera(fragment, str, str2, true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(Fragment fragment, View view) {
        h(fragment.getContext(), true, 6075254);
        d(fragment, this.f9068a, this.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(Fragment fragment, Context context, View view) {
        h(fragment.getContext(), true, 6075255);
        PermissionManager.goPermissionSettings(context);
    }
}
