package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u3c extends l5e implements i26 {
    public int X;
    public final /* synthetic */ y3c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3c(y3c y3cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = y3cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((u3c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new u3c(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            if (this.Y.A0.getValue() instanceof n3c) {
                return jueVar;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((e40) this.Y.u()).e = new Long(jCurrentTimeMillis);
            y3c y3cVar = this.Y;
            this.X = 1;
            obj = y3c.s(y3cVar, jCurrentTimeMillis, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jueVar;
            }
            wx3.H(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            y3c y3cVar2 = this.Y;
            h3c h3cVar = y3cVar2.c;
            z2c z2cVar = y3cVar2.b;
            h3cVar.getClass();
            taf.o(h3cVar.b, new c3c(z2cVar, true));
        } else {
            y3c y3cVar3 = this.Y;
            this.X = 2;
            if (y3c.q(y3cVar3, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jueVar;
    }
}
