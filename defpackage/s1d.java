package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import ru.ok.tamtam.api.CorruptedInputDataException;
import ru.ok.tamtam.api.SessionSendLimitException;
import ru.ok.tamtam.internal.MalformedPacketException;

/* loaded from: classes2.dex */
public final class s1d implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ u1d b;

    public /* synthetic */ s1d(u1d u1dVar, int i) {
        this.a = i;
        this.b = u1dVar;
    }

    public boolean a(nia niaVar) {
        u1d u1dVar = this.b;
        if (u1dVar.c.get() != 2 && !u1d.a(u1dVar, niaVar, io7.class)) {
            return false;
        }
        niaVar.b.c.d(new uae("session.state", "session is in logged in state or login already in progress", null));
        return true;
    }

    public void b() {
        boolean z;
        long j;
        boolean z2;
        mia miaVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        yd3 yd3VarA = this.b.m.a();
        wd3 wd3VarB = ((ed3) ((t97) yd3VarA.b).getValue()).b();
        int i = 1;
        if (((wd3) ((AtomicReference) yd3VarA.d).getAndSet(wd3VarB)) != wd3VarB) {
            String name = yd3.class.getName();
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, name, "reset timeoutIndex", null);
            }
            ((AtomicInteger) yd3VarA.c).set(0);
            z = true;
        } else {
            z = false;
        }
        long[] jArr = (long[]) ((Map) ((r7e) yd3VarA.f).getValue()).getOrDefault(wd3VarB, xy6.c);
        int i2 = ((AtomicInteger) yd3VarA.c).get();
        if (i2 >= 0 && i2 < jArr.length) {
            j = jArr[i2];
        } else if (i2 >= jArr.length) {
            if (jArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            j = jArr[jArr.length - 1];
        } else {
            if (jArr.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            j = jArr[0];
        }
        if (z) {
            String name2 = yd3.class.getName();
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, name2, "connType=" + wd3VarB + ", timeout = " + j, null);
            }
        }
        u1d u1dVar = this.b;
        int size = u1dVar.v.size();
        boolean z3 = u1dVar.z > 0 && u1dVar.h();
        if (z3 && !u1dVar.A && u1dVar.z < size) {
            udd.R(u1dVar.a, null, "amount of send_tasks=%d has exceeded the specified limit=%d", Arrays.copyOf(new Object[]{Integer.valueOf(size), Integer.valueOf(u1dVar.z)}, 2));
            u1dVar.l(new SessionSendLimitException(u1dVar.z, size));
            u1dVar.A = true;
        }
        if (z3) {
            udd.p(this.b.a, "!==! invalidate start time for cmds, tasks=%d, limit=%d", Integer.valueOf(this.b.v.size()), Integer.valueOf(this.b.z));
        }
        synchronized (this.b.w) {
            try {
                if (this.b.v.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (nia niaVar : this.b.v) {
                        if (niaVar != null && niaVar.a == i && (miaVar = niaVar.b) != null) {
                            if (z3) {
                                int i3 = m77.a;
                                int i4 = zp4.o;
                                miaVar.d = mt0.Q(System.currentTimeMillis(), eq4.MILLISECONDS);
                            } else {
                                long jE = jCurrentTimeMillis - zp4.e(miaVar.d);
                                if (jE > j) {
                                    this.b.j(cn7.o, niaVar.b.c.f(), (short) 0, niaVar.b.a.N(), true, "send timeout: diff=" + jE + " requestTimeout=" + j);
                                    niaVar.b.c.d(new lae());
                                    this.b.m.f();
                                    arrayList.add(niaVar);
                                }
                            }
                        }
                        i = 1;
                    }
                    this.b.v.removeAll(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.b.u.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = this.b.u.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (jCurrentTimeMillis - zp4.e(((lia) entry.getValue()).c) > j && jCurrentTimeMillis - this.b.d.get() > j) {
                    this.b.j(cn7.o, ((lia) entry.getValue()).a.f(), ((Short) entry.getKey()).shortValue(), ((lia) entry.getValue()).b.b.a.N(), false, "read timeout");
                    this.b.m.f();
                    arrayList2.add((Short) entry.getKey());
                    z2 = true;
                    break;
                }
            }
            lae laeVar = new lae();
            if (z2) {
                udd.R(this.b.a, null, "session timeout", Arrays.copyOf(new Object[0], 0));
                Iterator it2 = this.b.u.values().iterator();
                while (it2.hasNext()) {
                    ((lia) it2.next()).a.d(laeVar);
                }
                this.b.u.clear();
                this.b.m(0);
                this.b.g.set(false);
                return;
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Short sh = (Short) it3.next();
                lia liaVar = (lia) this.b.u.get(sh);
                if (liaVar != null) {
                    liaVar.a.d(laeVar);
                    this.b.u.remove(sh);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x011b A[Catch: all -> 0x0113, Exception -> 0x0116, IOException -> 0x0118, TRY_ENTER, TryCatch #6 {IOException -> 0x0118, Exception -> 0x0116, blocks: (B:64:0x0108, B:73:0x011b, B:78:0x0130, B:80:0x0159, B:82:0x0162, B:81:0x015e), top: B:120:0x0108, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c() {
        /*
            Method dump skipped, instructions count: 627
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1d.c():void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01cd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d(defpackage.kia r27, byte[] r28) {
        /*
            Method dump skipped, instructions count: 708
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1d.d(kia, byte[]):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:904:0x0e4e  */
    /* JADX WARN: Removed duplicated region for block: B:908:0x0e69  */
    /* JADX WARN: Removed duplicated region for block: B:910:0x0ea4  */
    /* JADX WARN: Removed duplicated region for block: B:959:0x0777 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void e(byte[] r33, defpackage.kia r34, defpackage.iae r35) {
        /*
            Method dump skipped, instructions count: 3944
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s1d.e(byte[], kia, iae):void");
    }

    public kia f() throws IOException {
        byte[] bArr = new byte[10];
        this.b.r.readFully(bArr, 0, 10);
        return new kia(bArr);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, IOException {
        switch (this.a) {
            case 0:
                while (true) {
                    AtomicInteger atomicInteger = u1d.D;
                    u1d u1dVar = this.b;
                    boolean zI = u1dVar.i();
                    String str = u1dVar.a;
                    if (!zI) {
                        return;
                    }
                    while (u1dVar.h()) {
                        try {
                            if (!u1dVar.i()) {
                                return;
                            }
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException unused) {
                                return;
                            }
                        } catch (MalformedPacketException e) {
                            udd.u(str, e, "Malformed input packet detected", new Object[0]);
                            u1dVar.f(false, false);
                            u1dVar.l(new CorruptedInputDataException("Corrupted input data"));
                        } catch (IOException e2) {
                            udd.R(str, e2, "IOException in packet reader", new Object[0]);
                            u1dVar.f(false, false);
                            u1dVar.l(e2);
                        } catch (Exception e3) {
                            udd.s(str, "exception in packet reader", e3);
                            u1dVar.l(e3);
                        }
                    }
                    kia kiaVarF = f();
                    int i = kiaVarF.g;
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    while (true) {
                        int i3 = kiaVarF.g;
                        if (i2 < i3) {
                            int i4 = u1dVar.r.read(bArr, i2, Math.min(256, i - i2));
                            if (i4 < 0) {
                                throw new EOFException();
                            }
                            i2 += i4;
                            u1dVar.d.set(System.currentTimeMillis());
                        } else {
                            byte b = kiaVarF.e;
                            if (b != 0) {
                                int i5 = i3 * b;
                                try {
                                    byte[] bArr2 = new byte[i5];
                                    x87.N().safeDecompressor().decompress(bArr, 0, i, bArr2, 0, i5);
                                    bArr = bArr2;
                                } catch (Throwable th) {
                                    udd.u(str, th, "LZ4Utils.decompress failure! packet = %s", kiaVarF);
                                    throw th;
                                }
                            }
                            if (kiaVarF.b == 0) {
                                e(bArr, kiaVarF, new s5c(this, 2, kiaVarF));
                            } else {
                                d(kiaVarF, bArr);
                            }
                        }
                    }
                }
            case 1:
                while (true) {
                    u1d u1dVar2 = this.b;
                    AtomicInteger atomicInteger2 = u1d.D;
                    if (!u1dVar2.i()) {
                        return;
                    }
                    try {
                        synchronized (this.b.w) {
                            c();
                        }
                    } catch (Exception e4) {
                        udd.s(this.b.a, "exception in packet sender", e4);
                        this.b.l(e4);
                    }
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            default:
                while (true) {
                    AtomicInteger atomicInteger3 = u1d.D;
                    u1d u1dVar3 = this.b;
                    if (!u1dVar3.i()) {
                        return;
                    }
                    try {
                        b();
                    } catch (Exception e5) {
                        udd.s(u1dVar3.a, "exception in timeout handler", e5);
                        u1dVar3.l(e5);
                    }
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException unused3) {
                        return;
                    }
                }
        }
    }
}
