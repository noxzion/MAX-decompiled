package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class dw extends l5e implements i26 {
    public int X;
    public final /* synthetic */ fw Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dw(fw fwVar, Continuation continuation) {
        super(2, continuation);
        this.Y = fwVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((dw) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new dw(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            fw fwVar = this.Y;
            if (fwVar.e.a()) {
                ((wxc) fwVar.e.getValue()).c();
            }
            t97 t97Var = fwVar.f;
            if (t97Var.a()) {
                ((wxc) t97Var.getValue()).c();
            }
            List list = ((tw8) fwVar.A.getValue()).a;
            ArrayList arrayList = new ArrayList(q23.H(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new Long(((MessageModel) it.next()).a));
            }
            pp8 pp8Var = new pp8(arrayList);
            this.X = 1;
            if (fwVar.n(pp8Var, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
