package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final class mjb {
    public final CharSequence a;
    public final CharSequence b;
    public final Bitmap c;

    public mjb(String str, String str2, Bitmap bitmap) {
        this.a = str;
        this.b = str2;
        this.c = bitmap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mjb)) {
            return false;
        }
        mjb mjbVar = (mjb) obj;
        return hhd.f(this.a, mjbVar.a) && hhd.f(this.b, mjbVar.b) && hhd.f(this.c, mjbVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        CharSequence charSequence = this.b;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Bitmap bitmap = this.c;
        return iHashCode2 + (bitmap != null ? bitmap.hashCode() : 0);
    }

    public final String toString() {
        return "QrCodeData(name=" + ((Object) this.a) + ", shortName=" + ((Object) this.b) + ", qrCode=" + this.c + ")";
    }
}
