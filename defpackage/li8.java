package defpackage;

import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class li8 {
    public final long a;
    public final long b;
    public final tt0 c;
    public final hcd d = icd.b(0, 0, 0, 7);
    public final ContextScope e;

    public li8(long j, long j2, tt0 tt0Var, pae paeVar) {
        this.a = j;
        this.b = j2;
        this.c = tt0Var;
        this.e = n1g.a(((n3a) paeVar).a());
        tt0Var.d(this);
    }

    @a1e
    public final void onEvent(mw2 mw2Var) {
        if (mw2Var.b.contains(Long.valueOf(this.b))) {
            xs7.E(this.e, null, null, new ji8(this, null), 3);
        }
    }

    @a1e
    public final void onEvent(ove oveVar) {
        if (oveVar.b == this.b) {
            if (oveVar.c == this.a || oveVar.X) {
                xs7.E(this.e, null, null, new ki8(this, null), 3);
            }
        }
    }
}
