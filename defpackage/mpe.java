package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes.dex */
public class mpe {
    public static final mpe C = new mpe(new kpe());
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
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
    public final zs6 A;
    public final gt6 B;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;
    public final ws6 l;
    public final int m;
    public final ws6 n;
    public final int o;
    public final int p;
    public final int q;
    public final ws6 r;
    public final ipe s;
    public final ws6 t;
    public final int u;
    public final int v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    static {
        int i = oze.a;
        D = Integer.toString(1, 36);
        E = Integer.toString(2, 36);
        F = Integer.toString(3, 36);
        G = Integer.toString(4, 36);
        H = Integer.toString(5, 36);
        I = Integer.toString(6, 36);
        J = Integer.toString(7, 36);
        K = Integer.toString(8, 36);
        L = Integer.toString(9, 36);
        M = Integer.toString(10, 36);
        N = Integer.toString(11, 36);
        O = Integer.toString(12, 36);
        P = Integer.toString(13, 36);
        Q = Integer.toString(14, 36);
        R = Integer.toString(15, 36);
        S = Integer.toString(16, 36);
        T = Integer.toString(17, 36);
        U = Integer.toString(18, 36);
        V = Integer.toString(19, 36);
        W = Integer.toString(20, 36);
        X = Integer.toString(21, 36);
        Y = Integer.toString(22, 36);
        Z = Integer.toString(23, 36);
        a0 = Integer.toString(24, 36);
        b0 = Integer.toString(25, 36);
        c0 = Integer.toString(26, 36);
        d0 = Integer.toString(27, 36);
        e0 = Integer.toString(28, 36);
        f0 = Integer.toString(29, 36);
        g0 = Integer.toString(30, 36);
        h0 = Integer.toString(31, 36);
    }

    public mpe(kpe kpeVar) {
        this.a = kpeVar.a;
        this.b = kpeVar.b;
        this.c = kpeVar.c;
        this.d = kpeVar.d;
        this.e = kpeVar.e;
        this.f = kpeVar.f;
        this.g = kpeVar.g;
        this.h = kpeVar.h;
        this.i = kpeVar.i;
        this.j = kpeVar.j;
        this.k = kpeVar.k;
        this.l = kpeVar.l;
        this.m = kpeVar.m;
        this.n = kpeVar.n;
        this.o = kpeVar.o;
        this.p = kpeVar.p;
        this.q = kpeVar.q;
        this.r = kpeVar.r;
        this.s = kpeVar.s;
        this.t = kpeVar.t;
        this.u = kpeVar.u;
        this.v = kpeVar.v;
        this.w = kpeVar.w;
        this.x = kpeVar.x;
        this.y = kpeVar.y;
        this.z = kpeVar.z;
        this.A = zs6.b(kpeVar.A);
        this.B = gt6.j(kpeVar.B);
    }

