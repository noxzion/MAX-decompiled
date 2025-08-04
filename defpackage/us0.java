package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.UndeliveredElementException;

/* loaded from: classes.dex */
public class us0 implements i02 {
    private volatile /* synthetic */ Object _closeCause$volatile;
    public final int a;
    public final u16 b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    public final rp0 c;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;
    public static final /* synthetic */ AtomicLongFieldUpdater o = AtomicLongFieldUpdater.newUpdater(us0.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater X = AtomicLongFieldUpdater.newUpdater(us0.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater Y = AtomicLongFieldUpdater.newUpdater(us0.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater Z = AtomicLongFieldUpdater.newUpdater(us0.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater w0 = AtomicReferenceFieldUpdater.newUpdater(us0.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater x0 = AtomicReferenceFieldUpdater.newUpdater(us0.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater y0 = AtomicReferenceFieldUpdater.newUpdater(us0.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater z0 = AtomicReferenceFieldUpdater.newUpdater(us0.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater A0 = AtomicReferenceFieldUpdater.newUpdater(us0.class, Object.class, "closeHandler$volatile");

    public us0(int i, u16 u16Var) {
        this.a = i;
        this.b = u16Var;
        if (i < 0) {
            throw new IllegalArgumentException(rf0.f(i, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        n12 n12Var = ws0.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = Y.get(this);
        n12 n12Var2 = new n12(0L, null, this, 3);
        this.sendSegment$volatile = n12Var2;
        this.receiveSegment$volatile = n12Var2;
        this.bufferEndSegment$volatile = z() ? ws0.a : n12Var2;
        this.c = u16Var != null ? new rp0(1, this) : null;
        this._closeCause$volatile = ws0.s;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object C(defpackage.us0 r13, kotlin.coroutines.Continuation r14) {
        /*
            boolean r0 = r14 instanceof defpackage.ss0
            if (r0 == 0) goto L14
            r0 = r14
            ss0 r0 = (defpackage.ss0) r0
            int r1 = r0.Y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.Y = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ss0 r0 = new ss0
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.o
            pu3 r0 = defpackage.pu3.a
            int r1 = r6.Y
            r2 = 1
            if (r1 == 0) goto L36
            if (r1 != r2) goto L2e
            defpackage.wx3.H(r14)
            m12 r14 = (defpackage.m12) r14
            java.lang.Object r13 = r14.a
            goto L9a
        L2e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L36:
            defpackage.wx3.H(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = defpackage.us0.x0
            java.lang.Object r14 = r14.get(r13)
            n12 r14 = (defpackage.n12) r14
        L41:
            boolean r1 = r13.x()
            if (r1 == 0) goto L51
            java.lang.Throwable r13 = r13.s()
            k12 r14 = new k12
            r14.<init>(r13)
            goto La0
        L51:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = defpackage.us0.X
            long r4 = r1.getAndIncrement(r13)
            int r1 = defpackage.ws0.b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.id
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L6e
            n12 r1 = r13.r(r7, r14)
            if (r1 != 0) goto L6d
            goto L41
        L6d:
            r14 = r1
        L6e:
            r12 = 0
            r7 = r13
            r8 = r14
            r9 = r3
            r10 = r4
            java.lang.Object r1 = r7.H(r8, r9, r10, r12)
            kotlinx.coroutines.internal.Symbol r7 = defpackage.ws0.m
            if (r1 == r7) goto La1
            kotlinx.coroutines.internal.Symbol r7 = defpackage.ws0.o
            if (r1 != r7) goto L8b
            long r7 = r13.u()
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 >= 0) goto L41
            r14.cleanPrev()
            goto L41
        L8b:
            kotlinx.coroutines.internal.Symbol r7 = defpackage.ws0.n
            if (r1 != r7) goto L9c
            r6.Y = r2
            r1 = r13
            r2 = r14
            java.lang.Object r13 = r1.D(r2, r3, r4, r6)
            if (r13 != r0) goto L9a
            return r0
        L9a:
            r14 = r13
            goto La0
        L9c:
            r14.cleanPrev()
            r14 = r1
        La0:
            return r14
        La1:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.C(us0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final n12 a(us0 us0Var, long j, n12 n12Var) {
        Object objFindSegmentInternal;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        us0Var.getClass();
        n12 n12Var2 = ws0.a;
        vs0 vs0Var = vs0.a;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(n12Var, j, vs0Var);
            if (!SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM22getSegmentimpl = SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w0;
                    Segment segment = (Segment) atomicReferenceFieldUpdater.get(us0Var);
                    if (segment.id >= segmentM22getSegmentimpl.id) {
                        break loop0;
                    }
                    if (!segmentM22getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(us0Var, segment, segmentM22getSegmentimpl)) {
                        if (atomicReferenceFieldUpdater.get(us0Var) != segment) {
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
        boolean zM24isClosedimpl = SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = X;
        if (zM24isClosedimpl) {
            us0Var.p();
            if (n12Var.id * ws0.b >= atomicLongFieldUpdater2.get(us0Var)) {
                return null;
            }
            n12Var.cleanPrev();
            return null;
        }
        n12 n12Var3 = (n12) SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
        long j4 = n12Var3.id;
        if (j4 <= j) {
            return n12Var3;
        }
        long j5 = j4 * ws0.b;
        do {
            atomicLongFieldUpdater = o;
            j2 = atomicLongFieldUpdater.get(us0Var);
            j3 = 1152921504606846975L & j2;
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(us0Var, j2, (((int) (j2 >> 60)) << 60) + j3));
        if (n12Var3.id * ws0.b >= atomicLongFieldUpdater2.get(us0Var)) {
            return null;
        }
        n12Var3.cleanPrev();
        return null;
    }

    public static final void c(us0 us0Var, Object obj, zv1 zv1Var) {
        u16 u16Var = us0Var.b;
        if (u16Var != null) {
            OnUndeliveredElementKt.callUndeliveredElement(u16Var, obj, zv1Var.b);
        }
        zv1Var.resumeWith(new kcc(us0Var.t()));
    }

    public static final int d(us0 us0Var, n12 n12Var, int i, Object obj, long j, Object obj2, boolean z) {
        us0Var.getClass();
        n12Var.e(i, obj);
        if (z) {
            return us0Var.I(n12Var, i, obj, j, obj2, z);
        }
        Object objC = n12Var.c(i);
        if (objC == null) {
            if (us0Var.g(j)) {
                if (n12Var.a(null, i, ws0.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (n12Var.a(null, i, obj2)) {
                    return 2;
                }
            }
        } else if (objC instanceof fef) {
            n12Var.e(i, null);
            if (us0Var.F(objC, obj)) {
                n12Var.f(i, ws0.i);
                return 0;
            }
            Symbol symbol = ws0.k;
            if (n12Var.b.getAndSet((i * 2) + 1, symbol) != symbol) {
                n12Var.d(i, true);
            }
            return 5;
        }
        return us0Var.I(n12Var, i, obj, j, obj2, z);
    }

    public static void v(us0 us0Var) {
        us0Var.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = Z;
        if ((atomicLongFieldUpdater.addAndGet(us0Var, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(us0Var) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void A(long r5, defpackage.n12 r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r0 = r7.getNext()
            n12 r0 = (defpackage.n12) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.isRemoved()
            if (r5 == 0) goto L22
            kotlinx.coroutines.internal.ConcurrentLinkedListNode r5 = r7.getNext()
            n12 r5 = (defpackage.n12) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.us0.y0
            java.lang.Object r6 = r5.get(r4)
            kotlinx.coroutines.internal.Segment r6 = (kotlinx.coroutines.internal.Segment) r6
            long r0 = r6.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.tryIncPointers$kotlinx_coroutines_core()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.decPointers$kotlinx_coroutines_core()
            if (r4 == 0) goto L49
            r6.remove()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.decPointers$kotlinx_coroutines_core()
            if (r5 == 0) goto L22
            r7.remove()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.A(long, n12):void");
    }

    public final Object B(Object obj, Continuation continuation) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        zv1 zv1Var = new zv1(1, urd.y(continuation));
        zv1Var.n();
        u16 u16Var = this.b;
        if (u16Var == null || (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(u16Var, obj, null, 2, null)) == null) {
            zv1Var.resumeWith(new kcc(t()));
        } else {
            jjd.d(undeliveredElementExceptionCallUndeliveredElementCatchingException$default, t());
            zv1Var.resumeWith(new kcc(undeliveredElementExceptionCallUndeliveredElementCatchingException$default));
        }
        Object objM = zv1Var.m();
        return objM == pu3.a ? objM : jue.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object D(defpackage.n12 r11, int r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.D(n12, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void E(fef fefVar, boolean z) {
        Throwable thT;
        if (fefVar instanceof yv1) {
            Continuation continuation = (Continuation) fefVar;
            if (z) {
                thT = s();
                if (thT == null) {
                    thT = new ClosedReceiveChannelException("Channel was closed");
                }
            } else {
                thT = t();
            }
            continuation.resumeWith(new kcc(thT));
            return;
        }
        if (fefVar instanceof m1c) {
            ((m1c) fefVar).a.resumeWith(new m12(new k12(s())));
            return;
        }
        if (!(fefVar instanceof os0)) {
            if (fefVar instanceof zvc) {
                ((yvc) ((zvc) fefVar)).g(this, ws0.l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + fefVar).toString());
            }
        }
        os0 os0Var = (os0) fefVar;
        zv1 zv1Var = os0Var.b;
        os0Var.b = null;
        os0Var.a = ws0.l;
        Throwable thS = os0Var.c.s();
        if (thS == null) {
            zv1Var.resumeWith(Boolean.FALSE);
        } else {
            zv1Var.resumeWith(new kcc(thS));
        }
    }

    public final boolean F(Object obj, Object obj2) {
        if (obj instanceof zvc) {
            return ((yvc) ((zvc) obj)).g(this, obj2);
        }
        boolean z = obj instanceof m1c;
        u16 u16Var = this.b;
        if (z) {
            return ws0.a(((m1c) obj).a, new m12(obj2), u16Var != null ? e() : null);
        }
        if (!(obj instanceof os0)) {
            if (obj instanceof yv1) {
                return ws0.a((yv1) obj, obj2, u16Var != null ? new ps0(3, this, us0.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 0) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        os0 os0Var = (os0) obj;
        zv1 zv1Var = os0Var.b;
        os0Var.b = null;
        os0Var.a = obj2;
        Boolean bool = Boolean.TRUE;
        u16 u16Var2 = os0Var.c.b;
        return ws0.a(zv1Var, bool, u16Var2 != null ? new ms0(u16Var2, 0, obj2) : null);
    }

    public final boolean G(Object obj, n12 n12Var, int i) {
        char c;
        boolean z = obj instanceof yv1;
        jue jueVar = jue.a;
        if (z) {
            return ws0.a((yv1) obj, jueVar, null);
        }
        if (!(obj instanceof zvc)) {
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        int iH = ((yvc) obj).h(this, jueVar);
        Symbol symbol = bwc.a;
        if (iH == 0) {
            c = 1;
        } else if (iH != 1) {
            c = 3;
            if (iH != 2) {
                if (iH != 3) {
                    throw new IllegalStateException(("Unexpected internal result: " + iH).toString());
                }
                c = 4;
            }
        } else {
            c = 2;
        }
        if (c == 2) {
            n12Var.e(i, null);
        }
        return c == 1;
    }

    public final Object H(n12 n12Var, int i, long j, Object obj) {
        Object objC = n12Var.c(i);
        AtomicReferenceArray atomicReferenceArray = n12Var.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = o;
        if (objC == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ws0.n;
                }
                if (n12Var.a(objC, i, obj)) {
                    q();
                    return ws0.m;
                }
            }
        } else if (objC == ws0.d && n12Var.a(objC, i, ws0.i)) {
            q();
            Object obj2 = atomicReferenceArray.get(i * 2);
            n12Var.e(i, null);
            return obj2;
        }
        while (true) {
            Object objC2 = n12Var.c(i);
            if (objC2 == null || objC2 == ws0.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (n12Var.a(objC2, i, ws0.h)) {
                        q();
                        return ws0.o;
                    }
                } else {
                    if (obj == null) {
                        return ws0.n;
                    }
                    if (n12Var.a(objC2, i, obj)) {
                        q();
                        return ws0.m;
                    }
                }
            } else {
                if (objC2 != ws0.d) {
                    Symbol symbol = ws0.j;
                    if (objC2 != symbol && objC2 != ws0.h) {
                        if (objC2 == ws0.l) {
                            q();
                            return ws0.o;
                        }
                        if (objC2 != ws0.g && n12Var.a(objC2, i, ws0.f)) {
                            boolean z = objC2 instanceof gef;
                            if (z) {
                                objC2 = ((gef) objC2).a;
                            }
                            if (G(objC2, n12Var, i)) {
                                n12Var.f(i, ws0.i);
                                q();
                                Object obj3 = atomicReferenceArray.get(i * 2);
                                n12Var.e(i, null);
                                return obj3;
                            }
                            n12Var.f(i, symbol);
                            n12Var.onSlotCleaned();
                            if (z) {
                                q();
                            }
                            return ws0.o;
                        }
                    }
                    return ws0.o;
                }
                if (n12Var.a(objC2, i, ws0.i)) {
                    q();
                    Object obj4 = atomicReferenceArray.get(i * 2);
                    n12Var.e(i, null);
                    return obj4;
                }
            }
        }
    }

    public final int I(n12 n12Var, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object objC = n12Var.c(i);
            if (objC == null) {
                if (!g(j) || z) {
                    if (z) {
                        if (n12Var.a(null, i, ws0.j)) {
                            n12Var.onSlotCleaned();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (n12Var.a(null, i, obj2)) {
                            return 2;
                        }
                    }
                } else if (n12Var.a(null, i, ws0.d)) {
                    return 1;
                }
            } else {
                if (objC != ws0.e) {
                    Symbol symbol = ws0.k;
                    if (objC == symbol) {
                        n12Var.e(i, null);
                        return 5;
                    }
                    if (objC == ws0.h) {
                        n12Var.e(i, null);
                        return 5;
                    }
                    if (objC == ws0.l) {
                        n12Var.e(i, null);
                        p();
                        return 4;
                    }
                    n12Var.e(i, null);
                    if (objC instanceof gef) {
                        objC = ((gef) objC).a;
                    }
                    if (F(objC, obj)) {
                        n12Var.f(i, ws0.i);
                        return 0;
                    }
                    if (n12Var.b.getAndSet((i * 2) + 1, symbol) == symbol) {
                        return 5;
                    }
                    n12Var.d(i, true);
                    return 5;
                }
                if (n12Var.a(objC, i, ws0.d)) {
                    return 1;
                }
            }
        }
    }

    public final void J(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        long j3;
        if (z()) {
            return;
        }
        do {
            atomicLongFieldUpdater = Y;
        } while (atomicLongFieldUpdater.get(this) <= j);
        int i = ws0.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = Z;
            if (i2 >= i) {
                do {
                    j2 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j2, 4611686018427387904L + (j2 & 4611686018427387903L)));
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(this);
                    long j5 = atomicLongFieldUpdater2.get(this);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z) {
                        atomicLongFieldUpdater2.compareAndSet(this, j5, j6 + 4611686018427387904L);
                    }
                }
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, j3 & 4611686018427387903L));
                return;
            }
            long j7 = atomicLongFieldUpdater.get(this);
            if (j7 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j7 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // defpackage.n1c
    public final vvc b() {
        qs0 qs0Var = qs0.a;
        ete.g(3, qs0Var);
        rs0 rs0Var = rs0.a;
        ete.g(3, rs0Var);
        return new b0d(this, qs0Var, rs0Var, this.c, 13);
    }

    @Override // defpackage.n1c
    public final void cancel(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    public final ps0 e() {
        return new ps0(3, this, us0.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0, 1);
    }

    @Override // defpackage.n1c
    public final Object f() {
        n12 n12Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = X;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = o.get(this);
        if (w(j2, true)) {
            return new k12(s());
        }
        long j3 = j2 & 1152921504606846975L;
        Object obj = m12.b;
        if (j >= j3) {
            return obj;
        }
        Object obj2 = ws0.k;
        n12 n12Var2 = (n12) x0.get(this);
        while (!x()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = ws0.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (n12Var2.id != j5) {
                n12 n12VarR = r(j5, n12Var2);
                if (n12VarR == null) {
                    continue;
                } else {
                    n12Var = n12VarR;
                }
            } else {
                n12Var = n12Var2;
            }
            Object objH = H(n12Var, i, andIncrement, obj2);
            if (objH == ws0.m) {
                fef fefVar = obj2 instanceof fef ? (fef) obj2 : null;
                if (fefVar != null) {
                    fefVar.a(n12Var, i);
                }
                J(andIncrement);
                n12Var.onSlotCleaned();
            } else if (objH == ws0.o) {
                if (andIncrement < u()) {
                    n12Var.cleanPrev();
                }
                n12Var2 = n12Var;
            } else {
                if (objH == ws0.n) {
                    throw new IllegalStateException("unexpected".toString());
                }
                n12Var.cleanPrev();
                obj = objH;
            }
            return obj;
        }
        return new k12(s());
    }

    public final boolean g(long j) {
        return j < Y.get(this) || j < X.get(this) + ((long) this.a);
    }

    @Override // defpackage.n1c
    public final Object h(Continuation continuation) {
        return C(this, continuation);
    }

    @Override // defpackage.kxc
    public final boolean i(Throwable th) {
        return j(th, false);
    }

    @Override // defpackage.n1c
    public final os0 iterator() {
        return new os0(this);
    }

    public final boolean j(Throwable th, boolean z) {
        boolean z2;
        long j;
        long j2;
        long j3;
        Object obj;
        long j4;
        long j5;
        AtomicLongFieldUpdater atomicLongFieldUpdater = o;
        if (z) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
                if (((int) (j5 >> 60)) != 0) {
                    break;
                }
                n12 n12Var = ws0.a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (1 << 60) + (j5 & 1152921504606846975L)));
        }
        Symbol symbol = ws0.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = z0;
            if (atomicReferenceFieldUpdater.compareAndSet(this, symbol, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != symbol) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j4 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j4, (3 << 60) + (j4 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(this);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = j & 1152921504606846975L;
                    j3 = 2;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = j & 1152921504606846975L;
                    j3 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j, (j3 << 60) + j2));
        }
        p();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = A0;
                obj = atomicReferenceFieldUpdater2.get(this);
                Symbol symbol2 = obj == null ? ws0.q : ws0.r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, symbol2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                ete.g(1, obj);
                ((u16) obj).invoke(s());
            }
        }
        return z2;
    }

    @Override // defpackage.kxc
    public final void k(ty0 ty0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = A0;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, ty0Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Symbol symbol = ws0.q;
            if (obj != symbol) {
                if (obj == ws0.r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked".toString());
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            Symbol symbol2 = ws0.r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, symbol, symbol2)) {
                if (atomicReferenceFieldUpdater.get(this) != symbol) {
                    break;
                }
            }
            ty0Var.invoke(s());
            return;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0078, code lost:
    
        r1 = (defpackage.n12) r1.getPrev();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.n12 l(long r12) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.l(long):n12");
    }

    public final void m(long j) {
        UndeliveredElementException undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
        n12 n12Var = (n12) x0.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = X;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.a + j2, Y.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j2, j2 + 1)) {
                int i = ws0.b;
                long j3 = j2 / i;
                int i2 = (int) (j2 % i);
                if (n12Var.id != j3) {
                    n12 n12VarR = r(j3, n12Var);
                    if (n12VarR == null) {
                        continue;
                    } else {
                        n12Var = n12VarR;
                    }
                }
                Object objH = H(n12Var, i2, j2, null);
                if (objH != ws0.o) {
                    n12Var.cleanPrev();
                    u16 u16Var = this.b;
                    if (u16Var != null && (undeliveredElementExceptionCallUndeliveredElementCatchingException$default = OnUndeliveredElementKt.callUndeliveredElementCatchingException$default(u16Var, objH, null, 2, null)) != null) {
                        throw undeliveredElementExceptionCallUndeliveredElementCatchingException$default;
                    }
                } else if (j2 < u()) {
                    n12Var.cleanPrev();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return r1;
     */
    @Override // defpackage.kxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object n(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.n(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d3, code lost:
    
        r3.u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01d6, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01ed, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
    
        r4 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
    
        r5 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        c(r26, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f8, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00fd, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fe, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x014f, code lost:
    
        if (r24 >= r5.get(r26)) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0151, code lost:
    
        r19.cleanPrev();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0154, code lost:
    
        r2 = r27;
        r3 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0158, code lost:
    
        c(r26, r2, r3);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [zv1] */
    @Override // defpackage.kxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object o(java.lang.Object r27, kotlin.coroutines.Continuation r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.o(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // defpackage.kxc
    public final boolean p() {
        return w(o.get(this), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0199, code lost:
    
        v(r17);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x019c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q() {
        /*
            Method dump skipped, instructions count: 413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.q():void");
    }

    public final n12 r(long j, n12 n12Var) {
        Object objFindSegmentInternal;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        n12 n12Var2 = ws0.a;
        vs0 vs0Var = vs0.a;
        loop0: while (true) {
            objFindSegmentInternal = ConcurrentLinkedListKt.findSegmentInternal(n12Var, j, vs0Var);
            if (!SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal)) {
                Segment segmentM22getSegmentimpl = SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x0;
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
        if (SegmentOrClosed.m24isClosedimpl(objFindSegmentInternal)) {
            p();
            if (n12Var.id * ws0.b >= u()) {
                return null;
            }
            n12Var.cleanPrev();
            return null;
        }
        n12 n12Var3 = (n12) SegmentOrClosed.m22getSegmentimpl(objFindSegmentInternal);
        if (!z() && j <= Y.get(this) / ws0.b) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = y0;
                Segment segment2 = (Segment) atomicReferenceFieldUpdater2.get(this);
                if (segment2.id >= n12Var3.id || !n12Var3.tryIncPointers$kotlinx_coroutines_core()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, segment2, n12Var3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != segment2) {
                        if (n12Var3.decPointers$kotlinx_coroutines_core()) {
                            n12Var3.remove();
                        }
                    }
                }
                if (segment2.decPointers$kotlinx_coroutines_core()) {
                    segment2.remove();
                }
            }
        }
        long j3 = n12Var3.id;
        if (j3 <= j) {
            return n12Var3;
        }
        long j4 = j3 * ws0.b;
        do {
            atomicLongFieldUpdater = X;
            j2 = atomicLongFieldUpdater.get(this);
            if (j2 >= j4) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j2, j4));
        if (n12Var3.id * ws0.b >= u()) {
            return null;
        }
        n12Var3.cleanPrev();
        return null;
    }

    public final Throwable s() {
        return (Throwable) z0.get(this);
    }

    public final Throwable t() {
        Throwable thS = s();
        return thS == null ? new ClosedSendChannelException("Channel was closed") : thS;
    }

    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ae, code lost:
    
        r3 = (defpackage.n12) r3.getNext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01b5, code lost:
    
        if (r3 != null) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.toString():java.lang.String");
    }

    public final long u() {
        return o.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c9, code lost:
    
        r0 = (defpackage.n12) r0.getPrev();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean w(long r19, boolean r21) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.us0.w(long, boolean):boolean");
    }

    public final boolean x() {
        return w(o.get(this), true);
    }

    public boolean y() {
        return false;
    }

    public final boolean z() {
        long j = Y.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }
}
