package defpackage;

/* loaded from: classes.dex */
public final class iid implements yjc {
    public int a;
    public boolean b;
    public final /* synthetic */ kid c;

    public iid(kid kidVar) {
        this.c = kidVar;
    }

    public final void a() {
        if (this.b) {
            return;
        }
        kid kidVar = this.c;
        kidVar.X.n(c49.g(kidVar.y0.n), kidVar.y0, 0, null, 0L);
        this.b = true;
    }

    @Override // defpackage.yjc
    public final void c() {
        kid kidVar = this.c;
        if (kidVar.z0) {
            return;
        }
        kidVar.x0.c();
    }

    @Override // defpackage.yjc
    public final boolean d() {
        return this.c.A0;
    }

    @Override // defpackage.yjc
    public final int e(long j) {
        a();
        if (j <= 0 || this.a == 2) {
            return 0;
        }
        this.a = 2;
        return 1;
    }

    @Override // defpackage.yjc
    public final int j(qe4 qe4Var, n24 n24Var, int i) {
        a();
        kid kidVar = this.c;
        boolean z = kidVar.A0;
        if (z && kidVar.B0 == null) {
            this.a = 2;
        }
        int i2 = this.a;
        if (i2 == 2) {
            n24Var.a(4);
            return -4;
        }
        if ((i & 2) != 0 || i2 == 0) {
            qe4Var.c = kidVar.y0;
            this.a = 1;
            return -5;
        }
        if (!z) {
            return -3;
        }
        kidVar.B0.getClass();
        n24Var.a(1);
        n24Var.Z = 0L;
        if ((i & 4) == 0) {
            n24Var.x(kidVar.C0);
            n24Var.X.put(kidVar.B0, 0, kidVar.C0);
        }
        if ((i & 1) == 0) {
            this.a = 2;
        }
        return -4;
    }
}
