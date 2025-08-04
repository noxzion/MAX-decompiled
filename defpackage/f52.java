package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.exception.ChatNotFoundException;

/* loaded from: classes2.dex */
public final /* synthetic */ class f52 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ t52 b;
    public final /* synthetic */ long c;

    public /* synthetic */ f52(t52 t52Var, long j, int i) {
        this.a = i;
        this.b = t52Var;
        this.c = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = this.b.f;
                long j = this.c;
                i22 i22Var = (i22) concurrentHashMap.get(Long.valueOf(j));
                if (i22Var != null) {
                    return i22Var;
                }
                throw new ChatNotFoundException(us8.i(j, "chat not found: "));
            default:
                ConcurrentHashMap concurrentHashMap2 = this.b.g;
                long j2 = this.c;
                i22 i22Var2 = (i22) concurrentHashMap2.get(Long.valueOf(j2));
                if (i22Var2 != null) {
                    return i22Var2;
                }
                throw new ChatNotFoundException(us8.i(j2, "chat not found: "));
        }
    }
}
