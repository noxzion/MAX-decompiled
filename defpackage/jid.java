package defpackage;

import java.util.Arrays;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class jid implements gj7 {
    public final long a = yi7.b.getAndIncrement();
    public final yz3 b;
    public final fsd c;
    public byte[] o;

    public jid(qz3 qz3Var, yz3 yz3Var) {
        this.b = yz3Var;
        this.c = new fsd(qz3Var);
    }

    @Override // defpackage.gj7
    public final void a() {
    }

    @Override // defpackage.gj7
    public final void load() {
        fsd fsdVar = this.c;
        fsdVar.b = 0L;
        try {
            fsdVar.G(this.b);
            int i = 0;
            while (i != -1) {
                int i2 = (int) fsdVar.b;
                byte[] bArr = this.o;
                if (bArr == null) {
                    this.o = new byte[LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY];
                } else if (i2 == bArr.length) {
                    this.o = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.o;
                i = fsdVar.read(bArr2, i2, bArr2.length - i2);
            }
            vx3.i(fsdVar);
        } catch (Throwable th) {
            vx3.i(fsdVar);
            throw th;
        }
    }
}
