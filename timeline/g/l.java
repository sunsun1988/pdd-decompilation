package com.xunmeng.pinduoduo.timeline.g;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.StandardDialog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.g.l;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class l {

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void d();

        void e(com.xunmeng.pinduoduo.timeline.a.k kVar);

        void f();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface b {
        void c();

        void d();
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        void a(int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface d {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean j(b bVar, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075dx", "0");
            dialogInterface.dismiss();
            if (bVar != null) {
                bVar.c();
                return true;
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o(Context context, String str) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075eB\u0005\u0007%s", "0", str);
        if (com.xunmeng.pinduoduo.util.x.a(context) && !TextUtils.isEmpty(str) && str != null) {
            try {
                JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                Message0 message0 = new Message0("app_timeline_sync_content_status_changed");
                message0.payload = a2;
                MessageCenter.getInstance().send(message0);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public static void a(TimelineInternalService timelineInternalService, final Context context, String str) {
        if (timelineInternalService == null) {
            return;
        }
        timelineInternalService.syncMomentReal(context, str, new ModuleServiceCallback(context) { // from class: com.xunmeng.pinduoduo.timeline.g.m

            /* renamed from: a  reason: collision with root package name */
            private final Context f23244a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                l.o(this.f23244a, (String) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23244a = context;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str2);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str2, String str3) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str2, str3);
            }
        });
    }

    public static void b(TimelineInternalService timelineInternalService, PDDFragment pDDFragment, JSONObject jSONObject, final ModuleServiceCallback<JSONObject> moduleServiceCallback) {
        PLog.logI("TIMELINE_NEW_CHECKER.TimelineCheckHelper", "loadPullWindowData jsonParam is " + jSONObject, "0");
        if (timelineInternalService != null && pDDFragment != null) {
            timelineInternalService.requestPullWindowData(pDDFragment.requestTag(), jSONObject, new ModuleServiceCallback(moduleServiceCallback) { // from class: com.xunmeng.pinduoduo.timeline.g.n

                /* renamed from: a  reason: collision with root package name */
                private final ModuleServiceCallback f23245a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    l.n(this.f23245a, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23245a = moduleServiceCallback;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    public static void c(TimelineInternalService timelineInternalService, Context context, final c cVar) {
        if (timelineInternalService == null) {
            return;
        }
        final boolean z = com.xunmeng.pinduoduo.timeline.badge.a.m().l;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cE\u0005\u0007%s", "0", Boolean.valueOf(z));
        timelineInternalService.getTimelinePublish(context, true, z, new ModuleServiceCallback(z, cVar) { // from class: com.xunmeng.pinduoduo.timeline.g.o

            /* renamed from: a  reason: collision with root package name */
            private final boolean f23246a;
            private final l.c b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                l.m(this.f23246a, this.b, (Pair) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23246a = z;
                this.b = cVar;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    public static void d(TimelineInternalService timelineInternalService, final PDDFragment pDDFragment, int i, final d dVar) {
        if (pDDFragment != null && timelineInternalService != null) {
            timelineInternalService.transformUserPublish(pDDFragment.getContext(), 1, i, new ModuleServiceCallback(pDDFragment, dVar) { // from class: com.xunmeng.pinduoduo.timeline.g.p

                /* renamed from: a  reason: collision with root package name */
                private final PDDFragment f23247a;
                private final l.d b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    l.l(this.f23247a, this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23247a = pDDFragment;
                    this.b = dVar;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(a aVar, DialogInterface dialogInterface) {
        if (aVar != null) {
            aVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(b bVar, StandardDialog standardDialog, View view) {
        if (bVar != null) {
            bVar.d();
        }
        standardDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(b bVar, View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dQ", "0");
        if (bVar != null) {
            bVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(PDDFragment pDDFragment, d dVar, Boolean bool) {
        boolean z;
        PLog.logI("TIMELINE_NEW_CHECKER.TimelineCheckHelper", "transformPublish action is " + bool, "0");
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            ActivityToastUtil.showActivityToast(pDDFragment.getActivity(), ImString.get(R.string.app_timeline_open_success_text));
        } else {
            ActivityToastUtil.showActivityToast(pDDFragment.getActivity(), ImString.get(R.string.app_timeline_welcome_failed));
        }
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            z = true;
        } else {
            z = false;
        }
        dVar.a(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(boolean z, c cVar, Pair pair) {
        if (pair != null) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) pair.second);
            JSONObject jSONObject = (JSONObject) pair.first;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075e8\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(b2), jSONObject);
            if (z) {
                com.xunmeng.pinduoduo.timeline.badge.a.m().l = false;
                if (jSONObject != null) {
                    com.xunmeng.pinduoduo.timeline.service.a.a().d(jSONObject);
                } else {
                    b2 = com.xunmeng.pinduoduo.timeline.service.a.a().f();
                }
            }
            com.xunmeng.pinduoduo.timeline.badge.a.m().y(b2);
            cVar.a(b2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(ModuleServiceCallback moduleServiceCallback, JSONObject jSONObject) {
        if (moduleServiceCallback != null) {
            PLog.logI("TIMELINE_NEW_CHECKER.TimelineCheckHelper", "loadPullWindowData response is " + jSONObject, "0");
            if (jSONObject != null && !jSONObject.optBoolean("show_privacy_window")) {
                moduleServiceCallback.onAction(jSONObject);
            } else {
                moduleServiceCallback.onAction(null);
            }
        }
    }

    public static void e(final Activity activity, final a aVar) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cU", "0");
            return;
        }
        final com.xunmeng.pinduoduo.timeline.a.k kVar = new com.xunmeng.pinduoduo.timeline.a.k(activity, com.xunmeng.pinduoduo.timeline.service.a.a().j());
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.c_5");
        kVar.setOnShowListener(new DialogInterface.OnShowListener(aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.t

            /* renamed from: a  reason: collision with root package name */
            private final l.a f23251a;

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                l.h(this.f23251a, dialogInterface);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23251a = aVar;
            }
        });
        kVar.c(new com.xunmeng.pinduoduo.social.common.view.q(aVar, kVar) { // from class: com.xunmeng.pinduoduo.timeline.g.u
            private final l.a b;
            private final com.xunmeng.pinduoduo.timeline.a.k c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                l.g(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = aVar;
                this.c = kVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
            }
        });
        kVar.b(new com.xunmeng.pinduoduo.social.common.view.q(activity, kVar, aVar) { // from class: com.xunmeng.pinduoduo.timeline.g.v
            private final Activity b;
            private final com.xunmeng.pinduoduo.timeline.a.k c;
            private final l.a d;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view) {
                l.p(this.b, new l.b() { // from class: com.xunmeng.pinduoduo.timeline.g.l.1
                    @Override // com.xunmeng.pinduoduo.timeline.g.l.b
                    public void c() {
                        com.xunmeng.pinduoduo.timeline.a.k.this.dismiss();
                        a aVar2 = r2;
                        if (aVar2 != null) {
                            aVar2.f();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.g.l.b
                    public void d() {
                        if (r2 != null && com.xunmeng.pinduoduo.timeline.a.k.this.f22915a) {
                            r2.e(com.xunmeng.pinduoduo.timeline.a.k.this);
                        }
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = activity;
                this.c = kVar;
                this.d = aVar;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
            }
        });
        kVar.show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(a aVar, com.xunmeng.pinduoduo.timeline.a.k kVar, View view) {
        if ((view.getTag() instanceof Boolean) && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) view.getTag())) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_select_privacy_des));
            return;
        }
        if (aVar != null) {
            aVar.e(kVar);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075dw", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void p(Context context, final b bVar) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cT", "0");
            return;
        }
        final StandardDialog create = AlertDialogHelper.build(context).title(ImString.get(R.string.app_timeline_privacy_title_v2)).cancel(ImString.get(R.string.app_timeline_privacy_refuse_btn_text)).confirm(ImString.get(R.string.app_timeline_privacy_ok_btn_text)).showCloseBtn(true).canceledOnTouchOutside(false).onCancel(new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.timeline.g.q

            /* renamed from: a  reason: collision with root package name */
            private final l.b f23248a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                l.k(this.f23248a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23248a = bVar;
            }
        }).create();
        create.setOnKeyListener(new DialogInterface.OnKeyListener(bVar) { // from class: com.xunmeng.pinduoduo.timeline.g.r

            /* renamed from: a  reason: collision with root package name */
            private final l.b f23249a;

            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return l.j(this.f23249a, dialogInterface, i, keyEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23249a = bVar;
            }
        });
        create.setConfirmListener(new View.OnClickListener(bVar, create) { // from class: com.xunmeng.pinduoduo.timeline.g.s

            /* renamed from: a  reason: collision with root package name */
            private final l.b f23250a;
            private final StandardDialog b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                l.i(this.f23250a, this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23250a = bVar;
                this.b = create;
            }
        });
        create.show();
    }
}
