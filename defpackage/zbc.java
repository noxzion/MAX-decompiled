package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zbc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ acc Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zbc(acc accVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = accVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zbc) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        zbc zbcVar = new zbc(this.Y, this.Z, continuation);
        zbcVar.X = obj;
        return zbcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ou3 ou3Var = (ou3) this.X;
        String name = ou3Var.getClass().getName();
        long j = this.Z;
        fn6 fn6Var = udd.e;
        CharSequence charSequenceE = null;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, us8.i(j, "start restore draft for chatId:"), null);
        }
        i22 i22Var = (i22) ((aw2) ((bv2) this.Y.a.getValue())).m(this.Z).a.getValue();
        if (i22Var == null) {
            udd.q(ou3Var.getClass().getName(), "can't restore draft because chat is null");
            return null;
        }
        j4a j4aVar = i22Var.b.f0;
        if (!(j4aVar instanceof j4a)) {
            j4aVar = null;
        }
        if (j4aVar == null) {
            udd.q(ou3Var.getClass().getName(), "Draft empty in chat don't need restore");
            return null;
        }
        acc accVar = this.Y;
        h97 h97Var = j4aVar.b;
        accVar.getClass();
        if (!swb.B(h97Var)) {
            charSequenceE = ((w6a) accVar.b.getValue()).j.e(((w6a) accVar.b.getValue()).k(h97Var.a, h97Var.b));
        }
        return new ybc(charSequenceE, j4aVar.d, j4aVar.c);
    }
}
