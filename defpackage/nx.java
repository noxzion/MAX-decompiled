package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class nx extends rx {
    public final ArrayList X;
    public final long c;
    public final ArrayList o;

    public nx(int i, long j) {
        super(i, 0);
        this.c = j;
        this.o = new ArrayList();
        this.X = new ArrayList();
    }

    @Override // defpackage.rx
    public final String toString() {
        String strD = rx.d(this.b);
        String string = Arrays.toString(this.o.toArray());
        String string2 = Arrays.toString(this.X.toArray());
        StringBuilder sb = new StringBuilder(me4.e(me4.e(me4.e(22, strD), string), string2));
        sb.append(strD);
        sb.append(" leaves: ");
        sb.append(string);
        sb.append(" containers: ");
        sb.append(string2);
        return sb.toString();
    }

    public final nx v(int i) {
        ArrayList arrayList = this.X;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            nx nxVar = (nx) arrayList.get(i2);
            if (nxVar.b == i) {
                return nxVar;
            }
        }
        return null;
    }

    public final px w(int i) {
        ArrayList arrayList = this.o;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            px pxVar = (px) arrayList.get(i2);
            if (pxVar.b == i) {
                return pxVar;
            }
        }
        return null;
    }
}
