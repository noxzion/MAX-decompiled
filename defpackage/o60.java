package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class o60 {
    public final ArrayList a = new ArrayList();
    public final grd b;
    public final t0c c;

    public o60() {
        grd grdVarA = hrd.a(null);
        this.b = grdVarA;
        this.c = new t0c(grdVarA);
    }

    public final void a() {
        ArrayList arrayList = this.a;
        byte[] bArr = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            byte[] bArr2 = new byte[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    p23.G();
                    throw null;
                }
                bArr2[i] = (byte) ((((Number) next).intValue() * 127) / 32768);
                i = i2;
            }
            bArr = bArr2;
        }
        this.b.setValue(bArr);
    }
}
