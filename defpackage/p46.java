package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class p46 implements pg7 {
    public final o46 a;
    public final Uri b;
    public final boolean c;
    public final long o;

    public p46(o46 o46Var, Uri uri, boolean z) {
        this.a = o46Var;
        this.b = uri;
        this.c = z;
        this.o = o46Var.a.b().hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p46)) {
            return false;
        }
        p46 p46Var = (p46) obj;
        return hhd.f(this.a, p46Var.a) && hhd.f(this.b, p46Var.b) && this.c == p46Var.c;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.o;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Uri uri = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GalleryAlbumUiItem(album=");
        sb.append(this.a);
        sb.append(", cover=");
        sb.append(this.b);
        sb.append(", isSelected=");
        return hr1.j(sb, this.c, ")");
    }
}
