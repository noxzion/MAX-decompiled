package defpackage;

import java.util.BitSet;

/* loaded from: classes.dex */
public final class xb1 extends ac1 {
    public final mge b;
    public final ai1 c;

    public xb1(jge jgeVar, ai1 ai1Var) {
        super(raf.b);
        this.b = jgeVar;
        this.c = ai1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xb1)) {
            return false;
        }
        xb1 xb1Var = (xb1) obj;
        return hhd.f(this.b, xb1Var.b) && hhd.f(this.c, xb1Var.c);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 225L;
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 225;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        xb1 xb1Var = pg7Var instanceof xb1 ? (xb1) pg7Var : null;
        if (xb1Var == null) {
            return null;
        }
        wb1 wb1Var = new wb1(7);
        boolean z = !hhd.f(this.c, xb1Var.c);
        BitSet bitSet = (BitSet) wb1Var.b;
        bitSet.set(0, z);
        bitSet.set(1, !hhd.f(this.b, xb1Var.b));
        return wb1Var;
    }

    public final String toString() {
        return "Sharing(title=" + this.b + ", sharingState=" + this.c + ")";
    }
}
