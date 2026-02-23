package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.ClipData;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.CommentDetailEntity;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.LinkTag;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.a.h;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class iz extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bj> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24091a;
    private final FlexibleConstraintLayout aa;
    private final LinearLayout ab;
    private final List<LinkTag> ac;
    private String ad;
    public final View f;
    public final TextView g;
    public Moment h;
    public Comment l;
    public boolean m;
    public final View.OnLongClickListener n;

    private boolean ae() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f24091a, false, 23780);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(jm.f24107a).j(null);
        return (this.h == null || user == null || !TextUtils.equals(com.xunmeng.pinduoduo.timeline.extension.b.b.b(), user.getScid())) ? false : true;
    }

    private void ag(g.a aVar, StringBuilder sb, String str, final String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{aVar, sb, str, str2, str3}, this, f24091a, false, 23783).f1422a) {
            return;
        }
        sb.append(str);
        if (!str.startsWith("@")) {
            return;
        }
        com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(com.xunmeng.pinduoduo.social.common.util.m.a(str3, -10521962)).o(ScreenUtil.dip2px(13.0f)).n(com.xunmeng.pinduoduo.social.common.util.by.a(this.itemView.getContext())).q().r().s("\ue96c", 0);
        int dip2px = ScreenUtil.dip2px(1.0f);
        int dip2px2 = ScreenUtil.dip2px(13.0f);
        s.setBounds(0, 0, dip2px2, dip2px2);
        com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
        fVar.a(0, dip2px);
        aVar.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb.length(), new StyleSpan(1));
        int a2 = com.xunmeng.pinduoduo.social.common.util.m.a(str3, -10521962);
        aVar.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), sb.length(), new com.xunmeng.pinduoduo.rich.span.r(a2, a2, com.xunmeng.pinduoduo.aop_defensor.h.a("#cccccc"), new View.OnClickListener(this, str2) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.jr

            /* renamed from: a  reason: collision with root package name */
            private final iz f24112a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24112a.S(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24112a = this;
                this.b = str2;
            }
        }));
        aVar.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str), (sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(str)) + 1, fVar);
    }

    private void ah(g.a aVar, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, new Integer(i)}, this, f24091a, false, 23794).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ac);
        while (V.hasNext()) {
            LinkTag linkTag = (LinkTag) V.next();
            if (com.xunmeng.pinduoduo.basekit.util.q.g(linkTag)) {
                final String url = linkTag.getUrl();
                int start = linkTag.getStart() + i;
                int end = linkTag.getEnd() + i;
                aVar.n(start, end, new com.xunmeng.pinduoduo.rich.span.r(-10521962, -10521962, 0, new View.OnClickListener(this, url) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.js

                    /* renamed from: a  reason: collision with root package name */
                    private final iz f24113a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24113a.R(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24113a = this;
                        this.b = url;
                    }
                }));
                com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(-10521962).o(ScreenUtil.dip2px(13.0f)).n(com.xunmeng.pinduoduo.social.common.util.by.a(this.itemView.getContext())).q().r().s("\ue888", 0);
                int dip2px = ScreenUtil.dip2px(1.0f);
                int dip2px2 = ScreenUtil.dip2px(13.0f);
                s.setBounds(0, 0, dip2px2, dip2px2);
                com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
                fVar.a(0, dip2px);
                aVar.n(start, end - 4, fVar);
            }
        }
    }

    private String ai(String str) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f24091a, false, 23795);
        if (c.f1422a) {
            return (String) c.b;
        }
        this.ac.clear();
        Matcher matcher = com.xunmeng.pinduoduo.social.common.util.x.a().matcher(str);
        while (matcher.find()) {
            String group = matcher.group();
            LinkTag linkTag = new LinkTag();
            linkTag.setUrl(group);
            String str2 = "#" + i + ImString.get(R.string.app_timeline_comment_link_image_placeholder);
            linkTag.setLink(str2);
            str = str.replaceFirst(group.replace("?", "\\?"), str2);
            int indexOf = str.indexOf(str2);
            linkTag.setStart(indexOf);
            linkTag.setEnd(indexOf + com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
            this.ac.add(linkTag);
            i++;
        }
        return str;
    }

    private void ak(int i, int i2, int i3, int i4, View view) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4), view}, this, f24091a, false, 23807).f1422a) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        if (i > 2) {
            if (i4 == 0) {
                layoutParams.setMargins(i3, i2, i3, i2);
            } else if (i4 == i - 1) {
                layoutParams.setMargins(i3, i2, i3, i3);
            } else {
                layoutParams.setMargins(i3, i2, i3, i2);
            }
        } else if (i == 2) {
            if (i4 == 0) {
                layoutParams.setMargins(i3, i2, i3, i2);
            } else {
                layoutParams.setMargins(i3, i2, i3, i3);
            }
        } else {
            layoutParams.setMargins(i3, i2, i3, i3);
        }
        view.setLayoutParams(layoutParams);
    }

    public void o(View view) {
        Comment comment;
        User fromUser;
        String str;
        String str2;
        if (!com.android.efix.d.c(new Object[]{view}, this, f24091a, false, 23755).f1422a && (comment = this.l) != null && (fromUser = comment.getFromUser()) != null) {
            if (com.xunmeng.pinduoduo.timeline.extension.b.b.a(fromUser.getScid())) {
                com.xunmeng.pinduoduo.timeline.a.b bVar = new com.xunmeng.pinduoduo.timeline.a.b(view.getContext(), R.layout.pdd_res_0x7f0c072c);
                com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.a_5");
                bVar.a(this.h, this.l, new h.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iz.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f24092a;

                    @Override // com.xunmeng.pinduoduo.timeline.a.h.a
                    public void d(boolean z) {
                        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f24092a, false, 23756).f1422a) {
                            return;
                        }
                        if (z) {
                            if (iz.this.h != null && iz.this.h.getComments().remove(iz.this.l)) {
                                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_moments_comment_delete_success));
                                if (iz.this.y != null) {
                                    iz.this.y.c(iz.this.h.getBroadcastSn());
                                    if (iz.this.h.getUser() != null) {
                                        com.xunmeng.pinduoduo.timeline.b.aw.o(iz.this.h.getBroadcastSn(), iz.this.l.getNanoTime(), iz.this.l.getCommentSn());
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ToastUtil.showCustomToast(ImString.get(R.string.moments_comment_delete_failed));
                    }
                });
                bVar.show();
                if (this.x != null) {
                    this.x.j();
                }
            } else if (this.x != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    Moment moment = this.h;
                    if (moment != null) {
                        str = moment.getBroadcastSn();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    jSONObject.put("tag", str);
                    jSONObject.put("target_pos", getAdapterPosition());
                    jSONObject.put("scroll_section_bottom", false);
                    if (this.i != 0) {
                        str2 = ((com.xunmeng.pinduoduo.social.new_moments.a.bj) this.i).r;
                    } else {
                        str2 = null;
                    }
                    jSONObject.put("cell_model_identifier", str2);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
                this.x.g(this.h, this.l, O(), jSONObject);
            }
        }
    }

    public void p() {
        Moment moment;
        if (!com.android.efix.d.c(new Object[0], this, f24091a, false, 17149).f1422a && (moment = this.h) != null && this.l != null) {
            com.xunmeng.pinduoduo.timeline.l.j.a(moment).c(this.itemView.getContext(), this.h, this.l, this.y);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: q */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bj bjVar) {
        boolean z;
        String str;
        if (com.android.efix.d.c(new Object[]{bjVar}, this, f24091a, false, 23761).f1422a) {
            return;
        }
        this.h = bjVar.f22316a;
        Comment comment = bjVar.f;
        this.l = comment;
        Moment moment = this.h;
        if (moment != null && comment != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075iK\u0005\u0007%s\u0005\u0007%s", "0", moment.getBroadcastSn(), this.l.getCommentSn());
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.g.setPadding(ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(3.0f), ScreenUtil.dip2px(8.0f), ScreenUtil.dip2px(3.0f));
            Moment moment2 = this.h;
            if (moment2 != null && (!moment2.getQuoters().isEmpty() || (this.x != null && this.x.u() && !this.h.getFollowBuyFriend().isEmpty()))) {
                z = true;
            } else {
                z = false;
            }
            if (this.y != null) {
                str = this.y.g();
            } else {
                str = "-1";
            }
            this.ad = str;
            aj(this.l, this.l.isFirstItem(), this.l.isLastItem(), com.xunmeng.pinduoduo.aop_defensor.l.u(bjVar.g()), z);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iJ", "0");
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    boolean r(Comment comment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{comment}, this, f24091a, false, 23766);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        User user = (User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(jb.f24096a).j(null);
        return !(comment == null || user == null || !com.xunmeng.pinduoduo.timeline.extension.b.b.a(user.getScid())) || ae();
    }

    public ClickableSpan s(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, spannable, motionEvent}, this, f24091a, false, 23797);
        if (c.f1422a) {
            return (ClickableSpan) c.b;
        }
        int x = ((int) motionEvent.getX()) - textView.getTotalPaddingLeft();
        int y = ((int) motionEvent.getY()) - textView.getTotalPaddingTop();
        int scrollX = x + textView.getScrollX();
        Layout layout = textView.getLayout();
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(y + textView.getScrollY()), scrollX);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        if (clickableSpanArr.length <= 0) {
            return null;
        }
        return clickableSpanArr[0];
    }

    private void af(Comment comment, CommentDetailEntity commentDetailEntity) {
        int i;
        int i2;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{comment, commentDetailEntity}, this, f24091a, false, 23781).f1422a) {
            return;
        }
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentDetailEntity).h(jn.f24108a).j(new ArrayList(0));
        final User fromUser = comment.getFromUser();
        final User toUser = comment.getToUser();
        int color = this.itemView.getResources().getColor(R.color.pdd_res_0x7f060212);
        if (fromUser != null) {
            g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
            StringBuilder sb = new StringBuilder();
            String displayName = fromUser.getDisplayName();
            if (TextUtils.isEmpty(displayName)) {
                displayName = ImString.get(R.string.im_default_nickname);
            }
            sb.append(displayName);
            d.n(0, com.xunmeng.pinduoduo.aop_defensor.l.m(displayName), new StyleSpan(1));
            String tag = fromUser.getTag();
            if (!TextUtils.isEmpty(tag)) {
                sb.append(" ");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), sb.length(), new AbsoluteSizeSpan(3, true));
                sb.append("#");
                d.i(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), this.g, new j.a().c(tag).d(ScreenUtil.dip2px(15.0f)).e(ScreenUtil.dip2px(15.0f)).o());
            }
            if (!TextUtils.isEmpty(tag)) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.m(" ") + com.xunmeng.pinduoduo.aop_defensor.l.m("#");
            } else {
                i = 0;
            }
            d.n(0, com.xunmeng.pinduoduo.aop_defensor.l.m(displayName) + i, new com.xunmeng.pinduoduo.rich.span.r(color, color, 0, new View.OnClickListener(this, fromUser) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.jo

                /* renamed from: a  reason: collision with root package name */
                private final iz f24109a;
                private final User b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f24109a.U(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24109a = this;
                    this.b = fromUser;
                }
            }));
            if (toUser != null) {
                String displayName2 = toUser.getDisplayName();
                if (TextUtils.isEmpty(displayName2)) {
                    displayName2 = ImString.get(R.string.im_default_nickname);
                }
                sb.append("回复");
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("回复"), sb.length(), new ForegroundColorSpan(-10987173));
                sb.append(displayName2);
                d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(displayName2), sb.length(), new StyleSpan(1));
                String tag2 = toUser.getTag();
                if (!TextUtils.isEmpty(tag2)) {
                    sb.append(" ");
                    d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(" "), sb.length(), new AbsoluteSizeSpan(3, true));
                    sb.append("#");
                    d.i(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), this.g, new j.a().c(tag2).d(ScreenUtil.dip2px(15.0f)).e(ScreenUtil.dip2px(15.0f)).o());
                }
                if (!TextUtils.isEmpty(tag2)) {
                    i2 = com.xunmeng.pinduoduo.aop_defensor.l.m(" ") + com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                } else {
                    i2 = 0;
                }
                d.n((sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(displayName2)) - i2, sb.length(), new com.xunmeng.pinduoduo.rich.span.r(color, color, 0, new View.OnClickListener(this, toUser) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.jp

                    /* renamed from: a  reason: collision with root package name */
                    private final iz f24110a;
                    private final User b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f24110a.T(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24110a = this;
                        this.b = toUser;
                    }
                }));
            }
            sb.append("：");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("："), sb.length(), new ForegroundColorSpan(-10987173));
            if (list.isEmpty()) {
                sb.append((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commentDetailEntity).h(jq.f24111a).j(com.pushsdk.a.d));
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                ConversationInfo conversationInfo = (ConversationInfo) V.next();
                if (conversationInfo != null && !TextUtils.isEmpty(conversationInfo.getContent())) {
                    if (!z) {
                        sb.append(" ");
                    }
                    if (conversationInfo.getSubType() == 103) {
                        ag(d, sb, conversationInfo.getContent(), conversationInfo.getJumpUrl(), conversationInfo.getColor());
                    } else {
                        String ai = ai(conversationInfo.getContent());
                        int length = sb.length();
                        sb.append(ai);
                        ah(d, length);
                    }
                    z = false;
                }
            }
            d.l(new com.xunmeng.pinduoduo.social.common.s.f());
            d.c().d(sb.toString()).q(this.g);
        }
    }

    private void aj(final Comment comment, boolean z, boolean z2, int i, boolean z3) {
        int i2;
        if (com.android.efix.d.c(new Object[]{comment, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0)}, this, f24091a, false, 23800).f1422a) {
            return;
        }
        CommentDetailEntity a2 = com.xunmeng.pinduoduo.social.common.util.bl.a(comment.getConversationInfo());
        af(comment, a2);
        List list = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(a2).h(jt.f24114a).j(new ArrayList(0));
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        int dip2px = ScreenUtil.dip2px(3.0f);
        int dip2px2 = ScreenUtil.dip2px(8.0f);
        int dip2px3 = ScreenUtil.dip2px(16.0f);
        FlexibleConstraintLayout flexibleConstraintLayout = this.aa;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) flexibleConstraintLayout.getLayoutParams();
        layoutParams.bottomMargin = 0;
        if (i == 1) {
            View view = this.f;
            if (!z3) {
                i2 = R.drawable.pdd_res_0x7f07043b;
            } else {
                i2 = R.drawable.pdd_res_0x7f07043d;
            }
            view.setBackgroundResource(i2);
            layoutParams.bottomMargin = dip2px3;
            if (!z3) {
                flexibleConstraintLayout.getRender().as().f(-460552).a(dip2px).o();
            } else {
                float f = dip2px;
                flexibleConstraintLayout.getRender().as().f(-460552).b(0.0f).c(0.0f).d(f).e(f).o();
            }
        } else {
            int i3 = R.drawable.pdd_res_0x7f0704d1;
            if (i != 2) {
                if (!z) {
                    if (z2) {
                        float f2 = dip2px;
                        flexibleConstraintLayout.getRender().as().f(-460552).b(0.0f).c(0.0f).d(f2).e(f2).o();
                        layoutParams.bottomMargin = dip2px3;
                        this.f.setBackgroundResource(R.drawable.pdd_res_0x7f07043d);
                    } else {
                        flexibleConstraintLayout.getRender().as().f(-460552).a(0.0f).o();
                        this.f.setBackgroundResource(R.drawable.pdd_res_0x7f0704d1);
                    }
                } else {
                    View view2 = this.f;
                    if (!z3) {
                        i3 = R.drawable.pdd_res_0x7f07043c;
                    }
                    view2.setBackgroundResource(i3);
                    if (!z3) {
                        flexibleConstraintLayout.getRender().as().f(-460552).a(dip2px).o();
                    } else {
                        float f3 = dip2px;
                        flexibleConstraintLayout.getRender().as().f(-460552).b(0.0f).c(0.0f).d(f3).e(f3).o();
                    }
                }
            } else if (z) {
                View view3 = this.f;
                if (!z3) {
                    i3 = R.drawable.pdd_res_0x7f07043c;
                }
                view3.setBackgroundResource(i3);
                if (!z3) {
                    flexibleConstraintLayout.getRender().as().f(-460552).a(dip2px).o();
                } else {
                    float f4 = dip2px;
                    flexibleConstraintLayout.getRender().as().f(-460552).b(0.0f).c(0.0f).d(f4).e(f4).o();
                }
            } else {
                layoutParams.bottomMargin = dip2px3;
                float f5 = dip2px;
                flexibleConstraintLayout.getRender().as().f(-460552).b(0.0f).c(0.0f).d(f5).e(f5).o();
                this.f.setBackgroundResource(R.drawable.pdd_res_0x7f07043d);
            }
        }
        if (list.isEmpty()) {
            this.ab.removeAllViews();
            ViewGroup.LayoutParams layoutParams2 = this.ab.getLayoutParams();
            layoutParams2.height = 0;
            this.ab.setLayoutParams(layoutParams2);
            this.ab.setVisibility(8);
            return;
        }
        this.ab.setVisibility(0);
        this.ab.removeAllViews();
        for (int i4 = 0; i4 < u; i4++) {
            ConversationInfo conversationInfo = (ConversationInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i4);
            if (conversationInfo != null && !TextUtils.isEmpty(conversationInfo.getHdThumbUrl()) && !TextUtils.isEmpty(conversationInfo.getGoodsName()) && conversationInfo.getType() == 2) {
                View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.pdd_res_0x7f0c065e, (ViewGroup) this.ab, false);
                ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090aa5);
                com.xunmeng.pinduoduo.social.common.util.e.c(imageView.getContext()).load(conversationInfo.getHdThumbUrl()).into(imageView);
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f0918c2), conversationInfo.getGoodsName());
                this.ab.addView(inflate);
                ak(u, dip2px, dip2px2, i4, inflate);
                inflate.setTag(conversationInfo);
                inflate.setOnClickListener(new View.OnClickListener(this, comment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.jc

                    /* renamed from: a  reason: collision with root package name */
                    private final iz f24097a;
                    private final Comment b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view4) {
                        this.f24097a.Q(this.b, view4);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24097a = this;
                        this.b = comment;
                    }
                });
            } else {
                if (conversationInfo != null && !TextUtils.isEmpty(conversationInfo.getMallName()) && !TextUtils.isEmpty(conversationInfo.getMallLogo())) {
                    if (conversationInfo.getType() == 3) {
                        View inflate2 = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.pdd_res_0x7f0c065e, (ViewGroup) this.ab, false);
                        ImageView imageView2 = (ImageView) inflate2.findViewById(R.id.pdd_res_0x7f090aa5);
                        com.xunmeng.pinduoduo.social.common.util.e.c(imageView2.getContext()).load(conversationInfo.getMallLogo()).into(imageView2);
                        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate2.findViewById(R.id.pdd_res_0x7f0918c2), conversationInfo.getMallName());
                        this.ab.addView(inflate2);
                        ak(u, dip2px, dip2px2, i4, inflate2);
                        inflate2.setTag(conversationInfo);
                        inflate2.setOnClickListener(jd.f24098a);
                    }
                }
                if (conversationInfo != null && !TextUtils.isEmpty(conversationInfo.getBrandName()) && !TextUtils.isEmpty(conversationInfo.getBrandIconUrl())) {
                    if (conversationInfo.getType() == 4) {
                        View inflate3 = LayoutInflater.from(this.itemView.getContext()).inflate(R.layout.pdd_res_0x7f0c065e, (ViewGroup) this.ab, false);
                        ImageView imageView3 = (ImageView) inflate3.findViewById(R.id.pdd_res_0x7f090aa5);
                        com.xunmeng.pinduoduo.social.common.util.e.c(imageView3.getContext()).load(conversationInfo.getBrandIconUrl()).into(imageView3);
                        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate3.findViewById(R.id.pdd_res_0x7f0918c2), conversationInfo.getBrandName());
                        this.ab.addView(inflate3);
                        ak(u, dip2px, dip2px2, i4, inflate3);
                        inflate3.setTag(conversationInfo);
                        inflate3.setOnClickListener(je.f24099a);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void T(User user, View view) {
        if (user != null) {
            String linkUrl = user.getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                RouterService.getInstance().go(view.getContext(), linkUrl, null);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void U(User user, View view) {
        if (user != null) {
            String linkUrl = user.getLinkUrl();
            if (!TextUtils.isEmpty(linkUrl)) {
                RouterService.getInstance().go(view.getContext(), linkUrl, null);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("other_scid", user.getScid());
                jSONObject.put("display_name", user.getDisplayName());
                jSONObject.put("avatar", user.getAvatar());
                com.xunmeng.pinduoduo.social.common.b.f(this.itemView.getContext(), jSONObject);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    public iz(View view) {
        super(view);
        this.ac = new ArrayList();
        com.xunmeng.pinduoduo.social.common.o.a aVar = new com.xunmeng.pinduoduo.social.common.o.a((Fragment) this.x, ImString.get(R.string.app_social_common_script_copy), ScreenUtil.dip2px(67.0f)) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iz.2
            public static com.android.efix.a j;

            @Override // com.xunmeng.pinduoduo.social.common.o.a
            public void f(PopupWindow popupWindow, View view2) {
                if (com.android.efix.d.c(new Object[]{popupWindow, view2}, this, j, false, 23803).f1422a) {
                    return;
                }
                int id = view2.getId();
                if (id != R.id.pdd_res_0x7f0917f1 && id != R.id.tv_content) {
                    if (id == R.id.pdd_res_0x7f09180b) {
                        iz.this.p();
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(jv.b);
                    }
                } else if (iz.this.l != null) {
                    PLog.logI("TrendsSingleCommentCell", "CommentHolder: comment is " + iz.this.l.toString(), "0");
                    StringBuilder sb = new StringBuilder();
                    CommentDetailEntity a2 = com.xunmeng.pinduoduo.social.common.util.bl.a(iz.this.l.getConversationInfo());
                    List<ConversationInfo> goodsInfos = a2.getGoodsInfos();
                    sb.append(a2.getFinalConversation());
                    int u = com.xunmeng.pinduoduo.aop_defensor.l.u(goodsInfos);
                    for (int i = 0; i < u; i++) {
                        ConversationInfo conversationInfo = (ConversationInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(goodsInfos, i);
                        if (conversationInfo != null) {
                            if (conversationInfo.getType() == 2) {
                                sb.append(" ");
                                sb.append(com.xunmeng.pinduoduo.aj.a.a().c());
                                sb.append("/");
                                sb.append(conversationInfo.getGoodsLinkUrl());
                            } else if (conversationInfo.getType() == 3) {
                                sb.append(" ");
                                sb.append(com.xunmeng.pinduoduo.aj.a.a().c());
                                sb.append("/");
                                sb.append(conversationInfo.getMallRouteUrl());
                            } else if (conversationInfo.getType() == 4) {
                                sb.append(" ");
                                sb.append(com.xunmeng.pinduoduo.aj.a.a().c());
                                sb.append("/");
                                sb.append(conversationInfo.getBrandRouteUrl());
                            }
                        }
                    }
                    try {
                        com.xunmeng.pinduoduo.clipboard.f.i(ClipData.newPlainText(null, sb), "com.xunmeng.pinduoduo.timeline.new_moments.cell.TrendsSingleCommentCell");
                        ToastUtil.showCustomToast(ImString.get(R.string.app_social_common_text_copy_success));
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                        PLog.logE("TrendsSingleCommentCell", "conversation clip failed . content is " + ((Object) sb), "0");
                    }
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(popupWindow).f(ju.b);
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.o.a
            public int g(boolean z) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, j, false, 23757);
                if (c.f1422a) {
                    return ((Integer) c.b).intValue();
                }
                iz izVar = iz.this;
                if (izVar.r(izVar.l)) {
                    if (z) {
                        return R.layout.pdd_res_0x7f0c0684;
                    }
                    return R.layout.pdd_res_0x7f0c0683;
                } else if (z) {
                    return R.layout.pdd_res_0x7f0c055f;
                } else {
                    return R.layout.pdd_res_0x7f0c055e;
                }
            }

            @Override // com.xunmeng.pinduoduo.social.common.o.a
            public void h(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, j, false, 23768).f1422a) {
                    return;
                }
                iz izVar = iz.this;
                if (izVar.r(izVar.l)) {
                    TextView textView = (TextView) view2.findViewById(R.id.pdd_res_0x7f0917f1);
                    if (textView != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_social_common_script_copy));
                        textView.setOnClickListener(this);
                    }
                    TextView textView2 = (TextView) view2.findViewById(R.id.pdd_res_0x7f09180b);
                    if (textView2 != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_social_common_script_delete));
                        textView2.setOnClickListener(this);
                        return;
                    }
                    return;
                }
                TextView textView3 = (TextView) view2.findViewById(R.id.tv_content);
                if (textView3 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, this.b);
                    textView3.setOnClickListener(this);
                }
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                if (com.android.efix.d.c(new Object[0], this, j, false, 23770).f1422a) {
                    return;
                }
                iz.this.m = false;
                iz.this.f.setSelected(false);
                i(iz.this.v, true);
            }

            @Override // com.xunmeng.pinduoduo.social.common.o.a, android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                float f;
                com.android.efix.e c = com.android.efix.d.c(new Object[]{view2}, this, j, false, 23771);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                iz.this.m = true;
                iz.this.f.setSelected(true);
                i(iz.this.v, false);
                iz izVar = iz.this;
                if (izVar.r(izVar.l)) {
                    f = 95.0f;
                } else {
                    f = 67.0f;
                }
                this.c = ScreenUtil.dip2px(f);
                return super.onLongClick(view2);
            }
        };
        this.n = aVar;
        FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09065a);
        this.aa = flexibleConstraintLayout;
        this.ab = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e12);
        this.f = view.findViewById(R.id.pdd_res_0x7f091dd1);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090fa7);
        if (com.xunmeng.pinduoduo.social.common.util.ci.bf()) {
            flexibleConstraintLayout.setClickable(true);
        }
        if (linearLayout != null) {
            linearLayout.setOnLongClickListener(aVar);
            linearLayout.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ja

                /* renamed from: a  reason: collision with root package name */
                private final iz f24095a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f24095a.V(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24095a = this;
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c3a);
        this.g = textView;
        if (Build.VERSION.SDK_INT >= 17) {
            textView.setTextDirection(3);
        }
        if (textView != null) {
            if (Build.VERSION.SDK_INT >= 23) {
                textView.setBreakStrategy(0);
            }
            textView.setOnLongClickListener(aVar);
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.iz.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f24093a;
                private long c;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    com.android.efix.e c = com.android.efix.d.c(new Object[]{view2, motionEvent}, this, f24093a, false, 23759);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked != 0) {
                        if (actionMasked != 1) {
                            if (actionMasked == 3) {
                                iz.this.f.setSelected(false);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075je", "0");
                            }
                        } else {
                            long currentTimeMillis = System.currentTimeMillis();
                            iz izVar = iz.this;
                            ClickableSpan s = izVar.s(izVar.g, (Spannable) iz.this.g.getText(), motionEvent);
                            if (currentTimeMillis - this.c >= ViewConfiguration.getLongPressTimeout() && iz.this.n != null) {
                                return true;
                            }
                            if (s != null) {
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jq", "0");
                            } else if (!iz.this.m) {
                                iz.this.f.setSelected(false);
                                iz.this.o(view2);
                                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jk\u0005\u0007%s", "0", Boolean.valueOf(iz.this.m));
                            }
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jr\u0005\u0007%s", "0", s);
                        }
                    } else {
                        this.c = System.currentTimeMillis();
                        iz.this.m = false;
                        iz izVar2 = iz.this;
                        ClickableSpan s2 = izVar2.s(izVar2.g, (Spannable) iz.this.g.getText(), motionEvent);
                        if (s2 != null) {
                            iz.this.f.setSelected(false);
                        } else {
                            iz.this.f.setSelected(true);
                        }
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075jd\u0005\u0007%s", "0", s2);
                    }
                    return false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void P(View view) {
        if (view.getTag() instanceof ConversationInfo) {
            RouterService.getInstance().builder(view.getContext(), ((ConversationInfo) view.getTag()).getMallRouteUrl()).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void t(View view) {
        if (view.getTag() instanceof ConversationInfo) {
            RouterService.getInstance().builder(view.getContext(), ((ConversationInfo) view.getTag()).getBrandRouteUrl()).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Q(Comment comment, View view) {
        if (view.getTag() instanceof ConversationInfo) {
            ConversationInfo conversationInfo = (ConversationInfo) view.getTag();
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(conversationInfo.getGoodsLinkUrl());
            if (url2ForwardProps != null) {
                Map<String, String> map = null;
                if (!TextUtils.isEmpty((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(jf.f24100a).j(com.pushsdk.a.d)) || !com.xunmeng.pinduoduo.social.common.util.ci.ag()) {
                    map = com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.h).pageElSn(2959594).append("goods_id", conversationInfo.getGoodsId()).append("comment_scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(jg.f24101a).h(jh.f24102a).j(com.pushsdk.a.d)).click().track();
                }
                com.xunmeng.pinduoduo.router.e.a(view.getContext(), url2ForwardProps, map);
            }
            if (L_() && !TextUtils.equals(this.ad, "-1")) {
                com.xunmeng.pinduoduo.social.common.util.z.b(this.itemView.getContext(), "click", this.ad, String.valueOf(2959594), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(ji.f24103a).h(jj.f24104a).j(com.pushsdk.a.d), conversationInfo.getGoodsId(), com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(jk.f24105a).j(-1L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.h).h(jl.f24106a).j(com.pushsdk.a.d));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void R(String str, View view) {
        if (!TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(this.itemView.getContext(), str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void S(String str, View view) {
        if (!TextUtils.isEmpty(str)) {
            RouterService.getInstance().go(this.itemView.getContext(), str, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean V(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 3) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ji", "0");
                    this.f.setSelected(false);
                }
            } else {
                if (!this.m) {
                    this.f.setSelected(false);
                    o(view);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075jk\u0005\u0007%s", "0", Boolean.valueOf(this.m));
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075jl", "0");
            }
        } else {
            this.m = false;
            this.f.setSelected(true);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075jh", "0");
        }
        return false;
    }
}
