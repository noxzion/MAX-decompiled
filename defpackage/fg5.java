package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.logging.Logger;

/* loaded from: classes2.dex */
public final class fg5 extends d8 {
    public final File f;
    public final lg8 g;
    public final long h;
    public final m2d i;
    public final fm6 j;
    public final int k;

    public fg5(File file, lg8 lg8Var, long j, m2d m2dVar, qm6 qm6Var, int i) {
        super(3);
        this.k = i;
        this.f = file;
        this.g = lg8Var;
        this.h = j;
        this.i = m2dVar;
        this.j = qm6Var;
    }

    @Override // defpackage.d8
    public final void J(zs0 zs0Var) {
        float f;
        int i = 1;
        File file = this.f;
        Logger logger = tw9.a;
        v0c v0cVar = new v0c(new zw(new FileInputStream(file), 1, new xje()));
        try {
            long j = this.h;
            if (j > 0) {
                v0cVar.R(j);
            }
            byte[] bArr = new byte[this.k];
            while (true) {
                int i2 = new pr0(v0cVar, i).read(bArr, 0, this.k);
                if (i2 == -1) {
                    v0cVar.close();
                    return;
                }
                zs0Var.b0(0, bArr, i2);
                j += i2;
                this.i.b += i2;
                if (!this.f.exists()) {
                    throw new FileNotFoundException(this.f.getAbsolutePath());
                }
                long length = this.f.length();
                if (length == 0) {
                    throw new IOException("FILE_ZERO_LENGTH");
                }
                float f2 = 100.0f;
                float f3 = (j * 100.0f) / length;
                if (f3 <= 100.0f) {
                    f2 = 0.0f;
                    f = f3 < 0.0f ? f2 : f3;
                }
                fm6 fm6Var = this.j;
                if (fm6Var != null) {
                    qm6 qm6Var = (qm6) fm6Var;
                    if (!qm6Var.w0.get()) {
                        qm6Var.Y.b(new xl6(qm6Var, f, length, 1));
                    }
                }
                i = 1;
            }
        } catch (Throwable th) {
            try {
                v0cVar.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    @Override // defpackage.d8
    public final long h() {
        return this.f.length() - this.h;
    }

    @Override // defpackage.d8
    public final lg8 i() {
        return this.g;
    }
}
