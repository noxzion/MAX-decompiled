package defpackage;

/* loaded from: classes.dex */
public final class a1f {
    public final int a;
    public final int b;

    public a1f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a1f)) {
            return false;
        }
        a1f a1fVar = (a1f) obj;
        return this.a == a1fVar.a && this.b == a1fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VerificationMarkColors(markColor=");
        sb.append(this.a);
        sb.append(", bgColor=");
        return wn6.j(sb, this.b, ")");
    }
}
