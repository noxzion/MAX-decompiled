package defpackage;

import android.database.Cursor;
import android.view.View;

/* loaded from: classes2.dex */
public final class vp6 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ vp6(int i, View view, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void b() {
        try {
            d();
        } catch (Error e) {
            synchronized (((ryc) this.b).a) {
                ((ryc) this.b).o = 1;
                throw e;
            }
        }
    }

    private final void c() {
    }

    public u3d a() {
        q07 q07Var = (q07) this.b;
        u3d u3dVar = new u3d();
        Cursor cursorO = q07Var.a.o(new ygd("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null);
        while (cursorO.moveToNext()) {
            try {
                u3dVar.add(Integer.valueOf(cursorO.getInt(0)));
            } finally {
            }
        }
        urd.l(cursorO, null);
        u3d u3dVarH = z3d.h(u3dVar);
        if (!u3dVarH.a.isEmpty()) {
            if (((q07) this.b).h == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            yz5 yz5Var = ((q07) this.b).h;
            if (yz5Var == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            yz5Var.n();
        }
        return u3dVarH;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0051, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0057, code lost:
    
        r4.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.b     // Catch: java.lang.Throwable -> L55
            ryc r2 = (defpackage.ryc) r2     // Catch: java.lang.Throwable -> L55
            java.util.ArrayDeque r2 = r2.a     // Catch: java.lang.Throwable -> L55
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L55
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.b     // Catch: java.lang.Throwable -> L20
            ryc r0 = (defpackage.ryc) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.o     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L1f
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
        L1f:
            return
        L20:
            r10 = move-exception
            goto L5b
        L22:
            long r6 = r0.X     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.X = r6     // Catch: java.lang.Throwable -> L20
            r0.o = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.b     // Catch: java.lang.Throwable -> L20
            ryc r4 = (defpackage.ryc) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.a     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L4b
            java.lang.Object r10 = r10.b     // Catch: java.lang.Throwable -> L20
            ryc r10 = (defpackage.ryc) r10     // Catch: java.lang.Throwable -> L20
            r10.o = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L4a
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
        L4a:
            return
        L4b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L55
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L55 java.lang.RuntimeException -> L57
            goto L2
        L55:
            r10 = move-exception
            goto L5d
        L57:
            r4.toString()     // Catch: java.lang.Throwable -> L55
            goto L2
        L5b:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L55
        L5d:
            if (r1 == 0) goto L66
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L66:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp6.d():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0272  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1068
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vp6.run():void");
    }

    public /* synthetic */ vp6(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
