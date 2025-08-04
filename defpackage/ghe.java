package defpackage;

/* loaded from: classes2.dex */
public final class ghe {
    public final int a;
    public final int b;
    public final int c;

    public ghe(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ghe)) {
            return false;
        }
        ghe gheVar = (ghe) obj;
        return this.a == gheVar.a && this.b == gheVar.b && this.c == gheVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextsUiModel(titleRes=");
        sb.append(this.a);
        sb.append(", descriptionRes=");
        sb.append(this.b);
        sb.append(", buttonRes=");
        return wn6.j(sb, this.c, ")");
    }
}
