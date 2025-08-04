package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class vh6 extends avc {
    public vh6(l68 l68Var, gv0 gv0Var, Executor executor) {
        super(l68Var, new zi6(), gv0Var, executor);
    }

    public static void i(ni6 ni6Var, ii6 ii6Var, HashSet hashSet, ArrayList arrayList) {
        long j = ni6Var.h + ii6Var.X;
        String str = ni6Var.a;
        String str2 = ii6Var.Z;
        if (str2 != null) {
            Uri uriJ = pa2.J(str, str2);
            if (hashSet.add(uriJ)) {
                arrayList.add(new yuc(j, avc.d(uriJ)));
            }
        }
        arrayList.add(new yuc(j, new yz3(pa2.J(str, ii6Var.a), ii6Var.x0, ii6Var.y0)));
    }

    @Override // defpackage.avc
    public final ArrayList e(iv0 iv0Var, qg5 qg5Var, boolean z) throws IOException {
        xi6 xi6Var = (xi6) qg5Var;
        ArrayList arrayList = new ArrayList();
        if (xi6Var instanceof vi6) {
            List list = ((vi6) xi6Var).d;
            for (int i = 0; i < list.size(); i++) {
                arrayList.add(avc.d((Uri) list.get(i)));
            }
        } else {
            arrayList.add(avc.d(Uri.parse(xi6Var.a)));
        }
        ArrayList arrayList2 = new ArrayList();
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            yz3 yz3Var = (yz3) it.next();
            arrayList2.add(new yuc(0L, yz3Var));
            try {
                ni6 ni6Var = (ni6) ((qg5) c(new wuc(this, iv0Var, yz3Var), z));
                ws6 ws6Var = ni6Var.r;
                ii6 ii6Var = null;
                for (int i2 = 0; i2 < ws6Var.size(); i2++) {
                    ii6 ii6Var2 = (ii6) ws6Var.get(i2);
                    ii6 ii6Var3 = ii6Var2.b;
                    if (ii6Var3 != null && ii6Var3 != ii6Var) {
                        i(ni6Var, ii6Var3, hashSet, arrayList2);
                        ii6Var = ii6Var3;
                    }
                    i(ni6Var, ii6Var2, hashSet, arrayList2);
                }
            } catch (IOException e) {
                if (!z) {
                    throw e;
                }
            }
        }
        return arrayList2;
    }
}
