package defpackage;

/* loaded from: classes.dex */
public final class gd6 implements ys4 {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public bpe b;
    public final j1c c;
    public final ija d;
    public final sf9 e;
    public final boolean[] f = new boolean[4];
    public final ed6 g;
    public long h;
    public boolean i;
    public boolean j;
    public long k;
    public long l;
    public long m;
    public long n;
    public boolean o;
    public boolean p;

    public gd6(j1c j1cVar) {
        this.c = j1cVar;
        ed6 ed6Var = new ed6(1);
        ed6Var.e = new byte[128];
        this.g = ed6Var;
        if (j1cVar != null) {
            this.e = new sf9(178, 1);
            this.d = new ija();
        } else {
            this.e = null;
            this.d = null;
        }
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.ys4
    public final void a() {
        pfa.d(this.f);
        ed6 ed6Var = this.g;
        ed6Var.b = false;
        ed6Var.c = 0;
        ed6Var.d = 0;
        sf9 sf9Var = this.e;
        if (sf9Var != null) {
            sf9Var.c();
        }
        this.h = 0L;
        this.i = false;
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0190  */
    @Override // defpackage.ys4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f(defpackage.ija r27) {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gd6.f(ija):void");
    }

    @Override // defpackage.ys4
    public final void h(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.ys4
    public final void j(boolean z) {
        oyb.l(this.b);
        if (z) {
            boolean z2 = this.o;
            this.b.a(this.n, z2 ? 1 : 0, (int) (this.h - this.m), 0, null);
        }
    }

    @Override // defpackage.ys4
    public final void k(i75 i75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.a = pseVar.f;
        pseVar.b();
        this.b = i75Var.mo130B(pseVar.e, 2);
        j1c j1cVar = this.c;
        if (j1cVar != null) {
            j1cVar.g(i75Var, pseVar);
        }
    }
}
