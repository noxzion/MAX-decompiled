package defpackage;

import java.lang.ref.WeakReference;
import one.me.sdk.arch.internal.BinderNotFoundValueException;

/* loaded from: classes2.dex */
public final class nl0 implements n0c, t97 {
    public WeakReference X;
    public final ml0 Y;
    public final u16 a;
    public final i26 b;
    public final u16 c;
    public Object o;

    public nl0(rr3 rr3Var, u16 u16Var, i26 i26Var, u16 u16Var2) {
        this.a = u16Var;
        this.b = i26Var;
        this.c = u16Var2;
        this.Y = new ml0(this, rr3Var);
    }

    @Override // defpackage.n0c
    public final Object T0(Object obj, k77 k77Var) {
        return getValue();
    }

    @Override // defpackage.t97
    public final boolean a() {
        return this.o != null;
    }

    @Override // defpackage.t97
    public final Object getValue() {
        Object obj = this.o;
        if (obj == null) {
            WeakReference weakReference = this.X;
            obj = weakReference != null ? weakReference.get() : null;
        }
        if (obj != null && ((Boolean) this.c.invoke(obj)).booleanValue()) {
            return obj;
        }
        try {
            Object objInvoke = this.a.invoke(obj);
            this.o = objInvoke;
            ml0 ml0Var = this.Y;
            ml0Var.a = false;
            i26 i26Var = this.b;
            if (i26Var != null) {
                i26Var.invoke(objInvoke, ml0Var);
            }
            return objInvoke;
        } catch (BinderNotFoundValueException e) {
            throw e;
        } catch (Throwable th) {
            throw new BinderNotFoundValueException(th, 1);
        }
    }

    public /* synthetic */ nl0(rr3 rr3Var, u16 u16Var, drf drfVar, int i) {
        this(rr3Var, u16Var, (i & 4) != 0 ? null : drfVar, new o8(14));
    }
}
