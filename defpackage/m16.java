package defpackage;

/* loaded from: classes2.dex */
public final class m16 {
    public final String a;
    public final String b;
    public final m16 c;

    public m16(String str, String str2, m16 m16Var) {
        this.a = str;
        this.b = str2;
        this.c = m16Var;
    }

    public static m16 a(m16 m16Var, String str) {
        String str2 = m16Var.a;
        m16 m16Var2 = m16Var.c;
        m16Var.getClass();
        return new m16(str2, str, m16Var2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m16)) {
            return false;
        }
        m16 m16Var = (m16) obj;
        return hhd.f(this.a, m16Var.a) && hhd.f(this.b, m16Var.b) && hhd.f(this.c, m16Var.c);
    }

    public final int hashCode() {
        int iD = me4.d(this.a.hashCode() * 31, 31, this.b);
        m16 m16Var = this.c;
        return iD + (m16Var == null ? 0 : m16Var.hashCode());
    }

    public final String toString() {
        return "Result(normalized=" + this.a + ", original=" + this.b + ", noEmoji=" + this.c + ")";
    }
}
