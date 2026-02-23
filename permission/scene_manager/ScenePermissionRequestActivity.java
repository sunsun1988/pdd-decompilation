package com.xunmeng.pinduoduo.permission.scene_manager;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.Arrays;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ScenePermissionRequestActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    public static final int f19054a = ScreenUtil.dip2px(8.0f);
    public static final int b = ScreenUtil.dip2px(20.0f);
    public static final int c = ScreenUtil.dip2px(24.0f);
    private Intent e;
    private String f = com.pushsdk.a.d;
    private int g = 0;
    private boolean h = false;

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.h = true;
        Logger.logI("Pdd.ScenePermissionRequestActivity", "onRequestPermissionsResult.PermissionRequestBuilder@%s,permissions:%s,result:%s", "0", Integer.valueOf(i), Arrays.toString(strArr), Arrays.toString(iArr));
        j.f(this, i, strArr, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k */
    public void d() {
        if (this.g >= 3) {
            return;
        }
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (!com.xunmeng.pinduoduo.util.a.d(g) && TextUtils.equals(g.getClass().getName(), this.f)) {
            com.xunmeng.pinduoduo.sa.aop.b.a(g, this.e, "com.xunmeng.pinduoduo.permission.scene_manager.ScenePermissionRequestActivity#a");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074la", "0");
            return;
        }
        this.g++;
        HandlerBuilder.getMainHandler(ThreadBiz.HX).postDelayed("perm_activity_restore", new Runnable(this) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.i

            /* renamed from: a  reason: collision with root package name */
            private final ScenePermissionRequestActivity f19058a;

            @Override // java.lang.Runnable
            public void run() {
                this.f19058a.d();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19058a = this;
            }
        }, 100L);
        Logger.logI("Pdd.ScenePermissionRequestActivity", "restoreRequest not start, try cnt: " + this.g + ", current: " + g, "0");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(LayoutInflater.from(this).inflate(R.layout.pdd_res_0x7f0c08db, (ViewGroup) null));
        Intent intent = getIntent();
        if (intent != null) {
            int i = 0;
            try {
                this.e = intent;
                int intExtra = intent.getIntExtra("request_code", 0);
                try {
                    String[] stringArrayExtra = intent.getStringArrayExtra("permissions");
                    this.f = intent.getStringExtra("activity_name");
                    i(intent.getStringExtra("permission_id"), intent.getStringExtra("permission_scene"), stringArrayExtra, intent.getStringExtra("permission_sub_scene"));
                    android.support.v4.app.a.j(this, stringArrayExtra, intExtra);
                    Logger.logI("Pdd.ScenePermissionRequestActivity", "onCreate.PermissionRequestBuilder@%s, permissions:%s", "0", Integer.valueOf(intExtra), Arrays.toString(stringArrayExtra));
                } catch (Exception e) {
                    e = e;
                    i = intExtra;
                    Logger.e("Pdd.ScenePermissionRequestActivity", e);
                    finish();
                    if (i > 0) {
                        j.e(i);
                    }
                    com.xunmeng.pdd_av_foundation.a.a.c();
                }
            } catch (Exception e2) {
                e = e2;
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074kO", "0");
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    private void i(String str, String str2, String[] strArr, String str3) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            List<String> q = q.a().q(str);
            String l = q.a().l(str, str2);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(q) == 2 && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(q, 0)) && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(q, 1)) && !TextUtils.isEmpty(l)) {
                j((String) com.xunmeng.pinduoduo.aop_defensor.l.y(q, 0), (String) com.xunmeng.pinduoduo.aop_defensor.l.y(q, 1), l);
            }
        } else if (strArr != null && strArr.length != 0) {
            List<String> r = q.a().r(strArr, str3);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(r) == 3 && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 0)) && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 1)) && !TextUtils.isEmpty((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 2))) {
                j((String) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 0), (String) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 1), (String) com.xunmeng.pinduoduo.aop_defensor.l.y(r, 2));
            }
        }
    }

    private void j(String str, String str2, String str3) {
        BarUtils.m(getWindow());
        View findViewById = findViewById(R.id.pdd_res_0x7f0904c2);
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = ScreenUtil.getStatusBarHeight(this);
        int i = f19054a;
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        findViewById.setLayoutParams(layoutParams);
        GlideUtils.with(this).load(str).asBitmap().fitCenter().decodeDesiredSize(b, c).into((ImageView) findViewById(R.id.pdd_res_0x7f090be9));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) findViewById(R.id.pdd_res_0x7f091b1b), str2);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) findViewById(R.id.pdd_res_0x7f091b1a), str3);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    public void finishAndRemoveTask() {
        super.finishAndRemoveTask();
        overridePendingTransition(0, 0);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (!this.h && this.e != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R("com.xunmeng.pinduoduo.ui.activity.MainFrameActivity", this.f)) {
                HandlerBuilder.getMainHandler(ThreadBiz.HX).postDelayed("perm_activity_restore", new Runnable(this) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.h

                    /* renamed from: a  reason: collision with root package name */
                    private final ScenePermissionRequestActivity f19057a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f19057a.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19057a = this;
                    }
                }, 100L);
            }
            com.xunmeng.pdd_av_foundation.a.a.d();
            return;
        }
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }
}
