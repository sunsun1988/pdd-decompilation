package com.xunmeng.pinduoduo.chat.newChat.base.msglist.multiSelectPanel.forward;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public void a(Context context, String str, String str2, String str3) {
        c(context, str, str2, 0L, str3);
    }

    public void b(Context context, String str, String str2, long j) {
        c(context, str, str2, j, com.pushsdk.a.d);
    }

    private void c(Context context, String str, String str2, long j, String str3) {
        Selection.ChatShowType chatShowType;
        if (!TextUtils.isEmpty(str2)) {
            if (j > 0 || !TextUtils.isEmpty(str3)) {
                if (context == null) {
                    context = NewBaseApplication.getContext();
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("is_multi", false);
                    jSONObject.put("message", j);
                    jSONObject.put("lstMessage", str3);
                    jSONObject.put("self_id", str2);
                    jSONObject.put("from_identifier", str);
                    Selection.Builder mainTitle = Selection.Builder.get().setMainTitle(ImString.getString((int) R.string.app_chat_forward_main_title));
                    if (com.xunmeng.pinduoduo.chat.unifylayer.config.b.a().g(str) == 2) {
                        chatShowType = Selection.ChatShowType.MALL_OFFICIAL;
                    } else {
                        chatShowType = Selection.ChatShowType.MIXED;
                    }
                    mainTitle.setChatType(chatShowType).setBizType(Selection.BizType.CHAT_FORWARD, jSONObject).setSelectMode(Selection.SelectMode.MULTI_ONLY).setMaxCount(10).setCanSelectNone(false).scene("TRANSMIT_MESSAGE").build().c(context);
                } catch (JSONException e) {
                    PLog.logE("ForwardPresenter", Log.getStackTraceString(e), "0");
                }
            }
        }
    }
}
