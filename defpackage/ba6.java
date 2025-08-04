package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class ba6 extends nrc {
    public final List A0;
    public final int B0;
    public final long C0;
    public final q1b X;
    public final q1b Y;
    public final boolean Z;
    public final long c;
    public final CharSequence o;
    public final boolean w0;
    public final Uri x0;
    public final l2b y0;
    public final uj3 z0;

    public ba6(long j, String str, q1b q1bVar, q1b q1bVar2, boolean z, boolean z2, Uri uri, l2b l2bVar, uj3 uj3Var, List list) {
        super(4, list);
        this.c = j;
        this.o = str;
        this.X = q1bVar;
        this.Y = q1bVar2;
        this.Z = z;
        this.w0 = z2;
        this.x0 = uri;
        this.y0 = l2bVar;
        this.z0 = uj3Var;
        this.A0 = list;
        this.B0 = f2a.p;
        this.C0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ba6)) {
            return false;
        }
        ba6 ba6Var = (ba6) obj;
        return this.c == ba6Var.c && hhd.f(this.o, ba6Var.o) && hhd.f(this.X, ba6Var.X) && hhd.f(this.Y, ba6Var.Y) && this.Z == ba6Var.Z && this.w0 == ba6Var.w0 && hhd.f(this.x0, ba6Var.x0) && hhd.f(this.y0, ba6Var.y0) && hhd.f(this.z0, ba6Var.z0) && hhd.f(this.A0, ba6Var.A0);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.C0;
    }

    public final int hashCode() {
        int iF = th2.f(th2.f((this.Y.hashCode() + ((this.X.hashCode() + me4.f(this.o, Long.hashCode(this.c) * 31, 31)) * 31)) * 31, 31, this.Z), 31, this.w0);
        Uri uri = this.x0;
        return Boolean.hashCode(false) + c3d.f(this.A0, (this.z0.hashCode() + ((this.y0.hashCode() + ((iF + (uri == null ? 0 : uri.hashCode())) * 31)) * 31)) * 31, 31);
    }

    @Override // defpackage.nrc
    public final boolean k(nrc nrcVar) {
        return equals((ba6) nrcVar);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.B0;
    }

    @Override // defpackage.nrc
    public final boolean m(nrc nrcVar) {
        return this.C0 == nrcVar.getItemId();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GlobalContactSearchModel(id=");
        sb.append(this.c);
        sb.append(", abbreviation=");
        sb.append((Object) this.o);
        sb.append(", title=");
        sb.append(this.X);
        sb.append(", subtitle=");
        sb.append(this.Y);
        sb.append(", isOnline=");
        sb.append(this.Z);
        sb.append(", isVerified=");
        sb.append(this.w0);
        sb.append(", avatar=");
        sb.append(this.x0);
        sb.append(", presence=");
        sb.append(this.y0);
        sb.append(", contactInfo=");
        sb.append(this.z0);
        sb.append(", contactHighlights=");
        return hr1.i(sb, this.A0, ", selected=false)");
    }
}
