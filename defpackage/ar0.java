package defpackage;

/* loaded from: classes2.dex */
public final class ar0 {
    public final int a;
    public final int b;

    public ar0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ar0)) {
            return false;
        }
        ar0 ar0Var = (ar0) obj;
        return this.a == ar0Var.a && this.b == ar0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleBackgroundFocusSingleMediaColors(min=");
        sb.append(this.a);
        sb.append(", max=");
        return wn6.j(sb, this.b, ")");
    }
}
