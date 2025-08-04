package defpackage;

/* loaded from: classes2.dex */
public final class fr0 {
    public final int a;
    public final int b;
    public final int c;

    public fr0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fr0)) {
            return false;
        }
        fr0 fr0Var = (fr0) obj;
        return this.a == fr0Var.a && this.b == fr0Var.b && this.c == fr0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleStrokeColors(reply=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", neutralSecondary=");
        return wn6.j(sb, this.c, ")");
    }
}
