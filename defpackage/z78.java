package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.Arrays;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class z78 {
    public static final z78 J = new x78().a();
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public static final String l0;
    public static final String m0;
    public static final String n0;
    public static final String o0;
    public static final String p0;
    public static final String q0;
    public static final String r0;
    public final CharSequence A;
    public final CharSequence B;
    public final Integer C;
    public final Integer D;
    public final CharSequence E;
    public final CharSequence F;
    public final CharSequence G;
    public final Integer H;
    public final Bundle I;
    public final CharSequence a;
    public final CharSequence b;
    public final CharSequence c;
    public final CharSequence d;
    public final CharSequence e;
    public final CharSequence f;
    public final CharSequence g;
    public final Long h;
    public final ayb i;
    public final ayb j;
    public final byte[] k;
    public final Integer l;
    public final Uri m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final Boolean q;
    public final Boolean r;
    public final Integer s;
    public final Integer t;
    public final Integer u;
    public final Integer v;
    public final Integer w;
    public final Integer x;
    public final Integer y;
    public final CharSequence z;

    static {
        int i = oze.a;
        K = Integer.toString(0, 36);
        L = Integer.toString(1, 36);
        M = Integer.toString(2, 36);
        N = Integer.toString(3, 36);
        O = Integer.toString(4, 36);
        P = Integer.toString(5, 36);
        Q = Integer.toString(6, 36);
        R = Integer.toString(8, 36);
        S = Integer.toString(9, 36);
        T = Integer.toString(10, 36);
        U = Integer.toString(11, 36);
        V = Integer.toString(12, 36);
        W = Integer.toString(13, 36);
        X = Integer.toString(14, 36);
        Y = Integer.toString(15, 36);
        Z = Integer.toString(16, 36);
        a0 = Integer.toString(17, 36);
        b0 = Integer.toString(18, 36);
        c0 = Integer.toString(19, 36);
        d0 = Integer.toString(20, 36);
        e0 = Integer.toString(21, 36);
        f0 = Integer.toString(22, 36);
        g0 = Integer.toString(23, 36);
        h0 = Integer.toString(24, 36);
        i0 = Integer.toString(25, 36);
        j0 = Integer.toString(26, 36);
        k0 = Integer.toString(27, 36);
        l0 = Integer.toString(28, 36);
        m0 = Integer.toString(29, 36);
        n0 = Integer.toString(30, 36);
        o0 = Integer.toString(31, 36);
        p0 = Integer.toString(32, 36);
        q0 = Integer.toString(33, 36);
        r0 = Integer.toString(1000, 36);
    }

    public z78(x78 x78Var) {
        Boolean boolValueOf = x78Var.q;
        Integer numValueOf = x78Var.p;
        Integer numValueOf2 = x78Var.G;
        int i = 1;
        int i2 = 0;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                if (numValueOf2 != null) {
                    switch (numValueOf2.intValue()) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case Protos.Attaches.Attach.PRESENT /* 12 */:
                        case 13:
                        case Protos.Attaches.Attach.LOCATION /* 14 */:
                        case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                        case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                        case LangUtils.HASH_SEED /* 17 */:
                        case 18:
                        case 19:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                            break;
                        case 20:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        default:
                            i = 0;
                            break;
                        case 21:
                            i = 2;
                            break;
                        case 22:
                            i = 3;
                            break;
                        case 23:
                            i = 4;
                            break;
                        case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                            i = 5;
                            break;
                        case 25:
                            i = 6;
                            break;
                    }
                    i2 = i;
                }
                numValueOf = Integer.valueOf(i2);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                switch (numValueOf.intValue()) {
                    case 1:
                        break;
                    case 2:
                        i2 = 21;
                        break;
                    case 3:
                        i2 = 22;
                        break;
                    case 4:
                        i2 = 23;
                        break;
                    case 5:
                        i2 = 24;
                        break;
                    case 6:
                        i2 = 25;
                        break;
                    default:
                        i2 = 20;
                        break;
                }
                numValueOf2 = Integer.valueOf(i2);
            }
        }
        this.a = x78Var.a;
        this.b = x78Var.b;
        this.c = x78Var.c;
        this.d = x78Var.d;
        this.e = x78Var.e;
        this.f = x78Var.f;
        this.g = x78Var.g;
        this.h = x78Var.h;
        this.i = x78Var.i;
        this.j = x78Var.j;
        this.k = x78Var.k;
        this.l = x78Var.l;
        this.m = x78Var.m;
        this.n = x78Var.n;
        this.o = x78Var.o;
        this.p = numValueOf;
        this.q = boolValueOf;
        this.r = x78Var.r;
        Integer num = x78Var.s;
        this.s = num;
        this.t = num;
        this.u = x78Var.t;
        this.v = x78Var.u;
        this.w = x78Var.v;
        this.x = x78Var.w;
        this.y = x78Var.x;
        this.z = x78Var.y;
        this.A = x78Var.z;
        this.B = x78Var.A;
        this.C = x78Var.B;
        this.D = x78Var.C;
        this.E = x78Var.D;
        this.F = x78Var.E;
        this.G = x78Var.F;
        this.H = numValueOf2;
        this.I = x78Var.H;
    }

    public static z78 b(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        x78 x78Var = new x78();
        x78Var.a = bundle.getCharSequence(K);
        x78Var.b = bundle.getCharSequence(L);
        x78Var.c = bundle.getCharSequence(M);
        x78Var.d = bundle.getCharSequence(N);
        x78Var.e = bundle.getCharSequence(O);
        x78Var.f = bundle.getCharSequence(P);
        x78Var.g = bundle.getCharSequence(Q);
        byte[] byteArray = bundle.getByteArray(T);
        String str = m0;
        x78Var.f(byteArray, bundle.containsKey(str) ? Integer.valueOf(bundle.getInt(str)) : null);
        x78Var.m = (Uri) bundle.getParcelable(U);
        x78Var.y = bundle.getCharSequence(f0);
        x78Var.z = bundle.getCharSequence(g0);
        x78Var.A = bundle.getCharSequence(h0);
        x78Var.D = bundle.getCharSequence(k0);
        x78Var.E = bundle.getCharSequence(l0);
        x78Var.F = bundle.getCharSequence(n0);
        x78Var.H = bundle.getBundle(r0);
        String str2 = R;
        if (bundle.containsKey(str2) && (bundle3 = bundle.getBundle(str2)) != null) {
            x78Var.i = ayb.a(bundle3);
        }
        String str3 = S;
        if (bundle.containsKey(str3) && (bundle2 = bundle.getBundle(str3)) != null) {
            x78Var.j = ayb.a(bundle2);
        }
        String str4 = q0;
        if (bundle.containsKey(str4)) {
            x78Var.i(Long.valueOf(bundle.getLong(str4)));
        }
        String str5 = V;
        if (bundle.containsKey(str5)) {
            x78Var.n = Integer.valueOf(bundle.getInt(str5));
        }
        String str6 = W;
        if (bundle.containsKey(str6)) {
            x78Var.o = Integer.valueOf(bundle.getInt(str6));
        }
        String str7 = X;
        if (bundle.containsKey(str7)) {
            x78Var.p = Integer.valueOf(bundle.getInt(str7));
        }
        String str8 = p0;
        if (bundle.containsKey(str8)) {
            x78Var.q = Boolean.valueOf(bundle.getBoolean(str8));
        }
        String str9 = Y;
        if (bundle.containsKey(str9)) {
            x78Var.r = Boolean.valueOf(bundle.getBoolean(str9));
        }
        String str10 = Z;
        if (bundle.containsKey(str10)) {
            x78Var.s = Integer.valueOf(bundle.getInt(str10));
        }
        String str11 = a0;
        if (bundle.containsKey(str11)) {
            x78Var.t = Integer.valueOf(bundle.getInt(str11));
        }
        String str12 = b0;
        if (bundle.containsKey(str12)) {
            x78Var.u = Integer.valueOf(bundle.getInt(str12));
        }
        String str13 = c0;
        if (bundle.containsKey(str13)) {
            x78Var.v = Integer.valueOf(bundle.getInt(str13));
        }
        String str14 = d0;
        if (bundle.containsKey(str14)) {
            x78Var.w = Integer.valueOf(bundle.getInt(str14));
        }
        String str15 = e0;
        if (bundle.containsKey(str15)) {
            x78Var.x = Integer.valueOf(bundle.getInt(str15));
        }
        String str16 = i0;
        if (bundle.containsKey(str16)) {
            x78Var.B = Integer.valueOf(bundle.getInt(str16));
        }
        String str17 = j0;
        if (bundle.containsKey(str17)) {
            x78Var.C = Integer.valueOf(bundle.getInt(str17));
        }
        String str18 = o0;
        if (bundle.containsKey(str18)) {
            x78Var.G = Integer.valueOf(bundle.getInt(str18));
        }
        return new z78(x78Var);
    }

    public final x78 a() {
        x78 x78Var = new x78();
        x78Var.a = this.a;
        x78Var.b = this.b;
        x78Var.c = this.c;
        x78Var.d = this.d;
        x78Var.e = this.e;
        x78Var.f = this.f;
        x78Var.g = this.g;
        x78Var.h = this.h;
        x78Var.i = this.i;
        x78Var.j = this.j;
        x78Var.k = this.k;
        x78Var.l = this.l;
        x78Var.m = this.m;
        x78Var.n = this.n;
        x78Var.o = this.o;
        x78Var.p = this.p;
        x78Var.q = this.q;
        x78Var.r = this.r;
        x78Var.s = this.t;
        x78Var.t = this.u;
        x78Var.u = this.v;
        x78Var.v = this.w;
        x78Var.w = this.x;
        x78Var.x = this.y;
        x78Var.y = this.z;
        x78Var.z = this.A;
        x78Var.A = this.B;
        x78Var.B = this.C;
        x78Var.C = this.D;
        x78Var.D = this.E;
        x78Var.E = this.F;
        x78Var.F = this.G;
        x78Var.G = this.H;
        x78Var.H = this.I;
        return x78Var;
    }

    public final Bundle c() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(K, charSequence);
        }
        CharSequence charSequence2 = this.b;
        if (charSequence2 != null) {
            bundle.putCharSequence(L, charSequence2);
        }
        CharSequence charSequence3 = this.c;
        if (charSequence3 != null) {
            bundle.putCharSequence(M, charSequence3);
        }
        CharSequence charSequence4 = this.d;
        if (charSequence4 != null) {
            bundle.putCharSequence(N, charSequence4);
        }
        CharSequence charSequence5 = this.e;
        if (charSequence5 != null) {
            bundle.putCharSequence(O, charSequence5);
        }
        CharSequence charSequence6 = this.f;
        if (charSequence6 != null) {
            bundle.putCharSequence(P, charSequence6);
        }
        CharSequence charSequence7 = this.g;
        if (charSequence7 != null) {
            bundle.putCharSequence(Q, charSequence7);
        }
        Long l = this.h;
        if (l != null) {
            bundle.putLong(q0, l.longValue());
        }
        byte[] bArr = this.k;
        if (bArr != null) {
            bundle.putByteArray(T, bArr);
        }
        Uri uri = this.m;
        if (uri != null) {
            bundle.putParcelable(U, uri);
        }
        CharSequence charSequence8 = this.z;
        if (charSequence8 != null) {
            bundle.putCharSequence(f0, charSequence8);
        }
        CharSequence charSequence9 = this.A;
        if (charSequence9 != null) {
            bundle.putCharSequence(g0, charSequence9);
        }
        CharSequence charSequence10 = this.B;
        if (charSequence10 != null) {
            bundle.putCharSequence(h0, charSequence10);
        }
        CharSequence charSequence11 = this.E;
        if (charSequence11 != null) {
            bundle.putCharSequence(k0, charSequence11);
        }
        CharSequence charSequence12 = this.F;
        if (charSequence12 != null) {
            bundle.putCharSequence(l0, charSequence12);
        }
        CharSequence charSequence13 = this.G;
        if (charSequence13 != null) {
            bundle.putCharSequence(n0, charSequence13);
        }
        ayb aybVar = this.i;
        if (aybVar != null) {
            bundle.putBundle(R, aybVar.c());
        }
        ayb aybVar2 = this.j;
        if (aybVar2 != null) {
            bundle.putBundle(S, aybVar2.c());
        }
        Integer num = this.n;
        if (num != null) {
            bundle.putInt(V, num.intValue());
        }
        Integer num2 = this.o;
        if (num2 != null) {
            bundle.putInt(W, num2.intValue());
        }
        Integer num3 = this.p;
        if (num3 != null) {
            bundle.putInt(X, num3.intValue());
        }
        Boolean bool = this.q;
        if (bool != null) {
            bundle.putBoolean(p0, bool.booleanValue());
        }
        Boolean bool2 = this.r;
        if (bool2 != null) {
            bundle.putBoolean(Y, bool2.booleanValue());
        }
        Integer num4 = this.t;
        if (num4 != null) {
            bundle.putInt(Z, num4.intValue());
        }
        Integer num5 = this.u;
        if (num5 != null) {
            bundle.putInt(a0, num5.intValue());
        }
        Integer num6 = this.v;
        if (num6 != null) {
            bundle.putInt(b0, num6.intValue());
        }
        Integer num7 = this.w;
        if (num7 != null) {
            bundle.putInt(c0, num7.intValue());
        }
        Integer num8 = this.x;
        if (num8 != null) {
            bundle.putInt(d0, num8.intValue());
        }
        Integer num9 = this.y;
        if (num9 != null) {
            bundle.putInt(e0, num9.intValue());
        }
        Integer num10 = this.C;
        if (num10 != null) {
            bundle.putInt(i0, num10.intValue());
        }
        Integer num11 = this.D;
        if (num11 != null) {
            bundle.putInt(j0, num11.intValue());
        }
        Integer num12 = this.l;
        if (num12 != null) {
            bundle.putInt(m0, num12.intValue());
        }
        Integer num13 = this.H;
        if (num13 != null) {
            bundle.putInt(o0, num13.intValue());
        }
        Bundle bundle2 = this.I;
        if (bundle2 != null) {
            bundle.putBundle(r0, bundle2);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z78.class != obj.getClass()) {
            return false;
        }
        z78 z78Var = (z78) obj;
        if (oze.a(this.a, z78Var.a) && oze.a(this.b, z78Var.b) && oze.a(this.c, z78Var.c) && oze.a(this.d, z78Var.d) && oze.a(this.e, z78Var.e) && oze.a(this.f, z78Var.f) && oze.a(this.g, z78Var.g) && oze.a(this.h, z78Var.h) && oze.a(this.i, z78Var.i) && oze.a(this.j, z78Var.j) && Arrays.equals(this.k, z78Var.k) && oze.a(this.l, z78Var.l) && oze.a(this.m, z78Var.m) && oze.a(this.n, z78Var.n) && oze.a(this.o, z78Var.o) && oze.a(this.p, z78Var.p) && oze.a(this.q, z78Var.q) && oze.a(this.r, z78Var.r) && oze.a(this.t, z78Var.t) && oze.a(this.u, z78Var.u) && oze.a(this.v, z78Var.v) && oze.a(this.w, z78Var.w) && oze.a(this.x, z78Var.x) && oze.a(this.y, z78Var.y) && oze.a(this.z, z78Var.z) && oze.a(this.A, z78Var.A) && oze.a(this.B, z78Var.B) && oze.a(this.C, z78Var.C) && oze.a(this.D, z78Var.D) && oze.a(this.E, z78Var.E) && oze.a(this.F, z78Var.F) && oze.a(this.G, z78Var.G) && oze.a(this.H, z78Var.H)) {
            if ((this.I == null) == (z78Var.I == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, Integer.valueOf(Arrays.hashCode(this.k)), this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, Boolean.valueOf(this.I == null)});
    }
}
