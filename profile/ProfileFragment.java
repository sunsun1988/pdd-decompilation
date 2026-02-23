package com.xunmeng.pinduoduo.profile;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.auth.PDDUserGender;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mm.opensdk.modelmsg.SendAuth;
import com.tencent.mm.opensdk.openapi.IWXAPI;
import com.tencent.mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_login.LoginInfo;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.service.IChatCameraService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.dialog.a;
import com.xunmeng.pinduoduo.interfaces.ProfileService;
import com.xunmeng.pinduoduo.number.api.PhoneNumberService;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.profile.BasePickerHelper;
import com.xunmeng.pinduoduo.profile.ProfileModel;
import com.xunmeng.pinduoduo.profile.entity.ProfileData;
import com.xunmeng.pinduoduo.profile.entity.b;
import com.xunmeng.pinduoduo.profile.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.util.l;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.io.File;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ProfileFragment extends PDDFragment implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    int f19595a;
    private LoginInfo aa;
    private g ab;
    private RecyclerView ac;
    private Activity ad;
    private ProfileData ae;
    private IUiListener af;
    private String ai;
    private JsonObject aj;
    private ProfileModel ak;
    private ai al;
    private String ao;
    private String ap;
    private String aq;
    @EventTrackInfo(key = "page_name", value = "personal_profile")
    private String page_name;
    @EventTrackInfo(key = "page_sn", value = "10006")
    private String page_sn;
    private int X = 0;
    private final AtomicBoolean Y = new AtomicBoolean(false);
    private final AtomicBoolean Z = new AtomicBoolean(false);
    private String ag = com.pushsdk.a.d;
    private String ah = com.pushsdk.a.d;
    private long am = 0;
    private final boolean an = !NewAppConfig.e();
    public boolean b = com.xunmeng.pinduoduo.profile.a.a.p();
    private int ar = -1;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public class a implements IUiListener {
        private a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074C2", "0");
            ProfileFragment.this.aa.result = 3;
            ProfileFragment profileFragment = ProfileFragment.this;
            profileFragment.aB(profileFragment.aa);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            ProfileFragment.this.aa.loginType = LoginInfo.LoginType.QQ;
            try {
                JSONObject jSONObject = (JSONObject) obj;
                String string = jSONObject.getString("access_token");
                String string2 = jSONObject.getString("openid");
                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2)) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("auth_code", string);
                    jSONObject2.put("open_id", string2);
                    ProfileFragment.this.aa.result = 1;
                    ProfileFragment.this.aa.authInfo = jSONObject2;
                } else {
                    ProfileFragment.this.aa.result = 2;
                }
                ProfileFragment profileFragment = ProfileFragment.this;
                profileFragment.aB(profileFragment.aa);
            } catch (Exception e) {
                Logger.e("ProfileNewFragment", e);
            }
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074BA", "0");
            ProfileFragment.this.aa.result = 2;
            ProfileFragment.this.aJ(com.pushsdk.a.d);
            ProfileFragment profileFragment = ProfileFragment.this;
            profileFragment.aB(profileFragment.aa);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aA() {
        if (this.an) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074D2", "0");
            ((IChatCameraService) Router.build("IChatCameraService").getModuleService(IChatCameraService.class)).startCapture(this, aG(), false, false, 107);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dx", "0");
        String a2 = StorageApi.e.a(SceneType.PROFILE);
        File file = new File(a2, (System.currentTimeMillis() + com.pushsdk.a.d) + ".jpg");
        this.ag = file.getAbsolutePath();
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        Uri a3 = com.xunmeng.pinduoduo.permission.fileprovider.a.a(this.ad, file);
        com.xunmeng.pinduoduo.permission.fileprovider.a.c(intent, true, true);
        intent.putExtra("output", a3);
        try {
            startActivityForResult(intent, 103);
        } catch (Exception e) {
            Logger.logI("ProfileNewFragment", "capture exception: " + e, "0");
            ToastUtil.showCustomToast(ImString.get(R.string.app_profile_msg_no_camera));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aB(LoginInfo loginInfo) {
        Message0 message0 = new Message0("auth_message");
        message0.put("extra", loginInfo);
        MessageCenter.getInstance().send(message0);
    }

    private String aG() {
        File o = StorageApi.o(SceneType.PROFILE);
        this.ao = new File(o, System.currentTimeMillis() + ".jpg").getAbsolutePath();
        Logger.logI("ProfileNewFragment", "getCropSavePath mTempPath:" + this.ao, "0");
        return this.ao;
    }

    private void aH() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("EXTRA_IMAGE_PATH", this.aq);
            jSONObject.put("EXTRA_SAVE_IMAGE_PATH", aG());
        } catch (JSONException e) {
            Logger.e("ProfileNewFragment", e);
        }
        RouterService.getInstance().builder(getContext(), "profile_crop.html").x(108, this).s(jSONObject).r();
    }

    private void aI(com.xunmeng.pinduoduo.profile.entity.c cVar) {
        boolean z;
        if (!TextUtils.isEmpty(this.ah)) {
            this.ah = com.pushsdk.a.d;
        }
        if (this.an && !TextUtils.isEmpty(this.ao)) {
            Logger.logI("ProfileNewFragment", "onTaskResult mTempPath:" + this.ao + ", mCaptureTempPath:" + this.ap, "0");
            StorageApi.h(new File(this.ao), "com.xunmeng.pinduoduo.profile.ProfileFragment");
            if (!TextUtils.isEmpty(this.ap)) {
                StorageApi.h(new File(this.ap), "com.xunmeng.pinduoduo.profile.ProfileFragment");
            }
        }
        if (cVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074EB", "0");
            z = false;
        } else {
            Logger.logI("ProfileNewFragment", "UploadResult msg " + cVar.b, "0");
            z = cVar.f19620a;
        }
        this.ai = "avatar";
        JsonObject jsonObject = new JsonObject();
        this.aj = jsonObject;
        if (z) {
            jsonObject.addProperty("avatar", cVar.b);
            aN(this.ai, this.aj.toString());
            return;
        }
        aF(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean aO(int i) {
        if (AbTest.isTrue("ab_personal_avatar_reject_code_6870", true)) {
            if (i == 43035 || i == 43105 || i == 43106) {
                return true;
            }
            return false;
        } else if (i == 43035 || i == 43105) {
            return true;
        } else {
            return false;
        }
    }

    private void aP(final String str) {
        String str2;
        AlertDialogHelper.Builder title = AlertDialogHelper.build(this.ad).canceledOnTouchOutside(false).title(ImString.get(R.string.app_profile_sycn_qq_title));
        if (str != null) {
            str2 = str;
        } else {
            str2 = com.pushsdk.a.d;
        }
        AlertDialogHelper.Builder onConfirm = title.content(str2).cancel(ImString.get(R.string.app_profile_edit_nick_name_is_phone_cancel)).confirm(ImString.get(R.string.app_profile_sycn_confirm)).showCloseBtn(true).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.21
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProfileFragment.this.showLoading(ImString.get(R.string.app_profile_sycning), LoadingType.MESSAGE.name);
                ProfileFragment.this.ab.j(false);
                if (str != null) {
                    ProfileFragment.this.e();
                } else {
                    ProfileFragment.this.aE(null);
                }
                ITracker.event().with(ProfileFragment.this).pageElSn(4971726).click().track();
            }
        });
        if (!aQ()) {
            onConfirm.show();
            ITracker.event().with(this).pageElSn(4971726).impr().track();
        }
    }

    private boolean aQ() {
        Activity activity = this.ad;
        if (activity != null && !activity.isFinishing()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aR() {
        if (this.ad == null) {
            return;
        }
        if (AbTest.instance().isFlowControl("ab_personal_permission_scene_6550", false)) {
            if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("personal").c().d()) != f.a.d) {
                com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene("personal").readStorage().writeStorage().callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.profile.e
                    private final ProfileFragment c;

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void a(boolean z) {
                        this.c.p(z);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.c = this;
                    }

                    @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                    public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                        com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                    }
                }));
                return;
            }
        } else if (!PermissionManager.hasReadStoragePermission(this.ad, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO")) {
            PermissionManager.requestReadStoragePermission(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.23
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    ProfileFragment.this.aR();
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                }
            }, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
            return;
        }
        g(this);
    }

    private void aT() {
        IWXAPI createWXAPI = WXAPIFactory.createWXAPI(com.xunmeng.pinduoduo.bridge.a.b(this.ad), com.xunmeng.pinduoduo.j.a.a().b(), true);
        if (!createWXAPI.isWXAppInstalled()) {
            hideLoading();
            aK();
            ToastUtil.showToast(this.ad, ImString.get(R.string.app_base_wx_not_installed));
            return;
        }
        createWXAPI.registerApp(com.xunmeng.pinduoduo.j.a.a().b());
        SendAuth.Req req = new SendAuth.Req();
        req.scope = "snsapi_userinfo";
        req.state = "auth_message";
        createWXAPI.sendReq(req);
        this.Y.set(false);
        this.Z.set(true);
    }

    private void as() {
        ((ProfileService) Router.build("ProfileService").getModuleService(ProfileService.class)).clear();
        com.xunmeng.pinduoduo.ag.a.f("app_setting", "Personal").remove("app_viewed_version_code");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ay() {
        String str;
        if (this.ae.getAvatar() != null) {
            str = r.a(this.ae.getAvatar()).toString();
        } else {
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            str = l.a();
        }
        this.ak.c(str, this.ae.getNickname(), this.ae.getGender(), this.ae.getBirthday(), this.ae.getPersonalized_signature(), this.ae.getAddress());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void az() {
        Activity activity = this.ad;
        if (activity != null && !activity.isFinishing()) {
            if (PmmCheckPermission.needRequestPermissionPmm(this.ad, "com.xunmeng.pinduoduo.profile.ProfileFragment", "l", "android.permission.CAMERA")) {
                PmmRequestPermission.requestPermissionsPmm(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.16
                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onSuccessCallBack() {
                        ProfileFragment.this.az();
                    }

                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onFailedCallBack() {
                    }
                }, 3, true, "com.xunmeng.pinduoduo.profile.ProfileFragment", "l", "android.permission.CAMERA");
                return;
            }
            if (AbTest.instance().isFlowControl("ab_personal_permission_scene_6550", false)) {
                if (com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("personal").d()) != f.a.d) {
                    com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene("personal").writeStorage().callback(new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.profile.d
                        private final ProfileFragment c;

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void a(boolean z) {
                            this.c.q(z);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.c = this;
                        }

                        @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                        public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                            com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                        }
                    }));
                    return;
                }
            } else if (!PermissionManager.hasWriteStoragePermission(this.ad)) {
                PermissionManager.requestReadStoragePermission(new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.17
                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onSuccessCallBack() {
                        ProfileFragment.this.aA();
                    }

                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onFailedCallBack() {
                    }
                }, "xunmeng.permission.READ_EXTERNAL_IMAGES_AND_VIDEO");
                return;
            }
            aA();
        }
    }

    public static void g(Fragment fragment) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("show_camera", false);
        bundle.putInt("select_count_mode", 0);
        Router.build("MultiImageSelectorActivity").with(bundle).requestCode(2001).go(fragment);
    }

    void d(int i) {
        Bundle bundle = new Bundle();
        bundle.putString("profile_edit_type", "introduction");
        bundle.putString("profile_edit_text", com.xunmeng.pinduoduo.profile.a.e.e());
        HashMap hashMap = new HashMap();
        hashMap.putAll(getPageContext());
        hashMap.putAll(getReferPageContext());
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        Router.build("edit_profile").requestCode(102).with(bundle).go(this);
        av("sign", i);
    }

    public void f() {
        String stringForAop;
        String stringForAop2;
        Logger.logI("ProfileNewFragment", "showSyncConfirmDialogWx abSyncWx:" + this.b, "0");
        AlertDialogHelper.Builder canceledOnTouchOutside = AlertDialogHelper.build(this.ad).canceledOnTouchOutside(false);
        if (this.b) {
            stringForAop = ImString.get(R.string.app_profile_sycn_wx_title_v2);
        } else {
            stringForAop = ImString.getStringForAop(this, R.string.app_profile_sycn_wx_title);
        }
        AlertDialogHelper.Builder title = canceledOnTouchOutside.title(stringForAop);
        if (this.b) {
            stringForAop2 = ImString.get(R.string.app_profile_sycn_wx_tip_v2);
        } else {
            stringForAop2 = ImString.getStringForAop(this, R.string.app_profile_sycn_wx_tip);
        }
        AlertDialogHelper.Builder onConfirm = title.content(stringForAop2).cancel(ImString.get(R.string.app_profile_edit_nick_name_is_phone_cancel)).confirm(ImString.get(R.string.app_profile_sycn_confirm)).showCloseBtn(true).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.22
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ProfileFragment.this.showLoading(ImString.get(R.string.app_profile_sycning), LoadingType.MESSAGE.name);
                ProfileFragment.this.ab.j(false);
                ProfileFragment.this.h("WX");
                ITracker.event().with(ProfileFragment.this).pageElSn(4971726).click().track();
            }
        });
        if (!aQ()) {
            onConfirm.show();
            ITracker.event().with(this).pageElSn(4971726).impr().track();
        }
    }

    public void h(final String str) {
        if (this.b) {
            Logger.logI("ProfileNewFragment", "abSyncWx fromThirdPart:" + str, "0");
            aS(false, str);
            return;
        }
        HttpCall.get().method("get").tag(requestTag()).url(com.xunmeng.pinduoduo.profile.a.a.h()).header(com.xunmeng.pinduoduo.profile.a.a.c()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.24
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Boolean valueOf;
                ProfileFragment profileFragment = ProfileFragment.this;
                if (jSONObject == null) {
                    valueOf = null;
                } else {
                    valueOf = Boolean.valueOf(jSONObject.optBoolean("is_subscribed"));
                }
                profileFragment.aS(valueOf, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("ProfileNewFragment", "check" + str + "Subscription: " + exc, "0");
                ProfileFragment.this.aS(null, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI("ProfileNewFragment", "check" + str + "Subscription: " + httpError, "0");
                ProfileFragment.this.aS(null, str);
            }
        }).build().execute();
    }

    public void i() {
        com.xunmeng.pinduoduo.dialog.a aVar = new com.xunmeng.pinduoduo.dialog.a(this.ad, R.style.pdd_res_0x7f110223);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.dialog.ActionSheetWindow");
        if (this.f19595a == LoginInfo.LoginType.WX.app_id) {
            aVar.h(ImString.getString((int) R.string.app_profile_modify_avatar_big_image), 0, false, new a.b() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.25
                @Override // com.xunmeng.pinduoduo.dialog.a.b
                public void a(String str, Object obj) {
                    RouterService.getInstance().builder(ProfileFragment.this.getContext(), "history_profile_photo.html").x(ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, ProfileFragment.this).r();
                }
            });
        }
        aVar.h(ImString.getString((int) R.string.app_profile_modify_avatar_image_album), 1, false, new a.b() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.2
            @Override // com.xunmeng.pinduoduo.dialog.a.b
            public void a(String str, Object obj) {
                ProfileFragment.this.aR();
                ProfileFragment.this.av("photo_lib", 99971);
            }
        });
        aVar.h(ImString.getString((int) R.string.app_profile_modify_avatar_take_photo), 0, false, new a.b() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.3
            @Override // com.xunmeng.pinduoduo.dialog.a.b
            public void a(String str, Object obj) {
                ProfileFragment.this.av("camera", 99972);
                ProfileFragment.this.az();
            }
        });
        aVar.show();
        av("portrait", 99963);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.aa = new LoginInfo();
        this.f19595a = com.xunmeng.pinduoduo.api_login.b.a.a().b().l();
        this.rootView = layoutInflater.inflate(R.layout.pdd_res_0x7f0c041f, viewGroup, false);
        if (com.xunmeng.pinduoduo.profile.a.a.t()) {
            aV();
        }
        at(this.rootView);
        au(this.rootView);
        return this.rootView;
    }

    public void j() {
        h hVar = new h(this.ad);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.profile.c_1");
        hVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.5
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                ProfileFragment.this.aw();
            }
        });
        hVar.show();
        av("nick", 99968);
    }

    public void k() {
        com.xunmeng.pinduoduo.dialog.a aVar = new com.xunmeng.pinduoduo.dialog.a(this.ad, R.style.pdd_res_0x7f110223);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.dialog.ActionSheetWindow");
        aVar.h(ImString.get(R.string.app_profile_text_male), PDDUserGender.MALE.code, false, new a.b() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.6
            @Override // com.xunmeng.pinduoduo.dialog.a.b
            public void a(String str, Object obj) {
                ProfileFragment.this.ai = "gender";
                ProfileFragment.this.aj = new JsonObject();
                ProfileFragment.this.aj.addProperty("gender", PDDUserGender.MALE.code);
                ProfileFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                ProfileFragment profileFragment = ProfileFragment.this;
                profileFragment.aN(profileFragment.ai, ProfileFragment.this.aj.toString());
                ProfileFragment.this.av("gender_save", 99960);
            }
        });
        aVar.h(ImString.get(R.string.app_profile_text_female), PDDUserGender.FEMALE.code, false, new a.b() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.7
            @Override // com.xunmeng.pinduoduo.dialog.a.b
            public void a(String str, Object obj) {
                ProfileFragment.this.ai = "gender";
                ProfileFragment.this.aj = new JsonObject();
                ProfileFragment.this.aj.addProperty("gender", PDDUserGender.FEMALE.code);
                ProfileFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                ProfileFragment profileFragment = ProfileFragment.this;
                profileFragment.aN(profileFragment.ai, ProfileFragment.this.aj.toString());
                ProfileFragment.this.av("gender_save", 99960);
            }
        });
        aVar.show();
        av("gender", 99967);
    }

    public void l() {
        BasePickerHelper.f(this.ad, new BasePickerHelper.c() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.8
            @Override // com.xunmeng.pinduoduo.profile.BasePickerHelper.c
            public void a(BasePickerHelper.a aVar, BasePickerHelper.a aVar2, View view) {
                Logger.logI("ProfileNewFragment", "first: " + aVar.f19585a + ", id: " + aVar.b + ", level:" + aVar.c, "0");
                Logger.logI("ProfileNewFragment", "second: " + aVar2.f19585a + ", id: " + aVar2.b + ", level:" + aVar2.c, "0");
                ProfileFragment.this.ai = "address";
                ProfileFragment.this.aj = new JsonObject();
                ProfileFragment.this.aj.addProperty("province_id", aVar.b);
                ProfileFragment.this.aj.addProperty("province", aVar.f19585a);
                if (aVar2.c == 2) {
                    ProfileFragment.this.aj.addProperty("city_id", aVar2.b);
                    ProfileFragment.this.aj.addProperty("city", aVar2.f19585a);
                } else if (aVar2.c == 3) {
                    ProfileFragment.this.aj.addProperty("district_id", aVar2.b);
                    ProfileFragment.this.aj.addProperty("district", aVar2.f19585a);
                }
                ProfileFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                ProfileFragment profileFragment = ProfileFragment.this;
                profileFragment.aN(profileFragment.ai, ProfileFragment.this.aj.toString());
                ProfileFragment.this.av("region_save", 99958);
            }
        });
        av("region", 99966);
    }

    public void m() {
        BasePickerHelper.g gVar = new BasePickerHelper.g();
        String d = com.xunmeng.pinduoduo.profile.a.e.d();
        if (!TextUtils.isEmpty(d)) {
            gVar.e(new Date(com.xunmeng.pinduoduo.basekit.commonutil.b.f(d, 0L) * 1000));
        }
        BasePickerHelper.g(this.ad, new BasePickerHelper.f() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.9
            @Override // com.bigkoo.pickerview.b.InterfaceC0093b
            public void a(Date date, View view) {
                ProfileFragment.this.ai = "birthday";
                ProfileFragment.this.aj = new JsonObject();
                ProfileFragment.this.aj.addProperty("birthday", Long.valueOf(date.getTime() / 1000));
                ProfileFragment.this.showLoading(com.pushsdk.a.d, LoadingType.BLACK.name);
                ProfileFragment profileFragment = ProfileFragment.this;
                profileFragment.aN(profileFragment.ai, ProfileFragment.this.aj.toString());
                ProfileFragment.this.av("birthday_save", 99961);
            }
        }, gVar);
        av("birthday", 99965);
    }

    public void n(final com.xunmeng.pinduoduo.profile.entity.b bVar) {
        b.a f;
        if (bVar == null || (f = bVar.f()) == null) {
            return;
        }
        AlertDialogHelper.build(this.ad).title(f.c()).cancel(f.b()).confirm(Html.fromHtml("<b>" + f.a() + "</b>")).showCloseBtn(true).onConfirm(new View.OnClickListener(this, bVar) { // from class: com.xunmeng.pinduoduo.profile.f

            /* renamed from: a  reason: collision with root package name */
            private final ProfileFragment f19621a;
            private final com.xunmeng.pinduoduo.profile.entity.b b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19621a.o(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19621a = this;
                this.b = bVar;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(com.xunmeng.pinduoduo.profile.entity.b bVar, View view) {
        if (this.ad != null) {
            com.xunmeng.pinduoduo.clipboard.f.g(bVar.d().getContent(), "com.xunmeng.pinduoduo.profile.ProfileFragment");
            ToastUtil.showActivityToast(this.ad, ImString.get(R.string.app_profile_pinDD_id_paste_success));
            NewEventTrackerUtils.with(this.ad).pageElSn(1979775).click().track();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0114, code lost:
        if (android.text.TextUtils.isEmpty(r7.ah) != false) goto L36;
     */
    @Override // android.support.v4.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r8, int r9, android.content.Intent r10) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.profile.ProfileFragment.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Activity activity = this.ad;
        if (activity != null && !activity.isFinishing() && !aa.a() && view.getId() == R.id.pdd_res_0x7f090dd7) {
            this.ad.onBackPressed();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (message0 != null && !TextUtils.isEmpty(message0.name)) {
            this.al.a(message0);
            String str = message0.name;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074BL\u0005\u0007%s\u0005\u0007%s", "0", message0.name, message0.payload);
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("auth_message", str)) {
                this.Y.set(true);
                if (message0.payload.opt("extra") instanceof LoginInfo) {
                    LoginInfo loginInfo = (LoginInfo) message0.payload.opt("extra");
                    if (loginInfo != null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BO\u0005\u0007%s", "0", Integer.valueOf(loginInfo.result));
                    }
                    aC(loginInfo);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074BP", "0");
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("auth_not_succeed", str)) {
                this.Y.set(true);
                aC(null);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074BQ", "0");
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("login_exchange", str)) {
                if (AbTest.instance().isFlowControl("ab_profile_login_exchange_5930", true)) {
                    as();
                    return;
                }
                final String optString = message0.payload.optString(GroupMemberFTSPO.UID);
                final String optString2 = message0.payload.optString("uin");
                final String optString3 = message0.payload.optString("access_token");
                final String optString4 = message0.payload.optString("login_type");
                if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString3)) {
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().p(false);
                    com.xunmeng.pinduoduo.api_login.b.a.a().b().c(true);
                    as();
                    ThreadPool.getInstance().newWorkerHandler(ThreadBiz.Personal).post("ProfileNewFragment#onReceive#doOnReceiveLoginExchange", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.11
                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.api_login.b.a.a().b().n(optString, optString2, optString3, optString4);
                            ThreadPool.getInstance().uiTask(ThreadBiz.Personal, "ProfileNewFragment#onReceive#onReceiveLoginExchangeSuccess", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.11.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    ToastUtil.showToast(NewBaseApplication.getContext(), (int) R.string.app_profile_login_extrange_success);
                                }
                            });
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(boolean z) {
        if (z) {
            aR();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(boolean z) {
        if (z) {
            aA();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(PhoneNumberService phoneNumberService) {
        NewEventTrackerUtils.with(this).append("page_sn", 10169).append("page_el_sn", 1630904).append(BaseFragment.EXTRA_KEY_SCENE, 1002).append("step", "result").append(Consts.STATUS_CODE, phoneNumberService.getStatus(1002).ordinal()).append("period", (Object) Long.valueOf(System.currentTimeMillis() - this.am)).append("cellular_type", com.xunmeng.pinduoduo.number.api.a.a()).append("data_switch", com.xunmeng.pinduoduo.number.api.a.c() ? 1 : 0).op(EventStat.Op.IMPR).track();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aC(LoginInfo loginInfo) {
        int i;
        if (!isAdded()) {
            return;
        }
        this.Z.set(false);
        if (loginInfo == null) {
            i = 2;
        } else {
            i = loginInfo.result;
        }
        if (i != 1) {
            if (i == 2 || i == 3 || i == 4) {
                hideLoading();
                aK();
            }
        } else {
            String optString = loginInfo.authInfo.optString("auth_code");
            if (loginInfo.loginType == LoginInfo.LoginType.WX) {
                aD(optString);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074E2", "0");
            } else if (loginInfo.loginType == LoginInfo.LoginType.QQ) {
                aE(optString);
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074E3\u0005\u0007%s", "0", Integer.valueOf(i));
    }

    private void aD(String str) {
        HashMap<String, String> c = com.xunmeng.pinduoduo.profile.a.a.c();
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("code", str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074E4\u0005\u0007%s", "0", str);
        }
        HttpCall.get().method("post").tag(requestTag()).url(com.xunmeng.pinduoduo.profile.a.a.d()).header(c).params(jsonObject.toString()).callback(new CMTCallback<ProfileModel.WechatUserInfo>() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.18
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public ProfileModel.WechatUserInfo parseResponseStringWrapper(String str2) throws Throwable {
                Logger.logI("ProfileNewFragment", "syncWxUserInfo: responseStr:" + str2, "0");
                return (ProfileModel.WechatUserInfo) super.parseResponseStringWrapper(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, ProfileModel.WechatUserInfo wechatUserInfo) {
                ProfileFragment.this.aL(wechatUserInfo, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("ProfileNewFragment", "syncWxUserInfo: " + exc, "0");
                ProfileFragment.this.aL(null, ImString.get(R.string.app_profile_sycn_error_toast));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI("ProfileNewFragment", "syncWxUserInfo: " + httpError, "0");
                String str2 = ImString.get(R.string.app_profile_sycn_error_toast);
                if (com.xunmeng.pinduoduo.profile.a.a.n()) {
                    if (httpError != null && com.xunmeng.pinduoduo.profile.a.a.o(httpError.getError_code()) && !TextUtils.isEmpty(httpError.getError_msg())) {
                        str2 = httpError.getError_msg();
                    }
                    ProfileFragment.this.aL(null, str2);
                    return;
                }
                if (i == 43023) {
                    str2 = ImString.get(R.string.app_profile_sycn_wx_error);
                }
                if (httpError != null && httpError.getError_code() == 43035) {
                    str2 = httpError.getError_msg();
                } else if (httpError != null && httpError.getError_code() == 43022) {
                    str2 = ImString.get(R.string.app_profile_sycn_wx_error_1);
                }
                ProfileFragment.this.aL(null, str2);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aE(String str) {
        HashMap<String, String> c = com.xunmeng.pinduoduo.profile.a.a.c();
        JsonObject jsonObject = new JsonObject();
        if (!TextUtils.isEmpty(str)) {
            jsonObject.addProperty("code", str);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074E6\u0005\u0007%s", "0", str);
        }
        HttpCall.get().method("post").tag(requestTag()).url(com.xunmeng.pinduoduo.profile.a.a.d()).header(c).params(jsonObject.toString()).callback(new CMTCallback<ProfileModel.QQUserInfo>() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.12
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, ProfileModel.QQUserInfo qQUserInfo) {
                String str2;
                String str3;
                Object[] objArr = new Object[3];
                String str4 = com.pushsdk.a.d;
                if (qQUserInfo != null) {
                    str2 = qQUserInfo.nickname;
                } else {
                    str2 = com.pushsdk.a.d;
                }
                objArr[0] = str2;
                if (qQUserInfo != null) {
                    str3 = qQUserInfo.avatar;
                } else {
                    str3 = com.pushsdk.a.d;
                }
                objArr[1] = str3;
                if (qQUserInfo != null) {
                    str4 = qQUserInfo.gender;
                }
                objArr[2] = str4;
                Logger.logI("ProfileNewFragment", "onResponseSuccess:(%s,%s,%s)", "0", objArr);
                ProfileFragment.this.aM(qQUserInfo, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public ProfileModel.QQUserInfo parseResponseStringWrapper(String str2) throws Throwable {
                Logger.logI("ProfileNewFragment", "syncQQUserInfo responseStr:" + str2, "0");
                return (ProfileModel.QQUserInfo) super.parseResponseStringWrapper(str2);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("ProfileNewFragment", "syncQQUserInfo  onFailure: " + exc, "0");
                ProfileFragment.this.aM(null, ImString.get(R.string.app_profile_sycn_error_toast));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str2;
                StringBuilder sb = new StringBuilder();
                sb.append("syncQQUserInfo onResponseError: ");
                if (httpError != null) {
                    str2 = httpError.toString();
                } else {
                    str2 = com.pushsdk.a.d;
                }
                sb.append(str2);
                Logger.logI("ProfileNewFragment", sb.toString(), "0");
                String str3 = ImString.get(R.string.app_profile_sycn_error_toast);
                if (com.xunmeng.pinduoduo.profile.a.a.n()) {
                    if (httpError != null && com.xunmeng.pinduoduo.profile.a.a.o(httpError.getError_code()) && !TextUtils.isEmpty(httpError.getError_msg())) {
                        str3 = httpError.getError_msg();
                    }
                    ProfileFragment.this.aM(null, str3);
                } else if (httpError != null && httpError.getError_code() == 43025) {
                    ProfileFragment.this.aM(null, str3);
                } else if (httpError != null && httpError.getError_code() == 43026) {
                    ProfileFragment.this.e();
                } else if (httpError != null && httpError.getError_code() == 43035) {
                    ProfileFragment.this.aM(null, httpError.getError_msg());
                } else {
                    ProfileFragment.this.aM(null, str3);
                }
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aF(boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        if (!isAdded()) {
            return;
        }
        hideLoading();
        if (!TextUtils.isEmpty(this.ai) && this.aj != null) {
            if (!z) {
                String stringForAop = ImString.getStringForAop(getResources(), R.string.app_profile_update_user_info_fail);
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("avatar", this.ai)) {
                    stringForAop = ImString.getStringForAop(getResources(), R.string.app_profile_update_user_info_avatar_fail);
                }
                ToastUtil.showToast(this.ad, stringForAop);
            } else {
                String str5 = this.ai;
                char c = 65535;
                switch (com.xunmeng.pinduoduo.aop_defensor.l.i(str5)) {
                    case -1405959847:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "avatar")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -1249512767:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "gender")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1147692044:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "address")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 70690926:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, LiveChatRichSpan.CONTENT_TYPE_NICKNAME)) {
                            c = 1;
                            break;
                        }
                        break;
                    case 161326857:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "personalized_signature")) {
                            c = 5;
                            break;
                        }
                        break;
                    case 1069376125:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str5, "birthday")) {
                            c = 4;
                            break;
                        }
                        break;
                }
                if (c != 0) {
                    if (c != 1) {
                        if (c != 2) {
                            if (c != 3) {
                                if (c != 4) {
                                    if (c == 5) {
                                        com.xunmeng.pinduoduo.profile.a.e.o(this.aj.get("personalized_signature").getAsString());
                                    }
                                } else {
                                    com.xunmeng.pinduoduo.profile.a.e.n(String.valueOf(this.aj.get("birthday").getAsLong()));
                                }
                            } else {
                                if (this.aj.has("province")) {
                                    str = this.aj.get("province").getAsString();
                                } else {
                                    str = com.pushsdk.a.d;
                                }
                                if (this.aj.has("city")) {
                                    str2 = this.aj.get("city").getAsString();
                                } else {
                                    str2 = com.pushsdk.a.d;
                                }
                                if (this.aj.has("district")) {
                                    str3 = this.aj.get("district").getAsString();
                                } else {
                                    str3 = com.pushsdk.a.d;
                                }
                                com.xunmeng.pinduoduo.profile.a.e.m(com.pushsdk.a.d, str, str2, str3, false);
                                if (com.xunmeng.pinduoduo.profile.a.a.q()) {
                                    if (this.aj.has("address_desc")) {
                                        str4 = this.aj.get("address_desc").getAsString();
                                    } else {
                                        str4 = com.pushsdk.a.d;
                                    }
                                    com.xunmeng.pinduoduo.profile.a.e.j(str4);
                                }
                            }
                        } else {
                            com.aimi.android.common.auth.b.z(this.aj.get("gender").getAsString());
                        }
                    } else {
                        com.aimi.android.common.auth.b.w(this.aj.get(LiveChatRichSpan.CONTENT_TYPE_NICKNAME).getAsString());
                    }
                } else {
                    com.aimi.android.common.auth.b.q(this.aj.get("avatar").getAsString());
                    ToastUtil.showToast(this.ad, ImString.getStringForAop(getResources(), R.string.app_profile_update_user_info_avatar_success));
                }
                this.ab.notifyDataSetChanged();
                MessageCenter.getInstance().send(new Message0(BotMessageConstants.LOGIN_USER_INFO));
            }
            this.ai = com.pushsdk.a.d;
            this.aj = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aJ(String str) {
        if (TextUtils.isEmpty(str)) {
            str = ImString.get(R.string.app_profile_sycn_error_toast);
        }
        hideLoading();
        ToastUtil.showToast(this.ad, str);
        aK();
    }

    private void aK() {
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "ProfileNewFragment#delayEnableSync", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.19
            @Override // java.lang.Runnable
            public void run() {
                if (!ProfileFragment.this.isAdded()) {
                    return;
                }
                ProfileFragment.this.ab.j(true);
            }
        }, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aL(ProfileModel.WechatUserInfo wechatUserInfo, String str) {
        String a2;
        if (!isAdded()) {
            return;
        }
        if (wechatUserInfo == null) {
            aJ(str);
            return;
        }
        if (wechatUserInfo.avatar != null) {
            a2 = r.a(wechatUserInfo.avatar).toString();
            if (TextUtils.isEmpty(a2)) {
                a2 = l.a();
            }
        } else {
            a2 = l.a();
        }
        this.ak.b(a2, wechatUserInfo.nickname, wechatUserInfo.gender, null, null, wechatUserInfo.address);
        this.ab.notifyDataSetChanged();
        hideLoading();
        ToastUtil.showToast(this.ad, ImString.get(R.string.app_profile_sycn_success_toast));
        aK();
        MessageCenter.getInstance().send(new Message0(BotMessageConstants.LOGIN_USER_INFO));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aM(ProfileModel.QQUserInfo qQUserInfo, String str) {
        String a2;
        if (!isAdded()) {
            return;
        }
        if (qQUserInfo == null) {
            aJ(str);
            return;
        }
        if (qQUserInfo.avatar != null) {
            a2 = r.a(qQUserInfo.avatar).toString();
            if (TextUtils.isEmpty(a2)) {
                a2 = l.a();
            }
        } else {
            a2 = l.a();
        }
        com.aimi.android.common.auth.b.J(String.valueOf(System.currentTimeMillis()));
        this.ak.b(a2, qQUserInfo.nickname, qQUserInfo.gender, null, null, qQUserInfo.address);
        this.ab.notifyDataSetChanged();
        hideLoading();
        ToastUtil.showToast(this.ad, ImString.get(R.string.app_profile_sycn_success_toast));
        aK();
        MessageCenter.getInstance().send(new Message0(BotMessageConstants.LOGIN_USER_INFO));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aN(String str, String str2) {
        HttpCall.get().method("post").tag(requestTag()).url(com.xunmeng.pinduoduo.profile.a.a.e(str)).header(com.xunmeng.pinduoduo.profile.a.a.c()).params(str2).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.20
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                Logger.logI("ProfileNewFragment", "updateUserInfo: " + jSONObject, "0");
                boolean z = false;
                if (com.xunmeng.pinduoduo.aop_defensor.l.R("avatar", ProfileFragment.this.ai)) {
                    String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    if (TextUtils.isEmpty(optString)) {
                        ProfileFragment.this.aF(false);
                        return;
                    }
                    ProfileFragment.this.aj.addProperty("avatar", optString);
                    ProfileFragment.this.aF(true);
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("address", ProfileFragment.this.ai)) {
                    if ((TextUtils.isEmpty(jSONObject.optString("province")) && TextUtils.isEmpty(jSONObject.optString("city")) && TextUtils.isEmpty(jSONObject.optString("district"))) ? true : true) {
                        ProfileFragment.this.aj = new JsonObject();
                        ProfileFragment.this.aj.addProperty("province", jSONObject.optString("province"));
                        ProfileFragment.this.aj.addProperty("city", jSONObject.optString("city"));
                        ProfileFragment.this.aj.addProperty("district", jSONObject.optString("district"));
                        if (com.xunmeng.pinduoduo.profile.a.a.q()) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074BE", "0");
                            ProfileFragment.this.aj.addProperty("address_desc", jSONObject.optString("address_desc"));
                        }
                    }
                    ProfileFragment.this.aF(true);
                } else {
                    ProfileFragment.this.aF(true);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                Logger.logI("ProfileNewFragment", "updateUserInfo: " + exc, "0");
                ProfileFragment.this.aF(false);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI("ProfileNewFragment", "updateUserInfo: " + httpError, "0");
                if (httpError != null && ProfileFragment.this.aO(httpError.getError_code())) {
                    ProfileFragment.this.hideLoading();
                    ToastUtil.showToast(ProfileFragment.this.ad, httpError.getError_msg());
                    return;
                }
                ProfileFragment.this.aF(false);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aS(Boolean bool, String str) {
        if (!isAdded()) {
            return;
        }
        if (bool == null) {
            aJ(com.pushsdk.a.d);
            return;
        }
        String str2 = null;
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "QQ")) {
            if (!p.g(bool)) {
                str2 = ImString.get(R.string.app_profile_sycn_qq_tip);
            }
            aP(str2);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "WX")) {
            if (p.g(bool)) {
                aD(null);
            } else {
                aT();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aU() {
        FragmentActivity activity = getActivity();
        if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
            try {
                String b = com.xunmeng.pinduoduo.basekit.d.a.b(getContext(), "component/version.json");
                if (b == null) {
                    return;
                }
                new AlertDialog.Builder(activity).setMessage(k.a(b).toString(2)).setTitle(ImString.get(R.string.app_profile_text_version)).setPositiveButton(ImString.get(R.string.app_profile_text_version_ok), new DialogInterface.OnClickListener() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.10
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                    }
                }).setCancelable(false).create().show();
            } catch (JSONException e) {
                Logger.e("ProfileNewFragment", e);
            }
        }
    }

    private void aV() {
        ForwardProps forwardProps = getForwardProps();
        if (forwardProps != null && forwardProps.getProps() != null) {
            try {
                this.ar = k.a(forwardProps.getProps()).optInt("fold_item_id", -1);
            } catch (JSONException e) {
                Logger.e("ProfileNewFragment", e);
            }
        }
    }

    private void at(View view) {
        if (com.xunmeng.pinduoduo.profile.a.a.t()) {
            this.ab = new g(this, this.ar);
        } else {
            this.ab = new g(this);
        }
        RecyclerView recyclerView = (RecyclerView) com.xunmeng.pinduoduo.profile.a.a.a(view, R.id.pdd_res_0x7f09132f);
        this.ac = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        this.ac.setVisibility(0);
        this.ac.setLayoutManager(new LinearLayoutManager(getContext()));
        this.ac.setAdapter(this.ab);
        this.ab.h(new g.a() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.13
            private long c;

            @Override // com.xunmeng.pinduoduo.profile.g.a
            public void b(View view2, int i, com.xunmeng.pinduoduo.profile.entity.b bVar) {
                if (!aa.a() && bVar != null) {
                    Logger.logI("ProfileNewFragment", "onItemClick position:" + i + "  data:" + bVar.a(), "0");
                    EventTrackSafetyUtils.Builder g = bVar.g(ProfileFragment.this.ad);
                    if (g != null) {
                        g.click().track();
                    }
                    if (bVar.a() == 7) {
                        ProfileFragment.this.d(bVar.h());
                        return;
                    } else if (bVar.a() == 10) {
                        ProfileFragment.this.n(bVar);
                        return;
                    } else if (bVar.a() == 8) {
                        RouterService.getInstance().go(ProfileFragment.this.ad, bVar.c(), null);
                        return;
                    } else if (bVar.a() == 9) {
                        ProfileFragment.this.c(bVar.c());
                        return;
                    } else {
                        if (bVar.a() == 17) {
                            long currentTimeMillis = System.currentTimeMillis();
                            if (currentTimeMillis - this.c < 3000) {
                                this.c = currentTimeMillis;
                                Logger.logE(com.pushsdk.a.d, "\u0005\u00074BJ", "0");
                                return;
                            }
                            this.c = currentTimeMillis;
                        }
                        RouterService.getInstance().go(ProfileFragment.this.ad, bVar.c(), null);
                        return;
                    }
                }
                Logger.logI("ProfileNewFragment", "data:" + bVar, "0");
            }
        });
    }

    private void au(View view) {
        LinearLayout linearLayout = (LinearLayout) com.xunmeng.pinduoduo.profile.a.a.a(view, R.id.pdd_res_0x7f090dd7);
        IconSVGView iconSVGView = (IconSVGView) com.xunmeng.pinduoduo.profile.a.a.a(view, R.id.pdd_res_0x7f090afc);
        TextView textView = (TextView) com.xunmeng.pinduoduo.profile.a.a.a(view, R.id.tv_title);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_profile_title));
        if (AbTest.instance().isFlowControl("ab_settings_show_version_info_53200", false) && com.aimi.android.common.build.a.r) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.14
                private long b;
                private int c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis - this.b >= 500) {
                        this.c = 0;
                    }
                    this.b = currentTimeMillis;
                    int i = this.c + 1;
                    this.c = i;
                    if (i >= 5) {
                        ProfileFragment.this.aU();
                        this.c = 0;
                    }
                }
            });
        }
        iconSVGView.setVisibility(0);
        linearLayout.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av(String str, int i) {
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(i);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_section", "main");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", str);
        EventTrackSafetyUtils.trackEvent(this.ad, EventStat.Event.PROFILE_CLICK, pageMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aw() {
        String g = com.xunmeng.pinduoduo.profile.a.a.g();
        HttpCall.get().method("GET").tag(requestTag()).url(g + "?config_mode=1").header(com.xunmeng.pinduoduo.profile.a.a.c()).callback(new CMTCallback<ProfileData>() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.15
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public ProfileData parseResponseStringWrapper(String str) throws Throwable {
                Logger.logI("ProfileNewFragment", "UserInfoService: " + str, "0");
                return (ProfileData) super.parseResponseStringWrapper(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, ProfileData profileData) {
                if (profileData == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074BF", "0");
                    ProfileFragment.this.ax();
                } else if (!ProfileFragment.this.isAdded()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074BG", "0");
                } else {
                    ProfileFragment.this.ae = profileData;
                    ProfileFragment.this.ay();
                    MessageCenter.getInstance().send(new Message0(BotMessageConstants.LOGIN_USER_INFO));
                    if (profileData.itemDataList != null) {
                        com.xunmeng.pinduoduo.profile.a.e.c(profileData.itemDataList);
                    }
                    if (ProfileFragment.this.ac != null) {
                        ProfileFragment.this.ab.k(ProfileFragment.this.ae);
                    }
                    ProfileFragment.this.ax();
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ax() {
        if (!isAdded()) {
            return;
        }
        hideLoading();
    }

    void c(String str) {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("personal.phone_binding_match", "psnl_phone_binding");
        if (!TextUtils.isEmpty(str) && str.contains(y)) {
            final PhoneNumberService phoneNumberService = (PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class);
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "ProfileNewFragment#bindPhoneEventTrack", new Runnable(this, phoneNumberService) { // from class: com.xunmeng.pinduoduo.profile.c

                /* renamed from: a  reason: collision with root package name */
                private final ProfileFragment f19618a;
                private final PhoneNumberService b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19618a.r(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19618a = this;
                    this.b = phoneNumberService;
                }
            }, 1500L);
            Uri.Builder appendQueryParameter = r.a(str).buildUpon().appendQueryParameter("from", "profile");
            Uri.Builder appendQueryParameter2 = appendQueryParameter.appendQueryParameter(Consts.STATUS_CODE, com.pushsdk.a.d + phoneNumberService.getStatus(1002).ordinal());
            str = appendQueryParameter2.appendQueryParameter(GestureAction.ACTION_START, com.pushsdk.a.d + this.am).toString();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074D0\u0005\u0007%s", "0", str);
        RouterService.getInstance().go(this.ad, str, null);
    }

    void e() {
        if (com.xunmeng.pinduoduo.bridge.a.k()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Dz", "0");
            try {
                Intent intent = new Intent();
                intent.setAction("htj_qqsync").addFlags(268435456);
                startActivity(intent);
            } catch (Exception e) {
                FragmentActivity activity = getActivity();
                ToastUtil.showToast(activity, "start activity failed, update htj:  " + e);
                hideLoading();
            }
            this.Y.set(false);
            this.Z.set(true);
            return;
        }
        Tencent createInstance = Tencent.createInstance(com.xunmeng.pinduoduo.j.a.a().c(), this.ad);
        a aVar = new a();
        this.af = aVar;
        createInstance.login(this, "get_simple_userinfo", aVar);
        this.Y.set(false);
        this.Z.set(true);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ai aiVar = new ai(this, new Runnable() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.1
            @Override // java.lang.Runnable
            public void run() {
                BasePickerHelper.e();
            }
        });
        this.al = aiVar;
        aiVar.b();
        ((PhoneNumberService) Router.build("PhoneNumberService").getModuleService(PhoneNumberService.class)).init(1002);
        this.am = System.currentTimeMillis();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.ad = getActivity();
        this.ak = new ProfileModel();
        registerEvent("auth_message", "auth_not_succeed", "login_exchange");
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.X > 0 && this.Z.get()) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Personal, "ProfileNewFragment#onResume#onAuthCodeResponse", new Runnable() { // from class: com.xunmeng.pinduoduo.profile.ProfileFragment.4
                @Override // java.lang.Runnable
                public void run() {
                    if (!ProfileFragment.this.Y.get()) {
                        ProfileFragment.this.aC(null);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074BK", "0");
                    }
                }
            }, 1000L);
        }
        this.X++;
        aw();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void s(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        aI((com.xunmeng.pinduoduo.profile.entity.c) bVar.l());
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ Void t(com.xunmeng.pinduoduo.bolts.b bVar) throws Exception {
        aI((com.xunmeng.pinduoduo.profile.entity.c) bVar.l());
        return null;
    }
}
