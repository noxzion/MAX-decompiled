package defpackage;

/* loaded from: classes.dex */
public final class fd6 implements xs4 {
    public static final double[] q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public String a;
    public ape b;
    public final v2b c;
    public final yze d;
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

    public fd6(v2b v2bVar) {
        this.c = v2bVar;
        ed6 ed6Var = new ed6(0);
        ed6Var.e = new byte[128];
        this.g = ed6Var;
        if (v2bVar != null) {
            this.e = new sf9(178, 0);
            this.d = new yze(3, false);
        } else {
            this.e = null;
            this.d = null;
        }
        this.l = -9223372036854775807L;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.xs4
    public final void a() {
        kjd.n(this.f);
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

    /* JADX WARN: Removed duplicated region for block: B:63:0x018e  */
    @Override // defpackage.xs4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(defpackage.yze r27) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fd6.g(yze):void");
    }

    @Override // defpackage.xs4
    public final void h(int i, long j) {
        this.l = j;
    }

    @Override // defpackage.xs4
    public final void i() {
    }

    @Override // defpackage.xs4
    public final void l(h75 h75Var, pse pseVar) {
        pseVar.a();
        pseVar.b();
        this.a = pseVar.f;
        pseVar.b();
        this.b = h75Var.B(pseVar.e, 2);
        v2b v2bVar = this.c;
        if (v2bVar != null) {
            v2bVar.h(h75Var, pseVar);
        }
    }
}
