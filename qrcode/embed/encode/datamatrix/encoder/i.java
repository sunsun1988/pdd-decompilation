package com.xunmeng.pinduoduo.qrcode.embed.encode.datamatrix.encoder;

import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.timeline.constant.Consts;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class i {
    private static final int[] b = {5, 7, 10, 11, 12, 14, 18, 20, 24, 28, 36, 42, 48, 56, 62, 68};
    private static final int[][] c = {new int[]{228, 48, 15, 111, 62}, new int[]{23, 68, 144, 134, 240, 92, 254}, new int[]{28, 24, 185, 166, 223, 248, 116, 255, 110, 61}, new int[]{175, 138, 205, 12, 194, 168, 39, 245, 60, 97, 120}, new int[]{41, 153, 158, 91, 61, 42, 142, 213, 97, 178, 100, 242}, new int[]{156, 97, 192, 252, 95, 9, 157, 119, 138, 45, 18, 186, 83, 185}, new int[]{83, 195, 100, 39, 188, 75, 66, 61, 241, 213, 109, 129, 94, 254, 225, 48, 90, 188}, new int[]{15, 195, 244, 9, 233, 71, 168, 2, 188, 160, 153, 145, 253, 79, 108, 82, 27, 174, 186, 172}, new int[]{52, 190, 88, 205, 109, 39, 176, 21, 155, 197, 251, 223, 155, 21, 5, 172, 254, 124, 12, 181, 184, 96, 50, 193}, new int[]{211, 231, 43, 97, 71, 96, 103, 174, 37, 151, 170, 53, 75, 34, 249, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP, 17, 138, 110, 213, 141, 136, 120, 151, 233, 168, 93, 255}, new int[]{245, 127, 242, 218, 130, 250, 162, 181, 102, 120, 84, 179, 220, 251, 80, 182, 229, 18, 2, 4, 68, 33, 101, 137, 95, 119, 115, 44, 175, 184, 59, 25, 225, 98, 81, 112}, new int[]{77, 193, 137, 31, 19, 38, 22, 153, 247, ConversationInfo.CONVERSATION_SUB_TYPE_MALL, 122, 2, 245, 133, 242, 8, 175, 95, 100, 9, 167, ConversationInfo.CONVERSATION_SUB_TYPE_MALL, 214, 111, 57, ActivityBannerInfo.CHANNEL_DOUBLE_FLIP, 21, 1, 253, 57, 54, 101, 248, 202, 69, 50, 150, 177, 226, 5, 9, 5}, new int[]{245, 132, 172, 223, 96, 32, 117, 22, 238, 133, 238, 231, 205, 188, 237, 87, 191, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, 16, 147, 118, 23, 37, 90, 170, 205, 131, 88, 120, 100, 66, 138, 186, 240, 82, 44, 176, 87, 187, 147, 160, 175, 69, 213, 92, 253, 225, 19}, new int[]{175, 9, 223, 238, 12, 17, 220, 208, 100, 29, 175, 170, 230, 192, 215, 235, 150, 159, 36, 223, 38, CommandConfig.VIDEO_DUMP, 132, 54, 228, 146, 218, 234, 117, 203, 29, 232, 144, 238, 22, 150, 201, 117, 62, 207, 164, 13, 137, 245, 127, 67, 247, 28, 155, 43, 203, 107, 233, 53, 143, 46}, new int[]{242, 93, 169, 50, 144, 210, 39, 118, 202, 188, 201, 189, 143, 108, 196, 37, 185, 112, 134, 230, 245, 63, 197, 190, 250, ConversationInfo.CONVERSATION_SUB_TYPE_BRAND, 185, 221, 175, 64, Consts.IPublishPanelSource.LUCKY_WEALTHY_LEGO_SEND_MOMENTS, 71, 161, 44, 147, 6, 27, 218, 51, 63, 87, 10, 40, 130, 188, 17, 163, 31, 176, 170, 4, 107, 232, 7, 94, 166, 224, 124, 86, 47, 11, 204}, new int[]{220, 228, 173, 89, 251, 149, 159, 56, 89, 33, 147, 244, 154, 36, 73, 127, 213, 136, 248, 180, 234, 197, 158, 177, 68, 122, 93, 213, 15, 160, 227, 236, 66, 139, 153, 185, 202, 167, 179, 25, 220, 232, 96, 210, 231, 136, 223, 239, 181, 241, 59, 52, 172, 25, 49, 232, 211, 189, 64, 54, 108, 153, 132, 63, 96, 103, 82, 186}};
    private static final int[] d = new int[TDnsSourceType.kDSourceProxy];
    private static final int[] e = new int[255];

    private static String g(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = 0;
        while (true) {
            int[] iArr = b;
            if (i4 < iArr.length) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4) == i3) {
                    break;
                }
                i4++;
            } else {
                i4 = -1;
                break;
            }
        }
        if (i4 >= 0) {
            int[] iArr2 = c[i4];
            char[] cArr = new char[i3];
            for (int i5 = 0; i5 < i3; i5++) {
                cArr[i5] = 0;
            }
            for (int i6 = i; i6 < i + i2; i6++) {
                int i7 = i3 - 1;
                int f = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i7) ^ charSequence.charAt(i6);
                while (i7 > 0) {
                    if (f != 0 && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i7) != 0) {
                        char f2 = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i7 - 1);
                        int[] iArr3 = e;
                        int[] iArr4 = d;
                        cArr[i7] = (char) (f2 ^ com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr4, f) + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr4, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i7))) % 255));
                    } else {
                        cArr[i7] = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, i7 - 1);
                    }
                    i7--;
                }
                if (f != 0 && com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0) != 0) {
                    int[] iArr5 = e;
                    int[] iArr6 = d;
                    cArr[0] = (char) com.xunmeng.pinduoduo.aop_defensor.l.b(iArr5, (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr6, f) + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr6, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, 0))) % 255);
                } else {
                    cArr[0] = 0;
                }
            }
            char[] cArr2 = new char[i3];
            for (int i8 = 0; i8 < i3; i8++) {
                cArr2[i8] = com.xunmeng.pinduoduo.aop_defensor.l.f(cArr, (i3 - i8) - 1);
            }
            return String.valueOf(cArr2);
        }
        throw new IllegalArgumentException("Illegal number of error correction codewords specified: " + i3);
    }

    static {
        int i = 1;
        for (int i2 = 0; i2 < 255; i2++) {
            e[i2] = i;
            d[i] = i2;
            i *= 2;
            if (i >= 256) {
                i ^= 301;
            }
        }
    }

    public static String a(String str, k kVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.m(str) == kVar.k()) {
            StringBuilder sb = new StringBuilder(kVar.k() + kVar.l());
            sb.append(str);
            int a2 = kVar.a();
            if (a2 == 1) {
                sb.append(f(str, kVar.l()));
            } else {
                sb.setLength(sb.capacity());
                int[] iArr = new int[a2];
                int[] iArr2 = new int[a2];
                int[] iArr3 = new int[a2];
                int i = 0;
                while (i < a2) {
                    int i2 = i + 1;
                    iArr[i] = kVar.b(i2);
                    iArr2[i] = kVar.m(i2);
                    iArr3[i] = 0;
                    if (i > 0) {
                        iArr3[i] = com.xunmeng.pinduoduo.aop_defensor.l.b(iArr3, i - 1) + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i);
                    }
                    i = i2;
                }
                for (int i3 = 0; i3 < a2; i3++) {
                    StringBuilder sb2 = new StringBuilder(com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i3));
                    for (int i4 = i3; i4 < kVar.k(); i4 += a2) {
                        sb2.append(str.charAt(i4));
                    }
                    String f = f(sb2.toString(), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i3));
                    int i5 = i3;
                    int i6 = 0;
                    while (i5 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr2, i3) * a2) {
                        sb.setCharAt(kVar.k() + i5, f.charAt(i6));
                        i5 += a2;
                        i6++;
                    }
                }
            }
            return sb.toString();
        }
        throw new IllegalArgumentException("The number of codewords does not match the selected symbol");
    }

    private static String f(CharSequence charSequence, int i) {
        return g(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence), i);
    }
}
