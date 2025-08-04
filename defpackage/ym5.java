package defpackage;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes.dex */
public final class ym5 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ yh7 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ym5(yh7 yh7Var, Continuation continuation) {
        super(2, continuation);
        this.Z = yh7Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        ((ym5) n((d5b) obj, (Continuation) obj2)).o(jue.a);
        return pu3.a;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ym5 ym5Var = new ym5(this.Z, continuation);
        ym5Var.Y = obj;
        return ym5Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        cw9 cw9Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        yh7 yh7Var = this.Z;
        try {
            if (i == 0) {
                wx3.H(obj);
                mr1 mr1Var = new mr1(1, (d5b) this.Y);
                ha4 ha4Var = oi4.a;
                zr7 immediate = MainDispatcherLoader.dispatcher.getImmediate();
                vm5 vm5Var = new vm5(yh7Var, mr1Var, null);
                this.Y = mr1Var;
                this.X = 1;
                if (xs7.U(immediate, vm5Var, this) == pu3Var) {
                    return pu3Var;
                }
                cw9Var = mr1Var;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        cw9Var = (cw9) this.Y;
                        wx3.H(obj);
                        this.Y = cw9Var;
                        this.X = 3;
                        ek8.i(this);
                        return pu3Var;
                    }
                    if (i == 3) {
                        wx3.H(obj);
                        throw new KotlinNothingValueException();
                    }
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) this.Y;
                    wx3.H(obj);
                    throw th;
                }
                cw9Var = (cw9) this.Y;
                wx3.H(obj);
            }
            ha4 ha4Var2 = oi4.a;
            zr7 immediate2 = MainDispatcherLoader.dispatcher.getImmediate();
            wm5 wm5Var = new wm5(yh7Var, cw9Var, null);
            this.Y = cw9Var;
            this.X = 2;
            if (xs7.U(immediate2, wm5Var, this) == pu3Var) {
                return pu3Var;
            }
            this.Y = cw9Var;
            this.X = 3;
            ek8.i(this);
            return pu3Var;
        } catch (Throwable th2) {
            ha4 ha4Var3 = oi4.a;
            hu3 hu3VarPlus = MainDispatcherLoader.dispatcher.getImmediate().plus(sk9.a);
            xm5 xm5Var = new xm5(yh7Var, 1, null);
            this.Y = th2;
            this.X = 4;
            if (xs7.U(hu3VarPlus, xm5Var, this) == pu3Var) {
                return pu3Var;
            }
            throw th2;
        }
    }
}
