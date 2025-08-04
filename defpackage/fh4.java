package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public final class fh4 implements xr0 {
    public static final /* synthetic */ k77[] c = {new khb(fh4.class, "cleanerGetter", "getCleanerGetter()Ljava/lang/reflect/Method;", 0), wn6.e(m7c.a, fh4.class, "cleanMethod", "getCleanMethod()Ljava/lang/reflect/Method;", 0)};
    public final c24 a;
    public final c24 b;

    public fh4() {
        int i = 3;
        this.a = new c24(new oh2(i, "sun.nio.ch.DirectBuffer"), "cleaner");
        this.b = new c24(new oh2(i, "sun.misc.Cleaner"), "clean");
    }

    @Override // defpackage.xr0
    public final ByteBuffer a(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    @Override // defpackage.xr0
    public final void b(ByteBuffer byteBuffer) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objInvoke;
        k77[] k77VarArr = c;
        Method method = (Method) this.a.T0(this, k77VarArr[0]);
        if (method == null || (objInvoke = method.invoke(byteBuffer, null)) == null) {
            return;
        }
        Method method2 = (Method) this.b.T0(this, k77VarArr[1]);
        if (method2 != null) {
            method2.invoke(objInvoke, null);
        }
    }
}
