package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class fn3 extends nrc {
    public final long A0;
    public final CharSequence X;
    public final boolean Y;
    public final boolean Z;
    public final long c;
    public final CharSequence o;
    public final List w0;
    public final Uri x0;
    public final CharSequence y0;
    public final int z0;

    public fn3(long j, CharSequence charSequence, CharSequence charSequence2, boolean z, boolean z2, List list, Uri uri, CharSequence charSequence3) {
        super(3, list);
        this.c = j;
        this.o = charSequence;
        this.X = charSequence2;
        this.Y = z;
        this.Z = z2;
        this.w0 = list;
        this.x0 = uri;
        this.y0 = charSequence3;
        this.z0 = f2a.m;
        this.A0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fn3)) {
            return false;
        }
        fn3 fn3Var = (fn3) obj;
        return this.c == fn3Var.c && hhd.f(this.o, fn3Var.o) && hhd.f(this.X, fn3Var.X) && this.Y == fn3Var.Y && this.Z == fn3Var.Z && hhd.f(this.w0, fn3Var.w0) && hhd.f(this.x0, fn3Var.x0) && hhd.f(this.y0, fn3Var.y0);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.A0;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.c) * 31;
        CharSequence charSequence = this.o;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        CharSequence charSequence2 = this.X;
        int iF = c3d.f(this.w0, th2.f(th2.f((iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31, 31, this.Y), 31, this.Z), 31);
        Uri uri = this.x0;
        return this.y0.hashCode() + th2.f((iF + (uri == null ? 0 : uri.hashCode())) * 31, 31, false);
    }

    @Override // defpackage.nrc
    public final boolean k(nrc nrcVar) {
        return equals((fn3) nrcVar);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.z0;
    }

    @Override // defpackage.nrc
    public final boolean m(nrc nrcVar) {
        return this.A0 == nrcVar.getItemId();
    }

    public final String toString() {
        return "ContactSearchModel(id=" + this.c + ", title=" + ((Object) this.o) + ", subtitle=" + ((Object) this.X) + ", isOnline=" + this.Y + ", isVerified=" + this.Z + ", contactHighlights=" + this.w0 + ", avatar=" + this.x0 + ", selected=false, abbreviation=" + ((Object) this.y0) + ")";
    }
}
