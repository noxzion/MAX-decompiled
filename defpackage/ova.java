package defpackage;

/* loaded from: classes2.dex */
public final class ova extends ol implements qce {
    public final boolean o;

    public ova(long j, boolean z) {
        super(j);
        this.o = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.b().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.ol
    public final ibe i() {
        bm9 bm9Var = new bm9((dfa) null, 2);
        bm9Var.d("interactive", this.o);
        return bm9Var;
    }
}
