package defpackage;

/* loaded from: classes2.dex */
public final class t53 {
    public final int a;
    public final int b;

    public t53(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t53)) {
            return false;
        }
        t53 t53Var = (t53) obj;
        return this.a == t53Var.a && this.b == t53Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommonStatesIconDisabledColors(negative=");
        sb.append(this.a);
        sb.append(", themed=");
        return wn6.j(sb, this.b, ")");
    }
}
