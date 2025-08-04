package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class td4 implements mh9 {
    public final xwb a;
    public volatile mh9 b;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public jy7 d = new jy7(1, null, true);
    public final sd4 e = new sd4(this);

    public td4(xwb xwbVar) {
        this.a = xwbVar;
    }

    @Override // defpackage.mh9
    public final void a(iy7 iy7Var) {
        this.c.remove(iy7Var);
    }

    public final void b(iy7 iy7Var) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.c;
        if (copyOnWriteArrayList.contains(iy7Var)) {
            return;
        }
        copyOnWriteArrayList.add(iy7Var);
        iy7Var.q(this.d);
    }
}
