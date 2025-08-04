package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class bh0 implements Continuation, qu3, Serializable {
    public final Continuation a;

    public bh0(Continuation continuation) {
        this.a = continuation;
    }

    @Override // defpackage.qu3
    public qu3 getCallerFrame() {
        Continuation continuation = this.a;
        if (continuation instanceof qu3) {
            return (qu3) continuation;
        }
        return null;
    }

    @Override // defpackage.qu3
    public StackTraceElement getStackTraceElement() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int iIntValue;
        String strC;
        s14 s14Var = (s14) getClass().getAnnotation(s14.class);
        String str = null;
        if (s14Var == null) {
            return null;
        }
        int iV = s14Var.v();
        if (iV > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + iV + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? s14Var.l()[iIntValue] : -1;
        duf dufVar = at7.Y;
        duf dufVar2 = at7.X;
        if (dufVar == null) {
            try {
                duf dufVar3 = new duf(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                at7.Y = dufVar3;
                dufVar = dufVar3;
            } catch (Exception unused2) {
                at7.Y = dufVar2;
                dufVar = dufVar2;
            }
        }
        if (dufVar != dufVar2) {
            Method method = (Method) dufVar.a;
            Object objInvoke = method != null ? method.invoke(getClass(), null) : null;
            if (objInvoke != null) {
                Method method2 = (Method) dufVar.b;
                Object objInvoke2 = method2 != null ? method2.invoke(objInvoke, null) : null;
                if (objInvoke2 != null) {
                    Method method3 = (Method) dufVar.c;
                    Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
                    if (objInvoke3 instanceof String) {
                        str = (String) objInvoke3;
                    }
                }
            }
        }
        if (str == null) {
            strC = s14Var.c();
        } else {
            strC = str + '/' + s14Var.c();
        }
        return new StackTraceElement(strC, s14Var.m(), s14Var.f(), i);
    }

    public Continuation n(Object obj, Continuation continuation) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public abstract Object o(Object obj);

    public void p() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        while (true) {
            bh0 bh0Var = this;
            Continuation continuation = bh0Var.a;
            try {
                obj = bh0Var.o(obj);
                if (obj == pu3.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new kcc(th);
            }
            bh0Var.p();
            if (!(continuation instanceof bh0)) {
                continuation.resumeWith(obj);
                return;
            }
            this = continuation;
        }
    }

    public String toString() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }
}
