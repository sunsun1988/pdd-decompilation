package com.xunmeng.pinduoduo.wallet.common.widget;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes6.dex */
public class PddTitleBarHelper {
    private static final String TAG = "DDPay.PddTitleBarHelper";
    private PddTitleBar mTitleBar;

    public static PddTitleBarHelper initTitleBar(PddTitleBar pddTitleBar, PddTitleBar.OnTitleBarListener onTitleBarListener) {
        PddTitleBarHelper pddTitleBarHelper = new PddTitleBarHelper(pddTitleBar);
        pddTitleBarHelper.setTitleBarListener(onTitleBarListener);
        return pddTitleBarHelper;
    }

    private void setTitleBarListener(PddTitleBar.OnTitleBarListener onTitleBarListener) {
        PddTitleBar pddTitleBar = this.mTitleBar;
        if (pddTitleBar != null) {
            pddTitleBar.setOnTitleBarListener(onTitleBarListener);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075Im", "0");
        }
    }

    public void setLeftView(View view) {
        PddTitleBar pddTitleBar = this.mTitleBar;
        if (pddTitleBar != null) {
            View findViewById = pddTitleBar.findViewById(R.id.pdd_res_0x7f090dd7);
            if (findViewById instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) findViewById;
                viewGroup.removeAllViews();
                if (view != null) {
                    view.setId(R.id.pdd_res_0x7f090afc);
                    view.setOnClickListener(this.mTitleBar);
                    viewGroup.addView(view);
                    return;
                }
                return;
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075IZ", "0");
    }

    public void setRightView(View view) {
        PddTitleBar pddTitleBar = this.mTitleBar;
        if (pddTitleBar != null) {
            View findViewById = pddTitleBar.findViewById(R.id.pdd_res_0x7f090f41);
            if (findViewById instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) findViewById;
                View findViewById2 = viewGroup.findViewById(R.id.pdd_res_0x7f090c02);
                if (findViewById2 != null) {
                    viewGroup.removeView(findViewById2);
                }
                if (view != null) {
                    view.setId(R.id.pdd_res_0x7f090c02);
                    view.setOnClickListener(this.mTitleBar);
                    viewGroup.addView(view);
                    return;
                }
                return;
            }
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075Jr", "0");
    }

    public void setTitleText(String str) {
        PddTitleBar pddTitleBar = this.mTitleBar;
        if (pddTitleBar != null) {
            pddTitleBar.setTitleVisibility(!TextUtils.isEmpty(str));
            this.mTitleBar.setTitle(str);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075IV", "0");
    }

    public void show(boolean z) {
        int i;
        PddTitleBar pddTitleBar = this.mTitleBar;
        if (pddTitleBar != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            pddTitleBar.setVisibility(i);
            return;
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00075IU", "0");
    }

    private PddTitleBarHelper(PddTitleBar pddTitleBar) {
        this.mTitleBar = pddTitleBar;
    }

    /* loaded from: classes6.dex */
    public static class TitleBarListenerAdapter implements PddTitleBar.OnTitleBarListener {
        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
        public void onBack(View view) {
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
        public void onClickRightIcon(View view) {
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
        public void onClickTitle(View view) {
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
        public void onShare(View view) {
        }
    }
}
