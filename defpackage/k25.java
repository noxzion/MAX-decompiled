package defpackage;

import java.util.Enumeration;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class k25 implements Enumeration {
    public final /* synthetic */ int a;
    public int b;

    @Override // java.util.Enumeration
    public final boolean hasMoreElements() {
        switch (this.a) {
            case 0:
                int i = this.b;
                z25[] z25VarArr = n25.c;
                if (i < 4) {
                    break;
                }
                break;
            default:
                int i2 = this.b;
                z25[] z25VarArr2 = n25.c;
                if (i2 < 4) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.Enumeration
    public final Object nextElement() {
        switch (this.a) {
            case 0:
                HashMap map = new HashMap();
                for (z25 z25Var : n25.d[this.b]) {
                    map.put(z25Var.b, z25Var);
                }
                this.b++;
                return map;
            default:
                this.b++;
                return new HashMap();
        }
    }
}
