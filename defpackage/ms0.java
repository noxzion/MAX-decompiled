package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;

/* loaded from: classes.dex */
public final /* synthetic */ class ms0 implements k26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ms0(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.a) {
            case 0:
                OnUndeliveredElementKt.callUndeliveredElement((u16) this.b, this.c, (hu3) obj3);
                break;
            default:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tc9.h;
                sc9 sc9Var = (sc9) this.c;
                Object obj4 = sc9Var.b;
                tc9 tc9Var = (tc9) this.b;
                atomicReferenceFieldUpdater.set(tc9Var, obj4);
                tc9Var.e(sc9Var.b);
                break;
        }
        return jue.a;
    }
}
