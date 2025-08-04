package defpackage;

import java.io.FileNotFoundException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class b59 extends l5e implements i26 {
    public final /* synthetic */ dy X;
    public final /* synthetic */ m18 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b59(dy dyVar, m18 m18Var, Continuation continuation) {
        super(2, continuation);
        this.X = dyVar;
        this.Y = m18Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b59) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b59(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws InterruptedException {
        wx3.H(obj);
        try {
            return this.X.d();
        } catch (FileNotFoundException unused) {
            String strC = this.Y.c();
            dy dyVar = this.X;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, strC, "file " + dyVar.c + " not found", null);
            }
            return null;
        } catch (InterruptedException e) {
            throw e;
        } catch (CancellationException e2) {
            throw e2;
        } catch (Throwable th) {
            udd.s(this.Y.c(), "load failed", th);
            return null;
        }
    }
}
