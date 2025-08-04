package defpackage;

/* loaded from: classes2.dex */
public final class j56 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final hbc f;
    public final boolean g = false;
    public final hbc h;

    public j56(int i, int i2, int i3, int i4, int i5, hbc hbcVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = hbcVar;
        this.h = i5 <= 0 ? null : new hbc(0.0f, i5, i5, 12);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j56)) {
            return false;
        }
        j56 j56Var = (j56) obj;
        return this.a == j56Var.a && this.b == j56Var.b && this.c == j56Var.c && this.d == j56Var.d && this.e == j56Var.e && hhd.f(this.f, j56Var.f) && this.g == j56Var.g;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.g) + ((this.f.hashCode() + c3d.d(this.e, c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryUiOptions(cellSize=");
        sb.append(this.a);
        sb.append(", threshold=");
        sb.append(this.b);
        sb.append(", spanCount=");
        sb.append(this.c);
        sb.append(", spanSpacing=");
        sb.append(this.d);
        sb.append(", thumbnailSize=");
        sb.append(this.e);
        sb.append(", albumsCoverResizeOptions=");
        sb.append(this.f);
        sb.append(", isItemAnimatorEnabled=");
        return hr1.j(sb, this.g, ")");
    }
}
