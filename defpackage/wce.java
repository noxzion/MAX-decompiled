package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.RippleDrawable;
import java.io.File;
import java.util.Locale;

/* loaded from: classes2.dex */
public class wce {
    public static final r7e a0 = new r7e(new opd(19));
    public static the b0;
    public static final grd c0;
    public static final t0c d0;
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final Integer V;
    public final Integer W;
    public final Integer X;
    public final Integer Y;
    public final Integer Z;
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final String e;
    public final k33 f;
    public final dr0 g;
    public final dr0 h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final int z;

    static {
        grd grdVarA = hrd.a(null);
        c0 = grdVarA;
        d0 = new t0c(grdVarA);
    }

    public wce(String str, String str2, boolean z, int i, String str3, k33 k33Var, dr0 dr0Var, dr0 dr0Var2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i;
        this.e = str3;
        this.f = k33Var;
        this.g = dr0Var;
        this.h = dr0Var2;
        int i2 = k33Var.v;
        this.i = n1g.c0(i2, 0.15f);
        this.j = z ? ovb.darkPopup : ovb.defaultPopup;
        this.k = k33Var.a;
        this.l = k33Var.b;
        this.m = k33Var.c;
        this.n = k33Var.e;
        this.o = k33Var.f;
        this.p = k33Var.Q;
        this.q = k33Var.R;
        this.r = k33Var.S;
        this.s = k33Var.h;
        this.t = k33Var.j;
        this.u = k33Var.k;
        this.v = k33Var.l;
        this.w = k33Var.m;
        this.x = k33Var.n;
        this.y = k33Var.o;
        this.z = k33Var.p;
        this.A = k33Var.q;
        this.B = k33Var.r;
        this.C = k33Var.s;
        this.D = k33Var.t;
        this.E = k33Var.u;
        this.F = i2;
        this.G = k33Var.w;
        this.H = k33Var.x;
        this.I = k33Var.y;
        this.J = k33Var.z;
        this.K = k33Var.A;
        this.L = k33Var.B;
        this.M = k33Var.C;
        this.N = k33Var.D;
        this.O = k33Var.E;
        this.P = k33Var.F;
        this.Q = k33Var.G;
        this.R = k33Var.H;
        this.S = k33Var.I;
        this.T = k33Var.J;
        this.U = k33Var.K;
        this.V = k33Var.L;
        this.W = k33Var.M;
        this.X = k33Var.N;
        this.Y = k33Var.O;
        this.Z = k33Var.P;
    }

    public static final boolean b(String str, boolean z) {
        File file = new File(str);
        if (z && !file.isFile()) {
            return false;
        }
        if (!z || file.exists()) {
            return file.getName().toLowerCase(Locale.getDefault()).endsWith(".ttstyle");
        }
        return false;
    }

    public final RippleDrawable a() {
        return new RippleDrawable(ColorStateList.valueOf(this.i), null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wce)) {
            return false;
        }
        wce wceVar = (wce) obj;
        if (hhd.f(this.a, wceVar.a) && hhd.f(this.b, wceVar.b) && this.c == wceVar.c && this.d == wceVar.d && hhd.f(this.e, wceVar.e)) {
            return hhd.f(this.f, wceVar.f);
        }
        return false;
    }

    public final int hashCode() {
        return this.f.hashCode() + me4.d((th2.f(me4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c) + this.d) * 31, 31, this.e);
    }
}
