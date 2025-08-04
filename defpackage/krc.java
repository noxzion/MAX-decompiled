package defpackage;

import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class krc extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ mrc Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public krc(mrc mrcVar, Continuation continuation) {
        super(2, continuation);
        this.Y = mrcVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        krc krcVar = (krc) n((grc) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        krcVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        krc krcVar = new krc(this.Y, continuation);
        krcVar.X = obj;
        return krcVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        hi2 hi2Var;
        wx3.H(obj);
        grc grcVar = (grc) this.X;
        boolean z = grcVar instanceof frc;
        mrc mrcVar = this.Y;
        if (z) {
            hi2 hi2Var2 = mrcVar.o;
            li2 li2Var = ((frc) grcVar).a;
            ki2 ki2Var = (ki2) hi2Var2.a;
            ki2Var.getClass();
            if (li2Var.a == ki2Var.i) {
                ki2Var.h = true;
                ki2Var.k = li2Var.X;
                ki2Var.c = li2Var.b;
                ki2Var.j = li2Var.o;
                ArrayList arrayList = ki2Var.f;
                arrayList.addAll(li2Var.c);
                if (ki2Var.k > 0) {
                    if (ki2Var.d == 0) {
                        ki2Var.d = 1;
                        if (1 + 1 <= arrayList.size() && ki2Var.g != null) {
                        }
                    }
                    hi2 hi2Var3 = ki2Var.g;
                    if (hi2Var3 != null) {
                        hi2Var3.d(ki2Var.d, ki2Var.k);
                    }
                    hi2 hi2Var4 = ki2Var.g;
                    if (hi2Var4 != null) {
                        hi2Var4.e((ds8) arrayList.get(ki2Var.d - 1));
                    }
                }
                if (ki2Var.k == 0 && (hi2Var = ki2Var.g) != null) {
                    hi2Var.f();
                }
            }
        } else {
            if (!(grcVar instanceof erc)) {
                throw new NoWhenBranchMatchedException();
            }
            hi2 hi2Var5 = mrcVar.o;
            jh0 jh0Var = ((erc) grcVar).a;
            ki2 ki2Var2 = (ki2) hi2Var5.a;
            if (jh0Var.a == ki2Var2.i) {
                ki2Var2.a();
                hi2 hi2Var6 = ki2Var2.g;
                if (hi2Var6 != null) {
                    hi2Var6.f();
                }
            }
        }
        return jue.a;
    }
}
