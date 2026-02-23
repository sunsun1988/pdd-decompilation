package com.xunmeng.pinduoduo.app_album.album;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentTransaction;
import android.support.v4.view.u;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorFragment;
import com.xunmeng.pinduoduo.app_album.album.a.i;
import com.xunmeng.pinduoduo.app_album.album.b.a_1;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.upload_base.entity.SelectVideoEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ad;
import com.xunmeng.pinduoduo.util.al;
import com.xunmeng.router.Router;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MultiImageSelectorActivity extends BaseActivity implements MultiImageSelectorFragment.a, com.xunmeng.pinduoduo.app_album.album.interfaces.b, com.xunmeng.pinduoduo.interfaces.o {
    private static final String x = "MultiImageSelectorActivity";
    private Button A;
    private int B;
    private int H;
    private int I;
    private int J;
    private int K;
    private com.xunmeng.pinduoduo.app_album.album.a.i aA;
    private com.xunmeng.pinduoduo.app_album.album.widget.f aB;
    private boolean aC;
    private String aH;
    private int as;
    private int au;
    private boolean av;
    private boolean aw;
    private int ax;
    private String ay;
    private String az;
    private ArrayList<String> y = new ArrayList<>();
    private ArrayList<SelectVideoEntity> z = new ArrayList<>();
    private boolean C = false;
    private String D = com.pushsdk.a.d;
    private boolean E = false;
    private String F = com.pushsdk.a.d;
    private String G = com.pushsdk.a.d;
    private boolean ar = false;
    private boolean at = true;
    private boolean aD = false;
    private boolean aE = false;
    private boolean aF = false;
    private int aG = 0;
    private String aI = "album";

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        updatePageStack(0, "pdd_multiimage_selector");
        updatePageStack(4, "multiImage_selector.html");
        super.onCreate(bundle);
        aK();
        aL();
        aM();
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        setResult(0);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        setResult(0);
        finish();
    }

    private void aM() {
        String str = x;
        PLog.logI(str, "\u0005\u00071Yb", "0");
        if (!com.xunmeng.pinduoduo.app_album.album.a.e.a(this.aI, false, true)) {
            com.xunmeng.pinduoduo.app_album.album.a.e.b(this.aI, new com.xunmeng.pinduoduo.permission.scene_manager.c(this) { // from class: com.xunmeng.pinduoduo.app_album.album.c
                private final MultiImageSelectorActivity c;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.t(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            }, false, true);
            return;
        }
        PLog.logI(str, "\u0005\u00071Yc", "0");
        aN();
    }

    private void aN() {
        boolean z;
        boolean z2;
        Intent intent = getIntent();
        int b = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "show_mode", 0);
        this.au = b;
        if (2 == b) {
            setContentView(R.layout.pdd_res_0x7f0c008c);
            aS();
        } else {
            setContentView(R.layout.pdd_res_0x7f0c008b);
            aR();
        }
        String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, BaseFragment.EXTRA_KEY_SCENE);
        if (f != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, f)) {
            this.aI = f;
        }
        this.B = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "max_select_count", 9);
        this.as = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "select_count_mode", 1);
        this.at = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "start_video_play", true);
        this.av = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "hide_submit_btn", false);
        this.D = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "back_with_msg");
        this.E = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "video_edit", false);
        this.F = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_edit_data");
        this.G = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "track_biz_map");
        this.H = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_min_seconds", 1);
        this.I = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_select_max_seconds", 180);
        this.J = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_upload_max_seconds", 15);
        String str = "video_select_max_size";
        this.K = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "video_select_max_size", 40);
        this.ay = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "photo_edit_page_param");
        if (com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "auto_scroll_to_first_checked_position", false) && com.xunmeng.pinduoduo.app_album.album.a.a.c()) {
            z = true;
        } else {
            z = false;
        }
        this.aD = z;
        this.aF = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "enable_imgs_sorted_with_dragging", false);
        this.aE = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "show_preview_with_close", false);
        if (com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "show_preview_with_close_bottom", false) && com.xunmeng.pinduoduo.app_album.album.a.a.d()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.aC = z2;
        if (com.xunmeng.pinduoduo.app_album.album.a.a.e()) {
            this.aG = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "min_number_of_photos_selected", 0);
            this.aH = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "media_selected_hint");
        }
        boolean a2 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "show_camera", false);
        if (this.as == 1 && intent.hasExtra("default_list")) {
            this.y = com.xunmeng.pinduoduo.aop_defensor.j.k(intent, "default_list");
            int i = 0;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.v(this.y)) {
                ArrayList<String> arrayList = this.y;
                arrayList.set(i, com.xunmeng.pinduoduo.app_album.album.a.b.b((String) com.xunmeng.pinduoduo.aop_defensor.l.z(arrayList, i)));
                i++;
                str = str;
            }
        }
        String str2 = str;
        boolean a3 = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "show_raw", false);
        this.aw = com.xunmeng.pinduoduo.aop_defensor.j.a(intent, "upload_result", false);
        this.ax = com.xunmeng.pinduoduo.aop_defensor.j.b(intent, "theme_color", 0);
        this.az = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "bucket_tag");
        Bundle bundle = new Bundle();
        bundle.putString("scene_name", this.aI);
        bundle.putInt("max_select_count", this.B);
        bundle.putInt("select_count_mode", this.as);
        bundle.putBoolean("show_camera", a2);
        bundle.putBoolean("show_raw", a3);
        bundle.putInt("show_mode", this.au);
        bundle.putStringArrayList("default_result", this.y);
        bundle.putInt("theme_color", this.ax);
        bundle.putString("photo_edit_page_param", this.ay);
        bundle.putBoolean("auto_scroll_to_first_checked_position", this.aD);
        bundle.putBoolean("enable_imgs_sorted_with_dragging", this.aF);
        bundle.putBoolean("show_preview_with_close", this.aE);
        bundle.putBoolean("show_preview_with_close_bottom", this.aC);
        bundle.putInt("video_select_max_seconds", this.I);
        bundle.putInt(str2, this.K);
        bundle.putInt("min_number_of_photos_selected", this.aG);
        if (!TextUtils.isEmpty(this.aH)) {
            bundle.putString("media_selected_hint", this.aH);
        }
        if (this.ar) {
            this.am = new MultiImageSelectorFragment();
            this.am.setArguments(bundle);
            ((MultiImageSelectorFragment) this.am).i(this);
            aL();
            getSupportFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f090926, this.am, MultiImageSelectorFragment.class.getCanonicalName()).commitAllowingStateLoss();
        } else {
            MultiImageSelectorFragment multiImageSelectorFragment = new MultiImageSelectorFragment();
            multiImageSelectorFragment.setArguments(bundle);
            multiImageSelectorFragment.i(this);
            aL();
            getSupportFragmentManager().beginTransaction().add(R.id.pdd_res_0x7f090926, multiImageSelectorFragment, MultiImageSelectorFragment.class.getCanonicalName()).commitAllowingStateLoss();
        }
        if (this.aw) {
            this.aA = new com.xunmeng.pinduoduo.app_album.album.a.i();
        }
    }

    private void aO(ArrayList<String> arrayList, boolean z) {
        String str = x;
        PLog.logI(str, "gobackWithResult " + z, "0");
        if (arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
        while (W.hasNext()) {
            String str2 = (String) W.next();
            if (com.xunmeng.pinduoduo.app_album.album.a.b.a(str2)) {
                arrayList2.add(str2);
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator W2 = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList);
        while (W2.hasNext()) {
            String str3 = (String) W2.next();
            String str4 = x;
            Logger.logI(str4, arrayList.indexOf(str3) + " image path is" + str3, "0");
        }
        String str5 = x;
        PLog.logI(str5, "gobackWithResult image list size " + com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList), "0");
        if (aV()) {
            if (!this.aw) {
                PLog.logI(str5, "\u0005\u00071YB", "0");
                Intent intent = new Intent();
                intent.putStringArrayListExtra("select_result", arrayList);
                intent.putExtra("raw", z);
                setResult(-1, intent);
                finish();
                return;
            }
            PLog.logI(str5, "\u0005\u00071YH", "0");
            if (this.aB == null) {
                com.xunmeng.pinduoduo.app_album.album.widget.f fVar = new com.xunmeng.pinduoduo.app_album.album.widget.f(this);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.app_album.album.widget.b_1");
                this.aB = fVar;
                fVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorActivity.1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public void onDismiss(DialogInterface dialogInterface) {
                        if (MultiImageSelectorActivity.this.aA != null) {
                            MultiImageSelectorActivity.this.aA.g();
                        }
                    }
                });
            }
            this.aB.show();
            this.aA.e(arrayList, this.az, true, new i.a() { // from class: com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorActivity.2
                @Override // com.xunmeng.pinduoduo.app_album.album.a.i.a
                public void b(ArrayList<a_1> arrayList3) {
                    PLog.logI(MultiImageSelectorActivity.x, "\u0005\u00071Y8", "0");
                    if (MultiImageSelectorActivity.this.aB != null) {
                        MultiImageSelectorActivity.this.aB.dismiss();
                    }
                    Intent intent2 = new Intent();
                    ArrayList<String> arrayList4 = new ArrayList<>();
                    Iterator W3 = com.xunmeng.pinduoduo.aop_defensor.l.W(arrayList3);
                    while (W3.hasNext()) {
                        arrayList4.add(((a_1) W3.next()).a());
                    }
                    intent2.putParcelableArrayListExtra("select_result_images", arrayList3);
                    intent2.putStringArrayListExtra("select_result", arrayList4);
                    MultiImageSelectorActivity.this.setResult(-1, intent2);
                    MultiImageSelectorActivity.this.finish();
                }

                @Override // com.xunmeng.pinduoduo.app_album.album.a.i.a
                public void c() {
                    PLog.logI(MultiImageSelectorActivity.x, "\u0005\u00071YE", "0");
                    if (MultiImageSelectorActivity.this.aB != null) {
                        MultiImageSelectorActivity.this.aB.dismiss();
                    }
                    ToastUtil.showToast(MultiImageSelectorActivity.this, (int) R.string.network_error);
                }
            });
            return;
        }
        PLog.logI(str5, "\u0005\u00071Z3", "0");
        registerEvent("image_edit_finish");
        registerEvent("album_page_finish");
        MessageCenter.getInstance().send(aQ(z, arrayList));
    }

    private Message0 aP(List<String> list, List<Long> list2) {
        Message0 message0 = new Message0(this.D);
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            jSONArray.put((String) V.next());
        }
        JSONArray jSONArray2 = new JSONArray();
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
        while (V2.hasNext()) {
            jSONArray2.put(com.xunmeng.pinduoduo.aop_defensor.p.c((Long) V2.next()));
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("video_edit", this.E);
            jSONObject.put("video_path_list", jSONArray);
            jSONObject.put("duration_list", jSONArray2);
            jSONObject.put("track_biz_map", this.G);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        message0.put("select_result", jSONObject);
        return message0;
    }

    private Message0 aQ(boolean z, List<String> list) {
        Message0 message0 = new Message0(this.D);
        message0.put("raw", Boolean.valueOf(z));
        JSONArray jSONArray = new JSONArray();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            jSONArray.put((String) V.next());
        }
        message0.put("select_result", jSONArray);
        return message0;
    }

    private void aT() {
        if (this.A == null) {
            return;
        }
        Object[] objArr = new Object[3];
        int i = 0;
        objArr[0] = ImString.getStringForAop(this, R.string.app_album_complete_button);
        ArrayList<String> arrayList = this.y;
        if (arrayList != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList);
        }
        objArr[1] = Integer.valueOf(i);
        objArr[2] = Integer.valueOf(this.B);
        this.A.setText(com.xunmeng.pinduoduo.aop_defensor.h.h("%s(%d/%d)", objArr));
    }

    private void aU() {
        if (this.A == null) {
            return;
        }
        ArrayList<String> arrayList = this.y;
        if (arrayList != null && com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) > 0) {
            if (!this.A.isEnabled()) {
                this.A.setEnabled(true);
                return;
            }
            return;
        }
        this.A.setText(R.string.app_album_complete_button);
        this.A.setEnabled(false);
    }

    private boolean aV() {
        return TextUtils.isEmpty(this.D);
    }

    private boolean aW() {
        if (!TextUtils.isEmpty(this.D) && this.E) {
            return true;
        }
        return false;
    }

    private void aX(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("video_play_path", str);
        bundle.putInt("video_play_mode", 1);
        Router.build("CommentCameraActivity").with(bundle).requestCode(4001).go(this);
    }

    public void a(ArrayList<String> arrayList) {
        aO(arrayList, this.C);
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.interfaces.b
    public void b(String str, long j, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        if (this.as == 0) {
            int i = this.au;
            if (i == 2) {
                if (j <= 0) {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_album_video_enable));
                    return;
                }
                if (this.I <= 0) {
                    this.I = 180;
                }
                int i2 = this.H;
                long j2 = this.I * 1000;
                if (j < i2 * 1000) {
                    ToastUtil.showCustomToast(ImString.getString(R.string.app_album_video_timeout_more_than_a_minute, Integer.valueOf(i2)));
                    return;
                } else if (ad.b(j2, j)) {
                    int i3 = this.I;
                    if (i3 % 60 == 0) {
                        ToastUtil.showCustomToast(ImString.getString(R.string.app_album_video_timeout, Integer.valueOf(i2), Integer.valueOf(this.I / 60)));
                        return;
                    } else {
                        ToastUtil.showCustomToast(ImString.getString(R.string.app_album_video_timeout_less_than_a_minute, Integer.valueOf(i3)));
                        return;
                    }
                } else {
                    long j3 = this.J * 1000;
                    if (j3 > 0 && ad.b(j3, j)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("video_path", str);
                        bundle.putBoolean("video_edit", this.E);
                        bundle.putString("video_edit_data", this.F);
                        bundle.putString("track_biz_map", this.G);
                        Router.build("VideoClipActivity").with(bundle).requestCode(5001).go(this);
                        return;
                    } else if (aW()) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(str);
                        LinkedList linkedList2 = new LinkedList();
                        linkedList2.add(Long.valueOf(j / 1000));
                        registerEvent("video_edit_finish");
                        MessageCenter.getInstance().send(aP(linkedList, linkedList2));
                        return;
                    } else if (this.at) {
                        aX(str);
                        return;
                    } else {
                        ArrayList<String> arrayList3 = this.y;
                        if (arrayList3 != null) {
                            arrayList3.clear();
                            this.y.add(str);
                        }
                        aO(this.y, this.C);
                        return;
                    }
                }
            }
            if (i == 3 && j > 0) {
                int i4 = this.I;
                if (i4 <= 0) {
                    i4 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("video.gallery_video_select_duration_limit", "15"), 15);
                }
                if (j / 1000 > i4) {
                    ToastUtil.showCustomToast(com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getString((int) R.string.app_album_msg_video_duration_limit), al.f(j), Integer.valueOf(i4)));
                    return;
                }
            }
            ArrayList<String> arrayList4 = this.y;
            if (arrayList4 != null) {
                arrayList4.clear();
                this.y.add(str);
            }
            aO(this.y, this.C);
            return;
        }
        if (z && (arrayList2 = this.y) != null && !arrayList2.contains(str)) {
            this.y.add(str);
        } else if (!z && (arrayList = this.y) != null && arrayList.contains(str)) {
            this.y.remove(str);
        }
        aT();
        aU();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isDarkMode() {
        if (this.aE && this.aC && com.xunmeng.pinduoduo.app_album.album.a.a.f()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.interfaces.b
    public void m(ArrayList<String> arrayList, boolean z, boolean z2) {
        if (z2) {
            aO(arrayList, z);
        } else if (arrayList != null) {
            ArrayList<String> arrayList2 = this.y;
            if (arrayList2 != null) {
                arrayList2.clear();
                this.y.addAll(arrayList);
            }
            aT();
            aU();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.interfaces.b
    public void n(File file) {
        if (file != null) {
            com.xunmeng.pinduoduo.sa.aop.a.a(this, new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)), "com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorActivity#a");
            Intent intent = new Intent();
            ArrayList<String> arrayList = this.y;
            if (arrayList != null) {
                arrayList.add(file.getAbsolutePath());
            }
            if (aV()) {
                intent.putExtra("raw", this.C);
                intent.putStringArrayListExtra("select_result", this.y);
                setResult(-1, intent);
                finish();
                return;
            }
            registerEvent("image_edit_finish");
            MessageCenter.getInstance().send(aQ(this.C, this.y));
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        if ((i == 5001 || i == 4001) && i2 == -1) {
            this.z.add(new SelectVideoEntity(com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "video_path"), com.xunmeng.pinduoduo.aop_defensor.j.c(intent, "video_duration", 0L)));
            intent.putParcelableArrayListExtra("select_result", this.z);
            intent.putExtra("extra_modify_video", false);
            intent.putExtra("video_mode_result", true);
            setResult(-1, intent);
            finish();
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("image_edit_finish", message0.name)) {
            unRegisterEvent("image_edit_finish");
            finish();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("video_edit_finish", message0.name)) {
            unRegisterEvent("video_edit_finish");
            finish();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("album_page_finish", message0.name)) {
            unRegisterEvent("album_page_finish");
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(View view) {
        a(this.y);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(boolean z) {
        if (z) {
            PLog.logI(x, "\u0005\u00071Zb", "0");
            aM();
            return;
        }
        PLog.logI(x, "\u0005\u00071Zc", "0");
        finish();
    }

    private void aJ(boolean z) {
        int i;
        int i2;
        Window window = getWindow();
        if (window == null) {
            return;
        }
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        if (z) {
            i = -16777216;
        } else {
            i = -1;
        }
        window.setStatusBarColor(i);
        View decorView = window.getDecorView();
        if (z) {
            i2 = 0;
        } else {
            i2 = 8192;
        }
        decorView.setSystemUiVisibility(i2);
        View childAt = ((ViewGroup) window.findViewById(16908290)).getChildAt(0);
        if (childAt != null) {
            u.O(childAt, false);
            u.M(childAt);
        }
    }

    private void aK() {
        this.ar = com.xunmeng.pinduoduo.app_album.album.a.a.b();
    }

    private void aL() {
        FragmentTransaction beginTransaction = getSupportFragmentManager().beginTransaction();
        MultiImageSelectorFragment multiImageSelectorFragment = (MultiImageSelectorFragment) getSupportFragmentManager().findFragmentByTag(MultiImageSelectorFragment.class.getCanonicalName());
        if (multiImageSelectorFragment != null) {
            beginTransaction.remove(multiImageSelectorFragment);
            beginTransaction.commitAllowingStateLoss();
            PLog.logI(x, "\u0005\u00071Ya", "0");
        }
    }

    private void aR() {
        findViewById(R.id.pdd_res_0x7f090381).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.d

            /* renamed from: a  reason: collision with root package name */
            private final MultiImageSelectorActivity f6866a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6866a.s(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6866a = this;
            }
        });
        this.A = (Button) findViewById(R.id.pdd_res_0x7f090516);
        ArrayList<String> arrayList = this.y;
        if (arrayList != null && com.xunmeng.pinduoduo.aop_defensor.l.v(arrayList) > 0) {
            aT();
            this.A.setEnabled(true);
        } else {
            this.A.setText(R.string.app_album_complete_button);
            this.A.setEnabled(false);
        }
        this.A.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.e

            /* renamed from: a  reason: collision with root package name */
            private final MultiImageSelectorActivity f6867a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6867a.r(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6867a = this;
            }
        });
        if (this.av && this.as == 0) {
            this.A.setVisibility(8);
        }
        setNavigationBarColor(-1);
        this.L = findViewById(R.id.pdd_res_0x7f091d9b);
    }

    private void aS() {
        findViewById(R.id.pdd_res_0x7f091783).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.f

            /* renamed from: a  reason: collision with root package name */
            private final MultiImageSelectorActivity f6868a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6868a.q(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6868a = this;
            }
        });
        setNavigationBarColor(-1);
        this.L = findViewById(R.id.pdd_res_0x7f091d9b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        if (Build.VERSION.SDK_INT >= 23) {
            aJ(isDarkMode());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pinduoduo.app_album.album.a.i iVar = this.aA;
        if (iVar != null) {
            iVar.g();
        }
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.interfaces.b
    public void o(boolean z) {
        this.C = z;
    }

    @Override // com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorFragment.a
    public void p(ArrayList<String> arrayList) {
        a(arrayList);
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected int getStatusBarColor() {
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    protected boolean isChangeStatusBarColor() {
        return true;
    }
}
