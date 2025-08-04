package defpackage;

import android.os.Looper;
import java.io.File;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes2.dex */
public final class i6a implements fn6 {
    public final c6a a;
    public final d6a b;
    public final r7e e;
    public final r7e f;
    public final CountDownLatch c = new CountDownLatch(1);
    public final ArrayList d = new ArrayList();
    public final String g = i6a.class.getName();

    public i6a(c6a c6aVar, d6a d6aVar) {
        this.a = c6aVar;
        this.b = d6aVar;
        final int i = 1;
        final int i2 = 0;
        this.e = new r7e(new s16(this) { // from class: a6a
            public final /* synthetic */ i6a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return n1g.a((hu3) this.b.b.d.invoke());
                    default:
                        mg5 mg5Var = (mg5) this.b.b.b.getValue();
                        mg5Var.getClass();
                        return new rp7(mg5.g(mg5Var.b(), "upload").getAbsolutePath());
                }
            }
        });
        this.f = new r7e(new s16(this) { // from class: a6a
            public final /* synthetic */ i6a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return n1g.a((hu3) this.b.b.d.invoke());
                    default:
                        mg5 mg5Var = (mg5) this.b.b.b.getValue();
                        mg5Var.getClass();
                        return new rp7(mg5.g(mg5Var.b(), "upload").getAbsolutePath());
                }
            }
        });
        if (i()) {
            final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: b6a
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) throws Throwable {
                    i6a i6aVar = this.a;
                    Thread.UncaughtExceptionHandler uncaughtExceptionHandler = defaultUncaughtExceptionHandler;
                    String str = i6aVar.g;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null) {
                        fn6Var.a(tn7.x0, str, "!!! APPCRASH !!!", (8 & 8) != 0 ? null : null, (8 & 16) != 0 ? null : th);
                    }
                    i6aVar.h();
                    xs7.M(bw4.a, new g6a(i6aVar, null));
                    if (uncaughtExceptionHandler != null) {
                        uncaughtExceptionHandler.uncaughtException(thread, th);
                    }
                }
            });
        }
        fn6 fn6Var = udd.e;
        n5a n5aVar = fn6Var instanceof n5a ? (n5a) fn6Var : null;
        udd.e = this;
        if ((c() || c6aVar != null) && n5aVar != null) {
            Iterator it = n5aVar.a.iterator();
            while (it.hasNext()) {
                nn7 nn7Var = (nn7) it.next();
                this.b.getClass();
                String str = (String) nn7Var.g.getValue();
                ThreadLocal threadLocal = nn7.h;
                j(nn7Var.a.a, nn7Var.b, str, nn7Var.c, hhd.J(nn7Var.a, str, nn7Var.c, Long.valueOf(nn7Var.e)), nn7Var.f, nn7Var.e);
            }
            n5aVar.a.clear();
        }
    }

    @Override // defpackage.fn6
    public final void a(tn7 tn7Var, String str, String str2, Object[] objArr, Throwable th) {
        if (c()) {
            super.a(tn7Var, str, str2, objArr, th);
        }
    }

    @Override // defpackage.fn6
    public final boolean c() {
        d6a d6aVar = this.b;
        d6aVar.getClass();
        t14 t14Var = (t14) d6aVar.c.invoke();
        t14Var.getClass();
        return t14Var != t14.DISABLED;
    }

    @Override // defpackage.fn6
    public final void d(tn7 tn7Var, String str, String str2, Throwable th) {
        String strValueOf;
        if (c() || this.a != null) {
            Thread threadCurrentThread = Thread.currentThread();
            if (((Looper) aie.a.getValue()).isCurrentThread()) {
                strValueOf = "ui";
            } else {
                String name = threadCurrentThread.getName();
                strValueOf = (name == null || name.length() == 0) ? String.valueOf(threadCurrentThread.getId()) : threadCurrentThread.getName();
            }
            this.b.getClass();
            ThreadLocal threadLocal = nn7.h;
            String strJ = hhd.j(strValueOf, str);
            j(tn7Var.a, str, strJ, str2, hhd.J(tn7Var, strJ, str2, Long.valueOf(System.currentTimeMillis())), th, 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object f(kotlin.coroutines.Continuation r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6a.f(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArrayList g() {
        ArrayList arrayList = this.d;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            le5 le5Var = (le5) it.next();
            u23.K(p23.B(le5Var.c(), (File) le5Var.i.getValue()), arrayList2);
        }
        return arrayList2;
    }

    public final synchronized void h() {
        if (i()) {
            if (this.c.getCount() == 0) {
                return;
            }
            try {
                for (e6a e6aVar : this.b.a) {
                    ArrayList arrayList = this.d;
                    ou3 ou3Var = (ou3) this.e.getValue();
                    int i = e6aVar.e;
                    p7c p7cVar = e6aVar.b;
                    p7c p7cVar2 = e6aVar.c;
                    arrayList.add(new le5(new zu4(this, 24, e6aVar), i, ou3Var, e6aVar.d, p7cVar, p7cVar2));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.c.countDown();
        }
    }

    public final boolean i() {
        d6a d6aVar = this.b;
        d6aVar.getClass();
        t14 t14Var = (t14) d6aVar.c.invoke();
        t14Var.getClass();
        return t14Var == t14.FILE_LOGS || t14Var == t14.DEV_OPTIONS_MENU;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0094, code lost:
    
        if (r11 == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009a, code lost:
    
        if (r11.length() != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a5, code lost:
    
        if (((defpackage.sne) defpackage.op.e.getValue()) == null) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a7, code lost:
    
        defpackage.sne.a(r10 + ": " + r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00be, code lost:
    
        r7 = defpackage.tn7.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c1, code lost:
    
        if (r8 < 6) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c3, code lost:
    
        if (r13 == null) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00cd, code lost:
    
        if (((defpackage.sne) defpackage.op.e.getValue()) == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d0, code lost:
    
        if (r8 != 3) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d2, code lost:
    
        r7 = defpackage.sn7.Z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d5, code lost:
    
        if (r8 != 4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d7, code lost:
    
        r7 = defpackage.sn7.Y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00db, code lost:
    
        if (r8 != 5) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dd, code lost:
    
        r7 = defpackage.sn7.o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        if (r8 != 6) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e2, code lost:
    
        r7 = defpackage.sn7.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e6, code lost:
    
        if (r8 != 7) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00e8, code lost:
    
        r7 = defpackage.sn7.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00eb, code lost:
    
        r7 = defpackage.sn7.X;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ed, code lost:
    
        defpackage.sne.b(r7.a, r13, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(int r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.Throwable r13, long r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6a.j(int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Throwable, long):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(kotlin.coroutines.Continuation r7) throws java.lang.InterruptedException {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.h6a
            if (r0 == 0) goto L13
            r0 = r7
            h6a r0 = (defpackage.h6a) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            h6a r0 = new h6a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            java.util.Iterator r6 = r0.o
            defpackage.wx3.H(r7)
            goto L4c
        L29:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L31:
            defpackage.wx3.H(r7)
            boolean r7 = r6.i()
            if (r7 != 0) goto L3d
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L3d:
            java.util.concurrent.CountDownLatch r7 = r6.c     // Catch: java.lang.InterruptedException -> L66
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.InterruptedException -> L66
            r4 = 3
            r7.await(r4, r2)     // Catch: java.lang.InterruptedException -> L66
            java.util.ArrayList r6 = r6.d
            java.util.Iterator r6 = r6.iterator()
        L4c:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L63
            java.lang.Object r7 = r6.next()
            le5 r7 = (defpackage.le5) r7
            r0.o = r6
            r0.Z = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 != r1) goto L4c
            return r1
        L63:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6a.k(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
