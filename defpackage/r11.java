package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r11 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Throwable Y;
    public final /* synthetic */ x11 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r11(x11 x11Var, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = x11Var;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable th = (Throwable) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.X) {
            case 0:
                r11 r11Var = new r11(this.Z, continuation, 0);
                r11Var.Y = th;
                jue jueVar = jue.a;
                r11Var.o(jueVar);
                return jueVar;
            default:
                r11 r11Var2 = new r11(this.Z, continuation, 1);
                r11Var2.Y = th;
                jue jueVar2 = jue.a;
                r11Var2.o(jueVar2);
                return jueVar2;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        switch (this.X) {
            case 0:
                wx3.H(obj);
                Throwable th = this.Y;
                if (!(th instanceof CancellationException)) {
                    udd.s(this.Z.getClass().getName(), "fail no get chat", th);
                }
                break;
            default:
                wx3.H(obj);
                Throwable th2 = this.Y;
                if (!(th2 instanceof CancellationException)) {
                    udd.s(this.Z.getClass().getName(), "fail to handle call link", th2);
                }
                break;
        }
        return jue.a;
    }
}
