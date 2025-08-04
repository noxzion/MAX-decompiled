package defpackage;

import android.net.Uri;
import java.util.List;

/* loaded from: classes.dex */
public final class cs8 extends nrc {
    public final long A0;
    public final ym8 X;
    public final i22 Y;
    public final String Z;
    public final Uri c;
    public final List o;
    public final q1b w0;
    public final CharSequence x0;
    public final long y0;
    public final int z0;

    public cs8(Uri uri, List list, ym8 ym8Var, i22 i22Var, String str, q1b q1bVar, CharSequence charSequence, long j) {
        super(5, list);
        this.c = uri;
        this.o = list;
        this.X = ym8Var;
        this.Y = i22Var;
        this.Z = str;
        this.w0 = q1bVar;
        this.x0 = charSequence;
        this.y0 = j;
        this.z0 = f2a.r;
        this.A0 = ym8Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cs8)) {
            return false;
        }
        cs8 cs8Var = (cs8) obj;
        return hhd.f(this.c, cs8Var.c) && hhd.f(this.o, cs8Var.o) && hhd.f(this.X, cs8Var.X) && hhd.f(this.Y, cs8Var.Y) && hhd.f(this.Z, cs8Var.Z) && hhd.f(this.w0, cs8Var.w0) && hhd.f(this.x0, cs8Var.x0) && this.y0 == cs8Var.y0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.A0;
    }

    public final int hashCode() {
        Uri uri = this.c;
        int iHashCode = (this.X.hashCode() + c3d.f(this.o, (uri == null ? 0 : uri.hashCode()) * 31, 31)) * 31;
        i22 i22Var = this.Y;
        int iHashCode2 = (iHashCode + (i22Var == null ? 0 : i22Var.hashCode())) * 31;
        String str = this.Z;
        int iHashCode3 = (this.w0.hashCode() + ((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        CharSequence charSequence = this.x0;
        return Long.hashCode(this.y0) + ((iHashCode3 + (charSequence != null ? charSequence.hashCode() : 0)) * 31);
    }

    @Override // defpackage.nrc
    public final boolean k(nrc nrcVar) {
        cs8 cs8Var = (cs8) nrcVar;
        if (hhd.f(this.c, cs8Var.c)) {
            ym8 ym8Var = this.X;
            long j = ym8Var.c;
            ym8 ym8Var2 = cs8Var.X;
            if (j == ym8Var2.c && hhd.f(ym8Var.Z, ym8Var2.Z) && ym8Var.X == ym8Var2.X) {
                return true;
            }
        }
        return false;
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
        String strS = h2g.s(this.x0);
        StringBuilder sb = new StringBuilder("MessageSearchModel(avatar=");
        sb.append(this.c);
        sb.append(", messageHighlights=");
        sb.append(this.o);
        sb.append(", message=");
        sb.append(this.X);
        sb.append(", chat=");
        sb.append(this.Y);
        sb.append(", feedback=");
        sb.append(this.Z);
        sb.append(", preProcessedText=");
        sb.append(this.w0);
        sb.append(", preProcessedChatTitle=");
        sb.append((Object) strS);
        sb.append(", chatId=");
        sb.append(this.y0);
        sb.append(", viewType=");
        sb.append(this.z0);
        sb.append(", itemId=");
        return wn6.k(sb, this.A0, ")");
    }
}
