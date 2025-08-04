package defpackage;

/* loaded from: classes2.dex */
public final class sz1 implements uz1 {
    public final int a;
    public final rz1 b;
    public final String c;
    public final mge d;
    public final Integer e;
    public final boolean f;

    public sz1(int i, rz1 rz1Var, String str, mge mgeVar, Integer num, boolean z) {
        this.a = i;
        this.b = rz1Var;
        this.c = str;
        this.d = mgeVar;
        this.e = num;
        this.f = z;
    }

    public static sz1 a(sz1 sz1Var, String str, mge mgeVar, Integer num, boolean z, int i) {
        if ((i & 4) != 0) {
            str = sz1Var.c;
        }
        String str2 = str;
        if ((i & 32) != 0) {
            z = sz1Var.f;
        }
        return new sz1(sz1Var.a, sz1Var.b, str2, mgeVar, num, z);
    }

    public final boolean b(uz1 uz1Var) {
        if (uz1Var == null || !(uz1Var instanceof sz1)) {
            return false;
        }
        sz1 sz1Var = (sz1) uz1Var;
        return (this.b == sz1Var.b && hhd.f(this.c, sz1Var.c)) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sz1)) {
            return false;
        }
        sz1 sz1Var = (sz1) obj;
        return this.a == sz1Var.a && this.b == sz1Var.b && hhd.f(this.c, sz1Var.c) && hhd.f(this.d, sz1Var.d) && hhd.f(this.e, sz1Var.e) && this.f == sz1Var.f;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        mge mgeVar = this.d;
        int iHashCode3 = (iHashCode2 + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Integer num = this.e;
        return Boolean.hashCode(this.f) + ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Chat(title=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", link=");
        sb.append(this.c);
        sb.append(", hint=");
        sb.append(this.d);
        sb.append(", hintColor=");
        sb.append(this.e);
        sb.append(", hasError=");
        return hr1.j(sb, this.f, ")");
    }

    public /* synthetic */ sz1(rz1 rz1Var, String str) {
        this(i8a.d2, rz1Var, str, null, null, false);
    }
}