    public static mpe b(Bundle bundle) {
        ipe ipeVar;
        e8c e8cVarJ;
        kpe kpeVar = new kpe();
        mpe mpeVar = C;
        kpeVar.a = bundle.getInt(I, mpeVar.a);
        kpeVar.b = bundle.getInt(J, mpeVar.b);
        kpeVar.c = bundle.getInt(K, mpeVar.c);
        kpeVar.d = bundle.getInt(L, mpeVar.d);
        kpeVar.e = bundle.getInt(M, mpeVar.e);
        kpeVar.f = bundle.getInt(N, mpeVar.f);
        kpeVar.g = bundle.getInt(O, mpeVar.g);
        kpeVar.h = bundle.getInt(P, mpeVar.h);
        kpeVar.i = bundle.getInt(Q, mpeVar.i);
        kpeVar.j = bundle.getInt(R, mpeVar.j);
        kpeVar.k = bundle.getBoolean(S, mpeVar.k);
        String[] stringArray = bundle.getStringArray(T);
        String[] strArr = new String[0];
        if (stringArray == null) {
            stringArray = strArr;
        }
        kpeVar.l = ws6.k(stringArray);
        kpeVar.m = bundle.getInt(b0, mpeVar.m);
        String[] stringArray2 = bundle.getStringArray(D);
        String[] strArr2 = new String[0];
        if (stringArray2 == null) {
            stringArray2 = strArr2;
        }
        kpeVar.n = kpe.e(stringArray2);
        kpeVar.o = bundle.getInt(E, mpeVar.o);
        kpeVar.p = bundle.getInt(U, mpeVar.p);
        kpeVar.q = bundle.getInt(V, mpeVar.q);
        String[] stringArray3 = bundle.getStringArray(W);
        String[] strArr3 = new String[0];
        if (stringArray3 == null) {
            stringArray3 = strArr3;
        }
        kpeVar.r = ws6.k(stringArray3);
        Bundle bundle2 = bundle.getBundle(g0);
        if (bundle2 != null) {
            me9 me9Var = new me9();
            ipe ipeVar2 = ipe.d;
            me9Var.a = bundle2.getInt(ipe.e, ipeVar2.a);
            me9Var.b = bundle2.getBoolean(ipe.f, ipeVar2.b);
            me9Var.c = bundle2.getBoolean(ipe.g, ipeVar2.c);
            ipeVar = new ipe(me9Var);
        } else {
            me9 me9Var2 = new me9();
            ipe ipeVar3 = ipe.d;
            me9Var2.a = bundle.getInt(d0, ipeVar3.a);
            me9Var2.b = bundle.getBoolean(e0, ipeVar3.b);
            me9Var2.c = bundle.getBoolean(f0, ipeVar3.c);
            ipeVar = new ipe(me9Var2);
        }
        kpeVar.s = ipeVar;
        String[] stringArray4 = bundle.getStringArray(F);
        String[] strArr4 = new String[0];
        if (stringArray4 == null) {
            stringArray4 = strArr4;
        }
        kpeVar.t = kpe.e(stringArray4);
        kpeVar.u = bundle.getInt(G, mpeVar.u);
        kpeVar.v = bundle.getInt(c0, mpeVar.v);
        kpeVar.w = bundle.getBoolean(H, mpeVar.w);
        kpeVar.x = bundle.getBoolean(h0, mpeVar.x);
        kpeVar.y = bundle.getBoolean(X, mpeVar.y);
        kpeVar.z = bundle.getBoolean(Y, mpeVar.z);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Z);
        if (parcelableArrayList == null) {
            e8cVarJ = e8c.X;
        } else {
            ts6 ts6VarI = ws6.i();
            for (int i = 0; i < parcelableArrayList.size(); i++) {
                Bundle bundle3 = (Bundle) parcelableArrayList.get(i);
                bundle3.getClass();
                Bundle bundle4 = bundle3.getBundle(fpe.c);
                bundle4.getClass();
                uoe uoeVarB = uoe.b(bundle4);
                int[] intArray = bundle3.getIntArray(fpe.d);
                intArray.getClass();
                ts6VarI.a(new fpe(uoeVarB, xie.f(intArray)));
            }
            e8cVarJ = ts6VarI.j();
        }
        kpeVar.A = new HashMap();
        for (int i2 = 0; i2 < e8cVarJ.o; i2++) {
            fpe fpeVar = (fpe) e8cVarJ.get(i2);
            kpeVar.A.put(fpeVar.a, fpeVar);
        }
        int[] intArray2 = bundle.getIntArray(a0);
        int[] iArr = new int[0];
        if (intArray2 == null) {
            intArray2 = iArr;
        }
        kpeVar.B = new HashSet();
        for (int i3 : intArray2) {
            kpeVar.B.add(Integer.valueOf(i3));
        }
        return new mpe(kpeVar);
    }

    public kpe a() {
        kpe kpeVar = new kpe();
        kpeVar.d(this);
        return kpeVar;
    }

    public Bundle c() {
        Bundle bundle = new Bundle();
        bundle.putInt(I, this.a);
        bundle.putInt(J, this.b);
        bundle.putInt(K, this.c);
        bundle.putInt(L, this.d);
        bundle.putInt(M, this.e);
        bundle.putInt(N, this.f);
        bundle.putInt(O, this.g);
        bundle.putInt(P, this.h);
        bundle.putInt(Q, this.i);
        bundle.putInt(R, this.j);
        bundle.putBoolean(S, this.k);
        bundle.putStringArray(T, (String[]) this.l.toArray(new String[0]));
        bundle.putInt(b0, this.m);
        bundle.putStringArray(D, (String[]) this.n.toArray(new String[0]));
        bundle.putInt(E, this.o);
        bundle.putInt(U, this.p);
        bundle.putInt(V, this.q);
        bundle.putStringArray(W, (String[]) this.r.toArray(new String[0]));
        bundle.putStringArray(F, (String[]) this.t.toArray(new String[0]));
        bundle.putInt(G, this.u);
        bundle.putInt(c0, this.v);
        bundle.putBoolean(H, this.w);
        ipe ipeVar = this.s;
        bundle.putInt(d0, ipeVar.a);
        bundle.putBoolean(e0, ipeVar.b);
        bundle.putBoolean(f0, ipeVar.c);
        ipeVar.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putInt(ipe.e, ipeVar.a);
        bundle2.putBoolean(ipe.f, ipeVar.b);
        bundle2.putBoolean(ipe.g, ipeVar.c);
        bundle.putBundle(g0, bundle2);
        bundle.putBoolean(h0, this.x);
        bundle.putBoolean(X, this.y);
        bundle.putBoolean(Y, this.z);
        bundle.putParcelableArrayList(Z, gt0.M(this.A.values(), new kce(22)));
        bundle.putIntArray(a0, xie.H(this.B));
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        mpe mpeVar = (mpe) obj;
        if (this.a == mpeVar.a && this.b == mpeVar.b && this.c == mpeVar.c && this.d == mpeVar.d && this.e == mpeVar.e && this.f == mpeVar.f && this.g == mpeVar.g && this.h == mpeVar.h && this.k == mpeVar.k && this.i == mpeVar.i && this.j == mpeVar.j && this.l.equals(mpeVar.l) && this.m == mpeVar.m && this.n.equals(mpeVar.n) && this.o == mpeVar.o && this.p == mpeVar.p && this.q == mpeVar.q && this.r.equals(mpeVar.r) && this.s.equals(mpeVar.s) && this.t.equals(mpeVar.t) && this.u == mpeVar.u && this.v == mpeVar.v && this.w == mpeVar.w && this.x == mpeVar.x && this.y == mpeVar.y && this.z == mpeVar.z) {
            zs6 zs6Var = this.A;
            zs6Var.getClass();
            if (ct0.j(zs6Var, mpeVar.A) && this.B.equals(mpeVar.B)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.B.hashCode() + ((this.A.hashCode() + ((((((((((((((this.t.hashCode() + ((this.s.hashCode() + ((this.r.hashCode() + ((((((((this.n.hashCode() + ((((this.l.hashCode() + ((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + (this.k ? 1 : 0)) * 31) + this.i) * 31) + this.j) * 31)) * 31) + this.m) * 31)) * 31) + this.o) * 31) + this.p) * 31) + this.q) * 31)) * 31)) * 31)) * 31) + this.u) * 31) + this.v) * 31) + (this.w ? 1 : 0)) * 31) + (this.x ? 1 : 0)) * 31) + (this.y ? 1 : 0)) * 31) + (this.z ? 1 : 0)) * 31)) * 31);
    }
}
