package defpackage;

import java.util.BitSet;
import java.util.List;

/* loaded from: classes.dex */
public final class zb1 extends ac1 {
    public final List b;
    public final ws7 c;
    public final bga o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb1(hmd hmdVar) {
        super(raf.a);
        List list = hmdVar != null ? hmdVar.a : null;
        list = list == null ? hw4.a : list;
        ws7 ws7Var = hmdVar != null ? hmdVar.b : null;
        bga bgaVar = hmdVar != null ? hmdVar.c : null;
        this.b = list;
        this.c = ws7Var;
        this.o = bgaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb1)) {
            return false;
        }
        zb1 zb1Var = (zb1) obj;
        return hhd.f(this.b, zb1Var.b) && hhd.f(this.c, zb1Var.c) && hhd.f(this.o, zb1Var.o);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 111L;
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        ws7 ws7Var = this.c;
        int iHashCode2 = (iHashCode + (ws7Var == null ? 0 : ws7Var.hashCode())) * 31;
        bga bgaVar = this.o;
        return iHashCode2 + (bgaVar != null ? bgaVar.hashCode() : 0);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 111;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        yb1 yb1Var = null;
        zb1 zb1Var = pg7Var instanceof zb1 ? (zb1) pg7Var : null;
        if (zb1Var != null) {
            yb1Var = new yb1(7);
            boolean z = !hhd.f(this.b, zb1Var.b);
            BitSet bitSet = (BitSet) yb1Var.b;
            bitSet.set(0, z);
            bitSet.set(1, (hhd.f(this.c, zb1Var.c) && hhd.f(this.o, zb1Var.o)) ? false : true);
        }
        return yb1Var;
    }

    public final String toString() {
        return "Speaker(opponentsPages=" + this.b + ", mainOpponentState=" + this.c + ", opponentPipState=" + this.o + ")";
    }
}
