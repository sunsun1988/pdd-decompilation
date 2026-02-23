package com.xunmeng.pinduoduo.social.topic.f;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.o.n;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.au;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.social.common.view.template.w;
import com.xunmeng.pinduoduo.social.topic.TopicHomeContainerFragment;
import com.xunmeng.pinduoduo.social.topic.b.al;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.view.TopicTextWrapperView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends a {
    private final TopicTextWrapperView o;

    public static f m(ViewGroup viewGroup) {
        return new f(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05b7, viewGroup, false));
    }

    public void n(TextView textView, String str) {
        if (textView != null && !TextUtils.isEmpty(str)) {
            new n(this.e, textView, ScreenUtil.dip2px(67.0f), ImString.get(R.string.app_social_common_script_copy), str).onLongClick(textView);
        }
    }

    protected f(View view) {
        super(view);
        TopicTextWrapperView topicTextWrapperView = (TopicTextWrapperView) view.findViewById(R.id.pdd_res_0x7f09068c);
        this.o = topicTextWrapperView;
        if (topicTextWrapperView != null) {
            topicTextWrapperView.setMaxCollapsedLines(2);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.f.a
    public void a(UniversalDetailConDef universalDetailConDef, TopicMoment topicMoment) {
        int i;
        int i2;
        float f;
        super.a(universalDetailConDef, topicMoment);
        if (universalDetailConDef == null || this.o == null) {
            return;
        }
        Integer marginTop = universalDetailConDef.getMarginTop();
        if (marginTop != null) {
            i = p.b(marginTop);
        } else {
            i = -1;
        }
        this.o.c(universalDetailConDef, al.a(this.itemView.getContext(), topicMoment));
        this.o.setTextWrapperCallback(new TextWrapperView.a() { // from class: com.xunmeng.pinduoduo.social.topic.f.f.1
            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public boolean e(String str, int i3, Map<String, String> map) {
                Activity a2;
                if (1 != i3 && 4 != i3) {
                    if (2 == i3) {
                        Uri a3 = r.a(str);
                        String query = a3.getQuery();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000754L\u0005\u0007%s", "0", query);
                        if (!TextUtils.isEmpty(query)) {
                            String a4 = q.a(a3, "tab_id");
                            if ((f.this.d() instanceof TopicHomeContainerFragment) && str != null && str.contains("pxq_public_topic_page.html") && !TextUtils.isEmpty(a4)) {
                                Message0 message0 = new Message0("tab_route_from_text");
                                message0.put("tab_id", a4);
                                MessageCenter.getInstance().send(message0);
                            } else {
                                RouterService.getInstance().go(f.this.itemView.getContext(), str, map);
                            }
                        } else {
                            RouterService.getInstance().go(f.this.itemView.getContext(), str, map);
                        }
                    }
                } else {
                    Context context = f.this.itemView.getContext();
                    if (x.a(context) && (a2 = au.a(context)) != null) {
                        bj.a(a2, (String) a.C0881a.a(str).b(), "templateTextArea");
                    }
                }
                return true;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void d(TextView textView, String str) {
                f.this.n(textView, str);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void b(Object obj, boolean z) {
                w.b(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void c(Object obj, boolean z) {
                w.c(this, obj, z);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.a
            public void a(int i3) {
                w.a(this, i3);
            }
        });
        if (TextUtils.equals(universalDetailConDef.getType(), "text_link_area")) {
            i = Math.max(i - 1, -1);
            i2 = -2;
        } else {
            i2 = -1;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.o.getLayoutParams();
        marginLayoutParams.width = i2;
        if (-1 != i) {
            f = i;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
    }
}
