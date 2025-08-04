package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h4a extends l5e implements i26 {
    public g4a X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ i4a w0;
    public final /* synthetic */ String x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4a(i4a i4aVar, String str, Continuation continuation) {
        super(2, continuation);
        this.w0 = i4aVar;
        this.x0 = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((h4a) n((d5b) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        h4a h4aVar = new h4a(this.w0, this.x0, continuation);
        h4aVar.Z = obj;
        return h4aVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        g4a g4aVar;
        d5b d5bVar;
        Object next;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        String str = this.x0;
        i4a i4aVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            d5b d5bVar2 = (d5b) this.Z;
            g4aVar = new g4a(str, d5bVar2);
            int i2 = i4a.f;
            ml4 ml4VarA = i4aVar.a();
            ml4VarA.getClass();
            ml4VarA.e.add(g4aVar);
            long j = i4a.e;
            this.Z = d5bVar2;
            this.X = g4aVar;
            this.Y = 1;
            if (ek8.r(j, this) == pu3Var) {
                return pu3Var;
            }
            d5bVar = d5bVar2;
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                return jue.a;
            }
            g4aVar = this.X;
            d5bVar = (d5b) this.Z;
            wx3.H(obj);
        }
        int i3 = i4a.f;
        Iterator it = i4aVar.a().l.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (hhd.f(((zj4) next).a.a, str)) {
                break;
            }
        }
        if (next == null) {
            a5b a5bVar = (a5b) d5bVar;
            a5bVar.getClass();
            a5bVar.i(new IllegalStateException("download not started after ".concat(zp4.j(i4a.e))));
        }
        zu4 zu4Var = new zu4(i4aVar, 23, g4aVar);
        this.Z = null;
        this.X = null;
        this.Y = 2;
        if (at7.d(d5bVar, zu4Var, this) == pu3Var) {
            return pu3Var;
        }
        return jue.a;
    }
}
