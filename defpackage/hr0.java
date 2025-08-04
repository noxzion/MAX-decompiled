package defpackage;

/* loaded from: classes2.dex */
public final class hr0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public hr0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr0)) {
            return false;
        }
        hr0 hr0Var = (hr0) obj;
        return this.a == hr0Var.a && this.b == hr0Var.b && this.c == hr0Var.c && this.d == hr0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleTextReactionColors(insideMy=");
        sb.append(this.a);
        sb.append(", insideOthers=");
        sb.append(this.b);
        sb.append(", outsideMy=");
        sb.append(this.c);
        sb.append(", outsideOthers=");
        return wn6.j(sb, this.d, ")");
    }
}
