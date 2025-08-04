package defpackage;

import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.webrtc.EncodedImage;

/* loaded from: classes2.dex */
public final class hz5 implements nhc {
    public volatile boolean a;
    public volatile az3 b;
    public final ConcurrentLinkedQueue c;
    public final AtomicInteger d = new AtomicInteger();
    public final AtomicInteger e;
    public final lje f;
    public volatile rwf g;
    public volatile boolean h;

    public hz5() {
        new AtomicLong();
        this.e = new AtomicInteger();
        this.c = new ConcurrentLinkedQueue();
        this.f = new lje();
    }

    public static void b(rwf rwfVar) {
        if (rwfVar != null) {
            synchronized (rwfVar.a) {
                rwfVar.a.notify();
            }
        }
    }

    @Override // defpackage.nhc
    public final void a(az3 az3Var, byte[] bArr, int i) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.get();
        byte b = byteBufferWrap.get();
        byteBufferWrap.getShort();
        if (b == 1) {
            this.h = true;
        }
    }

    public final synchronized void c(boolean z) {
        try {
            if (this.a) {
                this.a = false;
                rwf rwfVar = this.g;
                if (rwfVar != null) {
                    rwfVar.o = true;
                    if (z) {
                        synchronized (rwfVar.b) {
                            rwfVar.c = null;
                        }
                    }
                }
                b(rwfVar);
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    EncodedImage encodedImage = (EncodedImage) it.next();
                    this.d.addAndGet(-encodedImage.buffer.remaining());
                    encodedImage.release();
                    it.remove();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void d(az3 az3Var) {
        try {
            if (this.b != null) {
                this.b.e.remove(this);
                this.b.c(this);
            }
            c(true);
            this.b = az3Var;
            if (this.b != null) {
                this.b.e.add(this);
                this.b.a(this);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void e() {
        c(true);
        this.a = true;
        rwf rwfVar = new rwf(this, this.b);
        this.g = rwfVar;
        rwfVar.start();
    }
}
