package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class bn1 {
    public final raf a;
    public final List b;
    public final bue c;
    public final a97 d;
    public final boolean e;
    public final mc0 f;

    public bn1(raf rafVar, List list, bue bueVar, a97 a97Var, boolean z, mc0 mc0Var) {
        this.a = rafVar;
        this.b = list;
        this.c = bueVar;
        this.d = a97Var;
        this.e = z;
        this.f = mc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn1)) {
            return false;
        }
        bn1 bn1Var = (bn1) obj;
        return this.a == bn1Var.a && hhd.f(this.b, bn1Var.b) && hhd.f(this.c, bn1Var.c) && hhd.f(this.d, bn1Var.d) && this.e == bn1Var.e && hhd.f(this.f, bn1Var.f);
    }

    public final int hashCode() {
        int iF = c3d.f(this.b, this.a.hashCode() * 31, 31);
        bue bueVar = this.c;
        int iHashCode = (iF + (bueVar == null ? 0 : bueVar.hashCode())) * 31;
        a97 a97Var = this.d;
        int iF2 = th2.f((iHashCode + (a97Var == null ? 0 : a97Var.hashCode())) * 31, 31, this.e);
        mc0 mc0Var = this.f;
        return iF2 + (mc0Var != null ? mc0Var.hashCode() : 0);
    }

    public final String toString() {
        return "CallViewState(activeMode=" + this.a + ", modes=" + this.b + ", unavailableCallState=" + this.c + ", labelSpeakerState=" + this.d + ", isGroupCall=" + this.e + ", mainSpeakerAvatar=" + this.f + ")";
    }
}
