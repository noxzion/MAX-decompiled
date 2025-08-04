package defpackage;

/* loaded from: classes.dex */
public final class eoc {
    public static final eoc d = new eoc(foc.o, null, false);
    public final foc a;
    public final aoc b;
    public final boolean c;

    public eoc(foc focVar, aoc aocVar, boolean z) {
        this.a = focVar;
        this.b = aocVar;
        this.c = z;
    }

    public static eoc a(eoc eocVar, foc focVar, aoc aocVar, boolean z, int i) {
        if ((i & 1) != 0) {
            focVar = eocVar.a;
        }
        if ((i & 2) != 0) {
            aocVar = eocVar.b;
        }
        if ((i & 4) != 0) {
            z = eocVar.c;
        }
        eocVar.getClass();
        return new eoc(focVar, aocVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eoc)) {
            return false;
        }
        eoc eocVar = (eoc) obj;
        return this.a == eocVar.a && hhd.f(this.b, eocVar.b) && this.c == eocVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        aoc aocVar = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (aocVar == null ? 0 : aocVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScreenRecordData(state=");
        sb.append(this.a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", isApproved=");
        return hr1.j(sb, this.c, ")");
    }
}
