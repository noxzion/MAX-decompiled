package defpackage;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* loaded from: classes.dex */
public class w66 extends hi0 {
    public final int[] z0;

    public w66(lk9 lk9Var, h0b h0bVar, mk9 mk9Var) {
        super(lk9Var, h0bVar, mk9Var);
        SparseIntArray sparseIntArray = h0bVar.c;
        if (sparseIntArray != null) {
            this.z0 = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i = 0; i < size; i++) {
                this.z0[i] = sparseIntArray.keyAt(i);
            }
        } else {
            this.z0 = new int[0];
        }
        this.b.getClass();
        this.x0.getClass();
    }

    @Override // defpackage.hi0
    public final Object a(int i) {
        return new byte[i];
    }

    @Override // defpackage.hi0
    public final /* bridge */ /* synthetic */ void c(Object obj) {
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
        return ((byte[]) obj).length;
    }

    @Override // defpackage.hi0
    public final int h(int i) {
        return i;
    }
}
