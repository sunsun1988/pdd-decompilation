package com.xunmeng.pinduoduo.debug;

import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.util.n;
import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.c;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.common_upgrade.PatchType;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class AppInfoTestActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f13899a;
    private TextView m;

    private String n() {
        e c = d.c(new Object[0], this, f13899a, false, 5921);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder((int) TDnsSourceType.kDSourceProxy);
        sb.append("\npid:");
        sb.append(Process.myPid());
        sb.append("\n");
        sb.append("market_model: ");
        sb.append(c.b());
        sb.append("\n");
        sb.append("pdd_id: ");
        sb.append(com.xunmeng.pinduoduo.basekit.a.b.b().e());
        sb.append("\n");
        sb.append("uid: ");
        sb.append(com.aimi.android.common.auth.b.g());
        sb.append("\n");
        sb.append("is64Bit: ");
        sb.append(n.j());
        sb.append("\n");
        sb.append("arch: ");
        sb.append(n.k(this));
        sb.append("\n");
        sb.append("volantis_no: ");
        sb.append(com.xunmeng.pinduoduo.arch.foundation.c.c().e().d());
        sb.append("\n");
        sb.append("commit_id: ");
        sb.append(com.aimi.android.common.build.a.o);
        sb.append("\n");
        sb.append("patch_version: ");
        sb.append(com.aimi.android.common.build.a.P);
        if (b(PatchType.TINKER)) {
            sb.append("\n");
            sb.append("tinker patch已经合成成功，下次启动生效");
        }
        sb.append("\n");
        sb.append("组件包版本号： 点击 版本信息 页面，底部可查看");
        return sb.toString();
    }

    public void go2Url(View view) {
        if (d.c(new Object[]{view}, this, f13899a, false, 5916).f1422a) {
            return;
        }
        String l = l.l(((EditText) findViewById(R.id.pdd_res_0x7f090626)).getText().toString());
        if (!TextUtils.isEmpty(l)) {
            RouterService.getInstance().go(this, l, null);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (d.c(new Object[]{view}, this, f13899a, false, 5915).f1422a || aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090dd7) {
            finish();
        } else if (id == R.id.pdd_res_0x7f0903ae) {
            RouterService.getInstance().go(this, "internal_version_info.html", null);
        } else if (id == R.id.pdd_res_0x7f090388) {
            RouterService.getInstance().go(this, "dynamic_htq_bridge_page.html", null);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        if (d.c(new Object[]{bundle}, this, f13899a, false, 5914).f1422a) {
            return;
        }
        super.onCreate(bundle);
        if (!AbTest.instance().isFlowControl("white_list", false) && !com.xunmeng.pinduoduo.bridge.a.f()) {
            finish();
            com.xunmeng.pdd_av_foundation.a.a.c();
            return;
        }
        setContentView(R.layout.pdd_res_0x7f0c02b0);
        l.T(findViewById(R.id.pdd_res_0x7f090afc), 0);
        findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (NewAppConfig.debuggable()) {
            str = "Debug";
        } else {
            str = "Release";
        }
        l.O(textView, str);
        textView.setVisibility(0);
        Button button = (Button) findViewById(R.id.pdd_res_0x7f090388);
        if (!com.aimi.android.common.build.a.l) {
            button.setVisibility(0);
            button.setOnClickListener(this);
        }
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091912);
        this.m = textView2;
        textView2.append(n());
        int[] iArr = {R.id.pdd_res_0x7f0903ae};
        for (int i = 0; i < 1; i++) {
            findViewById(l.b(iArr, i)).setOnClickListener(this);
        }
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (d.c(new Object[0], this, f13899a, false, 5920).f1422a) {
            return;
        }
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        if (d.c(new Object[0], this, f13899a, false, 5923).f1422a) {
            return;
        }
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        if (d.c(new Object[0], this, f13899a, false, 5922).f1422a) {
            return;
        }
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    public void queryApolloConfig(View view) {
        if (d.c(new Object[]{view}, this, f13899a, false, 5917).f1422a) {
            return;
        }
        l.O(this.m, Configuration.getInstance().getConfiguration(l.l(((EditText) findViewById(R.id.pdd_res_0x7f090615)).getText().toString()), "无配置"));
    }

    public void queryApolloNewAB(View view) {
        if (d.c(new Object[]{view}, this, f13899a, false, 5918).f1422a) {
            return;
        }
        l.O(this.m, AbTest.instance().getExpValue(l.l(((EditText) findViewById(R.id.pdd_res_0x7f090621)).getText().toString()), "无实验"));
    }

    public void showABTestResult(View view) {
        if (d.c(new Object[]{view}, this, f13899a, false, 5919).f1422a) {
            return;
        }
        String l = l.l(((EditText) findViewById(R.id.pdd_res_0x7f09060e)).getText().toString());
        boolean isFlowControl = AbTest.instance().isFlowControl(l, true);
        boolean isFlowControl2 = AbTest.instance().isFlowControl(l, false);
        if (isFlowControl && !isFlowControl2) {
            this.m.setText(R.string.not_volantis_ab);
        } else if (isFlowControl2) {
            this.m.setText(R.string.volantis_ab_true);
        } else {
            this.m.setText(R.string.volantis_ab_false);
        }
    }

    boolean b(PatchType patchType) {
        if (patchType == PatchType.TINKER) {
            return com.xunmeng.pinduoduo.volantis.d.a.f25251a;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public int getStatusBarColor() {
        return -1;
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity
    public boolean isChangeStatusBarColor() {
        return true;
    }
}
