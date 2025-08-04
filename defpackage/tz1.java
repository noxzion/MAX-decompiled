package defpackage;

/* loaded from: classes2.dex */
public final class tz1 implements uz1 {
    public final int a;
    public final String b;
    public final mge c;
    public final Integer d;
    public final boolean e;

    public tz1(int i, String str, mge mgeVar, Integer num, boolean z) {
        this.a = i;
        this.b = str;
        this.c = mgeVar;
        this.d = num;
        this.e = z;
    }

    public static tz1 a(tz1 tz1Var, String str, mge mgeVar, Integer num, boolean z, int i) {
        if ((i & 2) != 0) {
            str = tz1Var.b;
        }
        return new tz1(tz1Var.a, str, mgeVar, num, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tz1)) {
            return false;
        }
        tz1 tz1Var = (tz1) obj;
        return this.a == tz1Var.a && hhd.f(this.b, tz1Var.b) && hhd.f(this.c, tz1Var.c) && hhd.f(this.d, tz1Var.d) && this.e == tz1Var.e;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        mge mgeVar = this.c;
        int iHashCode3 = (iHashCode2 + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Contact(title=");
        sb.append(this.a);
        sb.append(", link=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(this.c);
        sb.append(", hintColor=");
        sb.append(this.d);
        sb.append(", hasError=");
        return hr1.j(sb, this.e, ")");
    }
}
