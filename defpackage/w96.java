package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class w96 extends nrc {
    public final int A0;
    public final long B0;
    public final Uri X;
    public final q1b Y;
    public final q1b Z;
    public final long c;
    public final CharSequence o;
    public final List w0;
    public final boolean x0;
    public final CharSequence y0;
    public final boolean z0;

    public w96(long j, String str, Uri uri, q1b q1bVar, q1b q1bVar2, List list, boolean z, CharSequence charSequence, boolean z2) {
        super(2, list);
        this.c = j;
        this.o = str;
        this.X = uri;
        this.Y = q1bVar;
        this.Z = q1bVar2;
        this.w0 = list;
        this.x0 = z;
        this.y0 = charSequence;
        this.z0 = z2;
        this.A0 = f2a.o;
        this.B0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w96)) {
            return false;
        }
        w96 w96Var = (w96) obj;
        return this.c == w96Var.c && hhd.f(this.o, w96Var.o) && hhd.f(this.X, w96Var.X) && hhd.f(this.Y, w96Var.Y) && hhd.f(this.Z, w96Var.Z) && hhd.f(this.w0, w96Var.w0) && this.x0 == w96Var.x0 && hhd.f(this.y0, w96Var.y0) && this.z0 == w96Var.z0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.B0;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.c) * 31;
        CharSequence charSequence = this.o;
        int iHashCode2 = (iHashCode + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        Uri uri = this.X;
        return Boolean.hashCode(this.z0) + me4.f(this.y0, th2.f(c3d.f(this.w0, (this.Z.hashCode() + ((this.Y.hashCode() + ((iHashCode2 + (uri != null ? uri.hashCode() : 0)) * 31)) * 31)) * 31, 31), 31, this.x0), 31);
    }

    @Override // defpackage.nrc
    public final boolean k(nrc nrcVar) {
        return equals((w96) nrcVar);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.A0;
    }

    @Override // defpackage.nrc
    public final boolean m(nrc nrcVar) {
        return nrcVar.getItemId() == this.B0;
    }

    public final String toString() {
        return "GlobalChatSearchModel(id=" + this.c + ", lastMessageTime=" + ((Object) this.o) + ", avatar=" + this.X + ", preProcessedTitle=" + this.Y + ", preProcessedSubtitle=" + this.Z + ", titleHighlights=" + this.w0 + ", isChannel=" + this.x0 + ", abbreviation=" + ((Object) this.y0) + ", isVerified=" + this.z0 + ")";
    }
}
