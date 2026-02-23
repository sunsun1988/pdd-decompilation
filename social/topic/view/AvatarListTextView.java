package com.xunmeng.pinduoduo.social.topic.view;

import android.content.Context;
import android.support.v7.widget.LinearLayoutCompat;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.entity.LikeInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AvatarListTextView extends LinearLayoutCompat {
    private FlexibleIconView d;
    private AvatarListLayoutV2 e;
    private final Context f;
    private TopicMoment g;

    public AvatarListTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(LikeInfo likeInfo) {
        if (likeInfo == null) {
            setVisibility(8);
            return;
        }
        this.e.setVisibility(0);
        this.e.setAvatarOffset(-0.15f);
        this.e.setAvatarImageSize(ScreenUtil.dip2px(26.0f));
        setVisibility(0);
        b(this.f, likeInfo);
    }

    protected void b(final Context context, LikeInfo likeInfo) {
        String string;
        if (context != null && likeInfo != null) {
            ArrayList arrayList = new ArrayList();
            final List<User> likedStrangers = likeInfo.getLikedStrangers();
            if (!likedStrangers.isEmpty()) {
                Iterator V = l.V(likedStrangers);
                while (V.hasNext()) {
                    arrayList.add(((User) V.next()).getAvatar());
                }
            }
            this.e.setClickListener(new AvatarListLayoutV2.a(this, likedStrangers, context) { // from class: com.xunmeng.pinduoduo.social.topic.view.a
                private final AvatarListTextView b;
                private final List c;
                private final Context d;

                @Override // com.xunmeng.pinduoduo.social.common.view.AvatarListLayoutV2.a
                public void a(int i) {
                    this.b.c(this.c, this.d, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = likedStrangers;
                    this.d = context;
                }
            });
            int displayWidth = ScreenUtil.getDisplayWidth(context) - ScreenUtil.dip2px(122.0f);
            int dip2px = ScreenUtil.dip2px(30.0f);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (likeInfo.getLikeCount() == 1) {
                string = ImString.getString((int) R.string.app_social_topic_many_like_desc_one);
            } else {
                string = ImString.getString(R.string.app_social_topic_many_like_desc, i(likeInfo));
            }
            spannableStringBuilder.append((CharSequence) string);
            PLog.logI("AvatarListTextView", "setRichTextQuoter: use space is " + displayWidth, "0");
            float measureText = this.d.getPaint().measureText(spannableStringBuilder.toString());
            PLog.logI("AvatarListTextView", "setRichTextQuoter: text space is " + measureText, "0");
            int i = (int) (((float) displayWidth) - measureText);
            int i2 = i / dip2px;
            PLog.logI("AvatarListTextView", "setRichTextQuoter: avatar space is " + i + " and max count is " + i2, "0");
            if (i2 > 0) {
                this.e.setAvatarMaxCount(i2);
                if (i2 == 1 && l.v(arrayList) > i2) {
                    this.e.setImages(Collections.singletonList((String) l.z(arrayList, 0)));
                } else {
                    this.e.setImages(arrayList);
                }
                this.e.setVisibility(0);
            } else {
                this.e.setVisibility(8);
            }
            com.xunmeng.pinduoduo.rich.g.c(new SpannableString(spannableStringBuilder)).c().q(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(List list, Context context, int i) {
        User user;
        if (i >= 0 && i < l.u(list) && (user = (User) l.y(list, i)) != null) {
            RouterService.getInstance().builder(context, user.getLinkUrl()).t(al.a(context, this.g).pageElSn(6565122).append("like_scid", user.getScid()).click().track()).r();
        }
    }

    public void setEmptyText(String str) {
        this.e.setVisibility(8);
        this.d.setText(str);
    }

    public AvatarListTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f = context;
        h(context);
    }

    private void h(Context context) {
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c059f, (ViewGroup) this, true);
        this.d = (FlexibleIconView) inflate.findViewById(R.id.pdd_res_0x7f091aab);
        this.e = (AvatarListLayoutV2) inflate.findViewById(R.id.pdd_res_0x7f090305);
        this.d.setMovementMethod(com.xunmeng.pinduoduo.ui.span.b.a());
    }

    private String i(LikeInfo likeInfo) {
        String likeCountVague = likeInfo.getLikeCountVague();
        if (TextUtils.isEmpty(likeCountVague)) {
            return String.valueOf(likeInfo.getLikeCount());
        }
        return likeCountVague;
    }

    public void setTopicMoment(TopicMoment topicMoment) {
        this.g = topicMoment;
    }
}
