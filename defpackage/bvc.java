package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class bvc {
    public static final kuc a = new kuc(new byte[0], 0, 0, false, false);
    public static final int b;
    public static final AtomicReference[] c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        c = atomicReferenceArr;
    }

    public static final void a(kuc kucVar) {
        if (kucVar.f != null || kucVar.g != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (kucVar.d) {
            return;
        }
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        kuc kucVar2 = (kuc) atomicReference.get();
        if (kucVar2 == a) {
            return;
        }
        int i = kucVar2 != null ? kucVar2.c : 0;
        if (i >= 65536) {
            return;
        }
        kucVar.f = kucVar2;
        kucVar.b = 0;
        kucVar.c = i + 8192;
        while (!atomicReference.compareAndSet(kucVar2, kucVar)) {
            if (atomicReference.get() != kucVar2) {
                kucVar.f = null;
                return;
            }
        }
    }

    public static final kuc b() {
        AtomicReference atomicReference = c[(int) (Thread.currentThread().getId() & (b - 1))];
        kuc kucVar = a;
        kuc kucVar2 = (kuc) atomicReference.getAndSet(kucVar);
        if (kucVar2 == kucVar) {
            return new kuc();
        }
        if (kucVar2 == null) {
            atomicReference.set(null);
            return new kuc();
        }
        atomicReference.set(kucVar2.f);
        kucVar2.f = null;
        kucVar2.c = 0;
        return kucVar2;
    }
}
