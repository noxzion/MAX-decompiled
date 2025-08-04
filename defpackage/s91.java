package defpackage;

import android.text.SpannableStringBuilder;

/* loaded from: classes.dex */
public final class s91 implements v91 {
    public final boolean A0;
    public final boolean B0;
    public final boolean C0;
    public final hze D0;
    public final ize E0;
    public final int F0;
    public final mc0 X;
    public final boolean Y;
    public final boolean Z;
    public final le1 a;
    public final String b;
    public final CharSequence c;
    public final String o;
    public final boolean w0;
    public final boolean x0;
    public final boolean y0;
    public final boolean z0;

    public s91(le1 le1Var, String str, SpannableStringBuilder spannableStringBuilder, String str2, mc0 mc0Var, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, hze hzeVar, ize izeVar, int i) {
        this.a = le1Var;
        this.b = str;
        this.c = spannableStringBuilder;
        this.o = str2;
        this.X = mc0Var;
        this.Y = z;
        this.Z = z2;
        this.w0 = z3;
        this.x0 = z4;
        this.y0 = z5;
        this.z0 = z6;
        this.A0 = z7;
        this.B0 = z8;
        this.C0 = z9;
        this.D0 = hzeVar;
        this.E0 = izeVar;
        this.F0 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s91)) {
            return false;
        }
        s91 s91Var = (s91) obj;
        return hhd.f(this.a, s91Var.a) && hhd.f(this.b, s91Var.b) && hhd.f(this.c, s91Var.c) && hhd.f(this.o, s91Var.o) && hhd.f(this.X, s91Var.X) && this.Y == s91Var.Y && this.Z == s91Var.Z && this.w0 == s91Var.w0 && this.x0 == s91Var.x0 && this.y0 == s91Var.y0 && this.z0 == s91Var.z0 && this.A0 == s91Var.A0 && this.B0 == s91Var.B0 && this.C0 == s91Var.C0 && hhd.f(this.D0, s91Var.D0) && this.E0 == s91Var.E0 && this.F0 == s91Var.F0;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return this.a.a == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a.a;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CharSequence charSequence = this.c;
        int iHashCode3 = (iHashCode2 + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str2 = this.o;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        mc0 mc0Var = this.X;
        int iF = th2.f(th2.f(th2.f(th2.f(th2.f(th2.f(th2.f(th2.f(th2.f((iHashCode4 + (mc0Var == null ? 0 : mc0Var.hashCode())) * 31, 31, this.Y), 31, this.Z), 31, this.w0), 31, this.x0), 31, this.y0), 31, this.z0), 31, this.A0), 31, this.B0), 31, this.C0);
        hze hzeVar = this.D0;
        return hr1.t(this.F0) + ((this.E0.hashCode() + ((iF + (hzeVar != null ? hzeVar.hashCode() : 0)) * 31)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 1;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        s91 s91Var = (s91) ((pg7) obj);
        lg7 lg7VarC = hwf.c();
        CharSequence charSequence = this.c;
        CharSequence charSequence2 = s91Var.c;
        boolean zF = hhd.f(charSequence, charSequence2);
        String str = s91Var.o;
        if (!zF || !hhd.f(this.o, str)) {
            lg7VarC.add(new n91((SpannableStringBuilder) charSequence2, str));
        }
        boolean z = this.w0;
        boolean z2 = s91Var.w0;
        if (z != z2) {
            lg7VarC.add(new m91(z2));
        }
        boolean z3 = this.Y;
        boolean z4 = s91Var.Y;
        if (z3 != z4) {
            lg7VarC.add(new p91(z4));
        }
        mc0 mc0Var = this.X;
        mc0 mc0Var2 = s91Var.X;
        if (!hhd.f(mc0Var, mc0Var2)) {
            lg7VarC.add(new k91(mc0Var2));
        }
        ize izeVar = this.E0;
        ize izeVar2 = s91Var.E0;
        if (izeVar != izeVar2) {
            lg7VarC.add(new l91(izeVar2));
        }
        hze hzeVar = this.D0;
        hze hzeVar2 = s91Var.D0;
        if (!hhd.f(hzeVar, hzeVar2)) {
            lg7VarC.add(new q91(hzeVar2));
        }
        boolean z5 = this.z0;
        boolean z6 = s91Var.z0;
        if (z5 != z6) {
            lg7VarC.add(new o91(z6));
        }
        return hwf.a(lg7VarC);
    }

    public final String toString() {
        return "CallOpponentState(opponentId=" + this.a + ", userName=" + this.b + ", userNameWithState=" + ((Object) this.c) + ", userNameAccessibility=" + this.o + ", avatar=" + this.X + ", isTalking=" + this.Y + ", isConnectedOnce=" + this.Z + ", isConnecting=" + this.w0 + ", isVideoEnabled=" + this.x0 + ", isMicrophoneEnabled=" + this.y0 + ", isRaiseHand=" + this.z0 + ", isMe=" + this.A0 + ", isAdmin=" + this.B0 + ", isCreator=" + this.C0 + ", videoState=" + this.D0 + ", buttonAction=" + this.E0 + ", talkingState=" + c3d.p(this.F0) + ")";
    }
}
