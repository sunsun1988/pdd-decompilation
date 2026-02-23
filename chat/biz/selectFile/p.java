package com.xunmeng.pinduoduo.chat.biz.selectFile;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.biz.selectFile.o;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class p {

    /* renamed from: a  reason: collision with root package name */
    static final /* synthetic */ boolean f9705a = true;
    private static volatile p i;
    private o h;
    private final List<String> j = Arrays.asList(".png", ".jpg", ".jpeg");

    public static p b() {
        if (i == null) {
            synchronized (p.class) {
                if (i == null) {
                    i = new p();
                }
            }
        }
        return i;
    }

    private o l() {
        if (this.h == null) {
            this.h = (o) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.apollo.a.l().y("chat.file_icon", "{\"type_icon_list\":[{\"type\":[\".png\",\".jpg\",\".jpeg\"],\"icon\":\"https://im-emoticon.pinduoduo.com/chat_card_icon/file_pic.png\"},{\"type\":[\".ppt\",\".pptx\"],\"icon\":\"https://im-emoticon.pinduoduo.com/chat_card_icon/file_ppt.png\"},{\"type\":[\".doc\",\".docx\"],\"icon\":\"https://im-emoticon.pinduoduo.com/chat_card_icon/file_word.png\"},{\"type\":[\".xlsx\",\".xls\"],\"icon\":\"https://im-emoticon.pinduoduo.com/chat_card_icon/file_excel.png\"},{\"type\":[\".pdf\"],\"icon\":\"https://im-emoticon.pinduoduo.com/chat_card_icon/file_pdf.png\"}],\"support_send_type\":[\".txt\",\".jpeg\",\".jpg\",\".png\",\".ppt\",\".pptx\",\".pdf\",\".doc\",\".docx\",\".xls\",\".xlsx\",\".psd\",\".ai\",\".cad\",\".max\",\".skp\"],\"unknown\":\"http://im-emoticon.pinduoduo.com/msg_icon/file_unknown_type.png\",\"directory\":\"https://img.pddpic.com/a/chat-lego/file_directory.png\"}"), o.class);
        }
        return this.h;
    }

    private String k(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (!f9705a && str == null) {
                throw new AssertionError();
            }
            int o = com.xunmeng.pinduoduo.aop_defensor.l.o(str, ".");
            if (o != -1) {
                return com.xunmeng.pinduoduo.aop_defensor.i.a(str, o);
            }
        }
        return null;
    }

    public String c(String str, boolean z) {
        List<o.a> list;
        o l = l();
        if (l == null) {
            return com.pushsdk.a.d;
        }
        if (z) {
            return l.e;
        }
        String k = k(str);
        if (TextUtils.isEmpty(k)) {
            return l.d;
        }
        if (!TextUtils.isEmpty(k) && (list = l.f9703a) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                o.a aVar = (o.a) V.next();
                List<String> list2 = aVar.f9704a;
                if (list2 != null) {
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                    while (V2.hasNext()) {
                        if (TextUtils.equals((String) V2.next(), k)) {
                            return aVar.b;
                        }
                    }
                    continue;
                }
            }
        }
        return l.d;
    }

    public boolean d(String str) {
        o l = l();
        if (l == null) {
            return false;
        }
        String k = k(str);
        if (l.b == null || !l.b.contains(k)) {
            return false;
        }
        return f9705a;
    }

    public boolean e(long j) {
        o l = l();
        if (l == null || j <= l.f * 1024 * 1024) {
            return false;
        }
        return f9705a;
    }

    public String f() {
        o l = l();
        if (l == null) {
            return "文件大小超过限制, 不可发送";
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("无法发送大于%dM的文件", Long.valueOf(l.f));
    }

    public boolean g(String str) {
        String k = k(str);
        if (TextUtils.isEmpty(k)) {
            return false;
        }
        if (!f9705a && k == null) {
            throw new AssertionError();
        }
        o l = l();
        if (l != null && l.c != null && com.xunmeng.pinduoduo.aop_defensor.l.u(l.c) > 0) {
            return l.c.contains(k.toLowerCase(Locale.getDefault()));
        }
        return this.j.contains(k.toLowerCase(Locale.getDefault()));
    }
}
