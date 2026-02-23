package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.MsgPageProps;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.CenterTemplateBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.CustomGifBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.GifBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.GroupEventBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.LiaoliaoRedEnvelopeBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.LiveStreamBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.MergeMessageBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.QABinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.ResourceGifBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.SystemPromptBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.TextBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.UnsupportMessageBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.VideoBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.VoiceMsgBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.generalSystem.GeneralSystemBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.image.ImageBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.multifloors.MultiFloorsBinder;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.pagePlugin.r;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private MsgPageProps f;

    private <T> void g(com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.c cVar, int i, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.a<?, T, ?> aVar) {
        boolean z = false;
        int[] iArr = (int[]) m.b.a(this.f).g(b.f12393a).g(c.f12394a).g(d.f12395a).c(new int[0]);
        if (iArr.length > 0) {
            int length = iArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                } else if (l.b(iArr, i2) == i) {
                    z = true;
                    break;
                } else {
                    i2++;
                }
            }
        }
        if (z) {
            cVar.a(i, aVar);
        }
    }

    public void a(com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.c cVar) {
        g(cVar, 0, new TextBinder());
        g(cVar, 1, new ImageBinder());
        g(cVar, 5, new GifBinder());
        cVar.a(-1, new UnsupportMessageBinder());
    }

    public a(MsgPageProps msgPageProps) {
        this.f = msgPageProps;
    }

    private com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a h(MsgPageProps msgPageProps, final int i) {
        return (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a) m.b.a(msgPageProps).g(e.f12396a).g(f.f12397a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.g

            /* renamed from: a  reason: collision with root package name */
            private final int f12398a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a e;
                e = ((r) obj).e(this.f12398a);
                return e;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12398a = i;
            }
        }).b();
    }

    public void b(int i, com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a.c cVar) {
        if (com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.b.d(i)) {
            g(cVar, i, new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.legoBuiltIn.a(i));
        } else if (i != 14) {
            if (i != 31) {
                if (i != 48) {
                    if (i != 52) {
                        if (i != 58) {
                            if (i != 75) {
                                if (i != 1004) {
                                    switch (i) {
                                        case TDnsSourceType.kDSourceGwOffline /* 64 */:
                                            g(cVar, i, new com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.sub.lego.a());
                                            return;
                                        case 65:
                                            g(cVar, i, new VoiceMsgBinder());
                                            return;
                                        case 66:
                                            g(cVar, i, new LiaoliaoRedEnvelopeBinder());
                                            return;
                                        case 67:
                                            g(cVar, 67, new CustomGifBinder());
                                            return;
                                        case 68:
                                            g(cVar, i, new LiveStreamBinder());
                                            return;
                                        default:
                                            switch (i) {
                                                case 71:
                                                    g(cVar, i, new ResourceGifBinder());
                                                    return;
                                                case 72:
                                                    g(cVar, i, new GeneralSystemBinder());
                                                    return;
                                                case 73:
                                                    break;
                                                default:
                                                    com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.binder.parent.a h = h(this.f, i);
                                                    if (h != null) {
                                                        g(cVar, i, h);
                                                        return;
                                                    }
                                                    return;
                                            }
                                    }
                                } else {
                                    g(cVar, i, new GroupEventBinder());
                                    return;
                                }
                            }
                            g(cVar, i, new QABinder());
                            return;
                        }
                        g(cVar, i, new MergeMessageBinder());
                        return;
                    }
                    g(cVar, i, new CenterTemplateBinder());
                    return;
                }
                g(cVar, i, new MultiFloorsBinder());
                return;
            }
            g(cVar, i, new SystemPromptBinder());
        } else {
            g(cVar, i, new VideoBinder());
        }
    }

    public int c(Message message) {
        int type = message.getType();
        r rVar = (r) m.b.a(this.f).g(h.f12399a).g(i.f12400a).b();
        if (rVar != null && rVar.g()) {
            if (message.getType() == 0) {
                if (message.getLstMessage().isRichText()) {
                    return 6;
                }
                return type;
            } else if (message.getType() == 8) {
                if (p.b((Integer) m.b.a(message.getLstMessage().getInfo()).g(j.f12401a).g(k.f12402a).c(-1)) != 1) {
                    return 8;
                }
                return 38;
            } else {
                return type;
            }
        }
        return type;
    }
}
