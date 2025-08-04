package defpackage;

import android.view.Surface;
import androidx.camera.core.impl.DeferrableSurface$SurfaceClosedException;

/* loaded from: classes.dex */
public final /* synthetic */ class m4e implements au {
    public final /* synthetic */ ya0 X;
    public final /* synthetic */ o4e a;
    public final /* synthetic */ n4e b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ya0 o;

    public /* synthetic */ m4e(o4e o4eVar, n4e n4eVar, int i, ya0 ya0Var, ya0 ya0Var2) {
        this.a = o4eVar;
        this.b = n4eVar;
        this.c = i;
        this.o = ya0Var;
        this.X = ya0Var2;
    }

    @Override // defpackage.au
    public final ch7 apply(Object obj) {
        n4e n4eVar = this.b;
        Surface surface = (Surface) obj;
        o4e o4eVar = this.a;
        o4eVar.getClass();
        surface.getClass();
        try {
            n4eVar.d();
            q4e q4eVar = new q4e(surface, this.c, o4eVar.g.a, this.o, this.X);
            q4eVar.y0.b.c(new l4e(n4eVar, 1), pa2.j());
            e07.p("Consumer can only be linked once.", n4eVar.q == null);
            n4eVar.q = q4eVar;
            return ct0.w(q4eVar);
        } catch (DeferrableSurface$SurfaceClosedException e) {
            return new as6(1, e);
        }
    }
}
