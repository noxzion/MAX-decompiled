package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class ira implements pg7 {
    public final Uri X;
    public final boolean Y;
    public final boolean Z;
    public final long a;
    public final long b;
    public final CharSequence c;
    public final mge o;
    public final zta w0;
    public final CharSequence x0;
    public final boolean y0;
    public final long z0;

    public ira(long j, long j2, CharSequence charSequence, mge mgeVar, Uri uri, boolean z, boolean z2, zta ztaVar, CharSequence charSequence2, boolean z3) {
        this.a = j;
        this.b = j2;
        this.c = charSequence;
        this.o = mgeVar;
        this.X = uri;
        this.Y = z;
        this.Z = z2;
        this.w0 = ztaVar;
        this.x0 = charSequence2;
        this.y0 = z3;
        this.z0 = ztaVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ira)) {
            return false;
        }
        ira iraVar = (ira) obj;
        return this.a == iraVar.a && this.b == iraVar.b && hhd.f(this.c, iraVar.c) && hhd.f(this.o, iraVar.o) && hhd.f(this.X, iraVar.X) && this.Y == iraVar.Y && this.Z == iraVar.Z && hhd.f(this.w0, iraVar.w0) && hhd.f(this.x0, iraVar.x0) && this.y0 == iraVar.y0;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.z0 == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.z0;
    }

    public final int hashCode() {
        int iF = me4.f(this.c, sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31);
        mge mgeVar = this.o;
        int iHashCode = (iF + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31;
        Uri uri = this.X;
        return Boolean.hashCode(this.y0) + me4.f(this.x0, (this.w0.hashCode() + th2.f(th2.f((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31, 31, this.Y), 31, this.Z)) * 31, 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        ira iraVar = pg7Var instanceof ira ? (ira) pg7Var : null;
        if (iraVar == null) {
            return null;
        }
        boolean z = this.Y;
        boolean z2 = iraVar.Y;
        if (z != z2) {
            return new hra(z2);
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PickerChatListItem(id=");
        sb.append(this.a);
        sb.append(", avatarSourceId=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append((Object) this.c);
        sb.append(", subtitle=");
        sb.append(this.o);
        sb.append(", avatar=");
        sb.append(this.X);
        sb.append(", isOnline=");
        sb.append(this.Y);
        sb.append(", isVerified=");
        sb.append(this.Z);
        sb.append(", entity=");
        sb.append(this.w0);
        sb.append(", abbreviation=");
        sb.append((Object) this.x0);
        sb.append(", isEnabled=");
        return hr1.j(sb, this.y0, ")");
    }
}
