package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i6d extends l5e implements i26 {
    public final /* synthetic */ k6d X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6d(k6d k6dVar, long j, Continuation continuation) {
        super(2, continuation);
        this.X = k6dVar;
        this.Y = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        i6d i6dVar = (i6d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        i6dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new i6d(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        k6d k6dVar = this.X;
        i22 i22VarQ = ((aw2) ((bv2) k6dVar.X.getValue())).q(this.Y);
        if (i22VarQ != null) {
            c9d.c.getClass();
            taf.o(k6dVar.C0, new a34(wn6.k(new StringBuilder(":profile?id="), i22VarQ.a, "&type=local_chat&is_opened_from_dialog=false")));
        }
        return jue.a;
    }
}
