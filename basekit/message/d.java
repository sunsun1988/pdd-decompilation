package com.xunmeng.pinduoduo.basekit.message;

import android.app.PddActivityThread;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static final String c = "d";

    public static b_0 a(Message0 message0) {
        b_0 b_0Var = new b_0();
        b_0Var.b("MULTI_MESSAGE_CENTER_KEY");
        Bundle bundle = new Bundle();
        bundle.putString("MSG_NAME", message0.name);
        if (message0.payload != null) {
            bundle.putString("MSG_PAYLOAD", message0.payload.toString());
        }
        if (PddActivityThread.currentProcessName() != null) {
            bundle.putString("MSG_PROCESS", PddActivityThread.currentProcessName());
        }
        b_0Var.d(bundle);
        return b_0Var;
    }

    public static Message0 b(b_0 b_0Var) {
        Message0 message0 = new Message0();
        Bundle c2 = b_0Var.c();
        if (c2 == null) {
            return message0;
        }
        try {
            message0.name = c2.getString("MSG_NAME");
            String string = c2.getString("MSG_PAYLOAD");
            if (!TextUtils.isEmpty(string)) {
                message0.payload = new JSONObject(string);
            }
        } catch (Throwable th) {
            Logger.i(c, th);
        }
        return message0;
    }

    d() {
    }
}
