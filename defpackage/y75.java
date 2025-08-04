package defpackage;

import android.net.Uri;
import java.util.BitSet;

/* loaded from: classes.dex */
public final class y75 implements pg7 {
    public final CharSequence X;
    public final CharSequence Y;
    public final boolean Z;
    public final long a;
    public final Uri b;
    public final boolean c;
    public final boolean o;
    public final CharSequence w0;

    public y75(long j, Uri uri, boolean z, boolean z2, CharSequence charSequence, CharSequence charSequence2, boolean z3, CharSequence charSequence3) {
        this.a = j;
        this.b = uri;
        this.c = z;
        this.o = z2;
        this.X = charSequence;
        this.Y = charSequence2;
        this.Z = z3;
        this.w0 = charSequence3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y75)) {
            return false;
        }
        y75 y75Var = (y75) obj;
        return this.a == y75Var.a && hhd.f(this.b, y75Var.b) && this.c == y75Var.c && this.o == y75Var.o && hhd.f(this.X, y75Var.X) && hhd.f(this.Y, y75Var.Y) && this.Z == y75Var.Z && hhd.f(this.w0, y75Var.w0);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Uri uri = this.b;
        int iF = me4.f(this.X, th2.f(th2.f((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.c), 31, this.o), 31);
        CharSequence charSequence = this.Y;
        return this.w0.hashCode() + th2.f((iF + (charSequence != null ? charSequence.hashCode() : 0)) * 31, 31, this.Z);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        int i = this.Z ? f2a.u : f2a.v;
        int i2 = qp2.a;
        return i;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        x75 x75Var = null;
        y75 y75Var = pg7Var instanceof y75 ? (y75) pg7Var : null;
        if (y75Var != null) {
            x75Var = new x75(7);
            boolean zF = hhd.f(this.b, y75Var.b);
            BitSet bitSet = (BitSet) x75Var.b;
            bitSet.set(0, !zF);
            bitSet.set(1, this.c != y75Var.c);
            bitSet.set(2, !hhd.f(this.X, y75Var.X));
            bitSet.set(3, !hhd.f(this.Y, y75Var.Y));
            bitSet.set(4, this.Z != y75Var.Z);
            bitSet.set(5, !hhd.f(this.w0, y75Var.w0));
            bitSet.set(6, this.o != y75Var.o);
        }
        return x75Var;
    }

    public final String toString() {
        return "FakeChatModel(contactId=" + this.a + ", avatar=" + this.b + ", isOnline=" + this.c + ", isVerified=" + this.o + ", title=" + ((Object) this.X) + ", subtitle=" + ((Object) this.Y) + ", isRegistered=" + this.Z + ", abbreviation=" + ((Object) this.w0) + ")";
    }
}
