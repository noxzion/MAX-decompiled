package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class yvc implements pv1, zvc, fef {
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(yvc.class, Object.class, "state$volatile");
    public final hu3 a;
    public Object c;
    private volatile /* synthetic */ Object state$volatile = bwc.a;
    public ArrayList b = new ArrayList(2);
    public int o = -1;
    public Object X = bwc.d;

    public yvc(hu3 hu3Var) {
        this.a = hu3Var;
    }

    @Override // defpackage.fef
    public final void a(Segment segment, int i) {
        this.c = segment;
        this.o = i;
    }

    @Override // defpackage.pv1
    public final void b(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == bwc.b) {
                return;
            }
            Symbol symbol = bwc.c;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, symbol)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.b;
            if (arrayList == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((wvc) it.next()).a();
            }
            this.X = bwc.d;
            this.b = null;
            return;
        }
    }

    public final Object c(Continuation continuation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        wvc wvcVar = (wvc) atomicReferenceFieldUpdater.get(this);
        Object obj = this.X;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                wvc wvcVar2 = (wvc) it.next();
                if (wvcVar2 != wvcVar) {
                    wvcVar2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, bwc.b);
            this.X = bwc.d;
            this.b = null;
        }
        Object obj2 = wvcVar.a;
        k26 k26Var = wvcVar.c;
        Object obj3 = wvcVar.d;
        Object objInvoke = k26Var.invoke(obj2, obj3, obj);
        Symbol symbol = bwc.e;
        Object obj4 = wvcVar.e;
        return obj3 == symbol ? ((u16) obj4).invoke(continuation) : ((i26) obj4).invoke(objInvoke, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.xvc
            if (r0 == 0) goto L13
            r0 = r11
            xvc r0 = (defpackage.xvc) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            xvc r0 = new xvc
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L34
            if (r2 != r4) goto L2c
            defpackage.wx3.H(r11)
            goto Lc7
        L2c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L34:
            yvc r10 = r0.o
            defpackage.wx3.H(r11)
            goto Lbc
        L3b:
            defpackage.wx3.H(r11)
            r0.o = r10
            r0.Z = r5
            zv1 r11 = new zv1
            kotlin.coroutines.Continuation r2 = defpackage.urd.y(r0)
            r11.<init>(r5, r2)
            r11.n()
        L4e:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = defpackage.yvc.Y
            java.lang.Object r6 = r2.get(r10)
            kotlinx.coroutines.internal.Symbol r7 = defpackage.bwc.a
            jue r8 = defpackage.jue.a
            if (r6 != r7) goto L6b
        L5a:
            boolean r7 = r2.compareAndSet(r10, r6, r11)
            if (r7 == 0) goto L64
            defpackage.bm3.s(r11, r10)
            goto Lb2
        L64:
            java.lang.Object r7 = r2.get(r10)
            if (r7 == r6) goto L5a
            goto L4e
        L6b:
            boolean r9 = r6 instanceof java.util.List
            if (r9 == 0) goto L99
        L6f:
            boolean r8 = r2.compareAndSet(r10, r6, r7)
            if (r8 == 0) goto L92
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r2 = r6.iterator()
        L7b:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L4e
            java.lang.Object r6 = r2.next()
            wvc r6 = r10.e(r6)
            r6.g = r3
            r7 = -1
            r6.h = r7
            r10.f(r6, r5)
            goto L7b
        L92:
            java.lang.Object r8 = r2.get(r10)
            if (r8 == r6) goto L6f
            goto L4e
        L99:
            boolean r2 = r6 instanceof defpackage.wvc
            if (r2 == 0) goto Lc8
            wvc r6 = (defpackage.wvc) r6
            java.lang.Object r2 = r10.X
            k26 r5 = r6.f
            if (r5 == 0) goto Lae
            java.lang.Object r6 = r6.d
            java.lang.Object r2 = r5.invoke(r10, r6, r2)
            k26 r2 = (defpackage.k26) r2
            goto Laf
        Lae:
            r2 = r3
        Laf:
            r11.e(r8, r2)
        Lb2:
            java.lang.Object r11 = r11.m()
            if (r11 != r1) goto Lb9
            r8 = r11
        Lb9:
            if (r8 != r1) goto Lbc
            return r1
        Lbc:
            r0.o = r3
            r0.Z = r4
            java.lang.Object r11 = r10.c(r0)
            if (r11 != r1) goto Lc7
            return r1
        Lc7:
            return r11
        Lc8:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r0 = "unexpected state: "
            r11.<init>(r0)
            r11.append(r6)
            java.lang.String r11 = r11.toString()
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yvc.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final wvc e(Object obj) {
        ArrayList arrayList = this.b;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((wvc) next).a == obj) {
                obj2 = next;
                break;
            }
        }
        wvc wvcVar = (wvc) obj2;
        if (wvcVar != null) {
            return wvcVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    public final void f(wvc wvcVar, boolean z) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
        if (atomicReferenceFieldUpdater.get(this) instanceof wvc) {
            return;
        }
        Object obj = wvcVar.a;
        if (!z) {
            ArrayList arrayList = this.b;
            if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((wvc) it.next()).a == obj) {
                        throw new IllegalStateException(("Cannot use select clauses on the same object: " + obj).toString());
                    }
                }
            }
        }
        wvcVar.b.invoke(obj, this, wvcVar.d);
        if (this.X != bwc.d) {
            atomicReferenceFieldUpdater.set(this, wvcVar);
            return;
        }
        if (!z) {
            this.b.add(wvcVar);
        }
        wvcVar.g = this.c;
        wvcVar.h = this.o;
        this.c = null;
        this.o = -1;
    }

    public final boolean g(Object obj, Object obj2) {
        return h(obj, obj2) == 0;
    }

    public final int h(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Y;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof yv1)) {
                if (hhd.f(obj3, bwc.b) || (obj3 instanceof wvc)) {
                    return 3;
                }
                if (hhd.f(obj3, bwc.c)) {
                    return 2;
                }
                if (hhd.f(obj3, bwc.a)) {
                    List listSingletonList = Collections.singletonList(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, listSingletonList)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    throw new IllegalStateException(("Unexpected state: " + obj3).toString());
                }
                ArrayList arrayListJ0 = o23.j0((Collection) obj3, obj);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, arrayListJ0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                return 1;
            }
            wvc wvcVarE = e(obj);
            if (wvcVarE != null) {
                k26 k26Var = wvcVarE.f;
                k26 k26Var2 = k26Var != null ? (k26) k26Var.invoke(this, wvcVarE.d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, wvcVarE)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                yv1 yv1Var = (yv1) obj3;
                this.X = obj2;
                Symbol symbol = bwc.a;
                Symbol symbolL = yv1Var.l(jue.a, k26Var2);
                if (symbolL == null) {
                    this.X = bwc.d;
                    return 2;
                }
                yv1Var.q(symbolL);
                return 0;
            }
            continue;
        }
    }
}
