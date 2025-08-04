package defpackage;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* loaded from: classes.dex */
public abstract class il8 extends hi0 {
    public final int[] z0;

    public il8(ll8 ll8Var, h0b h0bVar, i0b i0bVar) {
        super(ll8Var, h0bVar, i0bVar);
        SparseIntArray sparseIntArray = h0bVar.c;
        sparseIntArray.getClass();
        this.z0 = new int[sparseIntArray.size()];
        int i = 0;
        while (true) {
            int[] iArr = this.z0;
            if (i >= iArr.length) {
                this.b.getClass();
                this.x0.getClass();
                return;
            } else {
                iArr[i] = sparseIntArray.keyAt(i);
                i++;
            }
        }
    }

    @Override // defpackage.hi0
    public final void c(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.getClass();
        hl8Var.close();
    }

    @Override // defpackage.hi0
    public final int e(int i) {
        if (i <= 0) {
            throw new BasePool$InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.z0) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // defpackage.hi0
    public final int f(Object obj) {
        hl8 hl8Var = (hl8) obj;
        hl8Var.getClass();
        return hl8Var.getSize();
    }

    @Override // defpackage.hi0
    public final int h(int i) {
        return i;
    }

    @Override // defpackage.hi0
    public final boolean k(Object obj) {
        ((hl8) obj).getClass();
        return !r1.isClosed();
    }
}
