package defpackage;

import java.io.File;
import java.util.ArrayDeque;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class lf5 extends q1 {
    public final /* synthetic */ dyc X;
    public final /* synthetic */ int c = 1;
    public final ArrayDeque o;

    public lf5(nf5 nf5Var) {
        this.X = nf5Var;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.o = arrayDeque;
        if (nf5Var.a.isDirectory()) {
            arrayDeque.push(b(nf5Var.a));
        } else if (nf5Var.a.isFile()) {
            arrayDeque.push(new jf5(nf5Var.a));
        } else {
            this.a = 2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009c, code lost:
    
        r0 = r2;
     */
    @Override // defpackage.q1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            r7 = this;
            int r0 = r7.c
            switch(r0) {
                case 0: goto L5f;
                default: goto L5;
            }
        L5:
            java.util.ArrayDeque r0 = r7.o
            java.lang.Object r1 = r0.peek()
            zre r1 = (defpackage.zre) r1
            if (r1 != 0) goto L11
            r0 = 0
            goto L53
        L11:
            java.lang.Object r2 = r1.a()
            if (r2 != 0) goto L1b
            r0.pop()
            goto L5
        L1b:
            dyc r3 = r7.X
            ase r3 = (defpackage.ase) r3
            int r4 = r3.c
            r5 = 3
            int r6 = r3.g
            java.lang.Object r1 = r1.a
            if (r4 != r5) goto L3a
            if (r2 == r1) goto L38
            int r1 = r0.size()
            if (r1 < r6) goto L31
            goto L38
        L31:
            ure r1 = r7.c(r2)
            r0.add(r1)
        L38:
            r0 = r2
            goto L53
        L3a:
            if (r2 == r1) goto L38
            u16 r1 = r3.b
            java.lang.Object r1 = r1.invoke(r2)
            if (r1 == 0) goto L38
            int r1 = r0.size()
            if (r1 < r6) goto L4b
            goto L38
        L4b:
            ure r1 = r7.c(r2)
            r0.push(r1)
            goto L5
        L53:
            if (r0 == 0) goto L5b
            r7.b = r0
            r0 = 1
            r7.a = r0
            goto L5e
        L5b:
            r0 = 2
            r7.a = r0
        L5e:
            return
        L5f:
            java.util.ArrayDeque r0 = r7.o
            java.lang.Object r1 = r0.peek()
            mf5 r1 = (defpackage.mf5) r1
            if (r1 != 0) goto L6b
            r0 = 0
            goto L9d
        L6b:
            java.io.File r2 = r1.a()
            if (r2 != 0) goto L75
            r0.pop()
            goto L5f
        L75:
            java.io.File r1 = r1.a
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto L9c
            boolean r1 = r2.isDirectory()
            if (r1 == 0) goto L9c
            int r1 = r0.size()
            dyc r3 = r7.X
            nf5 r3 = (defpackage.nf5) r3
            r3.getClass()
            r3 = 2147483647(0x7fffffff, float:NaN)
            if (r1 < r3) goto L94
            goto L9c
        L94:
            hf5 r1 = r7.b(r2)
            r0.push(r1)
            goto L5f
        L9c:
            r0 = r2
        L9d:
            if (r0 == 0) goto La5
            r7.b = r0
            r0 = 1
            r7.a = r0
            goto La8
        La5:
            r0 = 2
            r7.a = r0
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lf5.a():void");
    }

    public hf5 b(File file) {
        int iT = hr1.t(((nf5) this.X).b);
        if (iT == 0) {
            return new kf5(this, file);
        }
        if (iT == 1) {
            return new if5(this, file);
        }
        throw new NoWhenBranchMatchedException();
    }

    public ure c(Object obj) {
        int iT = hr1.t(((ase) this.X).c);
        if (iT == 0) {
            return new yre(this, obj);
        }
        if (iT == 1) {
            return new vre(this, obj);
        }
        if (iT == 2) {
            return new wre(this, obj);
        }
        throw new NoWhenBranchMatchedException();
    }

    public lf5(ase aseVar) {
        this.X = aseVar;
        ArrayDeque arrayDeque = new ArrayDeque();
        this.o = arrayDeque;
        u16 u16Var = aseVar.b;
        Object obj = aseVar.a;
        if (u16Var.invoke(obj) != null) {
            arrayDeque.push(c(obj));
            if (aseVar.c == 3) {
                arrayDeque.push(new xre(this, obj));
                return;
            }
            return;
        }
        arrayDeque.push(new xre(this, obj));
    }
}
