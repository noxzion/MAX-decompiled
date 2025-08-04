package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class a10 implements Serializable {
    public static final a10 A0 = new z00().a();
    public final boolean X;
    public final byte[] Y;
    public final String Z;
    public final String a;
    public final String b;
    public final int c;
    public final int o;
    public final long w0;
    public final String x0;
    public final String y0;
    public final String z0;

    public a10(z00 z00Var) {
        this.a = z00Var.a;
        this.b = z00Var.b;
        this.c = z00Var.c;
        this.o = z00Var.d;
        this.X = z00Var.e;
        this.Y = z00Var.f;
        this.Z = z00Var.g;
        this.w0 = z00Var.h;
        this.x0 = z00Var.i;
        this.y0 = z00Var.j;
        this.z0 = z00Var.k;
    }

    public final String a() {
        String str = this.b;
        if (!r1g.p(str)) {
            return str;
        }
        String str2 = this.a;
        if (r1g.p(str2)) {
            return null;
        }
        return vx3.t(str2, fj0.X, ej0.b);
    }

    public final z00 b() {
        z00 z00Var = new z00();
        z00Var.a = this.a;
        z00Var.b = this.b;
        z00Var.c = this.c;
        z00Var.d = this.o;
        z00Var.e = this.X;
        z00Var.f = this.Y;
        z00Var.g = this.Z;
        z00Var.h = this.w0;
        z00Var.i = this.x0;
        z00Var.j = this.y0;
        z00Var.k = this.z0;
        return z00Var;
    }
}
