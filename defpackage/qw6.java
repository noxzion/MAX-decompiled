package defpackage;

/* loaded from: classes.dex */
public final class qw6 extends zx2 {
    public long A0;
    public volatile boolean B0;
    public final ay2 y0;
    public otf z0;

    public qw6(qz3 qz3Var, yz3 yz3Var, xu5 xu5Var, int i, Object obj, ay2 ay2Var) {
        super(qz3Var, yz3Var, 2, xu5Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.y0 = ay2Var;
    }

    @Override // defpackage.gj7
    public final void a() {
        this.B0 = true;
    }

    @Override // defpackage.gj7
    public final void load() {
        if (this.A0 == 0) {
            ((qt0) this.y0).b(this.z0, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            yz3 yz3VarB = this.b.b(this.A0);
            fsd fsdVar = this.x0;
            r74 r74Var = new r74(fsdVar, yz3VarB.f, fsdVar.G(yz3VarB));
            while (!this.B0) {
                try {
                    int iG = ((qt0) this.y0).a.g(r74Var, qt0.z0);
                    boolean z = false;
                    oyb.k(iG != 1);
                    if (iG == 0) {
                        z = true;
                    }
                    if (!z) {
                        break;
                    }
                } finally {
                    this.A0 = r74Var.o - this.b.f;
                }
            }
        } finally {
            vx3.i(this.x0);
        }
    }
}
