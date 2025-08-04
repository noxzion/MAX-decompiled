package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes.dex */
public final class kb8 implements Runnable {
    public final /* synthetic */ mb8 X;
    public final /* synthetic */ int a;
    public final /* synthetic */ ea6 b;
    public final /* synthetic */ ta8 c;
    public final /* synthetic */ Collection o;

    public /* synthetic */ kb8(mb8 mb8Var, ea6 ea6Var, ta8 ta8Var, ArrayList arrayList, int i) {
        this.a = i;
        this.X = mb8Var;
        this.b = ea6Var;
        this.c = ta8Var;
        this.o = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.O(this.X, this.c, (ArrayList) this.o);
                break;
            default:
                this.b.O(this.X, this.c, (ArrayList) this.o);
                break;
        }
    }
}
