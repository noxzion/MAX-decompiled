package defpackage;

/* loaded from: classes.dex */
public final class ls3 {
    public static final ls3 d = new ls3();
    public final int a;
    public final int b;
    public final boolean c;

    public /* synthetic */ ls3() {
        this(0, 0, true);
    }

    public static ls3 a(ls3 ls3Var, int i, int i2, boolean z, int i3) {
        if ((i3 & 1) != 0) {
            i = ls3Var.a;
        }
        if ((i3 & 2) != 0) {
            i2 = ls3Var.b;
        }
        if ((i3 & 4) != 0) {
            z = ls3Var.c;
        }
        ls3Var.getClass();
        return new ls3(i, i2, z);
    }

    public final int b() {
        return this.a + this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ls3)) {
            return false;
        }
        ls3 ls3Var = (ls3) obj;
        return this.a == ls3Var.a && this.b == ls3Var.b && this.c == ls3Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ControlState(heightView=");
        sb.append(this.a);
        sb.append(", inset=");
        sb.append(this.b);
        sb.append(", isVisible=");
        return hr1.j(sb, this.c, ")");
    }

    public ls3(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }
}
