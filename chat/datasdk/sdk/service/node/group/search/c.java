package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.group.search;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.favbase.n.w;
import com.xunmeng.pinduoduo.pddplaycontrol.data.LivePlayUrlEntity;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static List<String> f = Arrays.asList("a", "ai", "an", "ang", "ao", "b", "ba", "bai", "ban", "bang", "bao", "bei", "ben", "beng", "bi", "bian", "bie", "bin", "bing", "bo", "bu", "c", "ca", "cai", "can", "cang", "cao", "ce", "cen", "ceng", "ch", "cha", "chai", "chan", "chang", "chao", "che", "chen", "cheng", "chi", "cho", "chon", "chong", "chou", "chu", "chuai", "chuan", "chuang", "chui", "chun", "chuo", "ci", "co", "con", "cong", "cou", "cu", "cuan", "cui", "cun", "cuo", "d", "da", "dai", "dan", "dang", "dao", "de", "dei", "den", "deng", "di", "dia", "dian", "diao", "die", "ding", "diu", "do", "don", "dong", "dou", "du", "duan", "dui", "dun", "duo", "e", "ei", "en", "eng", "er", com.xunmeng.pinduoduo.app_album.album.adapter.f.j, "fa", "fan", "fang", "fei", "fen", "feng", "fo", "fou", "fu", com.xunmeng.pdd_av_foundation.pddlivescene.view.manager.g.f5242a, "ga", "gai", "gan", "gang", "gao", "ge", "gei", "gen", "geng", "go", "gon", "gong", "gou", "gu", "gua", "guai", "guan", "guang", "gui", "gun", "guo", com.xunmeng.pdd_av_foundation.pddlivescene.view.manager.h.f5246a, "ha", "hai", "han", "hang", "hao", "he", "hei", "hen", "heng", "ho", "hon", "hong", "hou", "hu", "hua", "huai", "huan", "huang", "hui", "hun", "huo", "j", "ji", "jia", "jian", "jiang", "jiao", "jie", "jin", "jing", "jio", "jion", "jiong", "jiu", "ju", "juan", "jue", "jun", com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.k.f4219a, "ka", "kai", "kan", "kang", "kao", "ke", "kei", "ken", "keng", "ko", "kon", "kong", "kou", "ku", "kua", "kuai", "kuan", "kuang", "kui", "kun", "kuo", "l", "la", "lai", "lan", "lang", "lao", "le", "lei", "leng", "li", "lia", "lian", "liang", "liao", "lie", "lin", "ling", "liu", "lo", "lon", "long", "lou", "lu", "luan", "lue", "lun", "luo", "lü", "m", "ma", "mai", "man", "mang", "mao", "me", "mei", "men", "meng", "mi", "mian", "miao", "mie", "min", "ming", "miu", "mo", "mou", "mu", "n", "na", "nai", "nan", "nang", "nao", "ne", "nei", "nen", "neng", "ni", "nian", "niang", "niao", "nie", "nin", "ning", "niu", "no", "non", "nong", "nou", "nu", "nuan", "nue", "nun", "nuo", "nv", "o", "ou", "p", "pa", "pai", "pan", "pang", "pao", "pei", "pen", "peng", "pi", "pian", "piao", "pie", "pin", "ping", "po", "pu", "q", "qi", "qia", "qian", "qiang", "qiao", "qie", "qin", "qing", "qio", "qion", "qiong", "qiu", "qu", "quan", "que", "qun", "r", "ran", "rang", "rao", "re", "ren", "reng", "ri", "ro", "ron", "rong", "rou", "ru", "ruan", "rui", "run", "ruo", "s", "sa", "sai", "san", "sang", "sao", "se", "sen", "seng", "sh", "sha", "shai", "shan", "shang", "shao", "she", "shei", "shen", "sheng", "shi", "shou", "shu", "shua", "shuai", "shuan", "shuang", "shui", "shun", "shuo", "si", "so", "son", "song", "sou", "su", "suan", "sui", "sun", "suo", "t", "ta", "tai", "tan", "tang", "tao", "te", "teng", "ti", "tian", "tiao", "tie", "ting", "to", "ton", "tong", "tou", "tu", "tuan", "tui", "tun", "tuo", w.f15212a, "wa", "wai", "wan", "wang", "wei", "wen", "weng", "wo", "wu", LivePlayUrlEntity.PLUS_SIGN, "xi", "xia", "xian", "xiang", "xiao", "xie", "xin", "xing", "xio", "xion", "xiong", "xiu", "xu", "xuan", "xue", "xun", "y", "ya", "yan", "yang", "yao", "ye", "yi", "yin", "ying", "yo", "yon", "yong", "you", "yu", "yuan", "yue", "yun", "z", "za", "zai", "zan", "zang", "zao", "ze", "zei", "zen", "zeng", "zh", "zha", "zhai", "zhan", "zhang", "zhao", "zhe", "zhei", "zhen", "zheng", "zhi", "zho", "zhon", "zhong", "zhou", "zhu", "zhua", "zhuai", "zhuan", "zhuang", "zhui", "zhun", "zhuo", "zi", "zo", "zon", "zong", "zou", "zu", "zuan", "zui", "zun", "zuo");
    private static Set<String> g = new HashSet(f);

    public static boolean e(char c) {
        if (c != 0 && c != '\t' && c != '\n' && c != '\r' && ((c < ' ' || c > 55295) && (c < 57344 || c > 65533))) {
            return false;
        }
        return true;
    }

    public static boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return g.contains(str);
    }

    public static boolean b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str); i++) {
            if (!Character.isLetter(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static List<List<String>> c(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return d(str, new HashMap());
    }

    public static List<List<String>> d(String str, Map<String, List<List<String>>> map) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        if (map.containsKey(str)) {
            return (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(f);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (str.startsWith(str2)) {
                String a2 = com.xunmeng.pinduoduo.aop_defensor.i.a(str, com.xunmeng.pinduoduo.aop_defensor.l.m(str2));
                List<List<String>> d = d(a2, map);
                if (!TextUtils.isEmpty(a2) && !map.containsKey(a2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, a2, d);
                }
                if (TextUtils.isEmpty(a2) || com.xunmeng.pinduoduo.aop_defensor.l.u(d) != 0) {
                    if (TextUtils.isEmpty(a2) && com.xunmeng.pinduoduo.aop_defensor.l.u(d) == 0) {
                        arrayList.add(Collections.singletonList(str2));
                    } else {
                        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(d); i++) {
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(str2);
                            arrayList2.addAll((Collection) com.xunmeng.pinduoduo.aop_defensor.l.y(d, i));
                            arrayList.add(arrayList2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }
}
