package defpackage;

import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class mq6 {
    public static final t97 d = ez3.O(1, new fs5(13));
    public int a;
    public List b;
    public final n84 c = new n84();

    public mq6() {
        a();
    }

    public final void a() {
        this.a = this.c.a;
        List list = this.b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.a = Math.max(this.a, ((kq6) it.next()).b());
            }
        }
    }
}
