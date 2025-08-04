package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class hgd implements e60 {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final int c;
    public final int d;
    public byte[] e;
    public long f;
    public nfc g;
    public Executor h;

    public hgd(m80 m80Var) {
        this.c = m80Var.a();
        this.d = m80Var.b;
    }

    @Override // defpackage.e60
    public final void a(nfc nfcVar, ryc rycVar) {
        e07.p("AudioStream can not be started when setCallback.", !this.a.get());
        b();
        this.g = nfcVar;
        this.h = rycVar;
    }

    public final void b() {
        e07.p("AudioStream has been released.", !this.b.get());
    }

    @Override // defpackage.e60
    public final p80 read(ByteBuffer byteBuffer) throws InterruptedException {
        b();
        e07.p("AudioStream has not been started.", this.a.get());
        long jRemaining = byteBuffer.remaining();
        int i = this.c;
        long jD = r1g.D(i, jRemaining);
        long j = i;
        e07.j("bytesPerFrame must be greater than 0.", j > 0);
        int i2 = (int) (j * jD);
        if (i2 <= 0) {
            return new p80(0, this.f);
        }
        long j2 = this.f + r1g.j(this.d, jD);
        long jNanoTime = j2 - System.nanoTime();
        if (jNanoTime > 0) {
            try {
                Thread.sleep(TimeUnit.NANOSECONDS.toMillis(jNanoTime));
            } catch (InterruptedException unused) {
            }
        }
        e07.p(null, i2 <= byteBuffer.remaining());
        byte[] bArr = this.e;
        if (bArr == null || bArr.length < i2) {
            this.e = new byte[i2];
        }
        int iPosition = byteBuffer.position();
        byteBuffer.put(this.e, 0, i2).limit(iPosition + i2).position(iPosition);
        p80 p80Var = new p80(i2, this.f);
        this.f = j2;
        return p80Var;
    }

    @Override // defpackage.e60
    public final void release() {
        this.b.getAndSet(true);
    }

    @Override // defpackage.e60
    public final void start() {
        b();
        if (this.a.getAndSet(true)) {
            return;
        }
        this.f = System.nanoTime();
        nfc nfcVar = this.g;
        Executor executor = this.h;
        if (nfcVar == null || executor == null) {
            return;
        }
        executor.execute(new pzb(15, nfcVar));
    }

    @Override // defpackage.e60
    public final void stop() {
        b();
        this.a.set(false);
    }
}
