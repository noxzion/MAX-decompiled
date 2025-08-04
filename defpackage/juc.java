package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class juc {
    public final ckd b;
    public final String c;
    public final Iterator d;
    public final float e;
    public final int f;
    public final int g;
    public iuc h;
    public iuc i;
    public long j;
    public final byte[] a = new byte[4];
    public long k = -9223372036854775807L;

    public juc(xu5 xu5Var) {
        ckd ckdVar;
        int i;
        List list;
        int i2 = -1;
        boolean z = true;
        a39 a39Var = xu5Var.k;
        float f = -3.4028235E38f;
        if (a39Var == null) {
            i = -1;
            ckdVar = null;
        } else {
            int i3 = -1;
            int i4 = 0;
            ckdVar = null;
            float f2 = -3.4028235E38f;
            while (true) {
                x29[] x29VarArr = a39Var.a;
                if (i4 >= x29VarArr.length) {
                    break;
                }
                x29 x29Var = x29VarArr[i4];
                if (x29Var instanceof zkd) {
                    zkd zkdVar = (zkd) x29Var;
                    f2 = zkdVar.a;
                    i3 = zkdVar.b - 1;
                } else if (x29Var instanceof ckd) {
                    ckdVar = (ckd) x29Var;
                }
                i4++;
            }
            if (ckdVar != null) {
                oyb.j("SVC temporal layer count not found.", i3 != -1);
                oyb.j("Capture frame rate not found.", f2 != -3.4028235E38f);
                oyb.j("Invalid capture frame rate: " + f2, f2 % 1.0f == 0.0f && f2 % 30.0f == 0.0f);
                int i5 = ((int) f2) / 30;
                int i6 = i3;
                while (true) {
                    if (i6 < 0) {
                        break;
                    }
                    if ((i5 & 1) == 1) {
                        oyb.j("Could not compute normal speed max SVC layer for capture frame rate  " + f2, (i5 >> 1) == 0);
                        i2 = i6;
                    } else {
                        i5 >>= 1;
                        i6--;
                    }
                }
            }
            i = i2;
            f = f2;
            i2 = i3;
        }
        this.b = ckdVar;
        String str = xu5Var.n;
        str.getClass();
        this.c = str;
        if (ckdVar != null) {
            if (!str.equals("video/avc") && !str.equals("video/hevc")) {
                z = false;
            }
            oyb.c("Unsupported MIME type for SEF slow motion video track: ".concat(str), z);
        }
        if (ckdVar != null) {
            list = ckdVar.a;
        } else {
            po5 po5Var = ws6.b;
            list = e8c.X;
        }
        Iterator it = list.iterator();
        this.d = it;
        this.e = f;
        this.f = i2;
        this.g = i;
        this.i = it.hasNext() ? new iuc((akd) it.next(), i2, i) : null;
    }

    public final void a() {
        iuc iucVar = this.h;
        if (iucVar != null) {
            this.j = ((iucVar.b - iucVar.a) * (iucVar.c - 1)) + this.j;
            this.h = null;
        }
        this.h = this.i;
        Iterator it = this.d;
        this.i = it.hasNext() ? new iuc((akd) it.next(), this.f, this.g) : null;
    }
}
