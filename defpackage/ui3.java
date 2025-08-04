package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ui3 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ hj3 Y;
    public final /* synthetic */ boolean Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ui3(hj3 hj3Var, boolean z, Continuation continuation) {
        super(2, continuation);
        this.Y = hj3Var;
        this.Z = z;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ui3) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ui3(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        hj3 hj3Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            ijb ijbVar = hj3Var.y;
            this.X = 1;
            sce sceVar = (sce) ((d8a) ijbVar.a.getValue()).a.getValue();
            bm9 bm9Var = new bm9(dfa.l2, 6);
            bm9Var.d("delete", this.Z);
            obj = sceVar.e(bm9Var, this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        Long l = ((d9c) obj).c;
        hj3.p(hj3Var, l != null ? l.longValue() : 0L);
        return jue.a;
    }
}
