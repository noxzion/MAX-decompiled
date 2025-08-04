package defpackage;

/* loaded from: classes2.dex */
public final class jj1 {
    public final w2d a;
    public final q2d b;

    public jj1(w2d w2dVar, q2d q2dVar) {
        this.a = w2dVar;
        this.b = q2dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jj1)) {
            return false;
        }
        jj1 jj1Var = (jj1) obj;
        return hhd.f(this.a, jj1Var.a) && hhd.f(this.b, jj1Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        q2d q2dVar = this.b;
        return iHashCode + (q2dVar == null ? 0 : q2dVar.hashCode());
    }

    public final String toString() {
        return "ActiveRoomChangedParams(roomId=" + this.a + ", room=" + this.b + ")";
    }
}
