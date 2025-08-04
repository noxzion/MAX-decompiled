package defpackage;

/* loaded from: classes.dex */
public final class pw6 extends xx2 {
    public long A0;
    public volatile boolean B0;
    public final pt0 y0;
    public afc z0;

    public pw6(oz3 oz3Var, xz3 xz3Var, vu5 vu5Var, int i, Object obj, pt0 pt0Var) {
        super(oz3Var, xz3Var, 2, vu5Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.y0 = pt0Var;
    }

    @Override // defpackage.fj7
    public final void a() {
        this.B0 = true;
    }

    @Override // defpackage.fj7
    public final void load() {
        if (this.A0 == 0) {
            this.y0.b(this.z0, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            xz3 xz3VarB = this.b.b(this.A0);
            esd esdVar = this.x0;
            q74 q74Var = new q74(esdVar, xz3VarB.f, esdVar.N(xz3VarB));
            while (!this.B0) {
                try {
                    int i = this.y0.a.i(q74Var, pt0.y0);
                    boolean z = false;
                    swb.h(i != 1);
                    if (i == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.A0 = q74Var.o - this.b.f;
                }
            }
        } finally {
            bm3.f(this.x0);
        }
    }
}
