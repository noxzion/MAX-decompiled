package defpackage;

import android.net.Uri;
import androidx.media3.datasource.cache.CacheDataSink$CacheDataSinkException;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;

/* loaded from: classes.dex */
public final class qee implements qz3 {
    public final qz3 a;
    public final ev0 b;
    public boolean c;
    public long o;

    public qee(qz3 qz3Var, ev0 ev0Var) {
        qz3Var.getClass();
        this.a = qz3Var;
        ev0Var.getClass();
        this.b = ev0Var;
    }

    @Override // defpackage.qz3
    public final long G(yz3 yz3Var) throws CacheDataSink$CacheDataSinkException {
        long jG = this.a.G(yz3Var);
        this.o = jG;
        if (jG == 0) {
            return 0L;
        }
        if (yz3Var.g == -1 && jG != -1) {
            yz3Var = yz3Var.c(0L, jG);
        }
        this.c = true;
        ev0 ev0Var = this.b;
        ev0Var.getClass();
        yz3Var.h.getClass();
        long j = yz3Var.g;
        int i = yz3Var.i;
        if (j == -1 && (i & 2) == 2) {
            ev0Var.j = null;
        } else {
            ev0Var.j = yz3Var;
            ev0Var.d = (i & 4) == 4 ? ev0Var.b : Long.MAX_VALUE;
            ev0Var.h = 0L;
            try {
                ev0Var.c(yz3Var);
            } catch (IOException e) {
                throw new CacheDataSink$CacheDataSinkException(e);
            }
        }
        return this.o;
    }

    @Override // defpackage.qz3
    public final void H(cqe cqeVar) {
        cqeVar.getClass();
        this.a.H(cqeVar);
    }

    @Override // defpackage.qz3
    public final Map a() {
        return this.a.a();
    }

    @Override // defpackage.qz3
    public final void close() throws CacheDataSink$CacheDataSinkException {
        ev0 ev0Var = this.b;
        try {
            this.a.close();
            if (this.c) {
                this.c = false;
                if (((yz3) ev0Var.j) == null) {
                    return;
                }
                try {
                    ev0Var.a();
                } catch (IOException e) {
                    throw new CacheDataSink$CacheDataSinkException(e);
                }
            }
        } catch (Throwable th) {
            if (this.c) {
                this.c = false;
                if (((yz3) ev0Var.j) != null) {
                    try {
                        ev0Var.a();
                    } catch (IOException e2) {
                        throw new CacheDataSink$CacheDataSinkException(e2);
                    }
                }
            }
            throw th;
        }
    }

    @Override // defpackage.qz3
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.jz3
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        if (this.o == 0) {
            return -1;
        }
        int i3 = this.a.read(bArr, i, i2);
        if (i3 > 0) {
            ev0 ev0Var = this.b;
            yz3 yz3Var = (yz3) ev0Var.j;
            if (yz3Var != null) {
                int i4 = 0;
                while (i4 < i3) {
                    try {
                        if (ev0Var.g == ev0Var.d) {
                            ev0Var.a();
                            ev0Var.c(yz3Var);
                        }
                        int iMin = (int) Math.min(i3 - i4, ev0Var.d - ev0Var.g);
                        OutputStream outputStream = ev0Var.f;
                        int i5 = oze.a;
                        outputStream.write(bArr, i + i4, iMin);
                        i4 += iMin;
                        long j = iMin;
                        ev0Var.g += j;
                        ev0Var.h += j;
                    } catch (IOException e) {
                        throw new CacheDataSink$CacheDataSinkException(e);
                    }
                }
            }
            long j2 = this.o;
            if (j2 != -1) {
                this.o = j2 - i3;
            }
        }
        return i3;
    }
}
