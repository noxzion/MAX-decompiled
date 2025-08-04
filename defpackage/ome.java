package defpackage;

/* loaded from: classes.dex */
public final class ome {
    public final boolean a;
    public final boolean b;
    public final raf c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final gme i;

    public ome(boolean z, boolean z2, raf rafVar, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, gme gmeVar) {
        this.a = z;
        this.b = z2;
        this.c = rafVar;
        this.d = z3;
        this.e = z4;
        this.f = z5;
        this.g = z6;
        this.h = z7;
        this.i = gmeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ome)) {
            return false;
        }
        ome omeVar = (ome) obj;
        return this.a == omeVar.a && this.b == omeVar.b && this.c == omeVar.c && this.d == omeVar.d && this.e == omeVar.e && this.f == omeVar.f && this.g == omeVar.g && this.h == omeVar.h && hhd.f(this.i, omeVar.i);
    }

    public final int hashCode() {
        int iF = th2.f(Boolean.hashCode(this.a) * 31, 31, this.b);
        raf rafVar = this.c;
        int iF2 = th2.f(th2.f(th2.f(th2.f(th2.f((iF + (rafVar == null ? 0 : rafVar.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        gme gmeVar = this.i;
        return iF2 + (gmeVar != null ? gmeVar.hashCode() : 0);
    }

    public final String toString() {
        return "TopPanelState(isGroupCall=" + this.a + ", shouldShowTitleAndStatus=" + this.b + ", mode=" + this.c + ", isVisible=" + this.d + ", isMenuEnabled=" + this.e + ", isRecordEnabled=" + this.f + ", isMenuButtonVisible=" + this.g + ", isAddUserEnabled=" + this.h + ", recordStateTooltip=" + this.i + ")";
    }
}
