package defpackage;

import android.graphics.Typeface;

/* loaded from: classes.dex */
public final class yee extends vx3 {
    public final /* synthetic */ hwf g;
    public final /* synthetic */ afe h;

    public yee(afe afeVar, hwf hwfVar) {
        this.h = afeVar;
        this.g = hwfVar;
    }

    @Override // defpackage.vx3
    public final void D(int i) {
        this.h.m = true;
        this.g.p(i);
    }

    @Override // defpackage.vx3
    public final void E(Typeface typeface) {
        afe afeVar = this.h;
        afeVar.n = Typeface.create(typeface, afeVar.c);
        afeVar.m = true;
        this.g.q(afeVar.n, false);
    }
}
