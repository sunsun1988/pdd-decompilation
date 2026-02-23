package com.xunmeng.pinduoduo.popup;

import android.content.Context;
import android.support.v4.app.Fragment;
import com.aimi.android.common.callback.ICommonCallBack;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface m {
    boolean a(String str, com.aimi.android.common.interfaces.c cVar);

    void b(String str);

    void c(List<String> list);

    @Deprecated
    void d(Context context, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack);

    @Deprecated
    void e(Fragment fragment, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack);
}
