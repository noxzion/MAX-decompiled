package defpackage;

/* loaded from: classes.dex */
public class lpe implements lt0 {
    public final ws6 A0;
    public final int B0;
    public final ws6 C0;
    public final int D0;
    public final int E0;
    public final int F0;
    public final ws6 G0;
    public final ws6 H0;
    public final int I0;
    public final boolean J0;
    public final boolean K0;
    public final boolean L0;
    public final hpe M0;
    public final gt6 N0;
    public final int X;
    public final int Y;
    public final int Z;
    public final int a;
    public final int b;
    public final int c;
    public final int o;
    public final int w0;
    public final int x0;
    public final int y0;
    public final boolean z0;

    static {
        new lpe(new jpe());
    }

    public lpe(jpe jpeVar) {
        this.a = jpeVar.a;
        this.b = jpeVar.b;
        this.c = jpeVar.c;
        this.o = jpeVar.d;
        this.X = jpeVar.e;
        this.Y = jpeVar.f;
        this.Z = jpeVar.g;
        this.w0 = jpeVar.h;
        this.x0 = jpeVar.i;
        this.y0 = jpeVar.j;
        this.z0 = jpeVar.k;
        this.A0 = jpeVar.l;
        this.B0 = jpeVar.m;
        this.C0 = jpeVar.n;
        this.D0 = jpeVar.o;
        this.E0 = jpeVar.p;
        this.F0 = jpeVar.q;
        this.G0 = jpeVar.r;
        this.H0 = jpeVar.s;
        this.I0 = jpeVar.t;
        this.J0 = jpeVar.u;
        this.K0 = jpeVar.v;
        this.L0 = jpeVar.w;
        this.M0 = jpeVar.x;
        this.N0 = jpeVar.y;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        lpe lpeVar = (lpe) obj;
        return this.a == lpeVar.a && this.b == lpeVar.b && this.c == lpeVar.c && this.o == lpeVar.o && this.X == lpeVar.X && this.Y == lpeVar.Y && this.Z == lpeVar.Z && this.w0 == lpeVar.w0 && this.z0 == lpeVar.z0 && this.x0 == lpeVar.x0 && this.y0 == lpeVar.y0 && this.A0.equals(lpeVar.A0) && this.B0 == lpeVar.B0 && this.C0.equals(lpeVar.C0) && this.D0 == lpeVar.D0 && this.E0 == lpeVar.E0 && this.F0 == lpeVar.F0 && this.G0.equals(lpeVar.G0) && this.H0.equals(lpeVar.H0) && this.I0 == lpeVar.I0 && this.J0 == lpeVar.J0 && this.K0 == lpeVar.K0 && this.L0 == lpeVar.L0 && this.M0.equals(lpeVar.M0) && this.N0.equals(lpeVar.N0);
    }

    public int hashCode() {
        return ((this.M0.a.hashCode() + ((((((((((this.H0.hashCode() + ((this.G0.hashCode() + ((((((((this.C0.hashCode() + ((((this.A0.hashCode() + ((((((((((((((((((((((this.a + 31) * 31) + this.b) * 31) + this.c) * 31) + this.o) * 31) + this.X) * 31) + this.Y) * 31) + this.Z) * 31) + this.w0) * 31) + (this.z0 ? 1 : 0)) * 31) + this.x0) * 31) + this.y0) * 31)) * 31) + this.B0) * 31)) * 31) + this.D0) * 31) + this.E0) * 31) + this.F0) * 31)) * 31)) * 31) + this.I0) * 31) + (this.J0 ? 1 : 0)) * 31) + (this.K0 ? 1 : 0)) * 31) + (this.L0 ? 1 : 0)) * 31)) * 31) + this.N0.hashCode();
    }
}
