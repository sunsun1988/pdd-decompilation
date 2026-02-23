package com.xunmeng.pinduoduo.debug;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.e.d;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.j.c;
import com.xunmeng.pinduoduo.sensitive_api.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class VersionInfoFragment extends PDDFragment implements View.OnClickListener {
    private String c(Context context) {
        StringBuilder sb = new StringBuilder(1024);
        sb.append("channel: ");
        sb.append(com.xunmeng.pinduoduo.basekit.a.b.b().c());
        sb.append("\nuid: ");
        sb.append(com.aimi.android.common.auth.b.g());
        sb.append("\nuin: ");
        sb.append(com.aimi.android.common.auth.b.N());
        sb.append("\nlast_uid:");
        sb.append(com.aimi.android.common.auth.b.o());
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        sb.append("\npdd_id:");
        sb.append(e);
        String a2 = c.a(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.debug.VersionInfoFragment");
        sb.append("\ndevice_id: ");
        sb.append(a2);
        String digest = MD5Utils.digest("34d699" + a2);
        sb.append("\ndevice_id(md5):");
        sb.append(digest);
        sb.append("\nandroid_id:");
        sb.append(c.p(context, "com.xunmeng.pinduoduo.debug.VersionInfoFragment"));
        String w = m.w(context);
        sb.append("\nPhoneApi.dump:");
        sb.append(w);
        sb.append("\nxiaomi: ");
        sb.append(d.a().am());
        sb.append("\nhuawei: ");
        sb.append(d.a().aa());
        sb.append("\noppo: ");
        sb.append(d.a().as());
        sb.append("\nvivo: ");
        sb.append(d.a().aA());
        sb.append("\nmeizu: ");
        sb.append(d.a().al());
        sb.append("\n\n");
        sb.append("ua:");
        sb.append(com.xunmeng.pinduoduo.basekit.a.b.b().b());
        sb.append("\n");
        sb.append("\nPROTECTION_ENABLED:");
        sb.append(com.aimi.android.common.build.a.R);
        sb.append("\nGRAY_VERSION:");
        sb.append(com.aimi.android.common.build.a.n);
        sb.append("\nVERSION_TRANSITION:");
        sb.append(com.xunmeng.pinduoduo.f.a.c.b(com.aimi.android.common.build.a.n));
        sb.append("\nCHANNEL_TRANSITION:");
        sb.append(com.xunmeng.pinduoduo.f.a.c.c(com.xunmeng.pinduoduo.basekit.a.b.b().c()));
        sb.append("\n");
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final View view) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ThreadPool.getInstance().uiTask(ThreadBiz.HTJ, "setupCompInfo", new Runnable() { // from class: com.xunmeng.pinduoduo.debug.VersionInfoFragment.1
                @Override // java.lang.Runnable
                public void run() {
                    VersionInfoFragment.this.b(view);
                }
            });
            return;
        }
        final TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0917de);
        final StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(com.xunmeng.pinduoduo.r.b.a.f19686a.e()).entrySet()) {
            sb.append((String) entry.getKey());
            sb.append(" ");
            sb.append((String) entry.getValue());
            sb.append("\n");
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.HTJ, "setupCompInfo#setText", new Runnable() { // from class: com.xunmeng.pinduoduo.debug.VersionInfoFragment.2
            @Override // java.lang.Runnable
            public void run() {
                l.O(textView, sb.toString());
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0728, viewGroup, false);
        l.T(inflate.findViewById(R.id.pdd_res_0x7f090afc), 0);
        inflate.findViewById(R.id.pdd_res_0x7f090dd7).setOnClickListener(this);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        String resourceEntryName = getResources().getResourceEntryName(R.string.debug_info_component_string);
        String str = ImString.get(R.string.debug_info_component_string);
        l.O(textView, ImString.getStringForAop(this, R.string.debug_info_component_string));
        textView.setVisibility(0);
        textView.setOnClickListener(this);
        Application currentApplication = PddActivityThread.currentApplication();
        TextView textView2 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f0916e3);
        l.O(textView2, c(currentApplication));
        textView2.setTextIsSelectable(true);
        TextView textView3 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091913);
        try {
            l.O(textView3, k.a(com.xunmeng.pinduoduo.basekit.d.a.b(getContext(), "login_config/v")).toString(2));
            textView3.setTextIsSelectable(true);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        b(inflate);
        Logger.logI("Pdd.ImString", "resId: " + R.string.debug_info_component_string + " ,ImStringKey: " + resourceEntryName + " ,ImStringVal: " + str, "0");
        return inflate;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (R.id.pdd_res_0x7f090dd7 == id) {
            finish();
        } else if (R.id.tv_title == id) {
            ThreadPool.getInstance().ioTask(ThreadBiz.HTJ, "VersionInfoFragment#onClick", new Runnable() { // from class: com.xunmeng.pinduoduo.debug.VersionInfoFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    Logger.logI("VersionInfoFragment", com.xunmeng.basiccomponent.memorymonitor.c.c().s(System.currentTimeMillis()).toString(), "0");
                }
            });
        }
    }
}
