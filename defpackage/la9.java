package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class la9 implements q96 {
    public final /* synthetic */ pqe a;

    public /* synthetic */ la9(pqe pqeVar) {
        this.a = pqeVar;
    }

    @Override // defpackage.q96
    public void a(r96 r96Var, p96 p96Var, long j) {
        pqe pqeVar = this.a;
        oyb.l(pqeVar.D0);
        oyb.k(!pqeVar.H0);
        b24.a();
        pqeVar.A0.add(new ma9(p96Var, j));
        pqeVar.B0.put(p96Var.a, new na9(r96Var, j));
        if (pqeVar.F0) {
            pqeVar.b();
            return;
        }
        rc4 rc4Var = pqeVar.D0;
        rc4Var.getClass();
        rc4Var.c(3, pqeVar.w0, new bz5(pqeVar.b, p96Var.c, p96Var.d, 1.0f, 0L));
        pqeVar.F0 = true;
    }
}
