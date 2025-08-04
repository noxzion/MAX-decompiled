package defpackage;

import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class jh8 extends rh8 {
    public final String X;
    public final String Y;
    public final String Z;
    public final long a;
    public final long b;
    public final long c;
    public final String o;
    public final String w0;
    public final zqd x0;
    public final int y0;

    public jh8(long j, long j2, long j3, String str, String str2, String str3, String str4, String str5, grd grdVar) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.o = str;
        this.X = str2;
        this.Y = str3;
        this.Z = str4;
        this.w0 = str5;
        this.x0 = grdVar;
        Parcelable.Creator<ie2> creator = ie2.CREATOR;
        this.y0 = 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh8)) {
            return false;
        }
        jh8 jh8Var = (jh8) obj;
        return this.a == jh8Var.a && this.b == jh8Var.b && this.c == jh8Var.c && hhd.f(this.o, jh8Var.o) && hhd.f(this.X, jh8Var.X) && hhd.f(this.Y, jh8Var.Y) && hhd.f(this.Z, jh8Var.Z) && hhd.f(this.w0, jh8Var.w0) && hhd.f(this.x0, jh8Var.x0);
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
        return this.x0.hashCode() + me4.d(me4.d(me4.d(me4.d(me4.d(sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.o), 31, this.X), 31, this.Y), 31, this.Z), 31, this.w0);
    }

    @Override // defpackage.rh8
    public final long j() {
        return this.b;
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.y0;
    }

    public final String toString() {
        return "Audio(itemId=" + this.a + ", messageId=" + this.b + ", attachId=" + this.c + ", attachLocalId=" + this.o + ", audioUrl=" + this.X + ", audioArtist=" + this.Y + ", subtitle=" + this.Z + ", playerTitle=" + this.w0 + ", state=" + this.x0 + ")";
    }
}
