package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.content.Context;
import android.os.Build;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.chat.service.chatInfo.ChatInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class v {
    public static boolean a(boolean z, ChatInfo.FunctionControl functionControl, boolean z2, Context context) {
        boolean z3 = true;
        if (Build.VERSION.SDK_INT < 21) {
            if (z) {
                AlertDialogHelper.build(context).content(ImString.get(R.string.app_chat_video_unable_for_old_version)).confirm(ImString.getString((int) R.string.app_chat_i_see)).showCloseBtn(true).show();
            }
            z3 = false;
        }
        if (z3 && functionControl != null) {
            PLog.logI("VideoHelper", "mShowControlConfig.isVideotape:" + functionControl.isVideotape(), "0");
            return functionControl.isVideotape();
        }
        return z3;
    }
}
