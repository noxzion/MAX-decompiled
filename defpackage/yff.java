package defpackage;

/* loaded from: classes2.dex */
public final class yff implements cgf {
    public final String a;
    public final String b;
    public final stf c;

    public yff(stf stfVar, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = stfVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yff)) {
            return false;
        }
        yff yffVar = (yff) obj;
        return hhd.f(this.a, yffVar.a) && hhd.f(this.b, yffVar.b) && hhd.f(this.c, yffVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        stf stfVar = this.c;
        return iHashCode2 + (stfVar != null ? stfVar.hashCode() : 0);
    }

    public final String toString() {
        return "AuthBiometry(title=" + this.a + ", reason=" + this.b + ", cryptoObject=" + this.c + ")";
    }
}
