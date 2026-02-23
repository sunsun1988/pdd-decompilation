package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.e$$ExternalSynthetic0;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bv {
    private static final int[] h = {1601, 1637, 1833, 2078, 2274, 2302, 2433, 2594, 2787, 3106, 3212, 3472, 3635, 3722, 3730, 3858, 4027, 4086, 4390, 4558, 4684, 4925, 5249, 5600};
    private static final char[] i = {'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'w', 'x', 'y', 'z'};
    private static final Pattern j = Pattern.compile("[一-龥]");

    public static int d(FriendInfo friendInfo, FriendInfo friendInfo2) {
        if (friendInfo2 == null) {
            return 1;
        }
        if (friendInfo == null) {
            return -1;
        }
        String pinyin = friendInfo.getPinyin();
        String pinyin2 = friendInfo2.getPinyin();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(pinyin, pinyin2)) {
            return e$$ExternalSynthetic0.m0(friendInfo.getSort_order(), friendInfo2.getSort_order());
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(pinyin, "#")) {
            return 1;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(pinyin2, "#")) {
            return -1;
        }
        return pinyin.compareTo(pinyin2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
        if (r4 <= 'Z') goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String e(byte[] r4) {
        /*
            r0 = 0
            r1 = 0
        L2:
            int r2 = r4.length
            if (r1 >= r2) goto Lf
            r2 = r4[r1]
            int r2 = r2 + (-160)
            byte r2 = (byte) r2
            r4[r1] = r2
            int r1 = r1 + 1
            goto L2
        Lf:
            r1 = r4[r0]
            int r1 = r1 * 100
            r2 = 1
            r3 = r4[r2]
            int r1 = r1 + r3
            r3 = 1600(0x640, float:2.242E-42)
            if (r1 <= r3) goto L3d
            r3 = 5590(0x15d6, float:7.833E-42)
            if (r1 >= r3) goto L3d
        L1f:
            r4 = 23
            if (r0 >= r4) goto L62
            int[] r4 = com.xunmeng.pinduoduo.social.common.util.bv.h
            int r2 = com.xunmeng.pinduoduo.aop_defensor.l.b(r4, r0)
            if (r1 < r2) goto L3a
            int r2 = r0 + 1
            int r4 = com.xunmeng.pinduoduo.aop_defensor.l.b(r4, r2)
            if (r1 >= r4) goto L3a
            char[] r4 = com.xunmeng.pinduoduo.social.common.util.bv.i
            char r4 = com.xunmeng.pinduoduo.aop_defensor.l.f(r4, r0)
            goto L64
        L3a:
            int r0 = r0 + 1
            goto L1f
        L3d:
            r1 = r4[r0]
            int r1 = r1 + (-56)
            int r1 = r1 * 94
            r4 = r4[r2]
            int r1 = r1 + r4
            int r1 = r1 - r2
            if (r1 < 0) goto L62
            r4 = 3007(0xbbf, float:4.214E-42)
            if (r1 > r4) goto L62
            int r4 = r1 + 1
            java.lang.String r2 = "CJWGNSPGCGNE[Y[BTYYZDXYKYGT[JNNJQMBSGZSCYJSYY[PGKBZGY[YWJKGKLJYWKPJQHY[W[DZLSGMRYPYWWCCKZNKYYGTTNJJNYKKZYTCJNMCYLQLYPYQFQRPZSLWBTGKJFYXJWZLTBNCXJJJJTXDTTSQZYCDXXHGCK[PHFFSS[YBGXLPPBYLL[HLXS[ZM[JHSOJNGHDZQYKLGJHSGQZHXQGKEZZWYSCSCJXYEYXADZPMDSSMZJZQJYZC[J[WQJBYZPXGZNZCPWHKXHQKMWFBPBYDTJZZKQHYLYGXFPTYJYYZPSZLFCHMQSHGMXXSXJ[[DCSBBQBEFSJYHXWGZKPYLQBGLDLCCTNMAYDDKSSNGYCSGXLYZAYBNPTSDKDYLHGYMYLCXPY[JNDQJWXQXFYYFJLEJPZRXCCQWQQSBNKYMGPLBMJRQCFLNYMYQMSQYRBCJTHZTQFRXQHXMJJCJLXQGJMSHZKBSWYEMYLTXFSYDSWLYCJQXSJNQBSCTYHBFTDCYZDJWYGHQFRXWCKQKXEBPTLPXJZSRMEBWHJLBJSLYYSMDXLCLQKXLHXJRZJMFQHXHWYWSBHTRXXGLHQHFNM[YKLDYXZPYLGG[MTCFPAJJZYLJTYANJGBJPLQGDZYQYAXBKYSECJSZNSLYZHSXLZCGHPXZHZNYTDSBCJKDLZAYFMYDLEBBGQYZKXGLDNDNYSKJSHDLYXBCGHXYPKDJMMZNGMMCLGWZSZXZJFZNMLZZTHCSYDBDLLSCDDNLKJYKJSYCJLKWHQASDKNHCSGANHDAASHTCPLCPQYBSDMPJLPZJOQLCDHJJYSPRCHN[NNLHLYYQYHWZPTCZGWWMZFFJQQQQYXACLBHKDJXDGMMYDJXZLLSYGXGKJRYWZWYCLZMSSJZLDBYD[FCXYHLXCHYZJQ[[QAGMNYXPFRKSSBJLYXYSYGLNSCMHZWWMNZJJLXXHCHSY[[TTXRYCYXBYHCSMXJSZNPWGPXXTAYBGAJCXLY[DCCWZOCWKCCSBNHCPDYZNFCYYTYCKXKYBSQKKYTQQXFCWCHCYKELZQBSQYJQCCLMTHSYWHMKTLKJLYCXWHEQQHTQH[PQ[QSCFYMNDMGBWHWLGSLLYSDLMLXPTHMJHWLJZYHZJXHTXJLHXRSWLWZJCBXMHZQXSDZPMGFCSGLSXYMJSHXPJXWMYQKSMYPLRTHBXFTPMHYXLCHLHLZYLXGSSSSTCLSLDCLRPBHZHXYYFHB[GDMYCNQQWLQHJJ[YWJZYEJJDHPBLQXTQKWHLCHQXAGTLXLJXMSL[HTZKZJECXJCJNMFBY[SFYWYBJZGNYSDZSQYRSLJPCLPWXSDWEJBJCBCNAYTWGMPAPCLYQPCLZXSBNMSGGFNZJJBZSFZYNDXHPLQKZCZWALSBCCJX[YZGWKYPSGXFZFCDKHJGXDLQFSGDSLQWZKXTMHSBGZMJZRGLYJBPMLMSXLZJQQHZYJCZYDJWBMYKLDDPMJEGXYHYLXHLQYQHKYCWCJMYYXNATJHYCCXZPCQLBZWWYTWBQCMLPMYRJCCCXFPZNZZLJPLXXYZTZLGDLDCKLYRZZGQTGJHHGJLJAXFGFJZSLCFDQZLCLGJDJCSNZLLJPJQDCCLCJXMYZFTSXGCGSBRZXJQQCTZHGYQTJQQLZXJYLYLBCYAMCSTYLPDJBYREGKLZYZHLYSZQLZNWCZCLLWJQJJJKDGJZOLBBZPPGLGHTGZXYGHZMYCNQSYCYHBHGXKAMTXYXNBSKYZZGJZLQJDFCJXDYGJQJJPMGWGJJJPKQSBGBMMCJSSCLPQPDXCDYYKY[CJDDYYGYWRHJRTGZNYQLDKLJSZZGZQZJGDYKSHPZMTLCPWNJAFYZDJCNMWESCYGLBTZCGMSSLLYXQSXSBSJSBBSGGHFJLYPMZJNLYYWDQSHZXTYYWHMZYHYWDBXBTLMSYYYFSXJC[DXXLHJHF[SXZQHFZMZCZTQCXZXRTTDJHNNYZQQMNQDMMG[YDXMJGDHCDYZBFFALLZTDLTFXMXQZDNGWQDBDCZJDXBZGSQQDDJCMBKZFFXMKDMDSYYSZCMLJDSYNSBRSKMKMPCKLGDBQTFZSWTFGGLYPLLJZHGJ[GYPZLTCSMCNBTJBQFKTHBYZGKPBBYMTDSSXTBNPDKLEYCJNYDDYKZDDHQHSDZSCTARLLTKZLGECLLKJLQJAQNBDKKGHPJTZQKSECSHALQFMMGJNLYJBBTMLYZXDCJPLDLPCQDHZYCBZSCZBZMSLJFLKRZJSNFRGJHXPDHYJYBZGDLQCSEZGXLBLGYXTWMABCHECMWYJYZLLJJYHLG[DJLSLYGKDZPZXJYYZLWCXSZFGWYYDLYHCLJSCMBJHBLYZLYCBLYDPDQYSXQZBYTDKYXJY[CNRJMPDJGKLCLJBCTBJDDBBLBLCZQRPPXJCJLZCSHLTOLJNMDDDLNGKAQHQHJGYKHEZNMSHRP[QQJCHGMFPRXHJGDYCHGHLYRZQLCYQJNZSQTKQJYMSZSWLCFQQQXYFGGYPTQWLMCRNFKKFSYYLQBMQAMMMYXCTPSHCPTXXZZSMPHPSHMCLMLDQFYQXSZYYDYJZZHQPDSZGLSTJBCKBXYQZJSGPSXQZQZRQTBDKYXZKHHGFLBCSMDLDGDZDBLZYYCXNNCSYBZBFGLZZXSWMSCCMQNJQSBDQSJTXXMBLTXZCLZSHZCXRQJGJYLXZFJPHYMZQQYDFQJJLZZNZJCDGZYGCTXMZYSCTLKPHTXHTLBJXJLXSCDQXCBBTJFQZFSLTJBTKQBXXJJLJCHCZDBZJDCZJDCPRNPQCJPFCZLCLZXZDMXMPHJSGZGSZZQLYLWTJPFSYASMCJBTZKYCWMYTCSJJLJCQLWZMALBXYFBPNLSFHTGJWEJJXXGLLJSTGSHJQLZFKCGNNNSZFDEQFHBSAQTGYLBXMMYGSZLDYDQMJJRGBJTKGDHGKBLQKBDMBYLXWCXYTTYBKMRTJZXQJBHLMHMJJZMQASLDCYXYQDLQCAFYWYXQHZ"
            java.lang.String r4 = com.xunmeng.pinduoduo.aop_defensor.i.b(r2, r1, r4)
            char r4 = r4.charAt(r0)
            r0 = 65
            if (r4 < r0) goto L62
            r0 = 90
            if (r4 > r0) goto L62
            goto L64
        L62:
            r4 = 35
        L64:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r4 = ""
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.social.common.util.bv.e(byte[]):java.lang.String");
    }

    public static boolean b(char c) {
        if ((c <= 'z' && c >= 'a') || (c <= 'Z' && c >= 'A')) {
            return true;
        }
        return false;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "#";
        }
        char charAt = str.charAt(0);
        if (b(charAt)) {
            return charAt + com.pushsdk.a.d;
        }
        try {
            byte[] bytes = String.valueOf(charAt).getBytes("GBK");
            if ((bytes[0] < 128 && bytes[0] > 0) || bytes.length <= 1) {
                return "#";
            }
            return e(bytes);
        } catch (UnsupportedEncodingException unused) {
            return "#";
        }
    }

    public static int c(String str, String str2) {
        String upperCase = a(str).toUpperCase();
        String upperCase2 = a(str2).toUpperCase();
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(upperCase, upperCase2)) {
            return 0;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(upperCase, "#")) {
            return 1;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(upperCase2, "#")) {
            return -1;
        }
        return upperCase.compareTo(upperCase2);
    }

    public static boolean f(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return j.matcher(str).find();
    }

    public static boolean g(char c) {
        return String.valueOf(c).matches("[一-龥]");
    }
}
