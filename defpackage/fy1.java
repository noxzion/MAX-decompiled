package defpackage;

import java.util.ArrayDeque;
import java.util.PriorityQueue;

/* loaded from: classes.dex */
public abstract class fy1 implements j1e {
    public final ArrayDeque a = new ArrayDeque();
    public final ArrayDeque b;
    public final PriorityQueue c;
    public by1 d;
    public long e;
    public long f;
    public long g;

    public fy1() {
        for (int i = 0; i < 10; i++) {
            this.a.add(new by1(1));
        }
        this.b = new ArrayDeque();
        for (int i2 = 0; i2 < 2; i2++) {
            ArrayDeque arrayDeque = this.b;
            zx1 zx1Var = new zx1(1, this);
            dy1 dy1Var = new dy1();
            dy1Var.w0 = zx1Var;
            arrayDeque.add(dy1Var);
        }
        this.c = new PriorityQueue();
        this.g = -9223372036854775807L;
    }

    @Override // defpackage.j1e
    public final void a(long j) {
        this.e = j;
    }

    @Override // defpackage.k24
    public final void b(long j) {
        this.g = j;
    }

    @Override // defpackage.k24
    public final void d(o1e o1eVar) {
        oyb.d(o1eVar == this.d);
        by1 by1Var = (by1) o1eVar;
        long j = this.g;
        if (j == -9223372036854775807L || by1Var.Z >= j) {
            long j2 = this.f;
            this.f = 1 + j2;
            by1Var.A0 = j2;
            this.c.add(by1Var);
        } else {
            by1Var.v();
            this.a.add(by1Var);
        }
        this.d = null;
    }

    @Override // defpackage.k24
    public final Object e() {
        oyb.k(this.d == null);
        ArrayDeque arrayDeque = this.a;
        if (arrayDeque.isEmpty()) {
            return null;
        }
        by1 by1Var = (by1) arrayDeque.pollFirst();
        this.d = by1Var;
        return by1Var;
    }

    public abstract gy1 f();

    @Override // defpackage.k24
    public void flush() {
        ArrayDeque arrayDeque;
        this.f = 0L;
        this.e = 0L;
        while (true) {
            PriorityQueue priorityQueue = this.c;
            boolean zIsEmpty = priorityQueue.isEmpty();
            arrayDeque = this.a;
            if (zIsEmpty) {
                break;
            }
            by1 by1Var = (by1) priorityQueue.poll();
            int i = oze.a;
            by1Var.v();
            arrayDeque.add(by1Var);
        }
        by1 by1Var2 = this.d;
        if (by1Var2 != null) {
            by1Var2.v();
            arrayDeque.add(by1Var2);
            this.d = null;
        }
    }

    public abstract void g(by1 by1Var);

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006a, code lost:
    
        return null;
     */
    @Override // defpackage.k24
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public defpackage.q1e c() {
        /*
            r7 = this;
            java.util.ArrayDeque r0 = r7.b
            boolean r1 = r0.isEmpty()
            r2 = 0
            if (r1 == 0) goto La
            return r2
        La:
            java.util.PriorityQueue r1 = r7.c
            boolean r3 = r1.isEmpty()
            if (r3 != 0) goto L6a
            java.lang.Object r3 = r1.peek()
            by1 r3 = (defpackage.by1) r3
            int r4 = defpackage.oze.a
            long r3 = r3.Z
            long r5 = r7.e
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 > 0) goto L6a
            java.lang.Object r1 = r1.poll()
            by1 r1 = (defpackage.by1) r1
            r3 = 4
            boolean r4 = r1.f(r3)
            java.util.ArrayDeque r5 = r7.a
            if (r4 == 0) goto L41
            java.lang.Object r7 = r0.pollFirst()
            q1e r7 = (defpackage.q1e) r7
            r7.a(r3)
            r1.v()
            r5.add(r1)
            return r7
        L41:
            r7.g(r1)
            boolean r3 = r7.i()
            if (r3 == 0) goto L63
            gy1 r7 = r7.f()
            java.lang.Object r0 = r0.pollFirst()
            q1e r0 = (defpackage.q1e) r0
            long r2 = r1.Z
            r0.c = r2
            r0.X = r7
            r0.Y = r2
            r1.v()
            r5.add(r1)
            return r0
        L63:
            r1.v()
            r5.add(r1)
            goto La
        L6a:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fy1.c():q1e");
    }

    public abstract boolean i();

    @Override // defpackage.k24
    public void release() {
    }
}
