package defpackage;

import android.util.SparseArray;

/* loaded from: classes.dex */
public final class r7c implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ s7c b;

    public /* synthetic */ r7c(s7c s7cVar, int i) {
        this.a = i;
        this.b = s7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                SparseArray sparseArray = this.b.h;
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    ((u7c) sparseArray.valueAt(i)).getClass();
                }
                sparseArray.clear();
                break;
            default:
                s7c s7cVar = this.b;
                x7c x7cVar = s7cVar.i;
                if (x7cVar.C0 == s7cVar) {
                    if (x7c.F0) {
                        x7cVar.toString();
                    }
                    x7cVar.k();
                    break;
                }
                break;
        }
    }
}
