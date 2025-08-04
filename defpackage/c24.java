package defpackage;

import java.lang.reflect.Method;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class c24 implements n0c {
    public static final Object X = new Object();
    public final s16 a;
    public final String b;
    public final Class[] c;
    public volatile Object o;

    public c24(s16 s16Var, String str, Class... clsArr) {
        this.a = s16Var;
        this.b = str;
        this.c = clsArr;
        this.o = X;
    }

    @Override // defpackage.n0c
    public final Object T0(Object obj, k77 k77Var) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        if (this.o == X) {
            try {
                Class cls = (Class) this.a.invoke();
                String str = this.b;
                Class[] clsArr = this.c;
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
                declaredMethod.setAccessible(true);
            } catch (Exception unused) {
                declaredMethod = null;
            }
            this.o = declaredMethod;
        }
        return (Method) this.o;
    }

    public /* synthetic */ c24(oh2 oh2Var, String str) {
        this(oh2Var, str, new Class[0]);
    }
}
