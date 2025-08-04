package defpackage;

/* loaded from: classes.dex */
public final class ot0 implements bpe {
    public final int a;
    public final xu5 b;
    public final qh4 c = new qh4();
    public xu5 d;
    public bpe e;
    public long f;

    public ot0(int i, int i2, xu5 xu5Var) {
        this.a = i2;
        this.b = xu5Var;
    }

    @Override // defpackage.bpe
    public final void a(long j, int i, int i2, int i3, zoe zoeVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        bpe bpeVar = this.e;
        int i4 = oze.a;
        bpeVar.a(j, i, i2, i3, zoeVar);
    }

    @Override // defpackage.bpe
    public final void b(ija ijaVar, int i, int i2) {
        bpe bpeVar = this.e;
        int i3 = oze.a;
        bpeVar.b(ijaVar, i, 0);
    }

    @Override // defpackage.bpe
    public final int c(jz3 jz3Var, int i, boolean z) {
        bpe bpeVar = this.e;
        int i2 = oze.a;
        return bpeVar.d(jz3Var, i, z);
    }

    @Override // defpackage.bpe
    public final void e(xu5 xu5Var) {
        xu5 xu5Var2 = this.b;
        if (xu5Var2 != null) {
            xu5Var = xu5Var.f(xu5Var2);
        }
        this.d = xu5Var;
        bpe bpeVar = this.e;
        int i = oze.a;
        bpeVar.e(xu5Var);
    }
}
