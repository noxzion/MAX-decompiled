package defpackage;

import java.util.List;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class an7 extends ol implements qce {
    public final List X;
    public final boolean Y;
    public final String Z;
    public final boolean o;

    public an7(long j, List list, boolean z, boolean z2) {
        super(j);
        this.o = z;
        this.X = list;
        this.Y = z2;
        this.Z = an7.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        xs7.M(bw4.a, new zm7(this, null));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) throws Throwable {
        xs7.M(bw4.a, new ym7(this, null));
    }

    @Override // defpackage.ol
    public final ibe i() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        kb5 kb5Var = (kb5) ((jb5) plVar.U.getValue());
        kb5Var.getClass();
        if (!kb5Var.m(PmsKey.f2analyticsenabled, true)) {
            return null;
        }
        return (bn7) xs7.M(bw4.a, new xm7(this, null));
    }
}
