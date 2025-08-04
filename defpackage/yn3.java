package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class yn3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zta Y;
    public final /* synthetic */ long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn3(zta ztaVar, long j, Continuation continuation) {
        super(2, continuation);
        this.Y = ztaVar;
        this.Z = j;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yn3) n((bk3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yn3 yn3Var = new yn3(this.Y, this.Z, continuation);
        yn3Var.X = obj;
        return yn3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List list;
        wx3.H(obj);
        bk3 bk3Var = (bk3) this.X;
        int iOrdinal = this.Y.b.ordinal();
        long j = this.Z;
        Object obj2 = null;
        if (iOrdinal != 1) {
            if (iOrdinal != 2 || (list = bk3Var.c) == null) {
                return null;
            }
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((lk3) next).a == j) {
                    obj2 = next;
                    break;
                }
            }
            return (lk3) obj2;
        }
        List list2 = bk3Var.a;
        if (list2 == null) {
            return null;
        }
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (((lk3) next2).a == j) {
                obj2 = next2;
                break;
            }
        }
        return (lk3) obj2;
    }
}
