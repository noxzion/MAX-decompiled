package defpackage;

/* loaded from: classes2.dex */
public final class w53 {
    public final int a;
    public final int b;

    public w53(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w53)) {
            return false;
        }
        w53 w53Var = (w53) obj;
        return this.a == w53Var.a && this.b == w53Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(-520093697) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommonTextColors(capsule=");
        sb.append(this.a);
        sb.append(", capsuleSecondary=");
        return wn6.j(sb, this.b, ", fileType=-520093697)");
    }
}
