package defpackage;

import androidx.camera.video.internal.audio.AudioStream$AudioStreamException;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class ls0 implements e60 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentLinkedQueue c = new ConcurrentLinkedQueue();
    public final ryc d;
    public final Object e;
    public ks0 f;
    public final e60 g;
    public final int h;
    public final int i;
    public final int j;
    public final AtomicBoolean k;
    public int l;

    public ls0(g60 g60Var, m80 m80Var) {
        m30 m30Var;
        if (m30.c != null) {
            m30Var = m30.c;
        } else {
            synchronized (m30.class) {
                try {
                    if (m30.c == null) {
                        m30.c = new m30(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            m30Var = m30.c;
        }
        this.d = new ryc(m30Var);
        this.e = new Object();
        this.f = null;
        this.k = new AtomicBoolean(false);
        this.g = g60Var;
        int iA = m80Var.a();
        this.h = iA;
        int i = m80Var.b;
        this.i = i;
        e07.j("mBytesPerFrame must be greater than 0.", ((long) iA) > 0);
        e07.j("mSampleRate must be greater than 0.", ((long) i) > 0);
        this.j = 500;
        this.l = iA * LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY;
    }

    @Override // defpackage.e60
    public final void a(nfc nfcVar, ryc rycVar) {
        e07.p("AudioStream can not be started when setCallback.", !this.a.get());
        b();
        this.d.execute(new g5(this, nfcVar, rycVar, 4));
    }

    public final void b() {
        e07.p("AudioStream has been released.", !this.b.get());
    }

    public final void c() {
        if (this.k.get()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.l);
            ks0 ks0Var = new ks0(byteBufferAllocateDirect, this.g.read(byteBufferAllocateDirect), this.h, this.i);
            int i = this.j;
            synchronized (this.e) {
                try {
                    this.c.offer(ks0Var);
                    while (this.c.size() > i) {
                        this.c.poll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.k.get()) {
                this.d.execute(new js0(this, 2));
            }
        }
    }

    @Override // defpackage.e60
    public final p80 read(ByteBuffer byteBuffer) throws InterruptedException {
        boolean z;
        b();
        e07.p("AudioStream has not been started.", this.a.get());
        this.d.execute(new n30(byteBuffer.remaining(), 2, this));
        p80 p80Var = new p80(0, 0L);
        do {
            synchronized (this.e) {
                try {
                    ks0 ks0Var = this.f;
                    this.f = null;
                    if (ks0Var == null) {
                        ks0Var = (ks0) this.c.poll();
                    }
                    if (ks0Var != null) {
                        p80Var = ks0Var.a(byteBuffer);
                        if (ks0Var.c.remaining() > 0) {
                            this.f = ks0Var;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            z = p80Var.a <= 0 && this.a.get() && !this.b.get();
            if (z) {
                try {
                    Thread.sleep(1L);
                } catch (InterruptedException unused) {
                }
            }
        } while (z);
        return p80Var;
    }

    @Override // defpackage.e60
    public final void release() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.d.execute(new js0(this, 3));
    }

    @Override // defpackage.e60
    public final void start() {
        b();
        AtomicBoolean atomicBoolean = this.a;
        if (atomicBoolean.getAndSet(true)) {
            return;
        }
        FutureTask futureTask = new FutureTask(new js0(this, 1), null);
        this.d.execute(futureTask);
        try {
            futureTask.get();
        } catch (InterruptedException | ExecutionException e) {
            atomicBoolean.set(false);
            throw new AudioStream$AudioStreamException(e);
        }
    }

    @Override // defpackage.e60
    public final void stop() {
        b();
        if (this.a.getAndSet(false)) {
            this.d.execute(new js0(this, 0));
        }
    }
}
