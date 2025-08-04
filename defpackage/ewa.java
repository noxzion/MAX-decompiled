package defpackage;

/* loaded from: classes.dex */
public final class ewa {
    public final int a;
    public final int b;

    public ewa(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ewa)) {
            return false;
        }
        ewa ewaVar = (ewa) obj;
        return this.a == ewaVar.a && this.b == ewaVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PipBoundariesOffset(topYOffset=");
        sb.append(this.a);
        sb.append(", bottomYOffset=");
        return wn6.j(sb, this.b, ")");
    }
}
