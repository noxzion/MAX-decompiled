package defpackage;

import android.net.Uri;
import java.io.File;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class n6a extends l5e implements i26 {
    public int X;
    public final /* synthetic */ o6a Y;
    public final /* synthetic */ File Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6a(o6a o6aVar, File file, Continuation continuation) {
        super(2, continuation);
        this.Y = o6aVar;
        this.Z = file;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n6a) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new n6a(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            lkc lkcVar = (lkc) this.Y.m.getValue();
            this.X = 1;
            lkcVar.getClass();
            obj = xs7.U(sk9.a.plus(lkcVar.b), new kkc(this.Z, lkcVar, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        if (((Uri) obj) == null) {
            udd.s("o6a", "Can't save video", null);
        }
        return jue.a;
    }
}
