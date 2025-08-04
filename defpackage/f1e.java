package defpackage;

import io.reactivex.rxjava3.exceptions.ProtocolViolationException;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class f1e implements d1e {
    public static final f1e a;
    public static final /* synthetic */ f1e[] b;

    static {
        f1e f1eVar = new f1e("CANCELLED", 0);
        a = f1eVar;
        b = new f1e[]{f1eVar};
    }

    public static void a(AtomicReference atomicReference) {
        d1e d1eVar;
        d1e d1eVar2 = (d1e) atomicReference.get();
        f1e f1eVar = a;
        if (d1eVar2 == f1eVar || (d1eVar = (d1e) atomicReference.getAndSet(f1eVar)) == f1eVar || d1eVar == null) {
            return;
        }
        d1eVar.cancel();
    }

    public static void b(AtomicReference atomicReference, AtomicLong atomicLong, long j) {
        d1e d1eVar = (d1e) atomicReference.get();
        if (d1eVar != null) {
            d1eVar.i(j);
            return;
        }
        if (d(j)) {
            z3d.b(atomicLong, j);
            d1e d1eVar2 = (d1e) atomicReference.get();
            if (d1eVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    d1eVar2.i(andSet);
                }
            }
        }
    }

    public static boolean c(AtomicReference atomicReference, d1e d1eVar) {
        Objects.requireNonNull(d1eVar, "s is null");
        while (!atomicReference.compareAndSet(null, d1eVar)) {
            if (atomicReference.get() != null) {
                d1eVar.cancel();
                if (atomicReference.get() == a) {
                    return false;
                }
                xs7.F(new ProtocolViolationException("Subscription already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean d(long j) {
        if (j > 0) {
            return true;
        }
        xs7.F(new IllegalArgumentException(us8.i(j, "n > 0 required but it was ")));
        return false;
    }

    public static boolean e(d1e d1eVar, d1e d1eVar2) {
        if (d1eVar2 == null) {
            xs7.F(new NullPointerException("next is null"));
            return false;
        }
        if (d1eVar == null) {
            return true;
        }
        d1eVar2.cancel();
        xs7.F(new ProtocolViolationException("Subscription already set!"));
        return false;
    }

    public static f1e valueOf(String str) {
        return (f1e) Enum.valueOf(f1e.class, str);
    }

    public static f1e[] values() {
        return (f1e[]) b.clone();
    }

    @Override // defpackage.d1e
    public final void cancel() {
    }

    @Override // defpackage.d1e
    public final void i(long j) {
    }
}
