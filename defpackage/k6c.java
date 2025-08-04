package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class k6c {
    public za6 a;
    public ArrayList b;
    public long c;
    public long d;
    public long e;
    public long f;

    public static void b(b7c b7cVar) {
        int i = b7cVar.y0;
        if (!b7cVar.n() && (i & 4) == 0) {
            b7cVar.g();
        }
    }

    public abstract boolean a(b7c b7cVar, b7c b7cVar2, ms msVar, ms msVar2);

    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.b7c r9) {
        /*
            r8 = this;
            za6 r8 = r8.a
            if (r8 == 0) goto La4
            r0 = 1
            r9.v(r0)
            b7c r1 = r9.w0
            r2 = 0
            if (r1 == 0) goto L13
            b7c r1 = r9.x0
            if (r1 != 0) goto L13
            r9.w0 = r2
        L13:
            r9.x0 = r2
            int r1 = r9.y0
            r1 = r1 & 16
            if (r1 == 0) goto L1d
            goto La4
        L1d:
            java.lang.Object r8 = r8.a
            androidx.recyclerview.widget.RecyclerView r8 = (androidx.recyclerview.widget.RecyclerView) r8
            r8.C0()
            ope r1 = r8.x0
            java.lang.Object r2 = r1.X
            xw2 r2 = (defpackage.xw2) r2
            java.lang.Object r3 = r1.o
            u41 r3 = (defpackage.u41) r3
            int r4 = r1.b
            r5 = 0
            android.view.View r6 = r9.a
            if (r4 != r0) goto L45
            java.lang.Object r0 = r1.c
            android.view.View r0 = (android.view.View) r0
            if (r0 != r6) goto L3d
        L3b:
            r0 = r5
            goto L6e
        L3d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeView(At) for a different view"
            r8.<init>(r9)
            throw r8
        L45:
            r7 = 2
            if (r4 == r7) goto L9c
            r1.b = r7     // Catch: java.lang.Throwable -> L59
            androidx.recyclerview.widget.RecyclerView r4 = r3.a     // Catch: java.lang.Throwable -> L59
            int r4 = r4.indexOfChild(r6)     // Catch: java.lang.Throwable -> L59
            r7 = -1
            if (r4 != r7) goto L5b
            r1.X(r6)     // Catch: java.lang.Throwable -> L59
        L56:
            r1.b = r5
            goto L6e
        L59:
            r8 = move-exception
            goto L99
        L5b:
            boolean r7 = r2.S(r4)     // Catch: java.lang.Throwable -> L59
            if (r7 == 0) goto L6b
            r2.Z(r4)     // Catch: java.lang.Throwable -> L59
            r1.X(r6)     // Catch: java.lang.Throwable -> L59
            r3.a(r4)     // Catch: java.lang.Throwable -> L59
            goto L56
        L6b:
            r1.b = r5
            goto L3b
        L6e:
            if (r0 == 0) goto L88
            b7c r1 = androidx.recyclerview.widget.RecyclerView.U(r6)
            t6c r2 = r8.c
            r2.k(r1)
            t6c r2 = r8.c
            r2.h(r1)
            boolean r1 = androidx.recyclerview.widget.RecyclerView.Q1
            if (r1 == 0) goto L88
            java.util.Objects.toString(r6)
            r8.toString()
        L88:
            r1 = r0 ^ 1
            r8.D0(r1)
            if (r0 != 0) goto La4
            boolean r9 = r9.r()
            if (r9 == 0) goto La4
            r8.removeDetachedView(r6, r5)
            goto La4
        L99:
            r1.b = r5
            throw r8
        L9c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Cannot call removeViewIfHidden within removeViewIfHidden"
            r8.<init>(r9)
            throw r8
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k6c.c(b7c):void");
    }

    public abstract void d(b7c b7cVar);

    public abstract void e();

    public abstract boolean f();
}
