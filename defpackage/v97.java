package defpackage;

/* loaded from: classes.dex */
public final class v97 implements jib {
    public static final Object c = new Object();
    public volatile Object a = c;
    public volatile jib b;

    public v97(jib jibVar) {
        this.b = jibVar;
    }

    @Override // defpackage.jib
    public final Object get() {
        Object obj = this.a;
        Object obj2 = c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.a;
                    if (obj == obj2) {
                        obj = this.b.get();
                        this.a = obj;
                        this.b = null;
                    }
                } finally {
                }
            }
        }
        return obj;
    }
}
