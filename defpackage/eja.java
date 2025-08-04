package defpackage;

/* loaded from: classes2.dex */
public final class eja {
    public static final eja e = new eja(null, 0 == true ? 1 : 0, 15);
    public final vwa a;
    public final int b;
    public final uld c;
    public final Long d;

    public eja(vwa vwaVar, int i, uld uldVar, Long l) {
        this.a = vwaVar;
        this.b = i;
        this.c = uldVar;
        this.d = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eja)) {
            return false;
        }
        eja ejaVar = (eja) obj;
        return this.a == ejaVar.a && this.b == ejaVar.b && this.c == ejaVar.c && hhd.f(this.d, ejaVar.d);
    }

    public final int hashCode() {
        vwa vwaVar = this.a;
        int iHashCode = (vwaVar == null ? 0 : vwaVar.hashCode()) * 31;
        int i = this.b;
        int iT = (iHashCode + (i == 0 ? 0 : hr1.t(i))) * 31;
        uld uldVar = this.c;
        int iHashCode2 = (iT + (uldVar == null ? 0 : uldVar.hashCode())) * 31;
        Long l = this.d;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params(pipType=");
        sb.append(this.a);
        sb.append(", navReason=");
        int i = this.b;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "PIP_CLOSE" : "FOLDER_CHANGE" : "LINK" : "PUSH_NOTIFICATION");
        sb.append(", sourceType=");
        sb.append(this.c);
        sb.append(", sourceId=");
        sb.append(this.d);
        sb.append(")");
        return sb.toString();
    }

    public /* synthetic */ eja(uld uldVar, Long l, int i) {
        this(null, 0, (i & 4) != 0 ? null : uldVar, (i & 8) != 0 ? null : l);
    }
}
