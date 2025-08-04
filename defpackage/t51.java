package defpackage;

/* loaded from: classes.dex */
public final class t51 extends gc6 {
    public final /* synthetic */ w51 c;

    public t51(w51 w51Var) {
        this.c = w51Var;
    }

    @Override // defpackage.gc6
    public final int c(int i) {
        w51 w51Var = this.c;
        dga dgaVar = w51Var.P0;
        if (dgaVar.b == 2 && i == 0) {
            return 2;
        }
        return (dgaVar.a == 0 && w51Var.M0.j() <= 2) ? 2 : 1;
    }
}
