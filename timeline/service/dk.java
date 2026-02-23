package com.xunmeng.pinduoduo.timeline.service;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class dk {
    private static int l;

    public static void f(WorkSpec workSpec, ch chVar, String str, String str2) {
        HttpError httpError;
        PLog.logI(str2, "\u0005\u00075pb\u0005\u0007%s", "0", workSpec);
        if (workSpec == null || (httpError = (HttpError) JSONFormatUtils.fromJson(workSpec.output, HttpError.class)) == null) {
            return;
        }
        if (httpError.getError_code() != 80003 && httpError.getError_code() != 100007) {
            Message0 message0 = new Message0("moments_msg_work_spec_add");
            message0.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, workSpec);
            MessageCenter.getInstance().send(message0);
            return;
        }
        PLog.logI(str2, "error code is " + httpError.getError_code(), "0");
        if (!TextUtils.isEmpty(str)) {
            chVar.a(str);
        }
    }

    public static synchronized boolean a(BaseSocialFragment baseSocialFragment, List<? extends com.xunmeng.pinduoduo.social.new_moments.b.a> list, List<Moment> list2) {
        Moment moment;
        synchronized (dk.class) {
            if (!com.xunmeng.pinduoduo.social.common.util.a.c(list2) && !com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
                Moment moment2 = null;
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                while (V.hasNext()) {
                    Moment moment3 = (Moment) V.next();
                    if (moment3 != null) {
                        int i = 0;
                        while (true) {
                            if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                                break;
                            }
                            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                            if ((aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.d.ai) && (moment = ((com.xunmeng.pinduoduo.timeline.new_moments.d.ai) aVar).u) != null && TextUtils.equals(moment3.getBroadcastSn(), moment.getBroadcastSn())) {
                                moment2 = moment;
                                break;
                            }
                            i++;
                        }
                        if (moment2 != null) {
                            List<Comment> comments = moment2.getComments();
                            List<Comment> comments2 = moment3.getComments();
                            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(comments2);
                            while (V2.hasNext()) {
                                Comment comment = (Comment) V2.next();
                                if (!comments.contains(comment)) {
                                    comments.add(comment);
                                }
                            }
                            comments.retainAll(comments2);
                            moment2.setQuoters(moment3.getQuoters());
                            moment2.setFriendAssistInfo(moment3.getFriendAssistInfo());
                            moment2.setFollowBuyList(moment3.getFollowBuyList());
                            moment2.setFollowBuyFriend(moment3.getFollowBuyFriend());
                            moment2.setReferFriends(moment3.getReferFriends());
                            moment2.setBroadcastDescription(moment3.getBroadcastDescription());
                            if (501 == moment2.getType()) {
                                moment2.setTemplateDetail(moment3.getTemplateDetail());
                            }
                            if (!TextUtils.isEmpty(moment3.getRouteUrl())) {
                                moment2.setRouteUrl(moment3.getRouteUrl());
                            }
                            if (moment3.getRedEnvelopeInfo() != null) {
                                moment2.setRedEnvelopeInfo(moment3.getRedEnvelopeInfo());
                            }
                            moment2.setAtInfo(moment3.getAtInfo());
                            moment2.setDynamicLinkText(moment3.getDynamicLinkText());
                            if (baseSocialFragment != null) {
                                baseSocialFragment.df(moment2.getBroadcastSn());
                            }
                        }
                    }
                }
                return true;
            }
            return false;
        }
    }

    public static void c(TextView textView, String str, String str2, int i, int i2, boolean z, IconTag iconTag) {
        StringBuilder sb;
        if (iconTag != null) {
            String url = iconTag.getUrl();
            int dip2px = ScreenUtil.dip2px(iconTag.getWidth() / 3);
            int dip2px2 = ScreenUtil.dip2px(iconTag.getHeight() / 3);
            boolean isEmpty = TextUtils.isEmpty(url);
            if (!isEmpty) {
                if (z) {
                    sb = new StringBuilder();
                    sb.append(str);
                    sb.append(str2);
                } else {
                    sb = new StringBuilder();
                    sb.append(str2);
                    sb.append(str);
                }
                str2 = sb.toString();
            }
            if (!isEmpty) {
                com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, url, dip2px, dip2px2, null);
                eVar.k(i, i2);
                if (z) {
                    com.xunmeng.pinduoduo.rich.g.a(str2).n(0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), eVar).q(textView);
                    return;
                } else {
                    com.xunmeng.pinduoduo.rich.g.a(str2).n(com.xunmeng.pinduoduo.aop_defensor.l.m(str2) - com.xunmeng.pinduoduo.aop_defensor.l.m(str), com.xunmeng.pinduoduo.aop_defensor.l.m(str2), eVar).q(textView);
                    return;
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str2);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str2);
    }

    public static void e(Activity activity) {
        if (activity == null) {
            return;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        View view = (View) com.xunmeng.pinduoduo.arch.foundation.b.f.c(activity).h(dl.f24833a).h(dm.f24834a).j(null);
        if (view != null && inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public static void g(Context context, Moment moment, String str) {
        List list;
        Review review = new Review();
        com.xunmeng.pinduoduo.social.common.util.ag.m(moment, review);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(dn.f24835a).h(Cdo.f24836a).j(com.pushsdk.a.d);
        if (TextUtils.isEmpty(str2) && (list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(dp.f24837a).j(null)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c((ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).h(dq.f24838a).j(com.pushsdk.a.d);
        }
        String realLoadUrl = com.xunmeng.pinduoduo.social.common.util.e.c(context).load(str2).centerCrop().imageCDNParams(com.xunmeng.pinduoduo.timeline.big_imge.l.c(str)).getRealLoadUrl();
        if (!TextUtils.isEmpty(str2)) {
            Review.ReviewVideo reviewVideo = review.getReviewVideo();
            if (reviewVideo != null) {
                reviewVideo.setThumbnailUrl(realLoadUrl);
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(review.getReviewPicInfos()) > 0) {
                ((ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(review.getReviewPicInfos(), 0)).setThumbnailUrl(realLoadUrl);
            }
        }
        moment.setReview(review);
    }

    public static int b() {
        return com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.comment_goods_selected_size_limit", GalerieService.APPID_OTHERS), 10);
    }

    public static boolean d(Activity activity) {
        if (m(activity) > 0) {
            return true;
        }
        return false;
    }

    public static void h(List<com.xunmeng.pinduoduo.timeline.new_moments.d.ai> list) {
        Moment moment;
        JSONObject jSONObject;
        Moment moment2;
        String str;
        Comment comment;
        List<WorkSpec> j = com.xunmeng.pinduoduo.timeline.work.c.c().j();
        if (j.isEmpty()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pD", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.timeline.new_moments.d.ai aiVar = (com.xunmeng.pinduoduo.timeline.new_moments.d.ai) V.next();
            if (aiVar != null && (moment = aiVar.u) != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(j);
                while (V2.hasNext()) {
                    WorkSpec workSpec = (WorkSpec) V2.next();
                    if (workSpec != null) {
                        JSONObject jSONObject2 = null;
                        try {
                            jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(workSpec.input);
                        } catch (JSONException e) {
                            e = e;
                            jSONObject = null;
                        }
                        try {
                            jSONObject2 = com.xunmeng.pinduoduo.aop_defensor.k.a(jSONObject.optString("params"));
                        } catch (JSONException e2) {
                            e = e2;
                            ThrowableExtension.printStackTrace(e);
                            long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2).h(ds.f24840a).j(0L));
                            moment2 = new Moment();
                            User user = new User();
                            user.setScid((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2).h(dr.f24839a).j(com.pushsdk.a.d));
                            moment2.setUser(user);
                            moment2.setTimestamp(c);
                            str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(dt.f24841a).j(com.pushsdk.a.d);
                            comment = (Comment) JSONFormatUtils.fromJson(workSpec.comment, Comment.class);
                            if (moment2.equals(moment)) {
                                moment.getComments().add(comment);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075pO\u0005\u0007%s", "0", str);
                            }
                        }
                        long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2).h(ds.f24840a).j(0L));
                        moment2 = new Moment();
                        User user2 = new User();
                        user2.setScid((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject2).h(dr.f24839a).j(com.pushsdk.a.d));
                        moment2.setUser(user2);
                        moment2.setTimestamp(c2);
                        str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(dt.f24841a).j(com.pushsdk.a.d);
                        comment = (Comment) JSONFormatUtils.fromJson(workSpec.comment, Comment.class);
                        if (moment2.equals(moment) && comment != null && !moment.getComments().contains(comment)) {
                            moment.getComments().add(comment);
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075pO\u0005\u0007%s", "0", str);
                        }
                    }
                }
            }
        }
    }

    private static int m(Activity activity) {
        View view;
        try {
            view = activity.getWindow().getDecorView();
        } catch (Exception unused) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075p3", "0");
            view = null;
        }
        if (view == null) {
            return 0;
        }
        Rect rect = new Rect();
        view.getWindowVisibleDisplayFrame(rect);
        int abs = Math.abs(view.getBottom() - rect.bottom);
        if (abs <= n()) {
            l = abs;
            return 0;
        }
        return abs - l;
    }

    private static int n() {
        Resources system = Resources.getSystem();
        int identifier = system.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier != 0) {
            return system.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
