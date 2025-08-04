package defpackage;

/* loaded from: classes2.dex */
public final class zuf {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public zuf(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zuf)) {
            return false;
        }
        zuf zufVar = (zuf) obj;
        return this.a == zufVar.a && this.b == zufVar.b && this.c == zufVar.c && this.d == zufVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WritebarBackgroundColors(surface=");
        sb.append(this.a);
        sb.append(", input=");
        sb.append(this.b);
        sb.append(", emojiArea=");
        sb.append(this.c);
        sb.append(", neutralFade=");
        return wn6.j(sb, this.d, ")");
    }
}
