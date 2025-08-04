package defpackage;

/* loaded from: classes2.dex */
public final class zq0 {
    public final int a;
    public final int b;

    public zq0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zq0)) {
            return false;
        }
        zq0 zq0Var = (zq0) obj;
        return this.a == zq0Var.a && this.b == zq0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleBackgroundFocusRegularColors(min=");
        sb.append(this.a);
        sb.append(", max=");
        return wn6.j(sb, this.b, ")");
    }
}
