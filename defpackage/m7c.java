package defpackage;

/* loaded from: classes.dex */
public abstract class m7c {
    public static final n7c a;

    static {
        n7c n7cVar = null;
        try {
            n7cVar = (n7c) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (n7cVar == null) {
            n7cVar = new n7c();
        }
        a = n7cVar;
    }

    public static xy2 a(Class cls) {
        a.getClass();
        return new xy2(cls);
    }
}
