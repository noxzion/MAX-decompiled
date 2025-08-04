package defpackage;

import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public final class vb1 extends ac1 {
    public final List b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb1(hc6 hc6Var) {
        super(raf.c);
        List list = hc6Var != null ? hc6Var.a : null;
        list = list == null ? hw4.a : list;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vb1) && hhd.f(this.b, ((vb1) obj).b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 222L;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 222;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        if ((pg7Var instanceof vb1 ? (vb1) pg7Var : null) == null) {
            return null;
        }
        ub1 ub1Var = new ub1(7);
        ((BitSet) ub1Var.b).set(0, !hhd.f(this.b, r3.b));
        return ub1Var;
    }

    public final String toString() {
        return "Grid(opponentsPages=" + this.b + ")";
    }
}
