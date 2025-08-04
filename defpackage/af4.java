package defpackage;

/* loaded from: classes.dex */
public final class af4 {
    public final String a;
    public final String b;
    public final String c;

    public af4(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || af4.class != obj.getClass()) {
            return false;
        }
        af4 af4Var = (af4) obj;
        return oze.a(this.a, af4Var.a) && oze.a(this.b, af4Var.b) && oze.a(this.c, af4Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
