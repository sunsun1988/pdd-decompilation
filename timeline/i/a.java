package com.xunmeng.pinduoduo.timeline.i;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aj.c;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.timeline.entity.BottomFriendGoodsRecModel;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a c;
    private final int d = b.e(Configuration.getInstance().getConfiguration("timeline.detail_rec_goods_size", GalerieService.APPID_OTHERS), 10);
    private final int e = b.e(Configuration.getInstance().getConfiguration("timeline.detail_friend_rec_goods_size", "20"), 20);

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    public void b(String str, int i, String str2, Object obj, CMTCallback<BottomFriendGoodsRecModel> cMTCallback) {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        try {
            jSONObject.put("scid", str);
            jSONObject.put("page_index", i);
            jSONObject.put("limit", this.e);
            jSONObject.put("list_id", str2);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, 3);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().method("post").params(jSONObject.toString()).header(c.b()).url(com.xunmeng.pinduoduo.timeline.constant.b.c()).tag(obj).callback(cMTCallback).build().execute();
    }

    private a() {
    }
}
