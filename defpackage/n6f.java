package defpackage;

import android.content.Context;
import java.io.File;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.delegates.VideoMessageRecordDelegate$PreviewRenderException;

/* loaded from: classes2.dex */
public final class n6f extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ r6f Z;
    public final /* synthetic */ File w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6f(r6f r6fVar, File file, Continuation continuation) {
        super(2, continuation);
        this.Z = r6fVar;
        this.w0 = file;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n6f) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n6f n6fVar = new n6f(this.Z, this.w0, continuation);
        n6fVar.Y = obj;
        return n6fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        a6c a6cVarU = null;
        if (i == 0) {
            wx3.H(obj);
            ou3 ou3Var2 = (ou3) this.Y;
            t0c t0cVar = this.Z.G0;
            m6f m6fVar = new m6f(2, null);
            this.Y = ou3Var2;
            this.X = 1;
            Object objG = ez3.G(t0cVar, m6fVar, this);
            if (objG == pu3Var) {
                return pu3Var;
            }
            ou3Var = ou3Var2;
            obj = objG;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        if (!hhd.f((Boolean) obj, Boolean.TRUE)) {
            throw new VideoMessageRecordDelegate$PreviewRenderException(0);
        }
        String name = ou3Var.getClass().getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "Camera preview was bind successfully", null);
        }
        r6f r6fVar = this.Z;
        File file = this.w0;
        wu1 wu1Var = r6f.L0;
        r6fVar.getClass();
        r6fVar.E0 = z3d.a();
        y5c y5cVar = r6fVar.y0;
        if (y5cVar != null) {
            ew0 ew0Var = new ew0((Context) r6fVar.a.getValue(), y5cVar, new c9(file).h());
            ew0Var.Y = true;
            ew0Var.x();
            a6cVarU = ew0Var.u((ExecutorService) r6fVar.Z.getValue(), new jv1(11, r6fVar));
        }
        r6fVar.D0 = a6cVarU;
        return jue.a;
    }
}
