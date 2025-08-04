package defpackage;

/* loaded from: classes2.dex */
public final class hu4 {
    public final int a;
    public final int b;
    public final int c;

    public hu4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hu4)) {
            return false;
        }
        hu4 hu4Var = (hu4) obj;
        return this.a == hu4Var.a && this.b == hu4Var.b && this.c == hu4Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmojiLocation(spriteIndex=");
        sb.append(this.a);
        sb.append(", x=");
        sb.append(this.b);
        sb.append(", y=");
        return wn6.j(sb, this.c, ")");
    }
}
