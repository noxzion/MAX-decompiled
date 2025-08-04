package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i9d extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ t9d Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i9d(t9d t9dVar, Continuation continuation) {
        super(2, continuation);
        this.Z = t9dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((i9d) n((r5d) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i9d i9dVar = new i9d(this.Z, continuation);
        i9dVar.Y = obj;
        return i9dVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            r5d r5dVar = (r5d) this.Y;
            boolean z = r5dVar instanceof q5d;
            Object obj2 = null;
            t9d t9dVar = this.Z;
            if (z) {
                q5d q5dVar = (q5d) r5dVar;
                long j = q5dVar.a.a;
                Long l = t9dVar.I0;
                if (l != null && j == l.longValue()) {
                    t9dVar.I0 = null;
                    List list = q5dVar.a.b;
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((t1d) next).X) {
                            obj2 = next;
                            break;
                        }
                    }
                    t9dVar.K0 = (t1d) obj2;
                    ArrayList arrayList = t9dVar.L0;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : list) {
                        if (!((t1d) obj3).X) {
                            arrayList2.add(obj3);
                        }
                    }
                    arrayList.addAll(o23.m0(arrayList2, new if4(new vg0(26), 2)));
                    this.X = 1;
                    if (t9d.q(t9dVar, this) == pu3Var) {
                        return pu3Var;
                    }
                }
            } else {
                if (r5dVar instanceof n5d) {
                    ((n5d) r5dVar).getClass();
                    throw null;
                }
                if (r5dVar instanceof p5d) {
                    long j2 = ((p5d) r5dVar).a.a;
                    Long l2 = t9dVar.J0;
                    if (l2 != null && j2 == l2.longValue()) {
                        t9dVar.L0.clear();
                        this.X = 2;
                        if (t9d.q(t9dVar, this) == pu3Var) {
                            return pu3Var;
                        }
                    }
                } else {
                    if (!(r5dVar instanceof o5d)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    long j3 = ((o5d) r5dVar).a;
                    Long l3 = t9dVar.J0;
                    if (l3 != null && j3 == l3.longValue()) {
                        t9dVar.J0 = null;
                        t9dVar.w(new w5d(new hge(xaa.x)));
                    } else {
                        Long l4 = t9dVar.I0;
                        if (l4 != null && j3 == l4.longValue()) {
                            t9dVar.I0 = null;
                        }
                    }
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
