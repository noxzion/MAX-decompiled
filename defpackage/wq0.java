package defpackage;

/* loaded from: classes2.dex */
public final class wq0 {
    public final int a;
    public final int b;
    public final int c;

    public wq0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq0)) {
            return false;
        }
        wq0 wq0Var = (wq0) obj;
        return this.a == wq0Var.a && this.b == wq0Var.b && this.c == wq0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BubbleBackgroundBotButtonColors(default=");
        sb.append(this.a);
        sb.append(", loading=");
        sb.append(this.b);
        sb.append(", pressed=");
        return wn6.j(sb, this.c, ")");
    }
}
