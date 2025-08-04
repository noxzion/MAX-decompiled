package defpackage;

import android.content.Context;
import androidx.media3.common.VideoFrameProcessingException;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class ew0 implements fw0 {
    public final Object X;
    public boolean Y;
    public Object Z;
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public final Object o;
    public Object w0;

    public ew0(Context context, y5c y5cVar, re5 re5Var) {
        this.a = 3;
        this.b = false;
        this.Y = false;
        this.c = fja.g(context);
        this.o = y5cVar;
        this.X = re5Var;
    }

    public static int g(cw0 cw0Var, int i) {
        int iHashCode = cw0Var.b.hashCode() + (cw0Var.a * 31);
        if (i >= 2) {
            return (iHashCode * 31) + cw0Var.e.hashCode();
        }
        long jA = yp3.a(cw0Var.e);
        return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
    }

    public static int l(dw0 dw0Var, int i) {
        int iHashCode = dw0Var.b.hashCode() + (dw0Var.a * 31);
        if (i >= 2) {
            return (iHashCode * 31) + dw0Var.e.hashCode();
        }
        long jA = zp3.a(dw0Var.e);
        return (iHashCode * 31) + ((int) (jA ^ (jA >>> 32)));
    }

    private final void m(long j) {
    }

    private final void n(long j) {
    }

    public static cw0 r(int i, DataInputStream dataInputStream) throws IOException {
        y54 y54Var;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            qe4 qe4Var = new qe4(13);
            qe4Var.s(Long.valueOf(j), "exo_len");
            y54Var = y54.c.b(qe4Var);
        } else {
            int i3 = dataInputStream.readInt();
            HashMap map = new HashMap();
            for (int i4 = 0; i4 < i3; i4++) {
                String utf2 = dataInputStream.readUTF();
                int i5 = dataInputStream.readInt();
                if (i5 < 0) {
                    throw new IOException(m4b.h(31, i5, "Invalid value size: "));
                }
                int iMin = Math.min(i5, 10485760);
                byte[] bArrCopyOf = mze.f;
                int i6 = 0;
                while (i6 != i5) {
                    int i7 = i6 + iMin;
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i7);
                    dataInputStream.readFully(bArrCopyOf, i6, iMin);
                    iMin = Math.min(i5 - i7, 10485760);
                    i6 = i7;
                }
                map.put(utf2, bArrCopyOf);
            }
            y54Var = new y54(map);
        }
        return new cw0(i2, utf, y54Var);
    }

    public static dw0 s(int i, DataInputStream dataInputStream) throws IOException {
        z54 z54VarA;
        int i2 = dataInputStream.readInt();
        String utf = dataInputStream.readUTF();
        if (i < 2) {
            long j = dataInputStream.readLong();
            nu7 nu7Var = new nu7(13, false);
            nu7Var.j(Long.valueOf(j), "exo_len");
            z54VarA = z54.c.b(nu7Var);
        } else {
            z54VarA = mif.a(dataInputStream);
        }
        return new dw0(i2, utf, z54VarA);
    }

    @Override // defpackage.fw0
    public void a(HashMap map) {
        vcc vccVar;
        DataOutputStream dataOutputStream;
        Object obj = this.o;
        Object obj2 = this.X;
        DataOutputStream dataOutputStream2 = null;
        Object obj3 = this.c;
        int i = 0;
        int i2 = 1;
        switch (this.a) {
            case 0:
                Cipher cipher = (Cipher) obj3;
                mn mnVar = (mn) this.Z;
                try {
                    ay ayVarV = mnVar.V();
                    vcc vccVar2 = (vcc) this.w0;
                    if (vccVar2 == null) {
                        this.w0 = new vcc(ayVarV, i);
                    } else {
                        vccVar2.a(ayVarV);
                    }
                    vcc vccVar3 = (vcc) this.w0;
                    DataOutputStream dataOutputStream3 = new DataOutputStream(vccVar3);
                    try {
                        dataOutputStream3.writeInt(2);
                        boolean z = this.b;
                        dataOutputStream3.writeInt(z ? 1 : 0);
                        if (z) {
                            byte[] bArr = new byte[16];
                            int i3 = mze.a;
                            ((SecureRandom) obj2).nextBytes(bArr);
                            dataOutputStream3.write(bArr);
                            try {
                                cipher.init(1, (SecretKeySpec) obj, new IvParameterSpec(bArr));
                                dataOutputStream3.flush();
                                dataOutputStream2 = new DataOutputStream(new CipherOutputStream(vccVar3, cipher));
                            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                                throw new IllegalStateException(e);
                            }
                        } else {
                            dataOutputStream2 = dataOutputStream3;
                        }
                        dataOutputStream2.writeInt(map.size());
                        int iG = 0;
                        for (cw0 cw0Var : map.values()) {
                            dataOutputStream2.writeInt(cw0Var.a);
                            dataOutputStream2.writeUTF(cw0Var.b);
                            s39.a(cw0Var.e, dataOutputStream2);
                            iG += g(cw0Var, 2);
                        }
                        dataOutputStream2.writeInt(iG);
                        dataOutputStream2.close();
                        ((File) mnVar.c).delete();
                        int i4 = mze.a;
                        this.Y = false;
                        return;
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream2 = dataOutputStream3;
                        mze.h(dataOutputStream2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            default:
                Cipher cipher2 = (Cipher) obj3;
                b2b b2bVar = (b2b) this.Z;
                try {
                    ay ayVarE = b2bVar.E();
                    vcc vccVar4 = (vcc) this.w0;
                    if (vccVar4 == null) {
                        this.w0 = new vcc(ayVarE, i2);
                    } else {
                        vccVar4.a(ayVarE);
                    }
                    vccVar = (vcc) this.w0;
                    dataOutputStream = new DataOutputStream(vccVar);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    dataOutputStream.writeInt(2);
                    boolean z2 = this.b;
                    dataOutputStream.writeInt(z2 ? 1 : 0);
                    if (z2) {
                        byte[] bArr2 = new byte[16];
                        int i5 = oze.a;
                        ((SecureRandom) obj2).nextBytes(bArr2);
                        dataOutputStream.write(bArr2);
                        try {
                            cipher2.init(1, (SecretKeySpec) obj, new IvParameterSpec(bArr2));
                            dataOutputStream.flush();
                            dataOutputStream2 = new DataOutputStream(new CipherOutputStream(vccVar, cipher2));
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e2) {
                            throw new IllegalStateException(e2);
                        }
                    } else {
                        dataOutputStream2 = dataOutputStream;
                    }
                    dataOutputStream2.writeInt(map.size());
                    int iL = 0;
                    for (dw0 dw0Var : map.values()) {
                        dataOutputStream2.writeInt(dw0Var.a);
                        dataOutputStream2.writeUTF(dw0Var.b);
                        mif.b(dw0Var.e, dataOutputStream2);
                        iL += l(dw0Var, 2);
                    }
                    dataOutputStream2.writeInt(iL);
                    dataOutputStream2.close();
                    ((File) b2bVar.c).delete();
                    int i6 = oze.a;
                    this.Y = false;
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    dataOutputStream2 = dataOutputStream;
                    oze.h(dataOutputStream2);
                    throw th;
                }
        }
    }

    @Override // defpackage.fw0
    public void b(dw0 dw0Var, boolean z) {
        this.Y = true;
    }

    public void c() throws InterruptedException {
        boolean z;
        synchronized (this.Z) {
            z = true;
            this.Y = true;
            ((ArrayDeque) this.w0).clear();
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((ExecutorService) this.c).submit(new vr2(this, z, new my1(this, 5, countDownLatch), 6));
        countDownLatch.await();
    }

    @Override // defpackage.fw0
    public void d(dw0 dw0Var) {
        this.Y = true;
    }

    public void e(Exception exc) {
        synchronized (this.Z) {
            try {
                if (this.Y) {
                    return;
                }
                this.Y = true;
                ((h4f) this.X).c(VideoFrameProcessingException.a(exc));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fw0
    public boolean f() {
        switch (this.a) {
            case 0:
                mn mnVar = (mn) this.Z;
                if (((File) mnVar.b).exists() || ((File) mnVar.c).exists()) {
                }
                break;
            default:
                b2b b2bVar = (b2b) this.Z;
                if (((File) b2bVar.b).exists() || ((File) b2bVar.c).exists()) {
                }
                break;
        }
        return true;
    }

    @Override // defpackage.fw0
    public void h(HashMap map) {
        switch (this.a) {
            case 0:
                if (this.Y) {
                    a(map);
                    break;
                }
                break;
            default:
                if (this.Y) {
                    a(map);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.fw0
    public void i(long j) {
        int i = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d9  */
    @Override // defpackage.fw0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j(java.util.HashMap r14, android.util.SparseArray r15) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ew0.j(java.util.HashMap, android.util.SparseArray):void");
    }

    @Override // defpackage.fw0
    public void k() {
        switch (this.a) {
            case 0:
                mn mnVar = (mn) this.Z;
                ((File) mnVar.b).delete();
                ((File) mnVar.c).delete();
                break;
            default:
                b2b b2bVar = (b2b) this.Z;
                ((File) b2bVar.b).delete();
                ((File) b2bVar.c).delete();
                break;
        }
    }

    public void o(my1 my1Var) {
        try {
            Future future = (Future) this.o;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (Thread.currentThread() == ((Thread) future.get(500L, timeUnit))) {
                try {
                    my1Var.run();
                    return;
                } catch (Exception e) {
                    e(e);
                    return;
                }
            }
            try {
                ((ExecutorService) this.c).submit(new zbe(this, 11, my1Var)).get(500L, timeUnit);
            } catch (RuntimeException | ExecutionException | TimeoutException e2) {
                e(e2);
            }
        } catch (InterruptedException e3) {
            throw e3;
        } catch (Exception e4) {
            e(e4);
        }
    }

    public void p(cw0 cw0Var, boolean z) {
        this.Y = true;
    }

    public void q(cw0 cw0Var) {
        this.Y = true;
    }

    public void t(i4f i4fVar) {
        boolean z;
        synchronized (this.Z) {
            z = true;
            this.Y = true;
            ((ArrayDeque) this.w0).clear();
        }
        ((ExecutorService) this.c).submit(new vr2(this, z, i4fVar, 6));
        if (this.b) {
            ((ExecutorService) this.c).shutdown();
            if (((ExecutorService) this.c).awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                return;
            }
            ((h4f) this.X).c(new VideoFrameProcessingException("Release timed out. OpenGL resources may not be cleaned up properly."));
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0028. Please report as an issue. */
    public a6c u(Executor executor, rf3 rf3Var) {
        long j;
        int i;
        na0 na0Var;
        na0 na0Var2;
        e07.o(executor, "Listener Executor can't be null.");
        this.w0 = executor;
        this.Z = rf3Var;
        final y5c y5cVar = (y5c) this.o;
        y5cVar.getClass();
        synchronized (y5cVar.h) {
            try {
                j = y5cVar.p + 1;
                y5cVar.p = j;
                i = 0;
                switch (y5cVar.k.ordinal()) {
                    case 0:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        x5c x5cVar = y5cVar.k;
                        x5c x5cVar2 = x5c.o;
                        if (x5cVar == x5cVar2) {
                            e07.p("Expected recorder to be idle but a recording is either pending or in progress.", y5cVar.n == null && y5cVar.o == null);
                        }
                        try {
                            na0 na0Var3 = new na0((re5) this.X, (Executor) this.w0, (rf3) this.Z, this.b, this.Y, j);
                            na0Var3.g((Context) this.c);
                            y5cVar.o = na0Var3;
                            x5c x5cVar3 = y5cVar.k;
                            if (x5cVar3 == x5cVar2) {
                                y5cVar.B(x5c.b);
                                final int i2 = 0;
                                y5cVar.e.execute(new Runnable() { // from class: o5c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        na0 na0VarQ;
                                        int i3;
                                        na0 na0Var4;
                                        Throwable th;
                                        switch (i2) {
                                            case 0:
                                                y5c y5cVar2 = y5cVar;
                                                synchronized (y5cVar2.h) {
                                                    try {
                                                        int iOrdinal = y5cVar2.k.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        na0VarQ = null;
                                                        if (iOrdinal != 1) {
                                                            if (iOrdinal != 2) {
                                                                i3 = 0;
                                                                na0Var4 = null;
                                                            }
                                                            th = na0Var4;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (y5cVar2.n == null && !y5cVar2.Z) {
                                                            if (y5cVar2.g0 == 3) {
                                                                na0Var4 = y5cVar2.o;
                                                                y5cVar2.o = null;
                                                                y5cVar2.y();
                                                                i3 = 4;
                                                                z = z2;
                                                                th = y5c.m0;
                                                            } else if (y5cVar2.F != null) {
                                                                i3 = 0;
                                                                z = z2;
                                                                th = null;
                                                                na0VarQ = y5cVar2.q(y5cVar2.k);
                                                                na0Var4 = null;
                                                            }
                                                        }
                                                        i3 = 0;
                                                        na0Var4 = null;
                                                        z = z2;
                                                        th = na0Var4;
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                                if (na0VarQ != null) {
                                                    y5cVar2.E(na0VarQ, z);
                                                    return;
                                                } else {
                                                    if (na0Var4 != null) {
                                                        y5cVar2.j(na0Var4, i3, th);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                y5c y5cVar3 = y5cVar;
                                                y4e y4eVar = y5cVar3.y;
                                                if (y4eVar == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                y5cVar3.h(y4eVar, y5cVar3.z, false);
                                                return;
                                        }
                                    }
                                });
                            } else if (x5cVar3 == x5c.x0) {
                                y5cVar.B(x5c.b);
                                final int i3 = 1;
                                y5cVar.e.execute(new Runnable() { // from class: o5c
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        boolean z;
                                        na0 na0VarQ;
                                        int i32;
                                        na0 na0Var4;
                                        Throwable th;
                                        switch (i3) {
                                            case 0:
                                                y5c y5cVar2 = y5cVar;
                                                synchronized (y5cVar2.h) {
                                                    try {
                                                        int iOrdinal = y5cVar2.k.ordinal();
                                                        boolean z2 = true;
                                                        z = false;
                                                        na0VarQ = null;
                                                        if (iOrdinal != 1) {
                                                            if (iOrdinal != 2) {
                                                                i32 = 0;
                                                                na0Var4 = null;
                                                            }
                                                            th = na0Var4;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        if (y5cVar2.n == null && !y5cVar2.Z) {
                                                            if (y5cVar2.g0 == 3) {
                                                                na0Var4 = y5cVar2.o;
                                                                y5cVar2.o = null;
                                                                y5cVar2.y();
                                                                i32 = 4;
                                                                z = z2;
                                                                th = y5c.m0;
                                                            } else if (y5cVar2.F != null) {
                                                                i32 = 0;
                                                                z = z2;
                                                                th = null;
                                                                na0VarQ = y5cVar2.q(y5cVar2.k);
                                                                na0Var4 = null;
                                                            }
                                                        }
                                                        i32 = 0;
                                                        na0Var4 = null;
                                                        z = z2;
                                                        th = na0Var4;
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                                if (na0VarQ != null) {
                                                    y5cVar2.E(na0VarQ, z);
                                                    return;
                                                } else {
                                                    if (na0Var4 != null) {
                                                        y5cVar2.j(na0Var4, i32, th);
                                                        return;
                                                    }
                                                    return;
                                                }
                                            default:
                                                y5c y5cVar3 = y5cVar;
                                                y4e y4eVar = y5cVar3.y;
                                                if (y4eVar == null) {
                                                    throw new AssertionError("surface request is required to retry initialization.");
                                                }
                                                y5cVar3.h(y4eVar, y5cVar3.z, false);
                                                return;
                                        }
                                    }
                                });
                            } else {
                                y5cVar.B(x5c.b);
                            }
                            e = null;
                        } catch (IOException e) {
                            e = e;
                            i = 5;
                        }
                        na0Var2 = null;
                        break;
                    case 1:
                    case 2:
                        na0Var = y5cVar.o;
                        na0Var.getClass();
                        na0Var2 = na0Var;
                        e = null;
                        break;
                    case 4:
                    case 5:
                        na0Var = y5cVar.n;
                        na0Var2 = na0Var;
                        e = null;
                        break;
                    default:
                        e = null;
                        na0Var2 = null;
                        break;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (na0Var2 != null) {
            throw new IllegalStateException("A recording is already in progress. Previous recordings must be stopped before a new recording can be started.");
        }
        if (i == 0) {
            return new a6c((y5c) this.o, j, (re5) this.X, false);
        }
        Objects.toString(e);
        y5cVar.j(new na0((re5) this.X, (Executor) this.w0, (rf3) this.Z, this.b, this.Y, j), i, e);
        return new a6c((y5c) this.o, j, (re5) this.X, true);
    }

    public void v(i4f i4fVar) {
        synchronized (this.Z) {
            if (this.Y) {
                return;
            }
            try {
                ((ExecutorService) this.c).submit(new vr2((Object) this, false, (Object) i4fVar, 6));
                e = null;
            } catch (RejectedExecutionException e) {
                e = e;
            }
            if (e != null) {
                e(e);
            }
        }
    }

    public void w(i4f i4fVar) {
        synchronized (this.Z) {
            try {
                if (this.Y) {
                    return;
                }
                ((ArrayDeque) this.w0).add(i4fVar);
                v(new g4f());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void x() {
        if (z3d.k((Context) this.c, "android.permission.RECORD_AUDIO") == -1) {
            throw new SecurityException("Attempted to enable audio for recording but application does not have RECORD_AUDIO permission granted.");
        }
        e07.p("The Recorder this recording is associated to doesn't support audio.", ((z90) y5c.l(((y5c) this.o).D)).b.e != 0);
        this.b = true;
    }

    public ew0(zq1 zq1Var, ryc rycVar) {
        this.a = 2;
        this.b = false;
        this.Y = false;
        this.X = new Object();
        this.Z = new mv4(6);
        this.c = zq1Var;
        this.o = rycVar;
    }

    public ew0(ExecutorService executorService, boolean z, h4f h4fVar) {
        this.a = 4;
        this.c = executorService;
        this.o = executorService.submit(new be(2));
        this.b = z;
        this.X = h4fVar;
        this.Z = new Object();
        this.w0 = new ArrayDeque();
    }

    public ew0(File file, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = false;
                this.c = null;
                this.o = null;
                this.X = null;
                this.Z = new b2b(file);
                break;
            default:
                this.b = false;
                this.c = null;
                this.o = null;
                this.X = null;
                this.Z = new mn(file);
                break;
        }
    }
}
