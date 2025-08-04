package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class gab extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ hab Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gab(hab habVar, Continuation continuation) {
        super(2, continuation);
        this.Y = habVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        gab gabVar = (gab) n((j8b) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        gabVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        gab gabVar = new gab(this.Y, continuation);
        gabVar.X = obj;
        return gabVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        j8b j8bVar = (j8b) this.X;
        boolean z = j8bVar instanceof i8b;
        hab habVar = this.Y;
        if (z) {
            i8b i8bVar = (i8b) j8bVar;
            Long l = i8bVar.a;
            bs4 bs4Var = habVar.b;
            long j = bs4Var.m.get();
            mge mgeVar = i8bVar.b;
            l05 l05Var = habVar.A0;
            if (l != null && l.longValue() == j) {
                xs7.E(habVar.a, ((n3a) habVar.q()).b(), null, new bab(habVar, null), 2);
                taf.o(l05Var, new e9b(mgeVar, Integer.valueOf(phc.J)));
            } else {
                long j2 = bs4Var.l.get();
                if ((l != null && l.longValue() == j2) || l == null) {
                    taf.o(l05Var, new e9b(mgeVar, Integer.valueOf(phc.J)));
                }
            }
        } else if (j8bVar instanceof f8b) {
            Long l2 = new Long(((f8b) j8bVar).a);
            if (l2.longValue() == habVar.b.m.get()) {
                taf.o(habVar.A0, new e9b(new hge(i8a.q), Integer.valueOf(phc.m)));
            }
        } else if (j8bVar instanceof h8b) {
            taf.o(habVar.A0, new e9b(new hge(i8a.q), new Integer(phc.m)));
        }
        return jue.a;
    }
}
