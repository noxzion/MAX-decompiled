package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class hmd {
    public final List a;
    public final ws7 b;
    public final bga c;

    public hmd(List list, ws7 ws7Var, bga bgaVar) {
        this.a = list;
        this.b = ws7Var;
        this.c = bgaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hmd)) {
            return false;
        }
        hmd hmdVar = (hmd) obj;
        return hhd.f(this.a, hmdVar.a) && hhd.f(this.b, hmdVar.b) && hhd.f(this.c, hmdVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ws7 ws7Var = this.b;
        int iHashCode2 = (iHashCode + (ws7Var == null ? 0 : ws7Var.hashCode())) * 31;
        bga bgaVar = this.c;
        return iHashCode2 + (bgaVar != null ? bgaVar.hashCode() : 0);
    }

    public final String toString() {
        return "SpeakerModeState(opponentsPages=" + this.a + ", mainOpponentState=" + this.b + ", opponentPipState=" + this.c + ")";
    }
}
