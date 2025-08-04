package defpackage;

import android.net.Uri;
import androidx.media3.common.PriorityTaskManager$PriorityTooLowException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class avc implements tl4 {
    public final yz3 a;
    public final lja b;
    public final ArrayList c;
    public final gv0 d;
    public final av0 e;
    public final pv0 f;
    public final Executor g;
    public final long h;
    public final ArrayList i;
    public volatile boolean j;

    public avc(l68 l68Var, lja ljaVar, gv0 gv0Var, Executor executor) {
        l68Var.b.getClass();
        a68 a68Var = l68Var.b;
        this.a = d(a68Var.a);
        this.b = ljaVar;
        this.c = new ArrayList(a68Var.e);
        this.d = gv0Var;
        this.g = executor;
        av0 av0Var = gv0Var.a;
        av0Var.getClass();
        this.e = av0Var;
        this.f = pv0.c;
        this.i = new ArrayList();
        this.h = oze.S(20000L);
    }

    public static yz3 d(Uri uri) {
        Map mapEmptyMap = Collections.emptyMap();
        oyb.m(uri, "The uri must be set.");
        return new yz3(uri, 0L, 1, null, mapEmptyMap, 0L, -1L, null, 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(java.util.List r20, defpackage.pv0 r21, long r22) {
        /*
            r0 = r20
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r2 = 0
            r3 = r2
        L9:
            int r4 = r20.size()
            if (r2 >= r4) goto Lc0
            java.lang.Object r4 = r0.get(r2)
            yuc r4 = (defpackage.yuc) r4
            yz3 r5 = r4.b
            r6 = r21
            java.lang.String r5 = r6.g(r5)
            java.lang.Object r7 = r1.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            if (r7 != 0) goto L27
            r8 = 0
            goto L31
        L27:
            int r8 = r7.intValue()
            java.lang.Object r8 = r0.get(r8)
            yuc r8 = (defpackage.yuc) r8
        L31:
            if (r8 == 0) goto La4
            long r9 = r8.a
            long r11 = r9 + r22
            long r13 = r4.a
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 > 0) goto La4
            yz3 r8 = r8.b
            android.net.Uri r11 = r8.a
            yz3 r12 = r4.b
            android.net.Uri r13 = r12.a
            boolean r11 = r11.equals(r13)
            if (r11 == 0) goto La4
            long r13 = r8.g
            r15 = -1
            int r11 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r11 == 0) goto La4
            r11 = r1
            r17 = r2
            long r1 = r8.f
            long r1 = r1 + r13
            r18 = r4
            r19 = r5
            long r4 = r12.f
            int r1 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r1 != 0) goto Lab
            java.lang.String r1 = r8.h
            java.lang.String r2 = r12.h
            boolean r1 = defpackage.oze.a(r1, r2)
            if (r1 == 0) goto Lab
            int r1 = r8.i
            int r2 = r12.i
            if (r1 != r2) goto Lab
            int r1 = r8.c
            int r2 = r12.c
            if (r1 != r2) goto Lab
            java.util.Map r1 = r8.e
            java.util.Map r2 = r12.e
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto Lab
            long r1 = r12.g
            int r4 = (r1 > r15 ? 1 : (r1 == r15 ? 0 : -1))
            if (r4 != 0) goto L8b
        L89:
            r1 = r15
            goto L8e
        L8b:
            long r15 = r13 + r1
            goto L89
        L8e:
            r4 = 0
            yz3 r1 = r8.c(r4, r1)
            r7.getClass()
            int r2 = r7.intValue()
            yuc r4 = new yuc
            r4.<init>(r9, r1)
            r0.set(r2, r4)
            goto Lbb
        La4:
            r11 = r1
            r17 = r2
            r18 = r4
            r19 = r5
        Lab:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            r2 = r19
            r11.put(r2, r1)
            r4 = r18
            r0.set(r3, r4)
            int r3 = r3 + 1
        Lbb:
            int r2 = r17 + 1
            r1 = r11
            goto L9
        Lc0:
            int r1 = r20.size()
            defpackage.oze.X(r0, r3, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.avc.f(java.util.List, pv0, long):void");
    }

    @Override // defpackage.tl4
    public final void a(sl4 sl4Var) {
        iv0 iv0VarC;
        byte[] bArr;
        ArrayDeque arrayDeque;
        ArrayDeque arrayDeque2 = new ArrayDeque();
        ArrayDeque arrayDeque3 = new ArrayDeque();
        try {
            iv0 iv0VarC2 = this.d.c();
            qg5 qg5Var = (qg5) c(new wuc(this, iv0VarC2, this.a), false);
            if (!this.c.isEmpty()) {
                qg5Var = (qg5) qg5Var.a(this.c);
            }
            ArrayList arrayListE = e(iv0VarC2, qg5Var, false);
            Collections.sort(arrayListE);
            f(arrayListE, this.f, this.h);
            int size = arrayListE.size();
            int size2 = arrayListE.size() - 1;
            int i = 0;
            long j = 0;
            long j2 = 0;
            while (size2 >= 0) {
                yz3 yz3Var = ((yuc) arrayListE.get(size2)).b;
                String strG = this.f.g(yz3Var);
                long j3 = yz3Var.g;
                if (j3 == -1) {
                    long jA = zp3.a(((mgd) this.e).i(strG));
                    if (jA != -1) {
                        j3 = jA - yz3Var.f;
                    }
                }
                ArrayDeque arrayDeque4 = arrayDeque3;
                long jG = ((mgd) this.e).g(yz3Var.f, strG, j3);
                j2 += jG;
                if (j3 != -1) {
                    if (j3 == jG) {
                        i++;
                        arrayListE.remove(size2);
                    }
                    if (j != -1) {
                        j += j3;
                    }
                } else {
                    j = -1;
                }
                size2--;
                arrayDeque3 = arrayDeque4;
            }
            ArrayDeque arrayDeque5 = arrayDeque3;
            xuc xucVar = sl4Var != null ? new xuc(sl4Var, j, size, j2, i) : null;
            arrayDeque2.addAll(arrayListE);
            while (!this.j && !arrayDeque2.isEmpty()) {
                if (arrayDeque5.isEmpty()) {
                    iv0VarC = this.d.c();
                    bArr = new byte[131072];
                } else {
                    zuc zucVar = (zuc) arrayDeque5.removeFirst();
                    iv0VarC = zucVar.x0;
                    bArr = zucVar.z0;
                }
                zuc zucVar2 = new zuc((yuc) arrayDeque2.removeFirst(), iv0VarC, xucVar, bArr);
                b(zucVar2);
                this.g.execute(zucVar2);
                int size3 = this.i.size() - 1;
                while (size3 >= 0) {
                    zuc zucVar3 = (zuc) this.i.get(size3);
                    if (arrayDeque2.isEmpty() || zucVar3.b.e()) {
                        try {
                            zucVar3.get();
                            g(size3);
                            arrayDeque = arrayDeque5;
                        } catch (ExecutionException e) {
                            e = e;
                            arrayDeque = arrayDeque5;
                        }
                        try {
                            arrayDeque.addLast(zucVar3);
                        } catch (ExecutionException e2) {
                            e = e2;
                            Throwable cause = e.getCause();
                            cause.getClass();
                            if (!(cause instanceof PriorityTaskManager$PriorityTooLowException)) {
                                if (!(cause instanceof IOException)) {
                                    throw cause;
                                }
                                throw ((IOException) cause);
                            }
                            arrayDeque2.addFirst(zucVar3.w0);
                            g(size3);
                            arrayDeque.addLast(zucVar3);
                            size3--;
                            arrayDeque5 = arrayDeque;
                        }
                    } else {
                        arrayDeque = arrayDeque5;
                    }
                    size3--;
                    arrayDeque5 = arrayDeque;
                }
                ArrayDeque arrayDeque6 = arrayDeque5;
                zucVar2.a.b();
                arrayDeque5 = arrayDeque6;
            }
            for (int i2 = 0; i2 < this.i.size(); i2++) {
                ((iic) this.i.get(i2)).cancel(true);
            }
            for (int size4 = this.i.size() - 1; size4 >= 0; size4--) {
                ((iic) this.i.get(size4)).a();
                g(size4);
            }
        } catch (Throwable th) {
            for (int i3 = 0; i3 < this.i.size(); i3++) {
                ((iic) this.i.get(i3)).cancel(true);
            }
            for (int size5 = this.i.size() - 1; size5 >= 0; size5--) {
                ((iic) this.i.get(size5)).a();
                g(size5);
            }
            throw th;
        }
    }

    public final void b(iic iicVar) {
        synchronized (this.i) {
            try {
                if (this.j) {
                    throw new InterruptedException();
                }
                this.i.add(iicVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object c(iic iicVar, boolean z) throws ExecutionException, InterruptedException, IOException {
        if (z) {
            iicVar.run();
            try {
                return iicVar.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                cause.getClass();
                if (cause instanceof IOException) {
                    throw ((IOException) cause);
                }
                int i = oze.a;
                throw e;
            }
        }
        while (!this.j) {
            b(iicVar);
            this.g.execute(iicVar);
            try {
                return iicVar.get();
            } catch (ExecutionException e2) {
                Throwable cause2 = e2.getCause();
                cause2.getClass();
                if (!(cause2 instanceof PriorityTaskManager$PriorityTooLowException)) {
                    if (cause2 instanceof IOException) {
                        throw ((IOException) cause2);
                    }
                    int i2 = oze.a;
                    throw e2;
                }
            } finally {
                iicVar.a();
                h(iicVar);
            }
        }
        throw new InterruptedException();
    }

    @Override // defpackage.tl4
    public final void cancel() {
        synchronized (this.i) {
            try {
                this.j = true;
                for (int i = 0; i < this.i.size(); i++) {
                    ((iic) this.i.get(i)).cancel(true);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract ArrayList e(iv0 iv0Var, qg5 qg5Var, boolean z);

    public final void g(int i) {
        synchronized (this.i) {
            this.i.remove(i);
        }
    }

    public final void h(iic iicVar) {
        synchronized (this.i) {
            this.i.remove(iicVar);
        }
    }

    @Override // defpackage.tl4
    public final void remove() {
        pv0 pv0Var = this.f;
        av0 av0Var = this.e;
        yz3 yz3Var = this.a;
        gv0 gv0Var = this.d;
        iv0 iv0VarD = gv0Var.d(null, gv0Var.e | 1, -4000);
        try {
            try {
                ArrayList arrayListE = e(iv0VarD, (qg5) c(new wuc(this, iv0VarD, yz3Var), true), true);
                for (int i = 0; i < arrayListE.size(); i++) {
                    ((mgd) av0Var).l(pv0Var.g(((yuc) arrayListE.get(i)).b));
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (Exception unused2) {
            }
        } finally {
            ((mgd) av0Var).l(pv0Var.g(yz3Var));
        }
    }
}
