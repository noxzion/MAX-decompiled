package defpackage;

/* loaded from: classes2.dex */
public final class ts {
    public final w2d a;
    public final fz0 b;

    public ts(w2d w2dVar, fz0 fz0Var) {
        this.a = w2dVar;
        this.b = fz0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ts)) {
            return false;
        }
        ts tsVar = (ts) obj;
        return hhd.f(this.a, tsVar.a) && hhd.f(this.b, tsVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StartAsrRecord(sessionRoomId=" + this.a + ", callAsrInfo=" + this.b + ")";
    }
}
