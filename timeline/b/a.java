package com.xunmeng.pinduoduo.timeline.b;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static final int c = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.xqq_danmu_at_friends_max_size", "5"), 5);

    public static String a(List<ConversationInfo> list) {
        StringBuilder sb = new StringBuilder();
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        for (int i = 0; i < u; i++) {
            ConversationInfo conversationInfo = (ConversationInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (conversationInfo != null) {
                if (conversationInfo.getType() == 1) {
                    sb.append(conversationInfo.getContent());
                    sb.append(" ");
                } else if (conversationInfo.getType() == 2) {
                    sb.append(ImString.getString((int) R.string.app_timeline_moment_chat_summary_goods));
                    sb.append(" ");
                } else if (conversationInfo.getType() == 3) {
                    sb.append(ImString.getString((int) R.string.app_timeline_moment_chat_summary_malls));
                    sb.append(" ");
                } else if (conversationInfo.getType() == 4) {
                    sb.append(ImString.getString((int) R.string.app_timeline_moment_chat_summary_brands));
                    sb.append(" ");
                } else if (!TextUtils.isEmpty(conversationInfo.getContent())) {
                    sb.append(conversationInfo.getContent());
                    sb.append(" ");
                }
            }
        }
        if (TextUtils.isEmpty(sb)) {
            return ImString.get(R.string.app_timeline_comment_default_conversation);
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.l(sb.toString());
    }

    public static void b(Context context, SpannableStringBuilder spannableStringBuilder, List<ConversationInfo> list) {
        int i;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ConversationInfo conversationInfo = (ConversationInfo) V.next();
            if (conversationInfo != null) {
                if (conversationInfo.getType() == 1) {
                    spannableStringBuilder.append(conversationInfo.getContent());
                } else if (conversationInfo.getType() == 2) {
                    String content = conversationInfo.getContent();
                    if (!TextUtils.isEmpty(content) && content != null) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.m(content) > c) {
                            content = com.xunmeng.pinduoduo.aop_defensor.i.b(content, 0, i) + "...";
                        }
                        spannableStringBuilder.append((CharSequence) content);
                        int length = spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(content);
                        int length2 = spannableStringBuilder.length();
                        com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(-1).o(ScreenUtil.dip2px(13.0f)).n(by.a(context)).q().r().s("\ue96c", 0);
                        int dip2px = ScreenUtil.dip2px(1.0f);
                        int dip2px2 = ScreenUtil.dip2px(13.0f);
                        s.setBounds(0, 0, dip2px2, dip2px2);
                        com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
                        fVar.a(0, dip2px);
                        spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), length, length2, 33);
                        spannableStringBuilder.setSpan(fVar, length, length + 1, 33);
                    }
                }
            }
        }
    }
}
