package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public class gxc implements dxc {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(gxc.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(gxc.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(gxc.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(gxc.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(gxc.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final rp0 b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public gxc(int i, int i2) {
        this.a = i;
        if (i <= 0) {
            throw new IllegalArgumentException(wn6.h(i, "Semaphore should have at least 1 permit, but had ").toString());
        }
        if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(wn6.h(i, "The number of acquired permits should be in 0..").toString());
        }
        ixc ixcVar = new ixc(0L, null, 2);
        this.head$volatile = ixcVar;
        this.tail$volatile = ixcVar;
        this._availablePermits$volatile = i - i2;
        this.b = new rp0(5, this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        r5.e(r3, r4.b);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(defpackage.er3 r5) {
        /*
            r4 = this;
        L0:
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.gxc.g
            int r1 = r0.getAndDecrement(r4)
            int r2 = r4.a
            if (r1 > r2) goto L0
            jue r3 = defpackage.jue.a
            if (r1 <= 0) goto Lf
            goto L41
        Lf:
            kotlin.coroutines.Continuation r5 = defpackage.urd.y(r5)
            zv1 r5 = defpackage.bm3.n(r5)
            boolean r1 = r4.b(r5)     // Catch: java.lang.Throwable -> L32
            if (r1 != 0) goto L34
        L1d:
            int r1 = r0.getAndDecrement(r4)     // Catch: java.lang.Throwable -> L32
            if (r1 > r2) goto L1d
            if (r1 <= 0) goto L2b
            rp0 r4 = r4.b     // Catch: java.lang.Throwable -> L32
            r5.e(r3, r4)     // Catch: java.lang.Throwable -> L32
            goto L34
        L2b:
            boolean r1 = r4.b(r5)     // Catch: java.lang.Throwable -> L32
            if (r1 == 0) goto L1d
            goto L34
        L32:
            r4 = move-exception
            goto L42
        L34:
            java.lang.Object r4 = r5.m()
            pu3 r5 = defpackage.pu3.a
            if (r4 != r5) goto L3d
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 != r5) goto L41
            r3 = r4
        L41:
            return r3
        L42:
            r5.u()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gxc.a(er3):java.lang.Object");
    }

    public final boolean b(fef fefVar) {
        Object objFindSegmentInternal;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        ixc ixcVar = (ixc) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f.getAndIncrement(this);
        exc excVar = exc.a;
        long j = andIncrement / hxc.f;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(ixcVar, j, excVar);
            if (!SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM22getSegmentimpl = SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM22getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM22getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentM22getSegmentimpl)) {
                        if (atomicReferenceFieldUpdater.get(this) != segment) {
                            if (segmentM22getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                segmentM22getSegmentimpl.remove();
                            }
                        }
                    }
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                }
            } else {
                break;
            }
        }
        ixc ixcVar2 = (ixc) SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
        int i = (int) (andIncrement % hxc.f);
        AtomicReferenceArray atomicReferenceArray = ixcVar2.a;
        while (!atomicReferenceArray.compareAndSet(i, null, fefVar)) {
            if (atomicReferenceArray.get(i) != null) {
                Symbol symbol = hxc.b;
                Symbol symbol2 = hxc.c;
                AtomicReferenceArray atomicReferenceArray2 = ixcVar2.a;
                while (!atomicReferenceArray2.compareAndSet(i, symbol, symbol2)) {
                    if (atomicReferenceArray2.get(i) != symbol) {
                        return false;
                    }
                }
                ((yv1) fefVar).e(jue.a, this.b);
                return true;
            }
        }
        fefVar.a(ixcVar2, i);
        return true;
    }

    public final void c() {
        int i;
        Object objFindSegmentInternal;
        boolean zG;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i2 = this.a;
            if (andIncrement >= i2) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= i2) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i2).toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
            ixc ixcVar = (ixc) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = d.getAndIncrement(this);
            long j = andIncrement2 / hxc.f;
            fxc fxcVar = fxc.a;
            while (true) {
                objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(ixcVar, j, fxcVar);
                if (SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal)) {
                    break;
                }
                Segment segmentM22getSegmentimpl = SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(this);
                    if (segment.id >= segmentM22getSegmentimpl.id) {
                        break;
                    }
                    if (!segmentM22getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, segment, segmentM22getSegmentimpl)) {
                        if (atomicReferenceFieldUpdater.get(this) != segment) {
                            if (segmentM22getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                                segmentM22getSegmentimpl.remove();
                            }
                        }
                    }
                    if (segment.decPointers$kotlinx_coroutines_core()) {
                        segment.remove();
                    }
                }
            }
            ixc ixcVar2 = (ixc) SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
            ixcVar2.cleanPrev();
            zG = false;
            if (ixcVar2.id <= j) {
                int i3 = (int) (andIncrement2 % hxc.f);
                Symbol symbol = hxc.b;
                AtomicReferenceArray atomicReferenceArray = ixcVar2.a;
                Object andSet = atomicReferenceArray.getAndSet(i3, symbol);
                if (andSet == null) {
                    int i4 = hxc.a;
                    for (int i5 = 0; i5 < i4; i5++) {
                        if (atomicReferenceArray.get(i3) == hxc.c) {
                            zG = true;
                            break;
                        }
                    }
                    Symbol symbol2 = hxc.b;
                    Symbol symbol3 = hxc.d;
                    while (true) {
                        if (!atomicReferenceArray.compareAndSet(i3, symbol2, symbol3)) {
                            if (atomicReferenceArray.get(i3) != symbol2) {
                                break;
                            }
                        } else {
                            zG = true;
                            break;
                        }
                    }
                    zG = !zG;
                } else if (andSet != hxc.e) {
                    boolean z = andSet instanceof yv1;
                    jue jueVar = jue.a;
                    if (z) {
                        yv1 yv1Var = (yv1) andSet;
                        Symbol symbolL = yv1Var.l(jueVar, this.b);
                        if (symbolL != null) {
                            yv1Var.q(symbolL);
                            zG = true;
                            break;
                            break;
                        }
                    } else {
                        if (!(andSet instanceof zvc)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zG = ((yvc) ((zvc) andSet)).g(this, jueVar);
                    }
                }
            }
        } while (!zG);
    }
}
