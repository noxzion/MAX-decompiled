package defpackage;

/* loaded from: classes2.dex */
public final class qz1 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public qz1(int i, boolean z, boolean z2, boolean z3) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
    }

    public static qz1 a(qz1 qz1Var, boolean z, boolean z2, boolean z3, int i) {
        if ((i & 8) != 0) {
            z3 = qz1Var.d;
        }
        return new qz1(qz1Var.a, z, z2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz1)) {
            return false;
        }
        qz1 qz1Var = (qz1) obj;
        return this.a == qz1Var.a && this.b == qz1Var.b && this.c == qz1Var.c && this.d == qz1Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f(th2.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "ChangeLinkScreenState(title=" + this.a + ", hasChanges=" + this.b + ", enabledButton=" + this.c + ", hasProgress=" + this.d + ")";
    }
}
