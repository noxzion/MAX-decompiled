package defpackage;

/* loaded from: classes2.dex */
public final class y6b {
    public final boolean a;
    public final boolean b;

    public y6b(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public static y6b a(y6b y6bVar, boolean z) {
        boolean z2 = y6bVar.b;
        y6bVar.getClass();
        return new y6b(z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y6b)) {
            return false;
        }
        y6b y6bVar = (y6b) obj;
        return this.a == y6bVar.a && this.b == y6bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "State(isChecked=" + this.a + ", isEnabled=" + this.b + ")";
    }
}
