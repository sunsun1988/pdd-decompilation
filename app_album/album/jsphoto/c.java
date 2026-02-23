package com.xunmeng.pinduoduo.app_album.album.jsphoto;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.provider.MediaStore;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f6875a = "take_photo_path";
    public static String b = "Album.ImagePhotoPicker";
    public static String c = "album";

    public static void d(final Fragment fragment, final int i, final ICommonCallBack iCommonCallBack, String str) {
        if (fragment != null && fragment.getActivity() != null) {
            if (!TextUtils.isEmpty(str)) {
                c = str;
            }
            if (i == 1) {
                try {
                    if (PmmCheckPermission.needRequestPermissionPmm((Activity) fragment.getActivity(), "com.xunmeng.pinduoduo.app_album.album.jsphoto.a_1", "a", "android.permission.CAMERA")) {
                        PmmRequestPermission.requestPermissionsWithScenePmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.app_album.album.jsphoto.c.1
                            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                            public void onFailedCallBack() {
                                if (iCommonCallBack != null) {
                                    PLog.logE(c.b, "\u0005\u00071YQ", "0");
                                    iCommonCallBack.invoke(60000, null);
                                }
                            }

                            @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                            public void onSuccessCallBack() {
                                c.d(Fragment.this, i, iCommonCallBack, c.c);
                            }
                        }, 3, fragment.getActivity(), "camera", "com.xunmeng.pinduoduo.app_album.album.jsphoto.a_1", "a", "android.permission.CAMERA");
                        return;
                    }
                    String str2 = l.H(StorageApi.p(SceneType.APP_ALBUM)) + File.separator + (System.currentTimeMillis() + com.pushsdk.a.d);
                    Logger.logI(b, " take photo save path: " + str2, "0");
                    if (TextUtils.isEmpty(str2)) {
                        if (iCommonCallBack != null) {
                            PLog.logE(b, "\u0005\u00071Zr", "0");
                            iCommonCallBack.invoke(60000, null);
                        }
                    } else if (!com.xunmeng.pinduoduo.app_album.album.a.e.a(c, true, true)) {
                        com.xunmeng.pinduoduo.app_album.album.a.e.b(c, new com.xunmeng.pinduoduo.permission.scene_manager.c(fragment, i, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_album.album.jsphoto.d
                            private final Fragment c;
                            private final int d;
                            private final ICommonCallBack e;

                            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                            public void a(boolean z) {
                                c.h(this.c, this.d, this.e, z);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.c = fragment;
                                this.d = i;
                                this.e = iCommonCallBack;
                            }

                            @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                            public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                                com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                            }
                        }, true, true);
                    } else {
                        com.aimi.android.common.e.d.a().az(str2);
                        Uri a2 = com.xunmeng.pinduoduo.permission.fileprovider.a.a(fragment.getContext(), new File(str2));
                        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.putExtra("output", a2);
                        intent.putExtra(f6875a, str2);
                        fragment.startActivityForResult(intent, 10002);
                    }
                } catch (SecurityException e) {
                    if (iCommonCallBack != null) {
                        PLog.logE(b, "SecurityException : " + e.getMessage(), "0");
                        iCommonCallBack.invoke(60000, null);
                    }
                    PermissionManager.settingPermission(fragment.getActivity(), "android.permission.CAMERA");
                }
            } else if (i == 2) {
                if (!com.xunmeng.pinduoduo.app_album.album.a.e.a(c, false, true)) {
                    com.xunmeng.pinduoduo.app_album.album.a.e.b(c, new com.xunmeng.pinduoduo.permission.scene_manager.c(fragment, i, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_album.album.jsphoto.e
                        private final Fragment c;
                        private final int d;
                        private final ICommonCallBack e;

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void a(boolean z) {
                            c.g(this.c, this.d, this.e, z);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.c = fragment;
                            this.d = i;
                            this.e = iCommonCallBack;
                        }

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                            com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                        }
                    }, false, true);
                } else {
                    fragment.startActivityForResult(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI), 10001);
                }
            }
        } else if (iCommonCallBack != null) {
            PLog.logE(b, "\u0005\u00071YS", "0");
            iCommonCallBack.invoke(60000, null);
        }
    }

    public static void e(final Fragment fragment, final int i, final String str, final String str2, final ICommonCallBack iCommonCallBack, String str3) {
        if (fragment != null && fragment.getActivity() != null) {
            if (!TextUtils.isEmpty(str3)) {
                c = str3;
            }
            int i2 = 0;
            if (!com.xunmeng.pinduoduo.app_album.album.a.e.a(c, false, true)) {
                com.xunmeng.pinduoduo.app_album.album.a.e.b(c, new com.xunmeng.pinduoduo.permission.scene_manager.c(fragment, i, str, str2, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.app_album.album.jsphoto.f
                    private final Fragment c;
                    private final int d;
                    private final String e;
                    private final String f;
                    private final ICommonCallBack g;

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void a(boolean z) {
                        c.f(this.c, this.d, this.e, this.f, this.g, z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.c = fragment;
                        this.d = i;
                        this.e = str;
                        this.f = str2;
                        this.g = iCommonCallBack;
                    }

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                        com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                    }
                }, false, true);
                return;
            }
            try {
                i2 = Integer.parseInt(com.xunmeng.pinduoduo.aop_defensor.i.a(str, 4), 16);
            } catch (NumberFormatException unused) {
            }
            com.xunmeng.pinduoduo.app_album.album.a.h.i(fragment, i, i2, str2, c);
        } else if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(Fragment fragment, int i, String str, String str2, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            e(fragment, i, str, str2, iCommonCallBack, c);
        } else if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Fragment fragment, int i, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            d(fragment, i, iCommonCallBack, c);
        } else if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(Fragment fragment, int i, ICommonCallBack iCommonCallBack, boolean z) {
        if (z) {
            d(fragment, i, iCommonCallBack, c);
        } else if (iCommonCallBack != null) {
            PLog.logE(b, "\u0005\u00071ZZ", "0");
            iCommonCallBack.invoke(60000, null);
        }
    }
}
