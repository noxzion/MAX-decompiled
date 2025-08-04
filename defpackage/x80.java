package defpackage;

import android.util.Size;

/* loaded from: classes.dex */
public final class x80 {
    public cs6 b;
    public final Size d;
    public final int e;
    public final int f;
    public final boolean g;
    public final Size h;
    public final int i;
    public final ir4 j;
    public final ir4 k;
    public ps1 a = new tw1();
    public final cs6 c = null;

    public x80(Size size, int i, int i2, boolean z, ir4 ir4Var, ir4 ir4Var2) {
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.d = size;
        this.e = i;
        this.f = i2;
        this.g = z;
        this.h = null;
        this.i = 35;
        this.j = ir4Var;
        this.k = ir4Var2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof x80)) {
            return false;
        }
        x80 x80Var = (x80) obj;
        if (this.d.equals(x80Var.d) && this.e == x80Var.e && this.f == x80Var.f && this.g == x80Var.g) {
            Size size = x80Var.h;
            Size size2 = this.h;
            if (size2 != null ? size2.equals(size) : size == null) {
                if (this.i == x80Var.i && this.j.equals(x80Var.j) && this.k.equals(x80Var.k)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.d.hashCode() ^ 1000003) * 1000003) ^ this.e) * 1000003) ^ this.f) * 1000003) ^ (this.g ? 1231 : 1237)) * (-721379959);
        Size size = this.h;
        return this.k.hashCode() ^ ((((((iHashCode ^ (size == null ? 0 : size.hashCode())) * 1000003) ^ this.i) * 1000003) ^ this.j.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{size=" + this.d + ", inputFormat=" + this.e + ", outputFormat=" + this.f + ", virtualCamera=" + this.g + ", imageReaderProxyProvider=null, postviewSize=" + this.h + ", postviewImageFormat=" + this.i + ", requestEdge=" + this.j + ", errorEdge=" + this.k + "}";
    }
}
