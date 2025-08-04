package defpackage;

/* loaded from: classes2.dex */
public final class bu0 {
    public final int a;
    public final int b;

    public bu0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu0)) {
            return false;
        }
        bu0 bu0Var = (bu0) obj;
        return this.a == bu0Var.a && this.b == bu0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonPaddings(horizontalPaddings=");
        sb.append(this.a);
        sb.append(", verticalPaddings=");
        return wn6.j(sb, this.b, ")");
    }
}
