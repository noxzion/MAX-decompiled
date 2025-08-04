package defpackage;

/* loaded from: classes2.dex */
public final class evc {
    public final boolean a;
    public final boolean b;

    public evc(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof evc)) {
            return false;
        }
        evc evcVar = (evc) obj;
        return this.a == evcVar.a && this.b == evcVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectAlbumMode(onlyPhotoAlbums=");
        sb.append(this.a);
        sb.append(", showEmptyAlbums=");
        return hr1.j(sb, this.b, ")");
    }
}
