package defpackage;

/* loaded from: classes2.dex */
public final class o46 {
    public final n46 a;
    public int b;
    public boolean c;
    public final boolean d;

    public o46(n46 n46Var, int i, boolean z, boolean z2) {
        this.a = n46Var;
        this.b = i;
        this.c = z;
        this.d = z2;
    }

    public static o46 a(o46 o46Var, int i, boolean z, int i2) {
        n46 n46Var = o46Var.a;
        if ((i2 & 4) != 0) {
            z = o46Var.c;
        }
        boolean z2 = o46Var.d;
        o46Var.getClass();
        return new o46(n46Var, i, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o46)) {
            return false;
        }
        o46 o46Var = (o46) obj;
        return hhd.f(this.a, o46Var.a) && this.b == o46Var.b && this.c == o46Var.c && this.d == o46Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f(c3d.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "GalleryAlbum(type=" + this.a + ", totalCount=" + this.b + ", isLoaded=" + this.c + ", hasImages=" + this.d + ")";
    }
}
