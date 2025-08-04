package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m4d extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ v4d Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4d(v4d v4dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = v4dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        m4d m4dVar = (m4d) n((jab) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        m4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        m4d m4dVar = new m4d(this.Y, continuation);
        m4dVar.X = obj;
        return m4dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        jab jabVar = (jab) this.X;
        if (jabVar instanceof jab) {
            Long l = jabVar.a;
            v4d v4dVar = this.Y;
            long j = v4dVar.I0.get();
            mge mgeVar = jabVar.b;
            l05 l05Var = v4dVar.B0;
            if (l != null && l.longValue() == j) {
                xs7.E(v4dVar.a, ((n3a) v4dVar.r()).b(), null, new q4d(v4dVar, null), 2);
                taf.o(l05Var, new t8d(mgeVar, Integer.valueOf(phc.J)));
            } else if (l == null) {
                taf.o(l05Var, new t8d(mgeVar, Integer.valueOf(phc.J)));
            }
        }
        return jue.a;
    }
}
