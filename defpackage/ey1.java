package defpackage;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public abstract class ey1 implements i1e {
    public long X;
    public long Y;
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final PriorityQueue c;
    public ay1 o;

    public ey1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new ay1(1));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            zx1 zx1Var = new zx1(0, this);
            cy1 cy1Var = new cy1();
            cy1Var.Z = zx1Var;
            arrayDeque.add(cy1Var);
        }
        this.c = new PriorityQueue();
    }

    @Override // defpackage.i1e
    public final void a(long j) {
        this.X = j;
    }

    public abstract p87 b();

    public abstract void d(ay1 ay1Var);

    @Override // defpackage.j24
    public final Object e() {
        swb.h(this.o == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        ay1 ay1Var = (ay1) arrayDeque.pollFirst();
        this.o = ay1Var;
        return ay1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006d, code lost:
    
        return null;
     */
    @Override // defpackage.j24
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.p1e c() {
        /*
            r12 = this;
            java.util.ArrayDeque r0 = r12.b
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.PriorityQueue r1 = r12.c
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L6d
            java.lang.Object r3 = r1.peek()
            ay1 r3 = (defpackage.ay1) r3
            int r4 = defpackage.mze.a
            long r3 = r3.Y
            long r5 = r12.X
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6d
            java.lang.Object r1 = r1.poll()
            ay1 r1 = (defpackage.ay1) r1
            r3 = 4
            boolean r4 = r1.f(r3)
            java.util.ArrayDeque r5 = r12.a
            if (r4 == 0) goto L41
            java.lang.Object r12 = r0.pollFirst()
            p1e r12 = (defpackage.p1e) r12
            r12.a(r3)
            r1.v()
            r5.add(r1)
            return r12
        L41:
            r12.d(r1)
            boolean r3 = r12.g()
            if (r3 == 0) goto L66
            p87 r9 = r12.b()
            java.lang.Object r12 = r0.pollFirst()
            p1e r12 = (defpackage.p1e) r12
            long r7 = r1.Y
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            r6 = r12
            r6.w(r7, r9, r10)
            r1.v()
            r5.add(r1)
            return r12
        L66:
            r1.v()
            r5.add(r1)
            goto La
        L6d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ey1.c():p1e");
    }

    @Override // defpackage.j24
    public void flush() {
        ArrayDeque arrayDeque;
        this.Y = 0L;
        this.X = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            ay1 ay1Var = (ay1) priorityQueue.poll();
            int i = mze.a;
            ay1Var.v();
            arrayDeque.add(ay1Var);
        }
        ay1 ay1Var2 = this.o;
        if (ay1Var2 != null) {
            ay1Var2.v();
            arrayDeque.add(ay1Var2);
            this.o = null;
        }
    }

    public abstract boolean g();

    @Override // defpackage.j24
    public final void l(n1e n1eVar) {
        swb.e(n1eVar == this.o);
        ay1 ay1Var = (ay1) n1eVar;
        if (ay1Var.f(Integer.MIN_VALUE)) {
            ay1Var.v();
            this.a.add(ay1Var);
        } else {
            long j = this.Y;
            this.Y = 1 + j;
            ay1Var.z0 = j;
            this.c.add(ay1Var);
        }
        this.o = null;
    }

    @Override // defpackage.j24
    public void release() {
    }
}
