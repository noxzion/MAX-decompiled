package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.List;

/* loaded from: classes.dex */
public final class rn2 extends nrc {
    public final long A0;
    public final q1b B0;
    public final CharSequence C0;
    public final List D0;
    public final boolean E0;
    public final boolean F0;
    public final boolean G0;
    public final boolean H0;
    public final CharSequence I0;
    public final boolean J0;
    public final int K0;
    public final long L0;
    public final boolean X;
    public final boolean Y;
    public final boolean Z;
    public final long c;
    public final boolean o;
    public final CharSequence w0;
    public final int x0;
    public final o32 y0;
    public final Uri z0;

    public rn2(long j, boolean z, boolean z2, boolean z3, boolean z4, String str, int i, o32 o32Var, Uri uri, long j2, q1b q1bVar, CharSequence charSequence, List list, boolean z5, boolean z6, boolean z7, boolean z8, CharSequence charSequence2, boolean z9) {
        super(1, list);
        this.c = j;
        this.o = z;
        this.X = z2;
        this.Y = z3;
        this.Z = z4;
        this.w0 = str;
        this.x0 = i;
        this.y0 = o32Var;
        this.z0 = uri;
        this.A0 = j2;
        this.B0 = q1bVar;
        this.C0 = charSequence;
        this.D0 = list;
        this.E0 = z5;
        this.F0 = z6;
        this.G0 = z7;
        this.H0 = z8;
        this.I0 = charSequence2;
        this.J0 = z9;
        this.K0 = f2a.l;
        this.L0 = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rn2)) {
            return false;
        }
        rn2 rn2Var = (rn2) obj;
        return this.c == rn2Var.c && this.o == rn2Var.o && this.X == rn2Var.X && this.Y == rn2Var.Y && this.Z == rn2Var.Z && hhd.f(this.w0, rn2Var.w0) && this.x0 == rn2Var.x0 && this.y0 == rn2Var.y0 && hhd.f(this.z0, rn2Var.z0) && this.A0 == rn2Var.A0 && hhd.f(this.B0, rn2Var.B0) && hhd.f(this.C0, rn2Var.C0) && hhd.f(this.D0, rn2Var.D0) && this.E0 == rn2Var.E0 && this.F0 == rn2Var.F0 && this.G0 == rn2Var.G0 && this.H0 == rn2Var.H0 && hhd.f(this.I0, rn2Var.I0) && this.J0 == rn2Var.J0;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.L0;
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(th2.f(th2.f(Long.hashCode(this.c) * 31, 31, this.o), 31, this.X), 31, this.Y), 31, this.Z);
        CharSequence charSequence = this.w0;
        int iHashCode = (this.y0.hashCode() + c3d.d(this.x0, (iF + (charSequence == null ? 0 : charSequence.hashCode())) * 31, 31)) * 31;
        Uri uri = this.z0;
        int iHashCode2 = (this.B0.hashCode() + sxe.m((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31, 31, this.A0)) * 31;
        CharSequence charSequence2 = this.C0;
        return Boolean.hashCode(this.J0) + me4.f(this.I0, th2.f(th2.f(th2.f(th2.f(th2.f(c3d.f(this.D0, (iHashCode2 + (charSequence2 == null ? 0 : charSequence2.hashCode())) * 31, 31), 31, this.E0), 31, this.F0), 31, this.G0), 31, this.H0), 31, false), 31);
    }

    @Override // defpackage.nrc
    public final boolean k(nrc nrcVar) {
        return equals((rn2) nrcVar);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.K0;
    }

    @Override // defpackage.nrc
    public final boolean m(nrc nrcVar) {
        return nrcVar.getItemId() == this.L0;
    }

    public final String toString() throws IOException {
        String strS = h2g.s(this.B0.a);
        String strS2 = h2g.s(this.C0);
        String strC0 = o23.c0(this.D0, null, null, null, new hd1(21), 31);
        StringBuilder sb = new StringBuilder("ChatSearchModel(id=");
        sb.append(this.c);
        sb.append(", viewType=");
        sb.append(this.K0);
        sb.append(", itemId=");
        sb.append(this.L0);
        sb.append(", isPinned=");
        sb.append(this.o);
        sb.append(", isMuted=");
        sb.append(this.X);
        sb.append(", hasUnreadReplyOrMention=");
        sb.append(this.Y);
        sb.append(", hasReaction=");
        sb.append(this.Z);
        sb.append(", lastMessageTime=");
        sb.append((Object) this.w0);
        sb.append(", unreadCount=");
        sb.append(this.x0);
        sb.append(", status=");
        sb.append(this.y0);
        sb.append(", avatar=");
        sb.append(this.z0);
        sb.append(", avatarSourceId=");
        sb.append(this.A0);
        sb.append(", preProcessedChatTitle=");
        sb.append((Object) strS);
        sb.append(", subtitle=");
        sb.append((Object) strS2);
        sb.append(", titleHighlights=");
        sb.append(strC0);
        sb.append(", isChannel=");
        sb.append(this.E0);
        sb.append(", highlightTitle=");
        sb.append(this.F0);
        sb.append(", highlightLink=");
        sb.append(this.G0);
        sb.append(", highlightContactName=");
        sb.append(this.H0);
        sb.append(", selected=false, abbreviation=*, isVerified=");
        return hr1.j(sb, this.J0, ")");
    }
}
