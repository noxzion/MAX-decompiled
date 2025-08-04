package defpackage;

/* loaded from: classes2.dex */
public final class cr0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public cr0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cr0)) {
            return false;
        }
        cr0 cr0Var = (cr0) obj;
        return this.a == cr0Var.a && this.b == cr0Var.b && this.c == cr0Var.c && this.d == cr0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleBackgroundReactionColors(insideMy=");
        sb.append(this.a);
        sb.append(", insideOthers=");
        sb.append(this.b);
        sb.append(", outsideMy=");
        sb.append(this.c);
        sb.append(", outsideOthers=");
        return wn6.j(sb, this.d, ")");
    }
}
