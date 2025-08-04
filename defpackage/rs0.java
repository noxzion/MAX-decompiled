package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* loaded from: classes.dex */
public final /* synthetic */ class rs0 extends x26 implements k26 {
    public static final rs0 a = new rs0(3, us0.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        us0 us0Var = (us0) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = us0.o;
        us0Var.getClass();
        if (obj3 == ws0.l) {
            obj3 = new k12(us0Var.s());
        }
        return new m12(obj3);
    }
}
