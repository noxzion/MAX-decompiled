package defpackage;

/* loaded from: classes2.dex */
public final class br0 {
    public final int a;
    public final int b;

    public br0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br0)) {
            return false;
        }
        br0 br0Var = (br0) obj;
        return this.a == br0Var.a && this.b == br0Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleBackgroundFocusTransparentColors(min=");
        sb.append(this.a);
        sb.append(", max=");
        return wn6.j(sb, this.b, ")");
    }
}
