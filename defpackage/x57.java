package defpackage;

import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class x57 implements jx4 {
    public static final v57 f;
    public static final v57 g;
    public final HashMap a;
    public final HashMap b;
    public final u57 c;
    public boolean d;
    public static final u57 e = new u57(0);
    public static final w57 h = new w57();

    /* JADX WARN: Type inference failed for: r0v1, types: [v57] */
    /* JADX WARN: Type inference failed for: r0v2, types: [v57] */
    static {
        final int i = 0;
        f = new wze() { // from class: v57
            @Override // defpackage.gx4
            public final void a(Object obj, Object obj2) {
                switch (i) {
                    case 0:
                        ((xze) obj2).b((String) obj);
                        break;
                    default:
                        ((xze) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
        final int i2 = 1;
        g = new wze() { // from class: v57
            @Override // defpackage.gx4
            public final void a(Object obj, Object obj2) {
                switch (i2) {
                    case 0:
                        ((xze) obj2).b((String) obj);
                        break;
                    default:
                        ((xze) obj2).c(((Boolean) obj).booleanValue());
                        break;
                }
            }
        };
    }

    public x57() {
        HashMap map = new HashMap();
        this.a = map;
        HashMap map2 = new HashMap();
        this.b = map2;
        this.c = e;
        this.d = false;
        map2.put(String.class, f);
        map.remove(String.class);
        map2.put(Boolean.class, g);
        map.remove(Boolean.class);
        map2.put(Date.class, h);
        map.remove(Date.class);
    }

    public final jx4 a(Class cls, is9 is9Var) {
        this.a.put(cls, is9Var);
        this.b.remove(cls);
        return this;
    }
}
