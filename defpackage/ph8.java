package defpackage;

import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ph8 extends rh8 {
    public final String X;
    public final CharSequence Y;
    public final CharSequence Z;
    public final long a;
    public final long b;
    public final long c;
    public final String o;
    public final int w0;

    public ph8(long j, long j2, long j3, String str, String str2, CharSequence charSequence, CharSequence charSequence2) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.o = str;
        this.X = str2;
        this.Y = charSequence;
        this.Z = charSequence2;
        Parcelable.Creator<ie2> creator = ie2.CREATOR;
        this.w0 = 2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ph8)) {
            return false;
        }
        ph8 ph8Var = (ph8) obj;
        return this.a == ph8Var.a && this.b == ph8Var.b && this.c == ph8Var.c && hhd.f(this.o, ph8Var.o) && hhd.f(this.X, ph8Var.X) && hhd.f(this.Y, ph8Var.Y) && hhd.f(this.Z, ph8Var.Z);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    @Override // defpackage.rh8
    public final long h() {
        return this.c;
    }

    public final int hashCode() {
        int iM = sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.o;
        int iD = me4.d((iM + (str == null ? 0 : str.hashCode())) * 31, 31, this.X);
        CharSequence charSequence = this.Y;
        int iHashCode = (iD + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.Z;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    @Override // defpackage.rh8
    public final long j() {
        return this.b;
    }

    @Override // defpackage.pg7
    public final int l() {
        return this.w0;
    }

    public final String toString() {
        return "Link(itemId=" + this.a + ", messageId=" + this.b + ", attachId=" + this.c + ", previewUrl=" + this.o + ", title=" + this.X + ", subtitle=" + ((Object) this.Y) + ", link=" + ((Object) this.Z) + ")";
    }
}
