package defpackage;

/* loaded from: classes2.dex */
public final class cvf {
    public final int a;
    public final int b;
    public final int c;

    public cvf(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cvf)) {
            return false;
        }
        cvf cvfVar = (cvf) obj;
        return this.a == cvfVar.a && this.b == cvfVar.b && this.c == cvfVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WritebarStrokeColors(themed=");
        sb.append(this.a);
        sb.append(", input=");
        sb.append(this.b);
        sb.append(", areaSeparator=");
        return wn6.j(sb, this.c, ")");
    }
}
