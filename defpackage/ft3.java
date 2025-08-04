package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import one.me.android.OneMeApplication;
import ru.ok.android.externcalls.sdk.Conversation;

/* loaded from: classes2.dex */
public final /* synthetic */ class ft3 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ AtomicReference b;

    public /* synthetic */ ft3(AtomicReference atomicReference, int i) {
        this.a = i;
        this.b = atomicReference;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return (Conversation.State) this.b.get();
            case 1:
                AtomicReference atomicReference = this.b;
                int i = OneMeApplication.w0;
                long jNanoTime = System.nanoTime();
                s5a s5aVar = (s5a) nqc.a.getAccessor().c(s5a.class);
                s5aVar.getClass();
                udd.q("OneMeInitialDataStorage", "load");
                List list = (List) xs7.M(bw4.a, new r5a(s5aVar, null));
                boolean z = false;
                boolean zBooleanValue = ((Boolean) list.get(0)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) list.get(1)).booleanValue();
                if (zBooleanValue && zBooleanValue2) {
                    z = true;
                }
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "OneMeInitialDataStorage", us8.k("load finished ", z), null);
                }
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    tn7 tn7Var = tn7.X;
                    int i2 = zp4.o;
                    fn6Var2.d(tn7Var, "InitialDataTask", "initialDataStorage().load() by ".concat(zp4.j(mt0.Q(System.nanoTime() - jNanoTime, eq4.NANOSECONDS))), null);
                }
                atomicReference.set(Boolean.valueOf(z));
                return jue.a;
            case 2:
                int i3 = OneMeApplication.w0;
                Boolean bool = (Boolean) this.b.get();
                bool.booleanValue();
                return bool;
            default:
                xi4 xi4Var = (xi4) this.b.getAndSet(cw4.a);
                if (xi4Var != null) {
                    xi4Var.f();
                }
                return jue.a;
        }
    }
}
