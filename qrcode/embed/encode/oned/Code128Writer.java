package com.xunmeng.pinduoduo.qrcode.embed.encode.oned;

import com.xunmeng.pinduoduo.event.error.ErrorCode;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedBarcodeFormat;
import com.xunmeng.pinduoduo.qrcode.embed.encode.EmbedEncodeHintType;
import com.xunmeng.pinduoduo.qrcode.embed.encode.WriterException;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class Code128Writer extends n {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public enum CType {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n, com.xunmeng.pinduoduo.qrcode.embed.encode.e
    public com.xunmeng.pinduoduo.qrcode.embed.encode.common.b a(String str, EmbedBarcodeFormat embedBarcodeFormat, int i, int i2, Map<EmbedEncodeHintType, ?> map) throws WriterException {
        if (embedBarcodeFormat == EmbedBarcodeFormat.CODE_128) {
            return super.a(str, embedBarcodeFormat, i, i2, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + embedBarcodeFormat);
    }

    private static CType c(CharSequence charSequence, int i) {
        int t = com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence);
        if (i >= t) {
            return CType.UNCODABLE;
        }
        char charAt = charSequence.charAt(i);
        if (charAt == 241) {
            return CType.FNC_1;
        }
        if (charAt >= '0' && charAt <= '9') {
            int i2 = i + 1;
            if (i2 >= t) {
                return CType.ONE_DIGIT;
            }
            char charAt2 = charSequence.charAt(i2);
            if (charAt2 >= '0' && charAt2 <= '9') {
                return CType.TWO_DIGITS;
            }
            return CType.ONE_DIGIT;
        }
        return CType.UNCODABLE;
    }

    private static int f(CharSequence charSequence, int i, int i2) {
        CType c;
        CType c2 = c(charSequence, i);
        if (c2 != CType.UNCODABLE && c2 != CType.ONE_DIGIT) {
            if (i2 == 99) {
                return i2;
            }
            if (i2 == 100) {
                if (c2 == CType.FNC_1) {
                    return i2;
                }
                CType c3 = c(charSequence, i + 2);
                if (c3 != CType.UNCODABLE && c3 != CType.ONE_DIGIT) {
                    if (c3 == CType.FNC_1) {
                        if (c(charSequence, i + 3) != CType.TWO_DIGITS) {
                            return 100;
                        }
                        return 99;
                    }
                    int i3 = i + 4;
                    while (true) {
                        c = c(charSequence, i3);
                        if (c != CType.TWO_DIGITS) {
                            break;
                        }
                        i3 += 2;
                    }
                    if (c == CType.ONE_DIGIT) {
                        return 100;
                    }
                    return 99;
                }
                return i2;
            }
            if (c2 == CType.FNC_1) {
                c2 = c(charSequence, i + 1);
            }
            if (c2 == CType.TWO_DIGITS) {
                return 99;
            }
        }
        return 100;
    }

    @Override // com.xunmeng.pinduoduo.qrcode.embed.encode.oned.n
    public boolean[] b(String str) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str);
        if (m >= 1 && m <= 80) {
            int i = 0;
            for (int i2 = 0; i2 < m; i2++) {
                char charAt = str.charAt(i2);
                if (charAt < ' ' || charAt > '~') {
                    switch (charAt) {
                        case 241:
                        case 242:
                        case 243:
                        case 244:
                            break;
                        default:
                            throw new IllegalArgumentException("Bad character in input: " + charAt);
                    }
                }
            }
            ArrayList<int[]> arrayList = new ArrayList();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 1;
            while (i3 < m) {
                int f = f(str, i3, i5);
                int i7 = 100;
                if (f == i5) {
                    switch (str.charAt(i3)) {
                        case 241:
                            i7 = 102;
                            break;
                        case 242:
                            i7 = 97;
                            break;
                        case 243:
                            i7 = 96;
                            break;
                        case 244:
                            break;
                        default:
                            if (i5 != 100) {
                                i7 = com.xunmeng.pinduoduo.aop_defensor.h.c(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i3, i3 + 2));
                                i3++;
                                break;
                            } else {
                                i7 = str.charAt(i3) - ' ';
                                break;
                            }
                    }
                    i3++;
                } else {
                    if (i5 == 0) {
                        if (f == 100) {
                            i7 = ErrorCode.EVENT_TRANSFER_ERROR;
                        } else {
                            i7 = ConversationInfo.CONVERSATION_SUB_TYPE_MALL;
                        }
                    } else {
                        i7 = f;
                    }
                    i5 = f;
                }
                arrayList.add(c.f19679a[i7]);
                i4 += i7 * i6;
                if (i3 != 0) {
                    i6++;
                }
            }
            arrayList.add(c.f19679a[i4 % 103]);
            arrayList.add(c.f19679a[106]);
            int i8 = 0;
            for (int[] iArr : arrayList) {
                int length = iArr.length;
                for (int i9 = 0; i9 < length; i9++) {
                    i8 += com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i9);
                }
            }
            boolean[] zArr = new boolean[i8];
            for (int[] iArr2 : arrayList) {
                i += d(zArr, i, iArr2, true);
            }
            return zArr;
        }
        throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + m);
    }
}
