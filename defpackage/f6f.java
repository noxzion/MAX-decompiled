package defpackage;

import android.view.Surface;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class f6f implements rf3 {
    public final q4e a;
    public final /* synthetic */ h6f b;

    public f6f(h6f h6fVar, q4e q4eVar) {
        this.b = h6fVar;
        this.a = q4eVar;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        za0 za0Var = (za0) obj;
        String str = this.b.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, wn6.h(za0Var.a, "onOutputSurface close event="), null);
        }
        this.b.e();
        this.a.close();
        Surface surface = (Surface) this.b.Z.remove(this.a);
        if (surface != null) {
            s6f s6fVar = this.b.y0;
            if (s6fVar == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            w36.d((AtomicBoolean) s6fVar.c, true);
            w36.c((Thread) s6fVar.e);
            s6fVar.s(surface, true);
        }
    }
}
