package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import android.content.Context;
import android.view.View;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.base.widget.f;
import com.xunmeng.pinduoduo.chat.chatBiz.conversation.b.am;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DarenConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.MomentsGroupConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f10340a;

    public static void b(Context context, boolean z, ProductListView productListView, final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f fVar, View view, f.b bVar) {
        final Conversation conversation = null;
        if (!com.android.efix.d.c(new Object[]{context, new Byte(z ? (byte) 1 : (byte) 0), productListView, fVar, view, bVar}, null, f10340a, true, 21521).f1422a && view.getX() == 0.0f && !z) {
            Object tag = view.getTag(R.id.pdd_res_0x7f09161e);
            if (tag instanceof Conversation) {
                conversation = (Conversation) tag;
            }
            if (conversation == null) {
                return;
            }
            productListView.setPullRefreshEnabled(false);
            ArrayList arrayList = new ArrayList();
            if (conversation.getAllUnreadCount() > 0) {
                arrayList.add(new f.a("标记已读", 0, new View.OnClickListener(fVar, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.s

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f f10341a;
                    private final Conversation b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f10341a.c(this.b, true);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10341a = fVar;
                        this.b = conversation;
                    }
                }));
            } else {
                arrayList.add(new f.a("标记未读", 1, new View.OnClickListener(fVar, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.t

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f f10342a;
                    private final Conversation b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f10342a.c(this.b, false);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10342a = fVar;
                        this.b = conversation;
                    }
                }));
            }
            if (conversation.isTop()) {
                arrayList.add(new f.a("取消置顶", 2, new View.OnClickListener(fVar, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.u

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f f10343a;
                    private final Conversation b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f10343a.d(this.b, false);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10343a = fVar;
                        this.b = conversation;
                    }
                }));
            } else {
                arrayList.add(new f.a("置顶", 3, new View.OnClickListener(fVar, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.v

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f f10344a;
                    private final Conversation b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f10344a.d(this.b, true);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10344a = fVar;
                        this.b = conversation;
                    }
                }));
            }
            arrayList.add(new f.a("删除", 4, new View.OnClickListener(fVar, conversation) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.conversation.e.w

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.chat.chatBiz.conversation.a.f f10345a;
                private final Conversation b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f10345a.b(0, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f10345a = fVar;
                    this.b = conversation;
                }
            }));
            if (context != null) {
                view.setBackgroundColor(view.getContext().getResources().getColor(R.color.pdd_res_0x7f0602c4));
                am.b().f10110a = conversation.getUid();
                a.a("ConversationLongClickHelper", "SetClickedId=" + am.b().f10110a);
                new com.xunmeng.pinduoduo.chat.base.widget.f().a(context, arrayList, view, ScreenUtil.getStatusBarHeight(context), bVar);
                i(context, conversation, arrayList);
            }
        }
    }

    public static Map<String, String> c(Conversation conversation) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{conversation}, null, f10340a, true, 21535);
        if (c.f1422a) {
            return (Map) c.b;
        }
        HashMap hashMap = new HashMap(4);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "unread_count", com.pushsdk.a.d + conversation.getAllUnreadCount());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", com.pushsdk.a.d + j(conversation));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, k(conversation), l(conversation));
        return hashMap;
    }

    private static void i(Context context, Conversation conversation, List<f.a> list) {
        int i;
        if (com.android.efix.d.c(new Object[]{context, conversation, list}, null, f10340a, true, 21532).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            f.a aVar = (f.a) V.next();
            if (aVar.b == 0) {
                i = 5304624;
            } else if (aVar.b == 1) {
                i = 5304625;
            } else if (aVar.b == 2) {
                i = 5304865;
            } else if (aVar.b == 3) {
                i = 5304623;
            } else if (aVar.b == 4) {
                i = 4967132;
            } else {
                i = 0;
            }
            NewEventTrackerUtils.with(context).pageElSn(i).append(c(conversation)).impr().track();
        }
    }

    private static int j(Conversation conversation) {
        if (conversation == null) {
            return -1;
        }
        if (conversation instanceof MConversation) {
            return 0;
        }
        if (conversation instanceof PushConversation) {
            return 1;
        }
        if (conversation instanceof MomentsConversation) {
            return 2;
        }
        if (conversation instanceof MomentsGroupConversation) {
            return 3;
        }
        return conversation instanceof DarenConversation ? 4 : -1;
    }

    private static String l(Conversation conversation) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{conversation}, null, f10340a, true, 21541);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (conversation instanceof MomentsGroupConversation) {
            return Group.encryptId(conversation.getUid());
        }
        if (conversation instanceof MConversation) {
            return com.xunmeng.pinduoduo.chat.datasdk.sdk.model.g.b(conversation.getUid(), com.aimi.android.common.auth.b.o());
        }
        return conversation.getUid();
    }

    private static String k(Conversation conversation) {
        if (conversation == null) {
            return com.pushsdk.a.d;
        }
        if (conversation instanceof MConversation) {
            return "mall_id";
        }
        if (conversation instanceof PushConversation) {
            return "msg_group";
        }
        if (conversation instanceof MomentsConversation) {
            return "scid";
        }
        if (conversation instanceof MomentsGroupConversation) {
            return "scgid";
        }
        return conversation instanceof DarenConversation ? "uin_id" : com.pushsdk.a.d;
    }
}
