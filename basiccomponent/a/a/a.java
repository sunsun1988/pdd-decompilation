package com.xunmeng.pinduoduo.basiccomponent.a.a;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.f;
import com.google.protobuf.h;
import com.google.protobuf.l;
import com.google.protobuf.q;
import com.google.protobuf.u;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0495a extends GeneratedMessageLite<C0495a, C0497a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.b {
        public static final C0495a H;
        private static volatile u<C0495a> al;
        private int ab;
        private int ac;
        private int ad;
        private long af;
        private int ak;
        private MapFieldLite<String, String> ag = MapFieldLite.emptyMapField();
        private MapFieldLite<String, String> ah = MapFieldLite.emptyMapField();
        private MapFieldLite<String, c> ai = MapFieldLite.emptyMapField();
        private MapFieldLite<String, b> aj = MapFieldLite.emptyMapField();
        private String ae = com.pushsdk.a.d;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0497a extends GeneratedMessageLite.a<C0495a, C0497a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.b {
            private C0497a() {
                super(C0495a.H);
            }

            public C0497a A(int i) {
                p();
                ((C0495a) this.m).M(i);
                return this;
            }

            public C0497a B(String str) {
                p();
                ((C0495a) this.m).O(str);
                return this;
            }

            public C0497a C(long j) {
                p();
                ((C0495a) this.m).Q(j);
                return this;
            }

            public C0497a D(String str, String str2) {
                str.getClass();
                str2.getClass();
                p();
                l.I(((C0495a) this.m).R(), str, str2);
                return this;
            }

            public C0497a E(Map<String, String> map) {
                p();
                ((C0495a) this.m).R().putAll(map);
                return this;
            }

            public C0497a F(Map<String, String> map) {
                p();
                ((C0495a) this.m).T().putAll(map);
                return this;
            }

            public C0497a H(Map<String, c> map) {
                p();
                ((C0495a) this.m).V().putAll(map);
                return this;
            }

            public C0497a I(Map<String, b> map) {
                p();
                ((C0495a) this.m).W().putAll(map);
                return this;
            }

            public C0497a J(int i) {
                p();
                ((C0495a) this.m).X(i);
                return this;
            }

            public C0497a z(int i) {
                p();
                ((C0495a) this.m).K(i);
                return this;
            }

            /* synthetic */ C0497a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a$b */
        /* loaded from: classes3.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8807a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a$c */
        /* loaded from: classes3.dex */
        private static final class c {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, b> f8808a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.MESSAGE, b.H);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a$d */
        /* loaded from: classes3.dex */
        private static final class d {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, c> f8809a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.MESSAGE, c.H);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$a$e */
        /* loaded from: classes3.dex */
        private static final class e {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8810a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        static {
            C0495a c0495a = new C0495a();
            H = c0495a;
            c0495a.m();
        }

        public static C0495a Y(byte[] bArr) throws InvalidProtocolBufferException {
            return (C0495a) GeneratedMessageLite.C(H, bArr);
        }

        public static C0497a Z() {
            return H.E();
        }

        public static u<C0495a> aa() {
            return H.h();
        }

        private MapFieldLite<String, String> an() {
            if (!this.ag.isMutable()) {
                this.ag = this.ag.mutableCopy();
            }
            return this.ag;
        }

        private MapFieldLite<String, String> ap() {
            if (!this.ah.isMutable()) {
                this.ah = this.ah.mutableCopy();
            }
            return this.ah;
        }

        private MapFieldLite<String, c> ar() {
            if (!this.ai.isMutable()) {
                this.ai = this.ai.mutableCopy();
            }
            return this.ai;
        }

        private MapFieldLite<String, b> at() {
            if (!this.aj.isMutable()) {
                this.aj = this.aj.mutableCopy();
            }
            return this.aj;
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.ac;
            if (i != 0) {
                codedOutputStream.h(1, i);
            }
            int i2 = this.ad;
            if (i2 != 0) {
                codedOutputStream.h(2, i2);
            }
            if (!this.ae.isEmpty()) {
                codedOutputStream.p(3, N());
            }
            long j = this.af;
            if (j != 0) {
                codedOutputStream.k(4, j);
            }
            for (Map.Entry<String, String> entry : am().entrySet()) {
                e.f8810a.e(codedOutputStream, 5, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, String> entry2 : ao().entrySet()) {
                b.f8807a.e(codedOutputStream, 6, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, c> entry3 : aq().entrySet()) {
                d.f8809a.e(codedOutputStream, 7, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, b> entry4 : as().entrySet()) {
                c.f8808a.e(codedOutputStream, 8, entry4.getKey(), entry4.getValue());
            }
            int i3 = this.ak;
            if (i3 != 0) {
                codedOutputStream.h(9, i3);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            int i3 = this.ac;
            if (i3 != 0) {
                i2 = 0 + CodedOutputStream.L(1, i3);
            }
            int i4 = this.ad;
            if (i4 != 0) {
                i2 += CodedOutputStream.L(2, i4);
            }
            if (!this.ae.isEmpty()) {
                i2 += CodedOutputStream.R(3, N());
            }
            long j = this.af;
            if (j != 0) {
                i2 += CodedOutputStream.N(4, j);
            }
            for (Map.Entry<String, String> entry : am().entrySet()) {
                i2 += e.f8810a.f(5, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, String> entry2 : ao().entrySet()) {
                i2 += b.f8807a.f(6, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, c> entry3 : aq().entrySet()) {
                i2 += d.f8809a.f(7, entry3.getKey(), entry3.getValue());
            }
            for (Map.Entry<String, b> entry4 : as().entrySet()) {
                i2 += c.f8808a.f(8, entry4.getKey(), entry4.getValue());
            }
            int i5 = this.ak;
            if (i5 != 0) {
                i2 += CodedOutputStream.L(9, i5);
            }
            this.g = i2;
            return i2;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8 = false;
            switch (l.b(AnonymousClass1.f8806a, methodToInvoke.ordinal())) {
                case 1:
                    return new C0495a();
                case 2:
                    return H;
                case 3:
                    this.ag.makeImmutable();
                    this.ah.makeImmutable();
                    this.ai.makeImmutable();
                    this.aj.makeImmutable();
                    return null;
                case 4:
                    return new C0497a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    C0495a c0495a = (C0495a) obj2;
                    int i = this.ac;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = c0495a.ac;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.ac = gVar.d(z, i, z2, i2);
                    int i3 = this.ad;
                    if (i3 != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    int i4 = c0495a.ad;
                    if (i4 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.ad = gVar.d(z3, i3, z4, i4);
                    this.ae = gVar.f(!this.ae.isEmpty(), this.ae, !c0495a.ae.isEmpty(), c0495a.ae);
                    long j = this.af;
                    if (j != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    long j2 = c0495a.af;
                    if (j2 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.af = gVar.e(z5, j, z6, j2);
                    this.ag = gVar.o(this.ag, c0495a.am());
                    this.ah = gVar.o(this.ah, c0495a.ao());
                    this.ai = gVar.o(this.ai, c0495a.aq());
                    this.aj = gVar.o(this.aj, c0495a.as());
                    int i5 = this.ak;
                    if (i5 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    int i6 = c0495a.ak;
                    if (i6 != 0) {
                        z8 = true;
                    }
                    this.ak = gVar.d(z7, i5, z8, i6);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.ab |= c0495a.ab;
                    }
                    return this;
                case 6:
                    f fVar = (f) obj;
                    h hVar = (h) obj2;
                    while (!z8) {
                        try {
                            int i7 = fVar.i();
                            if (i7 != 0) {
                                if (i7 != 8) {
                                    if (i7 != 16) {
                                        if (i7 != 26) {
                                            if (i7 != 32) {
                                                if (i7 != 42) {
                                                    if (i7 != 50) {
                                                        if (i7 != 58) {
                                                            if (i7 != 66) {
                                                                if (i7 != 72) {
                                                                    if (!fVar.k(i7)) {
                                                                    }
                                                                } else {
                                                                    this.ak = fVar.q();
                                                                }
                                                            } else {
                                                                if (!this.aj.isMutable()) {
                                                                    this.aj = this.aj.mutableCopy();
                                                                }
                                                                c.f8808a.g(this.aj, fVar, hVar);
                                                            }
                                                        } else {
                                                            if (!this.ai.isMutable()) {
                                                                this.ai = this.ai.mutableCopy();
                                                            }
                                                            d.f8809a.g(this.ai, fVar, hVar);
                                                        }
                                                    } else {
                                                        if (!this.ah.isMutable()) {
                                                            this.ah = this.ah.mutableCopy();
                                                        }
                                                        b.f8807a.g(this.ah, fVar, hVar);
                                                    }
                                                } else {
                                                    if (!this.ag.isMutable()) {
                                                        this.ag = this.ag.mutableCopy();
                                                    }
                                                    e.f8810a.g(this.ag, fVar, hVar);
                                                }
                                            } else {
                                                this.af = fVar.p();
                                            }
                                        } else {
                                            this.ae = fVar.v();
                                        }
                                    } else {
                                        this.ad = fVar.q();
                                    }
                                } else {
                                    this.ac = fVar.q();
                                }
                            }
                            z8 = true;
                        } catch (InvalidProtocolBufferException e2) {
                            throw new RuntimeException(e2.setUnfinishedMessage(this));
                        } catch (IOException e3) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e3.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (al == null) {
                        synchronized (C0495a.class) {
                            if (al == null) {
                                al = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return al;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private C0495a() {
        }

        public void O(String str) {
            str.getClass();
            this.ae = str;
        }

        public Map<String, String> R() {
            return an();
        }

        public String S(String str, String str2) {
            str.getClass();
            MapFieldLite<String, String> ao = ao();
            if (ao.containsKey(str)) {
                return (String) l.h(ao, str);
            }
            return str2;
        }

        public Map<String, String> T() {
            return ap();
        }

        public c U(String str) {
            str.getClass();
            MapFieldLite<String, c> aq = aq();
            if (aq.containsKey(str)) {
                return (c) l.h(aq, str);
            }
            throw new IllegalArgumentException();
        }

        public Map<String, c> V() {
            return ar();
        }

        public Map<String, b> W() {
            return at();
        }

        private MapFieldLite<String, String> am() {
            return this.ag;
        }

        private MapFieldLite<String, String> ao() {
            return this.ah;
        }

        private MapFieldLite<String, c> aq() {
            return this.ai;
        }

        private MapFieldLite<String, b> as() {
            return this.aj;
        }

        public int L() {
            return this.ad;
        }

        public String N() {
            return this.ae;
        }

        public long P() {
            return this.af;
        }

        public void K(int i) {
            this.ac = i;
        }

        public void M(int i) {
            this.ad = i;
        }

        public void Q(long j) {
            this.af = j;
        }

        public void X(int i) {
            this.ak = i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class b extends GeneratedMessageLite<b, C0498a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.c {
        public static final b H;
        private static volatile u<b> O;
        private l.c N = x();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0498a extends GeneratedMessageLite.a<b, C0498a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.c {
            private C0498a() {
                super(b.H);
            }

            public C0498a z(Iterable<? extends Float> iterable) {
                p();
                ((b) this.m).L(iterable);
                return this;
            }

            /* synthetic */ C0498a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            b bVar = new b();
            H = bVar;
            bVar.m();
        }

        public static C0498a M() {
            return H.E();
        }

        private void P() {
            if (!this.N.a()) {
                this.N = GeneratedMessageLite.y(this.N);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int u = (com.xunmeng.pinduoduo.aop_defensor.l.u(K()) * 4) + 0 + (com.xunmeng.pinduoduo.aop_defensor.l.u(K()) * 1);
            this.g = u;
            return u;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f8806a, methodToInvoke.ordinal())) {
                case 1:
                    return new b();
                case 2:
                    return H;
                case 3:
                    this.N.b();
                    return null;
                case 4:
                    return new C0498a(null);
                case 5:
                    this.N = ((GeneratedMessageLite.g) obj).l(this.N, ((b) obj2).N);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    f fVar2 = (f) obj;
                    h hVar = (h) obj2;
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int i = fVar2.i();
                                if (i != 0) {
                                    if (i != 10) {
                                        if (i != 13) {
                                            if (!fVar2.k(i)) {
                                            }
                                        } else {
                                            if (!this.N.a()) {
                                                this.N = GeneratedMessageLite.y(this.N);
                                            }
                                            this.N.k(fVar2.n());
                                        }
                                    } else {
                                        int F = fVar2.F();
                                        int M = fVar2.M(F);
                                        if (!this.N.a() && fVar2.O() > 0) {
                                            this.N = this.N.e(this.N.size() + (F / 4));
                                        }
                                        while (fVar2.O() > 0) {
                                            this.N.k(fVar2.n());
                                        }
                                        fVar2.N(M);
                                    }
                                }
                                z = true;
                            } catch (InvalidProtocolBufferException e) {
                                throw new RuntimeException(e.setUnfinishedMessage(this));
                            }
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (O == null) {
                        synchronized (b.class) {
                            if (O == null) {
                                O = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return O;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private b() {
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            J();
            for (int i = 0; i < this.N.size(); i++) {
                codedOutputStream.m(1, this.N.g(i));
            }
        }

        public void L(Iterable<? extends Float> iterable) {
            P();
            com.google.protobuf.a.e(iterable, this.N);
        }

        public List<Float> K() {
            return this.N;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class c extends GeneratedMessageLite<c, C0499a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.d {
        public static final c H;
        private static volatile u<c> Q;
        private l.d P = v();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$c$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0499a extends GeneratedMessageLite.a<c, C0499a> implements com.xunmeng.pinduoduo.basiccomponent.a.a.d {
            private C0499a() {
                super(c.H);
            }

            public C0499a A(Iterable<? extends Long> iterable) {
                p();
                ((c) this.m).N(iterable);
                return this;
            }

            public C0499a z(long j) {
                p();
                ((c) this.m).M(j);
                return this;
            }

            /* synthetic */ C0499a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        static {
            c cVar = new c();
            H = cVar;
            cVar.m();
        }

        public static C0499a O() {
            return H.E();
        }

        private void R() {
            if (!this.P.a()) {
                this.P = GeneratedMessageLite.w(this.P);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                i2 += CodedOutputStream.aa(this.P.c(i3));
            }
            int u = 0 + i2 + (com.xunmeng.pinduoduo.aop_defensor.l.u(K()) * 1);
            this.g = u;
            return u;
        }

        public long L(int i) {
            return this.P.c(i);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f8806a, methodToInvoke.ordinal())) {
                case 1:
                    return new c();
                case 2:
                    return H;
                case 3:
                    this.P.b();
                    return null;
                case 4:
                    return new C0499a(null);
                case 5:
                    this.P = ((GeneratedMessageLite.g) obj).m(this.P, ((c) obj2).P);
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    f fVar2 = (f) obj;
                    h hVar = (h) obj2;
                    boolean z = false;
                    while (!z) {
                        try {
                            int i = fVar2.i();
                            if (i != 0) {
                                if (i != 8) {
                                    if (i != 10) {
                                        if (!fVar2.k(i)) {
                                        }
                                    } else {
                                        int M = fVar2.M(fVar2.F());
                                        if (!this.P.a() && fVar2.O() > 0) {
                                            this.P = GeneratedMessageLite.w(this.P);
                                        }
                                        while (fVar2.O() > 0) {
                                            this.P.d(fVar2.p());
                                        }
                                        fVar2.N(M);
                                    }
                                } else {
                                    if (!this.P.a()) {
                                        this.P = GeneratedMessageLite.w(this.P);
                                    }
                                    this.P.d(fVar2.p());
                                }
                            }
                            z = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (Q == null) {
                        synchronized (c.class) {
                            if (Q == null) {
                                Q = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return Q;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private c() {
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            J();
            for (int i = 0; i < this.P.size(); i++) {
                codedOutputStream.k(1, this.P.c(i));
            }
        }

        public void M(long j) {
            R();
            this.P.d(j);
        }

        public void N(Iterable<? extends Long> iterable) {
            R();
            com.google.protobuf.a.e(iterable, this.P);
        }

        public List<Long> K() {
            return this.P;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static final class d extends GeneratedMessageLite<d, C0500a> implements e {
        public static final d H;
        private static volatile u<d> ag;
        private int W;
        private int X;
        private long Y;
        private int Z;
        private long aa;
        private int af;
        private MapFieldLite<String, String> ad = MapFieldLite.emptyMapField();
        private String ab = com.pushsdk.a.d;
        private String ac = com.pushsdk.a.d;
        private l.e<C0495a> ae = z();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0500a extends GeneratedMessageLite.a<d, C0500a> implements e {
            private C0500a() {
                super(d.H);
            }

            public int I() {
                return ((d) this.m).T();
            }

            public C0500a A(long j) {
                p();
                ((d) this.m).L(j);
                return this;
            }

            public C0500a B(int i) {
                p();
                ((d) this.m).M(i);
                return this;
            }

            public C0500a C(long j) {
                p();
                ((d) this.m).N(j);
                return this;
            }

            public C0500a D(String str) {
                p();
                ((d) this.m).P(str);
                return this;
            }

            public C0500a E(String str) {
                p();
                ((d) this.m).R(str);
                return this;
            }

            public C0500a F(String str, String str2) {
                str.getClass();
                str2.getClass();
                p();
                com.xunmeng.pinduoduo.aop_defensor.l.I(((d) this.m).S(), str, str2);
                return this;
            }

            public C0500a H(Map<String, String> map) {
                p();
                ((d) this.m).S().putAll(map);
                return this;
            }

            public C0500a J(C0495a c0495a) {
                p();
                ((d) this.m).U(c0495a);
                return this;
            }

            public C0500a z(int i) {
                p();
                ((d) this.m).K(i);
                return this;
            }

            /* synthetic */ C0500a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8814a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        static {
            d dVar = new d();
            H = dVar;
            dVar.m();
        }

        public static C0500a V() {
            return H.E();
        }

        private MapFieldLite<String, String> ai() {
            if (!this.ad.isMutable()) {
                this.ad = this.ad.mutableCopy();
            }
            return this.ad;
        }

        private void aj() {
            if (!this.ae.a()) {
                this.ae = GeneratedMessageLite.A(this.ae);
            }
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            int i = this.X;
            if (i != 0) {
                codedOutputStream.h(1, i);
            }
            long j = this.Y;
            if (j != 0) {
                codedOutputStream.k(2, j);
            }
            int i2 = this.Z;
            if (i2 != 0) {
                codedOutputStream.h(3, i2);
            }
            long j2 = this.aa;
            if (j2 != 0) {
                codedOutputStream.k(4, j2);
            }
            if (!this.ab.isEmpty()) {
                codedOutputStream.p(5, O());
            }
            if (!this.ac.isEmpty()) {
                codedOutputStream.p(6, Q());
            }
            for (Map.Entry<String, String> entry : ah().entrySet()) {
                b.f8814a.e(codedOutputStream, 7, entry.getKey(), entry.getValue());
            }
            for (int i3 = 0; i3 < this.ae.size(); i3++) {
                codedOutputStream.r(8, this.ae.get(i3));
            }
            int i4 = this.af;
            if (i4 != 0) {
                codedOutputStream.h(9, i4);
            }
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i;
            int i2 = this.g;
            if (i2 != -1) {
                return i2;
            }
            int i3 = this.X;
            if (i3 != 0) {
                i = CodedOutputStream.L(1, i3) + 0;
            } else {
                i = 0;
            }
            long j = this.Y;
            if (j != 0) {
                i += CodedOutputStream.N(2, j);
            }
            int i4 = this.Z;
            if (i4 != 0) {
                i += CodedOutputStream.L(3, i4);
            }
            long j2 = this.aa;
            if (j2 != 0) {
                i += CodedOutputStream.N(4, j2);
            }
            if (!this.ab.isEmpty()) {
                i += CodedOutputStream.R(5, O());
            }
            if (!this.ac.isEmpty()) {
                i += CodedOutputStream.R(6, Q());
            }
            for (Map.Entry<String, String> entry : ah().entrySet()) {
                i += b.f8814a.f(7, entry.getKey(), entry.getValue());
            }
            for (int i5 = 0; i5 < this.ae.size(); i5++) {
                i += CodedOutputStream.T(8, this.ae.get(i5));
            }
            int i6 = this.af;
            if (i6 != 0) {
                i += CodedOutputStream.L(9, i6);
            }
            this.g = i;
            return i;
        }

        public int T() {
            return this.ae.size();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10 = false;
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f8806a, methodToInvoke.ordinal())) {
                case 1:
                    return new d();
                case 2:
                    return H;
                case 3:
                    this.ad.makeImmutable();
                    this.ae.b();
                    return null;
                case 4:
                    return new C0500a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    d dVar = (d) obj2;
                    int i = this.X;
                    if (i != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i2 = dVar.X;
                    if (i2 != 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.X = gVar.d(z, i, z2, i2);
                    long j = this.Y;
                    if (j != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    long j2 = dVar.Y;
                    if (j2 != 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.Y = gVar.e(z3, j, z4, j2);
                    int i3 = this.Z;
                    if (i3 != 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    int i4 = dVar.Z;
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    this.Z = gVar.d(z5, i3, z6, i4);
                    long j3 = this.aa;
                    if (j3 != 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    long j4 = dVar.aa;
                    if (j4 != 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    this.aa = gVar.e(z7, j3, z8, j4);
                    this.ab = gVar.f(!this.ab.isEmpty(), this.ab, !dVar.ab.isEmpty(), dVar.ab);
                    this.ac = gVar.f(!this.ac.isEmpty(), this.ac, !dVar.ac.isEmpty(), dVar.ac);
                    this.ad = gVar.o(this.ad, dVar.ah());
                    this.ae = gVar.k(this.ae, dVar.ae);
                    int i5 = this.af;
                    if (i5 != 0) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    int i6 = dVar.af;
                    if (i6 != 0) {
                        z10 = true;
                    }
                    this.af = gVar.d(z9, i5, z10, i6);
                    if (gVar == GeneratedMessageLite.f.f1645a) {
                        this.W |= dVar.W;
                    }
                    return this;
                case 6:
                    f fVar = (f) obj;
                    h hVar = (h) obj2;
                    while (!z10) {
                        try {
                            int i7 = fVar.i();
                            if (i7 != 0) {
                                if (i7 != 8) {
                                    if (i7 != 16) {
                                        if (i7 != 24) {
                                            if (i7 != 32) {
                                                if (i7 != 42) {
                                                    if (i7 != 50) {
                                                        if (i7 != 58) {
                                                            if (i7 != 66) {
                                                                if (i7 != 72) {
                                                                    if (!fVar.k(i7)) {
                                                                    }
                                                                } else {
                                                                    this.af = fVar.q();
                                                                }
                                                            } else {
                                                                if (!this.ae.a()) {
                                                                    this.ae = GeneratedMessageLite.A(this.ae);
                                                                }
                                                                this.ae.add((C0495a) fVar.x(C0495a.aa(), hVar));
                                                            }
                                                        } else {
                                                            if (!this.ad.isMutable()) {
                                                                this.ad = this.ad.mutableCopy();
                                                            }
                                                            b.f8814a.g(this.ad, fVar, hVar);
                                                        }
                                                    } else {
                                                        this.ac = fVar.v();
                                                    }
                                                } else {
                                                    this.ab = fVar.v();
                                                }
                                            } else {
                                                this.aa = fVar.p();
                                            }
                                        } else {
                                            this.Z = fVar.q();
                                        }
                                    } else {
                                        this.Y = fVar.p();
                                    }
                                } else {
                                    this.X = fVar.q();
                                }
                            }
                            z10 = true;
                        } catch (InvalidProtocolBufferException e) {
                            throw new RuntimeException(e.setUnfinishedMessage(this));
                        } catch (IOException e2) {
                            throw new RuntimeException(new InvalidProtocolBufferException(e2.getMessage()).setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (ag == null) {
                        synchronized (d.class) {
                            if (ag == null) {
                                ag = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return ag;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private d() {
        }

        public void P(String str) {
            str.getClass();
            this.ab = str;
        }

        public void R(String str) {
            str.getClass();
            this.ac = str;
        }

        public Map<String, String> S() {
            return ai();
        }

        public void U(C0495a c0495a) {
            c0495a.getClass();
            aj();
            this.ae.add(c0495a);
        }

        private MapFieldLite<String, String> ah() {
            return this.ad;
        }

        public String O() {
            return this.ab;
        }

        public String Q() {
            return this.ac;
        }

        public void K(int i) {
            this.X = i;
        }

        public void L(long j) {
            this.Y = j;
        }

        public void M(int i) {
            this.Z = i;
        }

        public void N(long j) {
            this.aa = j;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8806a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f8806a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8806a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
