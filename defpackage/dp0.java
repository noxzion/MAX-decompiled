package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class dp0 extends lbe {
    public final List c;
    public final uj3 o;

    public dp0(List list, uj3 uj3Var) {
        this.c = list;
        this.o = uj3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp0)) {
            return false;
        }
        dp0 dp0Var = (dp0) obj;
        return hhd.f(this.c, dp0Var.c) && hhd.f(this.o, dp0Var.o);
    }

    public final int hashCode() {
        int iHashCode = this.c.hashCode() * 31;
        uj3 uj3Var = this.o;
        return iHashCode + (uj3Var == null ? 0 : uj3Var.hashCode());
    }

    @Override // defpackage.eae
    public final String toString() {
        return "Response(botCommands=" + this.c + ", contact=" + this.o + ")";
    }
}
