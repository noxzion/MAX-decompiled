package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zp1 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ String Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zp1(String str, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zp1) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zp1(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            udd.q("CallsNotification", "handle loading notification image");
            String str = this.Y;
            if (str == null || h0e.c0(str)) {
                udd.q("CallsNotification", "avatar for call push is empty");
                return null;
            }
            udd.q("CallsNotification", "start loading call push avatar");
            yp1 yp1Var = new yp1(str, null);
            this.X = 1;
            obj = ez3.m0(500L, yp1Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return obj;
    }
}
