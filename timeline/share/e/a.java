package com.xunmeng.pinduoduo.timeline.share.e;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.share.n;
import com.xunmeng.pinduoduo.timeline.view.ChatSharePanelLayoutV2;
import com.xunmeng.pinduoduo.timeline.view.ChatShareTextPanel;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static boolean c(int i) {
        return i == 1 || i == 9;
    }

    public static int d(int i) {
        if (i == 1) {
            return 1;
        }
        if (i == 9) {
            return 2;
        }
        return 0;
    }

    public static boolean e(JSONObject jSONObject, int i) {
        if (jSONObject == null) {
            return true;
        }
        switch (i) {
            case 1:
                return TextUtils.isEmpty(jSONObject.optString("goodsID")) || TextUtils.isEmpty(jSONObject.optString("goodsName")) || TextUtils.isEmpty(jSONObject.optString("goodsThumbUrl")) || !AbTest.instance().isFlowControl("ab_timeline_chat_share_enable_5100", true);
            case 2:
                return TextUtils.isEmpty(jSONObject.optString("mall_id")) || TextUtils.isEmpty(jSONObject.optString("mall_name")) || TextUtils.isEmpty(jSONObject.optString("mall_logo")) || !AbTest.instance().isFlowControl("ab_timeline_moments_chat_send_mall_msg_5320", true);
            case 3:
                return TextUtils.isEmpty(jSONObject.optString("photo_path")) || !ap.j();
            case 4:
                return TextUtils.isEmpty(jSONObject.optString("video_path")) || TextUtils.isEmpty(jSONObject.optString("preview_photo_path")) || !ap.i();
            case 5:
                return TextUtils.isEmpty(jSONObject.optString("jump_url")) || TextUtils.isEmpty(jSONObject.optString("live_image")) || TextUtils.isEmpty(jSONObject.optString("title")) || !ap.b();
            case 6:
                return TextUtils.isEmpty(jSONObject.optString("jump_url")) || TextUtils.isEmpty(jSONObject.optString("video_image")) || TextUtils.isEmpty(jSONObject.optString("title")) || !ap.c();
            case 7:
                return TextUtils.isEmpty(jSONObject.optString("brand_id")) || TextUtils.isEmpty(jSONObject.optString("title")) || TextUtils.isEmpty(jSONObject.optString("logo")) || TextUtils.isEmpty(jSONObject.optString("route_url")) || TextUtils.isEmpty(jSONObject.optString("sales_num")) || TextUtils.isEmpty(jSONObject.optString("fav_num")) || !ap.e();
            case 8:
                return TextUtils.isEmpty(jSONObject.optString("thumb_url")) || TextUtils.isEmpty(jSONObject.optString("description")) || TextUtils.isEmpty(jSONObject.optString("title")) || TextUtils.isEmpty(jSONObject.optString("link_url")) || !ap.d();
            case 9:
                return TextUtils.isEmpty(jSONObject.optString("goods_thumb_url")) || TextUtils.isEmpty(jSONObject.optString("goods_name")) || !ap.h();
            case 10:
            case 13:
            default:
                return true;
            case 11:
                return TextUtils.isEmpty(jSONObject.optString("image_url")) || TextUtils.isEmpty(jSONObject.optString("title")) || !ap.f();
            case 12:
                return TextUtils.isEmpty(jSONObject.optString("image_url")) || TextUtils.isEmpty(jSONObject.optString("title")) || TextUtils.isEmpty(jSONObject.optString("link_url")) || !ap.g();
            case 14:
                return !ap.am();
        }
    }

    public static boolean f(int i) {
        if (i != 3 && i != 4 && i != 10 && i != 0) {
            return false;
        }
        return true;
    }

    public static void a(Context context, String str, JSONObject jSONObject, com.xunmeng.pinduoduo.timeline.extension.interfaces.a aVar) {
        com.xunmeng.pinduoduo.timeline.share.d.a aVar2 = new com.xunmeng.pinduoduo.timeline.share.d.a(str, jSONObject, aVar);
        if (aVar2.l(context)) {
            aVar2.f();
            n.a().d(context, aVar2.e(), "panel", String.valueOf(aVar2.d()));
        } else if (aVar2.e() == 14) {
            new ChatShareTextPanel(context).setShareModel(aVar2);
        } else {
            ChatSharePanelLayoutV2 chatSharePanelLayoutV2 = new ChatSharePanelLayoutV2(context);
            chatSharePanelLayoutV2.setShareModel(aVar2);
            chatSharePanelLayoutV2.b();
        }
    }

    public static User b(FriendInfo friendInfo) {
        User user = new User();
        user.setScid(friendInfo.getScid());
        user.setDisplayName(friendInfo.getDisplayName());
        user.setAvatar(friendInfo.getAvatar());
        user.setChatType(friendInfo.getChatType());
        user.setGroupMemberCount(friendInfo.getGroupMemberCount());
        return user;
    }

    public static JSONArray g(List<User> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            try {
                for (User user : list) {
                    if (user.getChatType() == 0) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("scid", user.getScid());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return jSONArray;
    }

    public static JSONArray h(List<User> list) {
        JSONArray jSONArray = new JSONArray();
        if (list != null) {
            try {
                for (User user : list) {
                    if (user.getChatType() == 1) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("group_id", user.getScid());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return jSONArray;
    }

    public static boolean j(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.optBoolean("forbidden_chat_share") && !jSONObject.has("share_type")) {
                if (!jSONObject.has("share_content_info")) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return false;
        }
    }

    public static String k(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pxq_friends_info", new JSONObject(str));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject.toString();
    }

    public static int i() {
        return (ScreenUtil.getDialogWidth() - ScreenUtil.dip2px(80.0f)) / 6;
    }
}
