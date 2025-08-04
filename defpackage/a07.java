package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class a07 implements d4f {
    public long X;
    public Object Y;
    public long a;
    public long b;
    public String c;
    public String o;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.d4f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a07.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void b(Object obj, String str) {
        if (((HashMap) this.Y) == null) {
            this.Y = new HashMap();
        }
        ((HashMap) this.Y).put(str, obj);
    }

    public void c(Map map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (((HashMap) this.Y) == null) {
            this.Y = new HashMap();
        }
        ((HashMap) this.Y).putAll(map);
    }

    public ln7 d() {
        if (r1g.p(this.c) || r1g.p(this.o)) {
            throw new IllegalArgumentException("type or event can't be empty");
        }
        HashMap map = (HashMap) this.Y;
        if (map != null && map.size() > 10) {
            throw new IllegalArgumentException("params can't be greater than limit = 10");
        }
        if (this.a == 0) {
            this.a = System.currentTimeMillis();
        }
        return new ln7(this.a, this.b, this.X, this.c, this.o, (HashMap) this.Y);
    }
}
