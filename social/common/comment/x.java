package com.xunmeng.pinduoduo.social.common.comment;

import android.net.Uri;
import android.text.TextUtils;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.LinkTag;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class x {
    public static String a(Moment moment, Comment comment, String str, List<CommentPostcard> list, String str2, int i, int i2) {
        String str3;
        long j;
        if (moment != null && moment.getUser() != null) {
            str3 = moment.getUser().getScid();
        } else {
            str3 = null;
        }
        if (moment != null) {
            j = moment.getTimestamp();
        } else {
            j = 0;
        }
        return b(str3, j, moment != null ? moment.getBroadcastSn() : null, comment, str, list, str2, i, i2);
    }

    public static String b(String str, long j, String str2, Comment comment, String str3, List<CommentPostcard> list, String str4, int i, int i2) {
        String str5;
        JsonObject jsonObject = new JsonObject();
        com.google.gson.g gVar = new com.google.gson.g();
        try {
            jsonObject.addProperty(Consts.PAGE_SOURCE, Integer.valueOf(i));
            jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, Integer.valueOf(i2));
            if (str != null) {
                jsonObject.addProperty("scid", str);
            }
            if (j > 0) {
                jsonObject.addProperty("timestamp", Long.valueOf(j));
            }
            jsonObject.addProperty("broadcast_sn", str2);
            if (comment != null) {
                String commentSn = comment.getCommentSn();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074YE\u0005\u0007%s", "0", commentSn);
                if (!TextUtils.isEmpty(commentSn)) {
                    jsonObject.addProperty("to_comment_sn", commentSn);
                }
                User fromUser = comment.getFromUser();
                if (fromUser != null) {
                    Number mallId = fromUser.getMallId();
                    if (mallId != null) {
                        jsonObject.addProperty("to_mall_id", mallId);
                    }
                    if (comment.isAtFriends()) {
                        JsonObject jsonObject2 = new JsonObject();
                        jsonObject2.addProperty("type", (Number) 1);
                        jsonObject2.addProperty("sub_type", (Number) 103);
                        jsonObject2.addProperty("mention_scid", fromUser.getScid());
                        jsonObject2.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, "@" + fromUser.getDisplayName() + " ");
                        StringBuilder sb = new StringBuilder();
                        sb.append("timeline_user_profile.html?other_scid=");
                        sb.append(fromUser.getScid());
                        jsonObject2.addProperty("jump_url", sb.toString());
                        jsonObject2.addProperty("avatar", fromUser.getAvatar());
                        jsonObject2.addProperty("color", com.xunmeng.pinduoduo.social.common.e.a.b.m());
                        gVar.d(jsonObject2);
                    } else {
                        jsonObject.addProperty("to_scid", fromUser.getScid());
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (str3 == null) {
                str5 = com.pushsdk.a.d;
            } else {
                str5 = str3;
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u00074YG\u0005\u0007%s", "0", str5);
            Matcher matcher = com.xunmeng.pinduoduo.social.common.util.x.a().matcher(str5);
            while (matcher.find()) {
                String group = matcher.group();
                LinkTag linkTag = new LinkTag();
                linkTag.setStart(matcher.start());
                linkTag.setEnd(matcher.end());
                linkTag.setUrl(group);
                arrayList.add(linkTag);
            }
            c(str5, gVar, arrayList);
            for (int f = gVar.f() - 1; f >= 0; f--) {
                JsonObject jsonObject3 = (JsonObject) gVar.g(f);
                int asInt = jsonObject3.get("sub_type").getAsInt();
                if (asInt != 102 && asInt != 105 && asInt != 106) {
                    break;
                }
                if (asInt == 102) {
                    jsonObject3.addProperty("type", (Number) 2);
                } else if (asInt == 106) {
                    jsonObject3.addProperty("type", (Number) 4);
                } else {
                    jsonObject3.addProperty("type", (Number) 3);
                }
                jsonObject3.remove("sub_type");
            }
            if (list != null) {
                for (CommentPostcard commentPostcard : list) {
                    if (commentPostcard != null) {
                        if (!TextUtils.isEmpty(commentPostcard.getGoodsId())) {
                            JsonObject jsonObject4 = new JsonObject();
                            jsonObject4.addProperty("type", (Number) 2);
                            jsonObject4.addProperty("goods_id", commentPostcard.getGoodsId());
                            jsonObject4.addProperty("goods_name", commentPostcard.getGoodsName());
                            jsonObject4.addProperty("hd_thumb_url", commentPostcard.getThumbUrl());
                            jsonObject4.addProperty("goods_link_url", commentPostcard.getGoodsLinkUrl());
                            gVar.d(jsonObject4);
                        } else if (!TextUtils.isEmpty(commentPostcard.getMallId())) {
                            JsonObject jsonObject5 = new JsonObject();
                            jsonObject5.addProperty("type", (Number) 3);
                            jsonObject5.addProperty("mall_id", commentPostcard.getMallId());
                            jsonObject5.addProperty("mall_name", commentPostcard.getMallName());
                            jsonObject5.addProperty("mall_logo", commentPostcard.getMallLogo());
                            jsonObject5.addProperty("mall_route_url", commentPostcard.getMallRouteUrl());
                            gVar.d(jsonObject5);
                        }
                    }
                }
            }
            jsonObject.add("conversation_info", gVar);
            jsonObject.addProperty("comment_id", str4);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074Z9\u0005\u0007%s", "0", jsonObject.toString());
        return jsonObject.toString();
    }

    public static void e(y yVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("comment_request", yVar);
        } catch (JSONException e) {
            PLog.logI("CommentUtil", "[sendCommentMsgNew] exception is " + e, "0");
        }
        com.xunmeng.pinduoduo.social.common.l.b.a().b("moments_add_local_comment", jSONObject);
        k(yVar);
    }

    public static void f(y yVar) {
        Message0 message0 = new Message0("moments_add_local_comment");
        message0.put("comment_request", yVar);
        MessageCenter.getInstance().send(message0);
    }

    public static void g(u uVar) {
        Message0 message0 = new Message0("moments_add_local_comment_fail");
        message0.put("comment_request", uVar);
        MessageCenter.getInstance().send(message0);
    }

    public static List<u> i(String str) {
        Class<?> cls;
        u uVar;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750h", "0");
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                String optString = optJSONObject.optString("className");
                if (TextUtils.isEmpty(optString)) {
                    cls = null;
                } else {
                    cls = Class.forName(optString);
                }
                PLog.logI("CommentUtil", "transformRequestFromCache className is " + optString + ", clazz is " + cls, "0");
                if (cls != null && u.class.isAssignableFrom(cls)) {
                    uVar = (u) JSONFormatUtils.fromJson(optJSONObject, cls);
                } else {
                    uVar = (u) JSONFormatUtils.fromJson(optJSONObject, u.class);
                }
                if (uVar != null) {
                    arrayList.add(uVar);
                }
            }
        } catch (Exception e) {
            PLog.logI("CommentUtil", "transformRequestFromCache occur exception e is " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
        }
        return arrayList;
    }

    private static void j(String str, com.google.gson.g gVar, String str2) {
        String str3;
        String str4;
        String str5;
        boolean z;
        if (Pattern.compile(ImString.get(R.string.app_social_common_http_postcard_url_regex)).matcher(str2).find()) {
            Uri a2 = com.xunmeng.pinduoduo.aop_defensor.r.a(str2);
            String query = a2.getQuery();
            PLog.logD(com.pushsdk.a.d, "\u0005\u00074Zb\u0005\u0007%s", "0", query);
            if (!TextUtils.isEmpty(query)) {
                str4 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "goods_id");
                String a3 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "mall_id");
                String a4 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "brand_id");
                if (TextUtils.isEmpty(str4)) {
                    str4 = com.xunmeng.pinduoduo.aop_defensor.q.a(a2, "refer_goods_id");
                }
                str3 = a3;
                str5 = a4;
            } else {
                str3 = com.pushsdk.a.d;
                str4 = str3;
                str5 = str4;
            }
            PLog.logD(com.pushsdk.a.d, "\u0005\u00074ZF\u0005\u0007%s\u0005\u0007%s", "0", str4, str3);
            String str6 = ImString.get(R.string.app_social_common_http_mall_url_regex);
            String str7 = ImString.get(R.string.app_social_common_http_brand_url_regex);
            if ((!TextUtils.isEmpty(str4)) && com.xunmeng.pinduoduo.basekit.commonutil.b.b(str4) > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!TextUtils.isEmpty(str5) && str2.contains(str7)) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", (Number) 1);
                jsonObject.addProperty("sub_type", Integer.valueOf((int) ConversationInfo.CONVERSATION_SUB_TYPE_BRAND));
                jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
                jsonObject.addProperty("brand_id", str5);
                gVar.d(jsonObject);
            } else if (!TextUtils.isEmpty(str3) && str2.contains(str6)) {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("type", (Number) 1);
                jsonObject2.addProperty("sub_type", Integer.valueOf((int) ConversationInfo.CONVERSATION_SUB_TYPE_MALL));
                jsonObject2.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
                jsonObject2.addProperty("mall_id", str3);
                gVar.d(jsonObject2);
            } else if (z) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("type", (Number) 1);
                jsonObject3.addProperty("sub_type", (Number) 102);
                jsonObject3.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
                jsonObject3.addProperty("goods_id", str4);
                gVar.d(jsonObject3);
            } else {
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.addProperty("type", (Number) 1);
                jsonObject4.addProperty("sub_type", (Number) 101);
                jsonObject4.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
                gVar.d(jsonObject4);
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074ZH\u0005\u0007%s", "0", str);
            return;
        }
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.addProperty("type", (Number) 1);
        jsonObject5.addProperty("sub_type", (Number) 101);
        jsonObject5.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str2);
        gVar.d(jsonObject5);
    }

    private static void k(y yVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            Comment comment = yVar.f;
            if (comment == null) {
                return;
            }
            jSONObject.put("broadcast_sn", yVar.w());
            jSONObject.put("nano_time", comment.getNanoTime());
            jSONObject.put("conversation", comment.getConversation());
            jSONObject.put("comment_sn", comment.getCommentSn());
            jSONObject.put("conversation_info", new JSONArray(JSONFormatUtils.toJson(comment.getConversationInfo())));
            AMNotification.get().broadcast("pxq_native_moment_add_comment", jSONObject);
        } catch (Exception e) {
            PLog.e("CommentUtil", "sendCommentAddToLego", e);
        }
    }

    public static void c(String str, com.google.gson.g gVar, List<LinkTag> list) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        if (u > 0) {
            if (u == 1) {
                LinkTag linkTag = (LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
                String l = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, linkTag.getStart()));
                if (!TextUtils.isEmpty(l)) {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("type", (Number) 1);
                    jsonObject.addProperty("sub_type", (Number) 100);
                    jsonObject.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, l);
                    gVar.d(jsonObject);
                }
                j(str, gVar, linkTag.getUrl());
                String l2 = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.a(str, linkTag.getEnd()));
                if (!TextUtils.isEmpty(l2)) {
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.addProperty("type", (Number) 1);
                    jsonObject2.addProperty("sub_type", (Number) 100);
                    jsonObject2.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, l2);
                    gVar.d(jsonObject2);
                    return;
                }
                return;
            }
            for (int i = 0; i < u; i++) {
                if (i == 0) {
                    String l3 = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getStart()));
                    if (!TextUtils.isEmpty(l3)) {
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.addProperty("type", (Number) 1);
                        jsonObject3.addProperty("sub_type", (Number) 100);
                        jsonObject3.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, l3);
                        gVar.d(jsonObject3);
                    }
                }
                int i2 = u - 1;
                if (i == i2) {
                    j(str, gVar, ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getUrl());
                    String l4 = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.a(str, ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getEnd()));
                    if (!TextUtils.isEmpty(l4)) {
                        JsonObject jsonObject4 = new JsonObject();
                        jsonObject4.addProperty("type", (Number) 1);
                        jsonObject4.addProperty("sub_type", (Number) 100);
                        jsonObject4.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, l4);
                        gVar.d(jsonObject4);
                    }
                }
                if (i != i2) {
                    j(str, gVar, ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getUrl());
                    String l5 = com.xunmeng.pinduoduo.aop_defensor.l.l(com.xunmeng.pinduoduo.aop_defensor.i.b(str, ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).getEnd(), ((LinkTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i + 1)).getStart()));
                    if (!TextUtils.isEmpty(l5)) {
                        JsonObject jsonObject5 = new JsonObject();
                        jsonObject5.addProperty("type", (Number) 1);
                        jsonObject5.addProperty("sub_type", (Number) 100);
                        jsonObject5.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, l5);
                        gVar.d(jsonObject5);
                    }
                }
            }
            return;
        }
        JsonObject jsonObject6 = new JsonObject();
        jsonObject6.addProperty("type", (Number) 1);
        jsonObject6.addProperty("sub_type", (Number) 100);
        jsonObject6.addProperty(LiveChatRichSpan.CONTENT_TYPE_CONTENT, str);
        gVar.d(jsonObject6);
    }

    public static void d(y yVar) {
        if (ci.ar()) {
            e(yVar);
            return;
        }
        Message0 message0 = new Message0("moments_add_local_comment");
        message0.put("comment_request", yVar);
        MessageCenter.getInstance().send(message0);
        if (ci.D()) {
            k(yVar);
        }
    }

    public static String h(HttpError httpError) {
        String str = ImString.get(R.string.moments_comment_failed);
        if (httpError == null) {
            return str;
        }
        if (httpError.getError_code() == 69903) {
            return ImString.get(R.string.app_social_common_moments_comment_rick_control);
        }
        if (httpError.getError_code() == 80003) {
            return ImString.get(R.string.app_social_common_comment_moment_not_exist);
        }
        if (httpError.getError_code() != -1 && httpError.getError_code() != 110000) {
            if (httpError.getError_msg() != null) {
                return httpError.getError_msg();
            }
            return str;
        }
        return ImString.get(R.string.moments_comment_failed);
    }
}
