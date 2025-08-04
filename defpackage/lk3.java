package defpackage;

import android.net.Uri;
import java.util.List;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class lk3 implements pg7 {
    public final boa A0;
    public final Boolean B0;
    public final boolean C0;
    public final int D0;
    public final boolean E0;
    public final int F0;
    public final CharSequence X;
    public final CharSequence Y;
    public final Uri Z;
    public final long a;
    public final CharSequence b;
    public final CharSequence c;
    public final List o;
    public final boolean w0;
    public final boolean x0;
    public final CharSequence y0;
    public final boolean z0;

    public lk3(long j, CharSequence charSequence, CharSequence charSequence2, List list, CharSequence charSequence3, CharSequence charSequence4, Uri uri, boolean z, boolean z2, CharSequence charSequence5, boolean z3, boa boaVar, Boolean bool, boolean z4, int i, boolean z5) {
        this.a = j;
        this.b = charSequence;
        this.c = charSequence2;
        this.o = list;
        this.X = charSequence3;
        this.Y = charSequence4;
        this.Z = uri;
        this.w0 = z;
        this.x0 = z2;
        this.y0 = charSequence5;
        this.z0 = z3;
        this.A0 = boaVar;
        this.B0 = bool;
        this.C0 = z4;
        this.D0 = i;
        this.E0 = z5;
        this.F0 = charSequence4 == null ? p2a.m : p2a.s;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lk3)) {
            return false;
        }
        lk3 lk3Var = (lk3) obj;
        return this.a == lk3Var.a && hhd.f(this.b, lk3Var.b) && hhd.f(this.c, lk3Var.c) && hhd.f(this.o, lk3Var.o) && hhd.f(this.X, lk3Var.X) && hhd.f(this.Y, lk3Var.Y) && hhd.f(this.Z, lk3Var.Z) && this.w0 == lk3Var.w0 && this.x0 == lk3Var.x0 && hhd.f(this.y0, lk3Var.y0) && this.z0 == lk3Var.z0 && hhd.f(this.A0, lk3Var.A0) && hhd.f(this.B0, lk3Var.B0) && this.C0 == lk3Var.C0 && this.D0 == lk3Var.D0 && this.E0 == lk3Var.E0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        int iF = me4.f(this.b, Long.hashCode(this.a) * 31, 31);
        CharSequence charSequence = this.c;
        int iHashCode = (iF + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        List list = this.o;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        CharSequence charSequence2 = this.X;
        int iHashCode3 = (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31;
        CharSequence charSequence3 = this.Y;
        int iHashCode4 = (iHashCode3 + (charSequence3 == null ? 0 : charSequence3.hashCode())) * 31;
        Uri uri = this.Z;
        int iF2 = th2.f(me4.f(this.y0, th2.f(th2.f((iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.w0), 31, this.x0), 31), 31, this.z0);
        boa boaVar = this.A0;
        int iHashCode5 = (iF2 + (boaVar == null ? 0 : boaVar.hashCode())) * 31;
        Boolean bool = this.B0;
        return Boolean.hashCode(this.E0) + c3d.d(this.D0, th2.f((iHashCode5 + (bool != null ? bool.hashCode() : 0)) * 31, 31, this.C0), 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.F0;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        lk3 lk3Var = pg7Var instanceof lk3 ? (lk3) pg7Var : null;
        if (lk3Var == null) {
            return null;
        }
        Boolean bool = this.B0;
        Boolean bool2 = lk3Var.B0;
        if (hhd.f(bool, bool2)) {
            return null;
        }
        return new kk3(bool2);
    }

    public final String toString() {
        return "ContactListItem(id=" + this.a + ", name=" + ((Object) this.b) + ", shortName=" + ((Object) this.c) + ", phones=" + this.o + ", subtitle=" + ((Object) this.X) + ", button=" + ((Object) this.Y) + ", avatar=" + this.Z + ", isOnline=" + this.w0 + ", isVerified=" + this.x0 + ", abbreviation=" + ((Object) this.y0) + ", isSelf=" + this.z0 + ", availablePhone=" + this.A0 + ", isSelected=" + this.B0 + ", hasCallActions=" + this.C0 + ", presence=" + this.D0 + ", isBot=" + this.E0 + ")";
    }

    public /* synthetic */ lk3(long j, CharSequence charSequence, String str, List list, CharSequence charSequence2, CharSequence charSequence3, Uri uri, boolean z, boolean z2, CharSequence charSequence4, boolean z3, boa boaVar, int i, boolean z4, int i2) {
        this(j, charSequence, str, list, charSequence2, charSequence3, uri, z, z2, charSequence4, (i2 & LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) != 0 ? false : z3, (i2 & 2048) != 0 ? null : boaVar, null, false, (i2 & 16384) != 0 ? 0 : i, z4);
    }
}
