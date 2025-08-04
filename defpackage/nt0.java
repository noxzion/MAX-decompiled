package defpackage;

/* loaded from: classes.dex */
public final class nt0 implements ape {
    public final int a;
    public final vu5 b;
    public final xp4 c = new xp4();
    public vu5 d;
    public ape e;
    public long f;

    public nt0(int i, int i2, vu5 vu5Var) {
        this.a = i2;
        this.b = vu5Var;
    }

    @Override // defpackage.ape
    public final int a(iz3 iz3Var, int i, boolean z) {
        ape apeVar = this.e;
        int i2 = mze.a;
        return apeVar.e(iz3Var, i, z);
    }

    @Override // defpackage.ape
    public final void b(long j, int i, int i2, int i3, yoe yoeVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        ape apeVar = this.e;
        int i4 = mze.a;
        apeVar.b(j, i, i2, i3, yoeVar);
    }

    @Override // defpackage.ape
    public final void c(int i, yze yzeVar) {
        ape apeVar = this.e;
        int i2 = mze.a;
        apeVar.c(i, yzeVar);
    }

    @Override // defpackage.ape
    public final void d(vu5 vu5Var) {
        vu5 vu5Var2 = this.b;
        if (vu5Var2 != null) {
            vu5Var = vu5Var.d(vu5Var2);
        }
        this.d = vu5Var;
        ape apeVar = this.e;
        int i = mze.a;
        apeVar.d(vu5Var);
    }
}
