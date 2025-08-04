package defpackage;

/* loaded from: classes2.dex */
public final class qec {
    public final ge1 a;
    public final String b;
    public final w2d c;

    public qec(ge1 ge1Var, String str, w2d w2dVar) {
        this.a = ge1Var;
        this.b = str;
        this.c = w2dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qec)) {
            return false;
        }
        qec qecVar = (qec) obj;
        return hhd.f(this.a, qecVar.a) && hhd.f(this.b, qecVar.b) && hhd.f(this.c, qecVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "RoomSignalingUrlSharingInfo(initiator=" + this.a + ", url=" + this.b + ", roomId=" + this.c + ")";
    }
}
