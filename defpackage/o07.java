package defpackage;

import java.util.Collections;
import java.util.Set;

/* loaded from: classes.dex */
public final class o07 {
    public final n07 a;
    public final int[] b;
    public final String[] c;
    public final Set d;

    public o07(n07 n07Var, int[] iArr, String[] strArr) {
        this.a = n07Var;
        this.b = iArr;
        this.c = strArr;
        this.d = (strArr.length == 0) ^ true ? Collections.singleton(strArr[0]) : qw4.a;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    public final void a(Set set) {
        int[] iArr = this.b;
        int length = iArr.length;
        Set setH = qw4.a;
        if (length != 0) {
            int i = 0;
            if (length != 1) {
                u3d u3dVar = new u3d();
                int length2 = iArr.length;
                int i2 = 0;
                while (i < length2) {
                    int i3 = i2 + 1;
                    if (set.contains(Integer.valueOf(iArr[i]))) {
                        u3dVar.add(this.c[i2]);
                    }
                    i++;
                    i2 = i3;
                }
                setH = z3d.h(u3dVar);
            } else if (set.contains(Integer.valueOf(iArr[0]))) {
                setH = this.d;
            }
        }
        if (!setH.isEmpty()) {
            this.a.a(setH);
        }
    }
}
