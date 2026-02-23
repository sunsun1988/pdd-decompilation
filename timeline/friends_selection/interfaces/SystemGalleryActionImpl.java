package com.xunmeng.pinduoduo.timeline.friends_selection.interfaces;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.bolts.j;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.util.bp;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.timeline.extension.selection.BaseBizAction;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.al;
import com.xunmeng.pinduoduo.util.x;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SystemGalleryActionImpl extends BaseBizAction {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$checkStoragePermission$0$SystemGalleryActionImpl(Activity activity, boolean z) {
        if (!z && activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Pair lambda$onSearchSelect$1$SystemGalleryActionImpl(String str) throws Exception {
        return new Pair(JSONFormatUtils.fromJson2List((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.helper).h(e.f23193a).h(f.f23194a).j(null), String.class), JSONFormatUtils.fromJson2List(str, FriendInfo.class));
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.BaseBizAction, com.xunmeng.pinduoduo.timeline.extension.selection.IBizAction
    public void onSearchSelect(final Activity activity, final String str) {
        com.xunmeng.pinduoduo.bolts.b.f(ThreadBiz.PXQ, "SystemGalleryActionImpl#onSearchSelect", new Callable(this, str) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.b

            /* renamed from: a  reason: collision with root package name */
            private final SystemGalleryActionImpl f23191a;
            private final String b;

            @Override // java.util.concurrent.Callable
            public Object call() {
                return this.f23191a.lambda$onSearchSelect$1$SystemGalleryActionImpl(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23191a = this;
                this.b = str;
            }
        }).h("SystemGalleryActionImpl#doSendMediaListMessage", new j(this, activity) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.c
            private final SystemGalleryActionImpl b;
            private final Activity c;

            @Override // com.xunmeng.pinduoduo.bolts.j
            public Object a(com.xunmeng.pinduoduo.bolts.b bVar) {
                return this.b.lambda$onSearchSelect$2$SystemGalleryActionImpl(this.c, bVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = activity;
            }
        }, new Callable(activity) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.d

            /* renamed from: a  reason: collision with root package name */
            private final Activity f23192a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                Boolean valueOf;
                valueOf = Boolean.valueOf(x.a(this.f23192a));
                return valueOf;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23192a = activity;
            }
        });
    }

    private void checkStoragePermission(final Activity activity) {
        Map<String, String> map;
        if (ci.aq()) {
            if (!bp.b()) {
                if (activity instanceof BaseActivity) {
                    map = ((BaseActivity) activity).getPageContext();
                } else {
                    map = null;
                }
                bp.c(map, new com.xunmeng.pinduoduo.permission.scene_manager.c(activity) { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.a
                    private final Activity c;

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void a(boolean z) {
                        SystemGalleryActionImpl.lambda$checkStoragePermission$0$SystemGalleryActionImpl(this.c, z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.c = activity;
                    }

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                        com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                    }
                });
            }
        } else if (PmmCheckPermission.needRequestPermissionPmm(activity, "com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.SystemGalleryActionImpl", "checkStoragePermission", "android.permission.WRITE_EXTERNAL_STORAGE")) {
            PmmRequestPermission.requestPermissionsWithScenePmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.SystemGalleryActionImpl.1
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075c2", "0");
                    Activity activity2 = activity;
                    if (activity2 != null) {
                        activity2.finish();
                    }
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075c1", "0");
                }
            }, 5, activity, null, "com.xunmeng.pinduoduo.timeline.friends_selection.interfaces.SystemGalleryActionImpl", "checkStoragePermission", "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    private boolean doSendMediaListMessage(List<String> list, String str) {
        boolean sendImageMessage;
        Iterator V = l.V(list);
        boolean z = false;
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (al.e(str2)) {
                sendImageMessage = sendVideoMessage(str2, str);
            } else {
                sendImageMessage = sendImageMessage(str2, str);
            }
            z |= sendImageMessage;
        }
        return z;
    }

    private boolean sendImageMessage(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("photo_path", str);
                jSONObject.put("is_local_path", true);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            return com.xunmeng.pinduoduo.timeline.momentchat.c.j.a().d(null, str2, jSONObject);
        }
        return false;
    }

    private boolean sendVideoMessage(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("video_path", str);
                jSONObject.put("is_local_path", true);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            return com.xunmeng.pinduoduo.timeline.momentchat.c.j.a().e(null, str2, jSONObject);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Boolean lambda$onSearchSelect$2$SystemGalleryActionImpl(Activity activity, com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        List<String> list = (List) ((Pair) bVar.l()).first;
        boolean z = false;
        for (FriendInfo friendInfo : (List) ((Pair) bVar.l()).second) {
            z |= doSendMediaListMessage(list, friendInfo.getScid());
        }
        if (z) {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_selector_gallery_share_success));
            Uri build = new Uri.Builder().path("index.html").appendQueryParameter("link", "chat_list.html").build();
            activity.finish();
            RouterService.getInstance().go(activity, build.toString(), null);
        } else {
            ToastUtil.showCustomToast(ImString.getString((int) R.string.app_timeline_selector_gallery_share_fail));
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.BaseBizAction, com.xunmeng.pinduoduo.timeline.extension.selection.IBizAction
    public void loadCustomData(Activity activity) {
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.BaseBizAction, com.xunmeng.pinduoduo.timeline.extension.selection.IBizAction
    public void onPageCreate(Activity activity) {
        checkStoragePermission(activity);
    }
}
