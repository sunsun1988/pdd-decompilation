package com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a {
    private static final int[] f = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    private static final a[] g = l();
    private final int h;
    private final int[] i;
    private final b[] j;
    private final int k;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static final class b {
        private final int e;
        private final C0802a[] f;

        public int b() {
            int i = 0;
            for (C0802a c0802a : this.f) {
                i += c0802a.a();
            }
            return i;
        }

        public int c() {
            return this.e * b();
        }

        b(int i, C0802a... c0802aArr) {
            this.e = i;
            this.f = c0802aArr;
        }

        public int a() {
            return this.e;
        }

        public C0802a[] d() {
            return this.f;
        }
    }

    public static a e(int i) {
        if (i >= 1 && i <= 40) {
            return g[i - 1];
        }
        throw new IllegalArgumentException();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.qrcode.embed.encode.qrcode.decoder.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static final class C0802a {
        private final int c;
        private final int d;

        C0802a(int i, int i2) {
            this.c = i;
            this.d = i2;
        }

        public int a() {
            return this.c;
        }

        public int b() {
            return this.d;
        }
    }

    private static a[] l() {
        return new a[]{new a(1, new int[0], new b(7, new C0802a(1, 19)), new b(10, new C0802a(1, 16)), new b(13, new C0802a(1, 13)), new b(17, new C0802a(1, 9))), new a(2, new int[]{6, 18}, new b(10, new C0802a(1, 34)), new b(16, new C0802a(1, 28)), new b(22, new C0802a(1, 22)), new b(28, new C0802a(1, 16))), new a(3, new int[]{6, 22}, new b(15, new C0802a(1, 55)), new b(26, new C0802a(1, 44)), new b(18, new C0802a(2, 17)), new b(22, new C0802a(2, 13))), new a(4, new int[]{6, 26}, new b(20, new C0802a(1, 80)), new b(18, new C0802a(2, 32)), new b(26, new C0802a(2, 24)), new b(16, new C0802a(4, 9))), new a(5, new int[]{6, 30}, new b(26, new C0802a(1, 108)), new b(24, new C0802a(2, 43)), new b(18, new C0802a(2, 15), new C0802a(2, 16)), new b(22, new C0802a(2, 11), new C0802a(2, 12))), new a(6, new int[]{6, 34}, new b(18, new C0802a(2, 68)), new b(16, new C0802a(4, 27)), new b(24, new C0802a(4, 19)), new b(28, new C0802a(4, 15))), new a(7, new int[]{6, 22, 38}, new b(20, new C0802a(2, 78)), new b(18, new C0802a(4, 31)), new b(18, new C0802a(2, 14), new C0802a(4, 15)), new b(26, new C0802a(4, 13), new C0802a(1, 14))), new a(8, new int[]{6, 24, 42}, new b(24, new C0802a(2, 97)), new b(22, new C0802a(2, 38), new C0802a(2, 39)), new b(22, new C0802a(4, 18), new C0802a(2, 19)), new b(26, new C0802a(4, 14), new C0802a(2, 15))), new a(9, new int[]{6, 26, 46}, new b(30, new C0802a(2, 116)), new b(22, new C0802a(3, 36), new C0802a(2, 37)), new b(20, new C0802a(4, 16), new C0802a(4, 17)), new b(24, new C0802a(4, 12), new C0802a(4, 13))), new a(10, new int[]{6, 28, 50}, new b(18, new C0802a(2, 68), new C0802a(2, 69)), new b(26, new C0802a(4, 43), new C0802a(1, 44)), new b(24, new C0802a(6, 19), new C0802a(2, 20)), new b(28, new C0802a(6, 15), new C0802a(2, 16))), new a(11, new int[]{6, 30, 54}, new b(20, new C0802a(4, 81)), new b(30, new C0802a(1, 50), new C0802a(4, 51)), new b(28, new C0802a(4, 22), new C0802a(4, 23)), new b(24, new C0802a(3, 12), new C0802a(8, 13))), new a(12, new int[]{6, 32, 58}, new b(24, new C0802a(2, 92), new C0802a(2, 93)), new b(22, new C0802a(6, 36), new C0802a(2, 37)), new b(26, new C0802a(4, 20), new C0802a(6, 21)), new b(28, new C0802a(7, 14), new C0802a(4, 15))), new a(13, new int[]{6, 34, 62}, new b(26, new C0802a(4, 107)), new b(22, new C0802a(8, 37), new C0802a(1, 38)), new b(24, new C0802a(8, 20), new C0802a(4, 21)), new b(22, new C0802a(12, 11), new C0802a(4, 12))), new a(14, new int[]{6, 26, 46, 66}, new b(30, new C0802a(3, 115), new C0802a(1, 116)), new b(24, new C0802a(4, 40), new C0802a(5, 41)), new b(20, new C0802a(11, 16), new C0802a(5, 17)), new b(24, new C0802a(11, 12), new C0802a(5, 13))), new a(15, new int[]{6, 26, 48, 70}, new b(22, new C0802a(5, 87), new C0802a(1, 88)), new b(24, new C0802a(5, 41), new C0802a(5, 42)), new b(30, new C0802a(5, 24), new C0802a(7, 25)), new b(24, new C0802a(11, 12), new C0802a(7, 13))), new a(16, new int[]{6, 26, 50, 74}, new b(24, new C0802a(5, 98), new C0802a(1, 99)), new b(28, new C0802a(7, 45), new C0802a(3, 46)), new b(24, new C0802a(15, 19), new C0802a(2, 20)), new b(30, new C0802a(3, 15), new C0802a(13, 16))), new a(17, new int[]{6, 30, 54, 78}, new b(28, new C0802a(1, 107), new C0802a(5, 108)), new b(28, new C0802a(10, 46), new C0802a(1, 47)), new b(28, new C0802a(1, 22), new C0802a(15, 23)), new b(28, new C0802a(2, 14), new C0802a(17, 15))), new a(18, new int[]{6, 30, 56, 82}, new b(30, new C0802a(5, 120), new C0802a(1, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP)), new b(26, new C0802a(9, 43), new C0802a(4, 44)), new b(28, new C0802a(17, 22), new C0802a(1, 23)), new b(28, new C0802a(2, 14), new C0802a(19, 15))), new a(19, new int[]{6, 30, 58, 86}, new b(28, new C0802a(3, 113), new C0802a(4, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS)), new b(26, new C0802a(3, 44), new C0802a(11, 45)), new b(26, new C0802a(17, 21), new C0802a(4, 22)), new b(26, new C0802a(9, 13), new C0802a(16, 14))), new a(20, new int[]{6, 34, 62, 90}, new b(28, new C0802a(3, 107), new C0802a(5, 108)), new b(26, new C0802a(3, 41), new C0802a(13, 42)), new b(30, new C0802a(15, 24), new C0802a(5, 25)), new b(28, new C0802a(15, 15), new C0802a(10, 16))), new a(21, new int[]{6, 28, 50, 72, 94}, new b(28, new C0802a(4, 116), new C0802a(4, 117)), new b(26, new C0802a(17, 42)), new b(28, new C0802a(17, 22), new C0802a(6, 23)), new b(30, new C0802a(19, 16), new C0802a(6, 17))), new a(22, new int[]{6, 26, 50, 74, 98}, new b(28, new C0802a(2, 111), new C0802a(7, 112)), new b(28, new C0802a(17, 46)), new b(30, new C0802a(7, 24), new C0802a(16, 25)), new b(24, new C0802a(34, 13))), new a(23, new int[]{6, 30, 54, 78, 102}, new b(30, new C0802a(4, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP), new C0802a(5, 122)), new b(28, new C0802a(4, 47), new C0802a(14, 48)), new b(30, new C0802a(11, 24), new C0802a(14, 25)), new b(30, new C0802a(16, 15), new C0802a(14, 16))), new a(24, new int[]{6, 28, 54, 80, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND}, new b(30, new C0802a(6, 117), new C0802a(4, 118)), new b(28, new C0802a(6, 45), new C0802a(14, 46)), new b(30, new C0802a(11, 24), new C0802a(16, 25)), new b(30, new C0802a(30, 16), new C0802a(2, 17))), new a(25, new int[]{6, 32, 58, 84, 110}, new b(26, new C0802a(8, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND), new C0802a(4, 107)), new b(28, new C0802a(8, 47), new C0802a(13, 48)), new b(30, new C0802a(7, 24), new C0802a(22, 25)), new b(30, new C0802a(22, 15), new C0802a(13, 16))), new a(26, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS}, new b(28, new C0802a(10, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS), new C0802a(2, 115)), new b(28, new C0802a(19, 46), new C0802a(4, 47)), new b(28, new C0802a(28, 22), new C0802a(6, 23)), new b(30, new C0802a(33, 16), new C0802a(4, 17))), new a(27, new int[]{6, 34, 62, 90, 118}, new b(30, new C0802a(8, 122), new C0802a(4, 123)), new b(28, new C0802a(22, 45), new C0802a(3, 46)), new b(30, new C0802a(8, 23), new C0802a(26, 24)), new b(30, new C0802a(12, 15), new C0802a(28, 16))), new a(28, new int[]{6, 26, 50, 74, 98, 122}, new b(30, new C0802a(3, 117), new C0802a(10, 118)), new b(28, new C0802a(3, 45), new C0802a(23, 46)), new b(30, new C0802a(4, 24), new C0802a(31, 25)), new b(30, new C0802a(11, 15), new C0802a(31, 16))), new a(29, new int[]{6, 30, 54, 78, 102, ErrorCode.EVENT_DATA_ENCODED}, new b(30, new C0802a(7, 116), new C0802a(7, 117)), new b(28, new C0802a(21, 45), new C0802a(7, 46)), new b(30, new C0802a(1, 23), new C0802a(37, 24)), new b(30, new C0802a(19, 15), new C0802a(26, 16))), new a(30, new int[]{6, 26, 52, 78, ErrorCode.EVENT_TRANSFER_ERROR, 130}, new b(30, new C0802a(5, 115), new C0802a(10, 116)), new b(28, new C0802a(19, 47), new C0802a(10, 48)), new b(30, new C0802a(15, 24), new C0802a(25, 25)), new b(30, new C0802a(23, 15), new C0802a(25, 16))), new a(31, new int[]{6, 30, 56, 82, 108, 134}, new b(30, new C0802a(13, 115), new C0802a(3, 116)), new b(28, new C0802a(2, 46), new C0802a(29, 47)), new b(30, new C0802a(42, 24), new C0802a(1, 25)), new b(30, new C0802a(23, 15), new C0802a(28, 16))), new a(32, new int[]{6, 34, 60, 86, 112, 138}, new b(30, new C0802a(17, 115)), new b(28, new C0802a(10, 46), new C0802a(23, 47)), new b(30, new C0802a(10, 24), new C0802a(35, 25)), new b(30, new C0802a(19, 15), new C0802a(35, 16))), new a(33, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 142}, new b(30, new C0802a(17, 115), new C0802a(1, 116)), new b(28, new C0802a(14, 46), new C0802a(21, 47)), new b(30, new C0802a(29, 24), new C0802a(19, 25)), new b(30, new C0802a(11, 15), new C0802a(46, 16))), new a(34, new int[]{6, 34, 62, 90, 118, 146}, new b(30, new C0802a(13, 115), new C0802a(6, 116)), new b(28, new C0802a(14, 46), new C0802a(23, 47)), new b(30, new C0802a(44, 24), new C0802a(7, 25)), new b(30, new C0802a(59, 16), new C0802a(1, 17))), new a(35, new int[]{6, 30, 54, 78, 102, ErrorCode.EVENT_DATA_ENCODED, 150}, new b(30, new C0802a(12, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP), new C0802a(7, 122)), new b(28, new C0802a(12, 47), new C0802a(26, 48)), new b(30, new C0802a(39, 24), new C0802a(14, 25)), new b(30, new C0802a(22, 15), new C0802a(41, 16))), new a(36, new int[]{6, 24, 50, 76, 102, TDnsSourceType.kDSourceSession, 154}, new b(30, new C0802a(6, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP), new C0802a(14, 122)), new b(28, new C0802a(6, 47), new C0802a(34, 48)), new b(30, new C0802a(46, 24), new C0802a(10, 25)), new b(30, new C0802a(2, 15), new C0802a(64, 16))), new a(37, new int[]{6, 28, 54, 80, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, 132, 158}, new b(30, new C0802a(17, 122), new C0802a(4, 123)), new b(28, new C0802a(29, 46), new C0802a(14, 47)), new b(30, new C0802a(49, 24), new C0802a(10, 25)), new b(30, new C0802a(24, 15), new C0802a(46, 16))), new a(38, new int[]{6, 32, 58, 84, 110, 136, 162}, new b(30, new C0802a(4, 122), new C0802a(18, 123)), new b(28, new C0802a(13, 46), new C0802a(32, 47)), new b(30, new C0802a(48, 24), new C0802a(14, 25)), new b(30, new C0802a(42, 15), new C0802a(32, 16))), new a(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new b(30, new C0802a(20, 117), new C0802a(4, 118)), new b(28, new C0802a(40, 47), new C0802a(7, 48)), new b(30, new C0802a(43, 24), new C0802a(22, 25)), new b(30, new C0802a(10, 15), new C0802a(67, 16))), new a(40, new int[]{6, 30, 58, 86, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 142, 170}, new b(30, new C0802a(19, 118), new C0802a(6, 119)), new b(28, new C0802a(18, 47), new C0802a(31, 48)), new b(30, new C0802a(34, 24), new C0802a(34, 25)), new b(30, new C0802a(20, 15), new C0802a(61, 16)))};
    }

    public int c() {
        return (this.h * 4) + 17;
    }

    public b d(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.j[errorCorrectionLevel.ordinal()];
    }

    public String toString() {
        return String.valueOf(this.h);
    }

    private a(int i, int[] iArr, b... bVarArr) {
        C0802a[] d;
        this.h = i;
        this.i = iArr;
        this.j = bVarArr;
        int a2 = bVarArr[0].a();
        int i2 = 0;
        for (C0802a c0802a : bVarArr[0].d()) {
            i2 += c0802a.a() * (c0802a.b() + a2);
        }
        this.k = i2;
    }

    public int a() {
        return this.h;
    }

    public int b() {
        return this.k;
    }
}
