package defpackage;

import android.graphics.Color;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class cz3 extends Thread {
    public ij Y;
    public int Z;
    public final h2d a;
    public az3 c;
    public final ReentrantLock w0;
    public final Condition x0;
    public final ReentrantLock y0;
    public volatile boolean z0;
    public final int b = 30;
    public final ConcurrentLinkedQueue o = new ConcurrentLinkedQueue();
    public final AtomicInteger X = new AtomicInteger(0);

    public cz3(az3 az3Var, h2d h2dVar) {
        this.a = h2dVar;
        this.c = az3Var;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.w0 = reentrantLock;
        this.x0 = reentrantLock.newCondition();
        this.y0 = new ReentrantLock();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        byte[] bArr;
        float[] fArr;
        loop0: while (true) {
            boolean z = true;
            if (!(!this.z0)) {
                break;
            }
            this.y0.lock();
            try {
                az3 az3Var = this.c;
                boolean z2 = az3Var == null;
                long jBufferedAmount = az3Var != null ? az3Var.a.bufferedAmount() : 0L;
                if (z2) {
                    break;
                }
                while ((!this.z0) && (jBufferedAmount >= 8000000 || (this.Y == null && this.o.isEmpty()))) {
                    try {
                        ReentrantLock reentrantLock = this.w0;
                        reentrantLock.lock();
                        try {
                            this.x0.await(50L, TimeUnit.MILLISECONDS);
                            reentrantLock.unlock();
                            ReentrantLock reentrantLock2 = this.y0;
                            reentrantLock2.lock();
                            try {
                                az3 az3Var2 = this.c;
                                z2 = az3Var2 == null;
                                jBufferedAmount = az3Var2 != null ? az3Var2.a.bufferedAmount() : 0L;
                                reentrantLock2.unlock();
                            } finally {
                            }
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    } catch (Throwable unused) {
                    }
                    if (z2) {
                        break loop0;
                    }
                }
                if (!(!this.z0)) {
                    break;
                }
                if (this.Y == null) {
                    ij ijVar = (ij) this.o.poll();
                    this.Y = ijVar;
                    if (ijVar == null) {
                        continue;
                    } else {
                        this.X.decrementAndGet();
                    }
                }
                ij ijVar2 = this.Y;
                if (ijVar2 != null) {
                    int i3 = this.Z;
                    this.Z = i3 + 1;
                    int i4 = ijVar2.b;
                    ez3 ez3Var = ijVar2.c;
                    if (ijVar2.a == 1) {
                        boolean z3 = ez3Var instanceof ai;
                        if (ez3Var instanceof yh) {
                            fArr = null;
                            ((yh) ez3Var).getClass();
                        } else {
                            if (!z3) {
                                if (!(ez3Var instanceof zh)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                throw new IllegalStateException("Internal error AnimojiSendDataPackage");
                            }
                            fArr = new float[0];
                        }
                        bArr = new byte[(fArr.length * 4) + 10];
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                        byte b = z3 ? (byte) 1 : (byte) 0;
                        byteBufferWrap.put((byte) 1);
                        byteBufferWrap.putShort((short) i3);
                        byteBufferWrap.putInt(i4);
                        byteBufferWrap.putShort((short) 0);
                        byteBufferWrap.put(b);
                        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                        for (float f : fArr) {
                            byteBufferWrap.putFloat(f);
                        }
                    } else {
                        boolean z4 = ez3Var instanceof yh;
                        if (z4) {
                            ((yh) ez3Var).getClass();
                            throw null;
                        }
                        if (ez3Var instanceof zh) {
                            i = 3;
                        } else {
                            if (!(ez3Var instanceof ai)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = 0;
                        }
                        byte[] bArr2 = new byte[i + 12];
                        ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(bArr2);
                        if (z4) {
                            i2 = 0;
                        } else if (ez3Var instanceof zh) {
                            i2 = 2;
                        } else {
                            if (!(ez3Var instanceof ai)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i2 = 1;
                        }
                        byteBufferWrap2.put((byte) 2);
                        byteBufferWrap2.putShort((short) i3);
                        byteBufferWrap2.putInt(i4);
                        byteBufferWrap2.putInt(0);
                        byteBufferWrap2.put((byte) i2);
                        byteBufferWrap2.order(ByteOrder.LITTLE_ENDIAN);
                        if (z4) {
                            ((yh) ez3Var).getClass();
                            throw null;
                        }
                        if (ez3Var instanceof zh) {
                            zh zhVar = (zh) ez3Var;
                            byte bRed = (byte) Color.red(zhVar.f);
                            byte bGreen = (byte) Color.green(zhVar.f);
                            byte bBlue = (byte) Color.blue(zhVar.f);
                            byteBufferWrap2.put(bRed);
                            byteBufferWrap2.put(bGreen);
                            byteBufferWrap2.put(bBlue);
                        } else {
                            hhd.f(ez3Var, ai.f);
                        }
                        bArr = bArr2;
                    }
                    this.y0.lock();
                    try {
                        if (this.c != null) {
                            z = false;
                        }
                        ((AtomicInteger) this.a.a).addAndGet(bArr.length);
                        az3 az3Var3 = this.c;
                        if (az3Var3 != null) {
                            az3Var3.e(2, bArr);
                        }
                        ((AtomicInteger) this.a.b).incrementAndGet();
                        this.Y = null;
                        if (z) {
                            break;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                } else {
                    continue;
                }
            } finally {
            }
        }
        this.Y = null;
        this.o.clear();
    }
}
