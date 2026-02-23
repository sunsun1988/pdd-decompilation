package com.xunmeng.pinduoduo.social.topic.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicUniversalDetailConDef;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class e extends BaseLoadingListAdapter implements ITrack {
    public boolean c;

    /* renamed from: a  reason: collision with root package name */
    protected int f22348a = 1;
    protected final List<TopicMoment> b = new ArrayList();
    protected final cf d = new cf();

    public abstract void f(RecyclerView.ViewHolder viewHolder, int i);

    public boolean j(TopicMoment topicMoment) {
        if (topicMoment == null) {
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752Z", "0");
        if (this.b.remove(topicMoment)) {
            notifyDataSetChanged();
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TopicMoment l(String str) {
        if (str == null || this.b.isEmpty()) {
            return null;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            if (TextUtils.equals(str, topicMoment.getPostSn())) {
                return topicMoment;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 4) {
            if (i != 6) {
                if (i != 15) {
                    if (i != 19) {
                        if (i != 1000) {
                            switch (i) {
                                case 8:
                                    return com.xunmeng.pinduoduo.social.topic.c.s.m(viewGroup);
                                case 9:
                                    return com.xunmeng.pinduoduo.social.topic.f.f.m(viewGroup);
                                case 10:
                                    return com.xunmeng.pinduoduo.social.topic.f.e.m(viewGroup);
                                default:
                                    return g(viewGroup, i);
                            }
                        }
                        return com.xunmeng.pinduoduo.social.topic.c.z.a(viewGroup);
                    }
                    return com.xunmeng.pinduoduo.social.topic.f.b.n(viewGroup);
                }
                return com.xunmeng.pinduoduo.social.topic.f.g.m(viewGroup);
            }
            return com.xunmeng.pinduoduo.social.topic.c.aj.m(viewGroup);
        }
        return com.xunmeng.pinduoduo.social.topic.c.au.s(viewGroup);
    }

    private void y(TopicMoment topicMoment) {
        int x = this.d.x(3, 4, v(topicMoment));
        if (x >= 0) {
            notifyItemChanged(x);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return this.d.w(i);
    }

    public void k(WorkSpec workSpec) {
        String str;
        String str2;
        boolean z;
        TopicMoment topicMoment;
        if (workSpec == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007530", "0");
            return;
        }
        try {
            String str3 = workSpec.input;
            String str4 = workSpec.output;
            String str5 = null;
            if (!TextUtils.isEmpty(str3)) {
                JSONObject jSONObject = new JSONObject(str3);
                str = jSONObject.optString("comment_sn");
                str2 = new JSONObject(jSONObject.optString("params")).optString("post_sn");
            } else {
                str = null;
                str2 = null;
            }
            if (!TextUtils.isEmpty(str4)) {
                str5 = new JSONObject(str4).optString("comment_sn");
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753o\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
            if (!TextUtils.isEmpty(str2)) {
                TopicMoment topicMoment2 = new TopicMoment();
                topicMoment2.setPostSn(str2);
                int indexOf = this.b.indexOf(topicMoment2);
                if (indexOf != -1 && (topicMoment = this.b.get(indexOf)) != null) {
                    Iterator<Comment> it = topicMoment.getCommentInfo().getCommentInfoList().iterator();
                    z = false;
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Comment next = it.next();
                        if (next != null) {
                            if (TextUtils.equals(str, next.getCommentSn())) {
                                next.setCommentSn(str5);
                                z = true;
                                break;
                            }
                            Iterator<Comment> it2 = next.getCommentReplyInfo().getCommentInfoList().iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    break;
                                }
                                Comment next2 = it2.next();
                                if (next2 != null && TextUtils.equals(str, next2.getCommentSn())) {
                                    next2.setCommentSn(str5);
                                    z = true;
                                    break;
                                }
                            }
                        }
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000753x\u0005\u0007%s", "0", Boolean.valueOf(z));
                }
            }
            z = false;
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753x\u0005\u0007%s", "0", Boolean.valueOf(z));
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public void n(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("associated_delete_post_sn");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        j(l(optString));
    }

    public void o(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("post_sn");
        boolean z = true;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000753i\u0005\u0007%s", "0", optString);
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (true) {
            if (V.hasNext()) {
                TopicMoment topicMoment = (TopicMoment) V.next();
                if (topicMoment != null && TextUtils.equals(optString, topicMoment.getPostSn())) {
                    V.remove();
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000753E", "0");
            notifyDataSetChanged();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.au) {
            ((com.xunmeng.pinduoduo.social.topic.c.au) viewHolder).n(i(i), w(i), e());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.f.e) {
            ((com.xunmeng.pinduoduo.social.topic.f.e) viewHolder).a(w(i), i(i));
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.f.f) {
            ((com.xunmeng.pinduoduo.social.topic.f.f) viewHolder).a(w(i), i(i));
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.f.b) {
            ((com.xunmeng.pinduoduo.social.topic.f.b) viewHolder).o(i(i), w(i), x(i), this.f22348a);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.s) {
            ((com.xunmeng.pinduoduo.social.topic.c.s) viewHolder).n(i(i), i, e());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.f.g) {
            ((com.xunmeng.pinduoduo.social.topic.f.g) viewHolder).a(w(i), i(i));
        } else {
            f(viewHolder, i);
        }
    }

    public void q(Message0 message0) {
        boolean z;
        String optString = message0.payload.optString("scid");
        String optString2 = message0.payload.optString("remark_name");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V.hasNext()) {
                TopicMoment topicMoment = (TopicMoment) V.next();
                User user = topicMoment.getUser();
                boolean z2 = true;
                if (user != null && TextUtils.equals(optString, user.getScid())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    user.setDisplayName(optString2);
                }
                User user2 = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(f.f22349a).h(g.f22350a).j(null);
                if (user2 != null && TextUtils.equals(optString, user2.getScid())) {
                    user2.setDisplayName(optString2);
                } else {
                    z2 = false;
                }
                if (z || z2) {
                    y(topicMoment);
                }
            }
        }
    }

    public void s(Message0 message0) {
        String optString = message0.payload.optString("moments_action_from_post_sn");
        if (TextUtils.isEmpty(optString)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000754x", "0");
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            if (topicMoment != null && TextUtils.equals(optString, topicMoment.getPostSn())) {
                Comment comment = (Comment) message0.payload.opt("moments_add_comment");
                if (comment == null) {
                    return;
                }
                Comment parentComment = comment.getParentComment();
                CommentInfo commentInfo = topicMoment.getCommentInfo();
                if (TextUtils.equals(message0.payload.optString("moments_moment_type"), "moments_add")) {
                    if (parentComment != null && 101 != comment.getCommentType()) {
                        int indexOf = commentInfo.getCommentInfoList().indexOf(parentComment);
                        if (indexOf >= 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentInfoList())) {
                            CommentInfo commentReplyInfo = ((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(commentInfo.getCommentInfoList(), indexOf)).getCommentReplyInfo();
                            if (!commentReplyInfo.getCommentInfoList().contains(comment)) {
                                com.xunmeng.pinduoduo.aop_defensor.l.C(commentReplyInfo.getCommentInfoList(), 0, comment);
                                commentReplyInfo.setCommentCount(commentReplyInfo.getCommentCount() + 1);
                                commentInfo.setCommentCount(commentInfo.getCommentCount() + 1);
                            }
                        } else {
                            return;
                        }
                    } else if (!commentInfo.getCommentInfoList().contains(comment)) {
                        commentInfo.setCommentCount(commentInfo.getCommentCount() + 1);
                        com.xunmeng.pinduoduo.aop_defensor.l.C(commentInfo.getCommentInfoList(), 0, comment);
                    }
                } else if (parentComment != null && 101 != comment.getCommentType()) {
                    int indexOf2 = commentInfo.getCommentInfoList().indexOf(parentComment);
                    if (indexOf2 >= 0 && indexOf2 < com.xunmeng.pinduoduo.aop_defensor.l.u(commentInfo.getCommentInfoList())) {
                        CommentInfo commentReplyInfo2 = ((Comment) com.xunmeng.pinduoduo.aop_defensor.l.y(commentInfo.getCommentInfoList(), indexOf2)).getCommentReplyInfo();
                        if (commentReplyInfo2.getCommentInfoList().remove(comment)) {
                            commentInfo.setCommentCount(commentInfo.getCommentCount() - 1);
                            commentReplyInfo2.setCommentCount(commentInfo.getCommentCount() - 1);
                        }
                    } else {
                        return;
                    }
                } else {
                    comment.setDeleted(true);
                    if (comment.getCommentReplyInfo().getCommentCount() == 0 && commentInfo.getCommentInfoList().remove(comment)) {
                        commentInfo.setCommentCount(commentInfo.getCommentCount() - 1);
                    }
                }
                u(topicMoment);
            }
        }
    }

    public void t(Message0 message0) {
        String optString = message0.payload.optString("moments_action_from_post_sn");
        String optString2 = message0.payload.optString("moments_praise_state");
        if (!TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V.hasNext()) {
                TopicMoment topicMoment = (TopicMoment) V.next();
                if (topicMoment != null && TextUtils.equals(optString, topicMoment.getPostSn())) {
                    if (TextUtils.equals(optString2, "moments_praise_add_state")) {
                        com.xunmeng.pinduoduo.social.topic.b.e.h(topicMoment);
                    } else {
                        com.xunmeng.pinduoduo.social.topic.b.e.g(topicMoment);
                    }
                    int x = this.d.x(3, 6, v(topicMoment));
                    if (x >= 0) {
                        notifyItemChanged(x);
                    }
                }
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754x", "0");
    }

    public void u(TopicMoment topicMoment) {
        int x = this.d.x(3, 8, v(topicMoment));
        if (x >= 0) {
            notifyItemChanged(x);
        }
    }

    protected int v(TopicMoment topicMoment) {
        return this.b.indexOf(topicMoment);
    }

    private TopicUniversalDetailConDef w(int i) {
        TopicMoment topicMoment;
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) && (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) != null) {
            int y = this.d.y(i);
            List<TopicUniversalDetailConDef> finalUniversalDetailConDefList = topicMoment.getFinalUniversalDetailConDefList();
            if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(finalUniversalDetailConDefList)) {
                return (TopicUniversalDetailConDef) com.xunmeng.pinduoduo.aop_defensor.l.y(finalUniversalDetailConDefList, y);
            }
            return null;
        }
        return null;
    }

    private int x(int i) {
        TopicMoment topicMoment;
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) && (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) != null) {
            int y = this.d.y(i) - topicMoment.getGoodsStartIndex();
            List<TopicUniversalDetailConDef> goodsUniversalDetailConDefList = topicMoment.getGoodsUniversalDetailConDefList();
            if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(goodsUniversalDetailConDefList)) {
                return y;
            }
            return -1;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int h(int i) {
        TopicMoment topicMoment;
        UniversalDetailConDef universalDetailConDef;
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) && (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) != null) {
            int y = this.d.y(i);
            List<TopicUniversalDetailConDef> finalUniversalDetailConDefList = topicMoment.getFinalUniversalDetailConDefList();
            if (y >= 0 && y < com.xunmeng.pinduoduo.aop_defensor.l.u(finalUniversalDetailConDefList) && (universalDetailConDef = (UniversalDetailConDef) com.xunmeng.pinduoduo.aop_defensor.l.y(finalUniversalDetailConDefList, y)) != null && universalDetailConDef.getType() != null) {
                String type = universalDetailConDef.getType();
                char c = 65535;
                switch (com.xunmeng.pinduoduo.aop_defensor.l.i(type)) {
                    case -1443331855:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "image_area")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -1038124961:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "text_area")) {
                            c = 0;
                            break;
                        }
                        break;
                    case -880856800:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "text_link_area")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -147996711:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "guide_upgrade")) {
                            c = 3;
                            break;
                        }
                        break;
                    case 292602457:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "goods_card")) {
                            c = 4;
                            break;
                        }
                        break;
                    case 2096527267:
                        if (com.xunmeng.pinduoduo.aop_defensor.l.R(type, "goods_expand")) {
                            c = 5;
                            break;
                        }
                        break;
                }
                if (c != 0 && c != 1) {
                    if (c != 2) {
                        if (c != 3) {
                            if (c != 4) {
                                if (c != 5) {
                                    return 9997;
                                }
                                return 18;
                            }
                            return 19;
                        }
                        return 15;
                    }
                    return 10;
                }
                return 9;
            }
        }
        return 9997;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public TopicMoment i(int i) {
        int dataPosition = getDataPosition(i);
        if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
            TopicMoment topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition);
            if (topicMoment != null) {
                topicMoment.setItemPosition(dataPosition);
            }
            return topicMoment;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_social_topic_footer_empty));
        }
    }

    public void p(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754n\u0005\u0007%s\u0005\u0007%s", "0", str, Integer.valueOf(i));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            User user = topicMoment.getUser();
            if (user != null && TextUtils.equals(str, user.getScid())) {
                if (i == 1) {
                    user.setApply(true);
                } else if (i == 2) {
                    user.setFriend(true);
                } else if (i == 3) {
                    user.setFriend(false);
                    user.setApply(false);
                    user.setBeApplied(false);
                }
                y(topicMoment);
            }
        }
    }

    public void r(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            User user = topicMoment.getUser();
            if (user != null && TextUtils.equals(str, user.getScid())) {
                user.setDisplayName(str2);
                user.setAvatar(str3);
                y(topicMoment);
            }
        }
    }

    public RecyclerView.ViewHolder g(ViewGroup viewGroup, int i) {
        return null;
    }

    public List<Trackable> findTrackables(List<Integer> list) {
        return null;
    }

    public void track(List<Trackable> list) {
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public int e() {
        return 10;
    }

    public List<TopicMoment> m() {
        return this.b;
    }
}
